import java.io.IOException;

public class XceptionPropogation {
    public static void readFromStream(String fileName) throws IOException {
        throw new IOException("Failed to read from file: " + fileName);
    }

    public static void processData(String fileName) throws IOException {
        readFromStream(fileName);
    }

    public static void main(String[] args) {
        String targetFile = "data.txt";

        try {
            processData(targetFile);
        } catch (IOException e) {
            System.out.println("Caught IOException in caller: " + e.getMessage());
        }
    }
}
