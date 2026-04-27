import java.io.*;

public class Main {
    public static void main(String[] args) {


        String inputFile = "StudentsEN.txt";
        String outputFile = "StudentswithGrade5.txt";

        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream(inputFile), "UTF-16")
                );
                BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(outputFile), "UTF-8")
                )
        ) {
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.startsWith("surname")) {
                    continue;
                }

                String[] parts = line.split("\\t");

                if (parts.length >= 3) {
                    try {
                        int grade = Integer.parseInt(parts[2].trim());

                        if (grade == 5) {
                            writer.write(line);
                            writer.newLine();
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid line: " + line);
                    }
                }
            }

            System.out.println("Done! Correct output written.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


}
