import java.io.*;

class arglist {
    String argname;
    arglist(String arg) {
        this.argname = arg;
    }
}

class mdt {
    String stmtnt;
    mdt() {
        this.stmtnt = "";
    }
}

class mnt {
    String name;
    int addr;
    mnt(String nm, int address) {
        this.name = nm;
        this.addr = address;
    }
}

public class MPass1 {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("input.txt"));

        mdt[] MDT = new mdt[100];
        mnt[] MNT = new mnt[50];
        arglist[] ARGLIST = new arglist[100];

        int mdt_cnt = 0, mnt_cnt = 0, arg_cnt = 0;

        boolean macro_started = false;
        boolean macro_header_processed = false;

        String line;

        while ((line = br.readLine()) != null) {

            if (line.trim().length() == 0) continue;

            line = line.replaceAll(",", " ");
            String[] tokens = line.trim().split("\\s+");

            // Detect MACRO keyword
            if (tokens[0].equalsIgnoreCase("MACRO")) {
                macro_started = true;
                macro_header_processed = false;
                continue;
            }

            // Detect MEND
            if (tokens[0].equalsIgnoreCase("MEND")) {
                MDT[mdt_cnt] = new mdt();
                MDT[mdt_cnt++].stmtnt = "MEND";
                macro_started = false;
                continue;
            }

            // Process macro header (name + parameters)
            if (macro_started && !macro_header_processed) {

                MNT[mnt_cnt] = new mnt(tokens[0], mdt_cnt);
                mnt_cnt++;

                for (int i = 1; i < tokens.length; i++) {

                    // Token is name=value or &arg or default
                    if (tokens[i].contains("=")) {
                        // Split: &REG=AREG
                        String[] parts = tokens[i].split("=");
                        ARGLIST[arg_cnt++] = new arglist(parts[0]); // store only formal &REG
                    } else {
                        ARGLIST[arg_cnt++] = new arglist(tokens[i]);
                    }
                }

                MDT[mdt_cnt] = new mdt();
                MDT[mdt_cnt++].stmtnt = tokens[0] + " " + String.join(" ", tokens).replace(tokens[0], "").trim();

                macro_header_processed = true;
                continue;
            }

            // Inside macro body – replace formal args with #numbers
            if (macro_started) {

                MDT[mdt_cnt] = new mdt();
                StringBuilder stmt = new StringBuilder();

                for (int i = 0; i < tokens.length; i++) {

                    boolean replaced = false;

                    // Replace &arg with #index
                    for (int j = 0; j < arg_cnt; j++) {
                        if (tokens[i].startsWith(ARGLIST[j].argname)) {
                            stmt.append(" #").append(j + 1);
                            replaced = true;
                            break;
                        }
                    }

                    if (!replaced) {
                        stmt.append(" ").append(tokens[i]);
                    }
                }

                MDT[mdt_cnt].stmtnt = stmt.toString().trim();
                mdt_cnt++;
            }
        }

        br.close();

        /* ---------------------- PRINT & WRITE OUTPUT ----------------------- */

        // Print MNT
        System.out.println("\n********* MACRO NAME TABLE *********");
        System.out.println("INDEX\tNAME\tADDRESS");
        BufferedWriter bw = new BufferedWriter(new FileWriter("MNT.txt"));
        for (int i = 0; i < mnt_cnt; i++) {
            System.out.println(i + "\t" + MNT[i].name + "\t" + MNT[i].addr);
            bw.write(MNT[i].name + "\t" + MNT[i].addr + "\n");
        }
        bw.close();

        // Print ARGLIST
        System.out.println("\n********* ARGUMENT LIST *********");
        System.out.println("INDEX\tNAME");
        bw = new BufferedWriter(new FileWriter("ARGLIST.txt"));
        for (int i = 0; i < arg_cnt; i++) {
            System.out.println(i + "\t" + ARGLIST[i].argname);
            bw.write(ARGLIST[i].argname + "\n");
        }
        bw.close();

        // Print MDT
        System.out.println("\n********* MACRO DEFINITION TABLE *********");
        System.out.println("INDEX\tSTATEMENT");
        bw = new BufferedWriter(new FileWriter("MDT.txt"));
        for (int i = 0; i < mdt_cnt; i++) {
            System.out.println(i + "\t" + MDT[i].stmtnt);
            bw.write(MDT[i].stmtnt + "\n");
        }
        bw.close();
    }
}
