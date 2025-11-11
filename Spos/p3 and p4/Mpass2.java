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
        stmtnt = "";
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

public class Mpass2 {

    public static void main(String[] args) throws IOException {

        mdt[] MDT = new mdt[100];
        mnt[] MNT = new mnt[50];
        arglist[] ARGLIST = new arglist[100];
        arglist[] ACTUAL = new arglist[100];

        int mdt_cnt = 0, mnt_cnt = 0, arglist_cnt = 0;

        String line;

        /* ------------ READ MNT ------------ */
        BufferedReader br1 = new BufferedReader(new FileReader("MNT.txt"));
        System.out.println("\n********* MACRO NAME TABLE *********");
        System.out.println("INDEX\tNAME\tADDRESS");

        while ((line = br1.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            MNT[mnt_cnt] = new mnt(parts[0], Integer.parseInt(parts[1]));
            System.out.println(mnt_cnt + "\t" + MNT[mnt_cnt].name + "\t" + MNT[mnt_cnt].addr);
            mnt_cnt++;
        }
        br1.close();


        /* ------------ READ ARGLIST ------------ */
        br1 = new BufferedReader(new FileReader("ARGLIST.txt"));
        System.out.println("\n********* ARGUMENT LIST *********");
        System.out.println("INDEX\tNAME");

        while ((line = br1.readLine()) != null) {
            ARGLIST[arglist_cnt] = new arglist(line.trim());
            System.out.println(arglist_cnt + "\t" + ARGLIST[arglist_cnt].argname);
            arglist_cnt++;
        }
        br1.close();


        /* ------------ READ MDT ------------ */
        br1 = new BufferedReader(new FileReader("MDT.txt"));
        System.out.println("\n********* MACRO DEFINITION TABLE *********");
        System.out.println("INDEX\tSTATEMENT");

        while ((line = br1.readLine()) != null) {
            MDT[mdt_cnt] = new mdt();
            MDT[mdt_cnt].stmtnt = line.trim();
            System.out.println(mdt_cnt + "\t" + MDT[mdt_cnt].stmtnt);
            mdt_cnt++;
        }
        br1.close();


        /* ------------ PROCESS input.txt ------------ */
        BufferedReader br2 = new BufferedReader(new FileReader("input.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"));

        System.out.println("\n********* EXPANDED OUTPUT *********\n");

        while ((line = br2.readLine()) != null) {

            line = line.replaceAll(",", " ").trim();
            if (line.length() == 0)
                continue;

            String[] tokens = line.split("\\s+");

            /* SKIP MACRO DEFINITIONS */
            if (tokens[0].equalsIgnoreCase("MACRO")) {

                // Skip until MEND
                while ((line = br2.readLine()) != null &&
                        !line.trim().equalsIgnoreCase("MEND")) {}

                continue;
            }

            /* Check if macro call */
            int macro_call = -1;
            for (int i = 0; i < mnt_cnt; i++) {
                if (tokens[0].equalsIgnoreCase(MNT[i].name)) {
                    macro_call = i;
                    break;
                }
            }

            /* Normal instruction */
            if (macro_call == -1) {
                System.out.println(line);
                bw.write(line + "\n");
                continue;
            }

            /* Extract actual parameters */
            int actual_cnt = 0;
            for (int i = 1; i < tokens.length; i++) {
                ACTUAL[actual_cnt++] = new arglist(tokens[i]);
            }

            /* Expand macro */
            int ptr = MNT[macro_call].addr + 1;

            while (!MDT[ptr].stmtnt.equalsIgnoreCase("MEND")) {

                String[] parts = MDT[ptr].stmtnt.split("\\s+");
                StringBuilder output = new StringBuilder();

                for (String p : parts) {

                    if (p.matches("#[0-9]+")) {
                        int index = Integer.parseInt(p.substring(1)) - 1;

                        // SAFETY CHECK
                        if (index >= 0 && index < actual_cnt && ACTUAL[index] != null) {
                            output.append(ACTUAL[index].argname).append(" ");
                        }
                        // else skip to avoid NullPointerException
                    } else {
                        output.append(p).append(" ");
                    }
                }

                String finalLine = output.toString().trim();
                System.out.println(finalLine);
                bw.write(finalLine + "\n");

                ptr++;
            }
        }

        br2.close();
        bw.close();

        System.out.println("\n(Expanded output also saved in output.txt)");
    }
}
