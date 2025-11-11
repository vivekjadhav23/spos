import java.io.*;
import java.util.*;

public class pass2 {

    static class Symbol {
        String name;
        int addr;
        Symbol(String n, int a) { name = n; addr = a; }
    }

    static class Literal {
        String value;
        int addr;
        Literal(String v, int a) { value = v; addr = a; }
    }

    public static void main(String args[]) {

        try {
            BufferedReader im = new BufferedReader(new FileReader("IM.txt"));
            BufferedReader st = new BufferedReader(new FileReader("ST.txt"));
            BufferedReader lt = new BufferedReader(new FileReader("LT.txt"));
            PrintWriter mc = new PrintWriter(new File("MC.txt"));

            ArrayList<Symbol> symtab = new ArrayList<>();
            ArrayList<Literal> littab = new ArrayList<>();

            // LOAD SYMBOL TABLE 
            String line;
            while ((line = st.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+");
                int index = Integer.parseInt(parts[0]);
                String name = parts[1];
                int addr = Integer.parseInt(parts[2]);
                symtab.add(new Symbol(name, addr));
            }
            st.close();

            // LOAD LITERAL TABLE
            while ((line = lt.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\s+");
                int index = Integer.parseInt(parts[0]);
                String value = parts[1];
                int addr = Integer.parseInt(parts[2]);
                littab.add(new Literal(value, addr));
            }
            lt.close();

            // PROCESS IM
            while ((line = im.readLine()) != null) {

                line = line.trim();
                if (line.isEmpty()) continue;

                // IGNORE AD (START, END, LTORG)
                if (line.startsWith("(AD")) {
                    continue;
                }

                // HANDLE DS / DC
                if (line.startsWith("(DL")) {
                    if (line.contains("(DL,01)")) {
                        int val = extractConstant(line);
                        mc.println(val);        // DC value
                    } else {
                        mc.println(0);          // DS reserve
                    }
                    continue;
                }

                // HANDLE IS
                // format example: (IS,04) (1) (L,0)
                String[] parts = line.split("\\) ");
                // parts = ["(IS,04", "(1", "(L,0)"]

                // Clean parts
                ArrayList<String> tokens = new ArrayList<>();
                for (String p : parts) {
                    p = p.replace("(", "").replace(")", "").trim();
                    if (p.length() > 0) tokens.add(p);
                }
                // tokens example:
                // 0: "IS,04"
                // 1: "1"
                // 2: "L,0" / "S,0"

                String[] opPart = tokens.get(0).split(",");
                int opcode = Integer.parseInt(opPart[1]);  // 04

                int reg = 0;
                int mem = 0;

                if (tokens.size() > 1 && tokens.get(1).matches("\\d+")) {
                    reg = Integer.parseInt(tokens.get(1));
                }

                if (tokens.size() > 2) {
                    String[] last = tokens.get(2).split(",");
                    String type = last[0];
                    int index = Integer.parseInt(last[1]);

                    if (type.equals("S") && index < symtab.size()) {
                        mem = symtab.get(index).addr;
                    } else if (type.equals("L") && index < littab.size()) {
                        mem = littab.get(index).addr;
                    }
                }

                mc.println(opcode + " " + reg + " " + mem);
            }

            im.close();
            mc.close();

            System.out.println("----- Machine Code -----");
            printFile("MC.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Extract constant from (C,xxx)
    static int extractConstant(String line) {
        int start = line.indexOf("(C,") + 3;
        int end = line.indexOf(")", start);
        return Integer.parseInt(line.substring(start, end));
    }

    static void printFile(String file) throws Exception {
        BufferedReader r = new BufferedReader(new FileReader(file));
        String s;
        while ((s = r.readLine()) != null) {
            System.out.println(s);
        }
        r.close();
    }
}
