import java.io.*;

public class LogAnalyzer {

    public static void main(String[] args) {

        int total = 0;
        int info = 0;
        int warning = 0;
        int error = 0;

        try {

            BufferedReader br =
                new BufferedReader(
                    new FileReader("server.log"));

            String line;

            while((line = br.readLine()) != null) {

                total++;

                if(line.contains("INFO"))
                    info++;

                else if(line.contains("WARNING"))
                    warning++;

                else if(line.contains("ERROR"))
                    error++;
            }

            br.close();

            System.out.println("Total Logs: " + total);
            System.out.println("INFO Logs: " + info);
            System.out.println("WARNING Logs: " + warning);
            System.out.println("ERROR Logs: " + error);

            FileWriter fw = new FileWriter("report.txt");

            fw.write("LOG ANALYSIS REPORT\n");
            fw.write("-------------------\n");
            fw.write("Total Logs: " + total + "\n");
            fw.write("INFO Logs: " + info + "\n");
            fw.write("WARNING Logs: " + warning + "\n");
            fw.write("ERROR Logs: " + error + "\n");

            fw.close();

            System.out.println("\nReport Generated Successfully!");

        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}