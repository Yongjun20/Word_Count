import java.io.*;

public class WordCount {
    private String filename;

    public WordCount(String filename) {
        this.filename = filename;
    }

    public File writeText(String sentence) {
        try {
            File file = new File(filename);
            FileWriter writer = new FileWriter(file);
            writer.write(sentence);
            writer.close();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public int countWords(File file) {
        try {
            FileReader reader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            int count = 0;
            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.split("\\s+");
                count += words.length;
            }
            bufferedReader.close();
            return count;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }
}
