import java.util.*;
import java.io.*;

class Symbol {
    int index;
    String name;
    int addr;
    Symbol(int i, String n, int a) { index = i; name = n; addr = a; }
}

class Literal {
    int index;
    String value;
    int addr; // -1 means unassigned
    Literal(int i, String v, int a) { index = i; value = v; addr = a; }
}

class Pool {
    int poolNo;
    int startIndex;
    Pool(int p, int s) { poolNo = p; startIndex = s; }
}

public class pass1 {

    static int address = 0;
    static int sadd[] = new int[50];
    static int ladd[] = new int[50];

    public static void main(String args[]) {
        BufferedReader br;
        String input = null;

        String UserReg[] = {"AREG","BREG","CREG","DREG"};

        HashMap<String,String> IS = new HashMap<>();
        IS.put("ADD","01"); IS.put("SUB","02"); IS.put("MUL","03"); IS.put("MOVER","04");
        IS.put("MOV","04"); IS.put("MOVEM","05"); IS.put("COMP","06"); IS.put("BC","07");
        IS.put("DIV","08"); IS.put("READ","09"); IS.put("PRINT","10"); IS.put("STOP","00");

        HashMap<String,String> AD = new HashMap<>();
        AD.put("START","01"); AD.put("END","02"); AD.put("LTORG","03");

        HashMap<String,String> DL = new HashMap<>();
        DL.put("DC","01"); DL.put("DS","02");

        int scount = 0, lcount = 0;

        String tt = null;

        String sv[] = new String[50];

        ArrayList<Symbol> symtab = new ArrayList<>();
        ArrayList<Literal> littab = new ArrayList<>();
        ArrayList<Pool> pooltab = new ArrayList<>();
        pooltab.add(new Pool(0, 0));

        try {
            br = new BufferedReader(new FileReader("initial.txt"));

            PrintWriter p  = new PrintWriter(new File("IM.txt"));
            PrintWriter p1 = new PrintWriter(new File("ST.txt"));
            PrintWriter p2 = new PrintWriter(new File("LT.txt"));
            PrintWriter p3 = new PrintWriter(new File("PT.txt"));

            while ((input = br.readLine()) != null) {

                StringTokenizer st = new StringTokenizer(input, " ");
                boolean lineHasOutput = false;

                while (st.hasMoreTokens()) {
                    tt = st.nextToken().replace(",", "");

                    if (tt.equals("START")) {
                        String val = st.hasMoreTokens() ? st.nextToken().replace(",", "") : "0";
                        address = Integer.parseInt(val);
                        p.println("(AD,01) (C," + val + ")");
                        lineHasOutput = true;
                        break;
                    }

                    if (tt.equals("LTORG")) {
                        p.println("(AD,03)");
                        flushLiterals(p, littab, pooltab, address);
                        address = recomputeAddressAfterFlush(address, littab);
                        pooltab.add(new Pool(pooltab.size(), lcount));
                        lineHasOutput = true;
                        break;
                    }

                    if (tt.equals("END")) {
                        p.println("(AD,02)");
                        flushLiterals(p, littab, pooltab, address);
                        address = recomputeAddressAfterFlush(address, littab);
                        lineHasOutput = true;
                        break;
                    }

                    if (DL.containsKey(tt)) {
                        String kind = tt;
                        if (kind.equals("DS")) {
                            String n = st.hasMoreTokens() ? st.nextToken().replace(",", "") : "0";
                            p.println("(DL,02) (C," + n + ")");
                            address += Integer.parseInt(n);
                            lineHasOutput = true;
                            break;
                        } else {
                            String c = st.hasMoreTokens() ? st.nextToken().replace(",", "") : "0";
                            p.println("(DL,01) (C," + c + ")");
                            address += 1;
                            lineHasOutput = true;
                            break;
                        }
                    }

                    if (IS.containsKey(tt)) {
                        String opc = IS.get(tt);
                        String regOut = "";
                        String memOut = "";

                        String t1 = st.hasMoreTokens()? st.nextToken().replace(",", "") : null;
                        String t2 = st.hasMoreTokens()? st.nextToken().replace(",", "") : null;

                        if (t1 != null && (t1.equals("AREG")||t1.equals("BREG")||t1.equals("CREG")||t1.equals("DREG"))) {
                            int rcode = (t1.equals("AREG")?1:(t1.equals("BREG")?2:(t1.equals("CREG")?3:4)));
                            regOut = " (" + rcode + ")";
                        } else if (t1 != null) {
                            t2 = t1; t1 = null;
                        }

                        if (t2 != null) {
                            if (t2.startsWith("=")) {
                                int li = ensureLiteral(littab, t2, lcount);
                                if (li == lcount) lcount++;
                                memOut = " (L," + li + ")";
                            } else {
                                int si = ensureSymbol(symtab, sv, t2, scount, address, saddIdx(symtab, t2));
                                if (si == scount && (si >= symtab.size() || symtab.get(si).name == null)) {
                                    symtab.add(new Symbol(scount, t2, address));
                                }
                                if (!containsSymbolName(sv, t2, scount)) {
                                    sv[scount] = t2;
                                    sadd[scount] = address;
                                    scount++;
                                }
                                memOut = " (S," + indexOfSymbolName(sv, t2, scount) + ")";
                            }
                        }

                        p.println("(IS," + opc + ")" + regOut + memOut);
                        address += 1;
                        lineHasOutput = true;
                        break;
                    }

                    if (tt.length() == 1 && Character.isLetter(tt.charAt(0))) {
                        if (!containsSymbolName(sv, tt, scount)) {
                            sv[scount] = tt;
                            sadd[scount] = address;
                            symtab.add(new Symbol(scount, tt, address));
                            scount++;
                        }
                        continue;
                    }

                    if (tt.startsWith("=")) {
                        int li = ensureLiteral(littab, tt, lcount);
                        if (li == lcount) lcount++;
                        continue;
                    }
                }

                if (!lineHasOutput) {
                    // no-op
                }
            }

            assignFinalLiteralAddresses(littab, address);
            for (int i = 0; i < symtab.size(); i++) {
                Symbol s = symtab.get(i);
                p1.println(s.index + "\t" + s.name + "\t" + s.addr);
            }
            p1.close();

            for (int i = 0; i < littab.size(); i++) {
                Literal l = littab.get(i);
                p2.println(l.index + "\t" + l.value + "\t" + l.addr);
            }
            p2.close();

            for (int i = 0; i < pooltab.size(); i++) {
                Pool pl = pooltab.get(i);
                p3.println(pl.poolNo + "\t" + pl.startIndex);
            }
            p3.close();

            p.close();

            System.out.println("----- Intermediate Code -----");
            printFile("IM.txt");
            System.out.println("\n----- Symbol Table -----");
            printFile("ST.txt");
            System.out.println("\n----- Literal Table -----");
            printFile("LT.txt");
            System.out.println("\n----- Pool Table -----");
            printFile("PT.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static int ensureLiteral(ArrayList<Literal> littab, String lit, int lcount) {
        for (int i = 0; i < littab.size(); i++) if (littab.get(i).value.equals(lit)) return i;
        littab.add(new Literal(lcount, lit, -1));
        return lcount;
    }

    static boolean containsSymbolName(String[] sv, String name, int scount) {
        for (int i = 0; i < scount; i++) if (name.equals(sv[i])) return true;
        return false;
    }

    static int indexOfSymbolName(String[] sv, String name, int scount) {
        for (int i = 0; i < scount; i++) if (name.equals(sv[i])) return i;
        return -1;
    }

    static int saddIdx(ArrayList<Symbol> symtab, String name) {
        for (int i = 0; i < symtab.size(); i++) if (name.equals(symtab.get(i).name)) return symtab.get(i).addr;
        return 0;
    }

    static int ensureSymbol(ArrayList<Symbol> symtab, String[] sv, String name, int scount, int addr, int existingAddr) {
        for (int i = 0; i < symtab.size(); i++) if (name.equals(symtab.get(i).name)) return i;
        return scount;
    }

    static void flushLiterals(PrintWriter p, ArrayList<Literal> littab, ArrayList<Pool> pooltab, int currentLC) {
        int start = pooltab.get(pooltab.size()-1).startIndex;
        int lc = currentLC;
        for (int i = start; i < littab.size(); i++) {
            if (littab.get(i).addr == -1) {
                littab.get(i).addr = lc;
                String val = literalValue(littab.get(i).value);
                p.println("(DL,01) (C," + val + ")");
                lc += 1;
            }
        }
    }

    static int recomputeAddressAfterFlush(int base, ArrayList<Literal> littab) {
        int max = base;
        for (int i = 0; i < littab.size(); i++) if (littab.get(i).addr >= base && littab.get(i).addr+1 > max) max = littab.get(i).addr+1;
        return max;
    }

    static void assignFinalLiteralAddresses(ArrayList<Literal> littab, int startLC) {
        int lc = startLC;
        for (int i = 0; i < littab.size(); i++) {
            if (littab.get(i).addr == -1) {
                littab.get(i).addr = lc;
                lc += 1;
            }
        }
    }

    static String literalValue(String lit) {
        if (lit.length() >= 3 && lit.charAt(0) == '=' && lit.charAt(1) == '\'' && lit.charAt(lit.length()-1) == '\'')
            return lit.substring(2, lit.length()-1);
        if (lit.length() >= 2 && lit.charAt(0) == '=')
            return lit.substring(1);
        return lit;
    }

    static void printFile(String fn) throws Exception {
        BufferedReader r = new BufferedReader(new FileReader(fn));
        String s;
        while ((s = r.readLine()) != null) System.out.println(s);
        r.close();
    }
}
