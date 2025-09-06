import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Map;

public class my_main {
    public static void main(String[] args) {
        String input_file = "C:/Tesseract-OCR/temp.png";
        String output_file = "C:/Tesseract-OCR/output";
        String tesseract_path = "C:/Tesseract-OCR/tesseract.exe";

        try
        {
            ProcessBuilder pb = new ProcessBuilder(
                    tesseract_path,
                    input_file,
                    output_file,
                    "-l", "eng"
            );

            Map<String, String> env = pb.environment();
            env.put("TESSDATA_PREFIX", "C:/Tesseract-OCR");

            Process process = pb.start();

            BufferedReader errorReader = new BufferedReader(new InputStreamReader(process.getErrorStream()));
            String line;
            while ((line = errorReader.readLine()) != null) {
                System.err.println(line);
            }

            process.waitFor();

            System.out.println();
            System.out.println(Read_File.read_a_file(output_file + ".txt"));
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
