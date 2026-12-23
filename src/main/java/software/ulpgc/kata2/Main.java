package software.ulpgc.kata2;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class Main {

    private static final String CSV_PATH = "src/main/resources/games.csv";
    private static final String CSV_RESOURCE = "/games.csv";

    public static void main(String[] args) {
        GameLoader loader = new CsvGameLoader();
        GameStatistics statistics = new GameStatistics();
        SummaryWriter writer = new SummaryWriter();

        System.out.println("Run 1: FileInputStream - System.out");
        try (InputStream input = new FileInputStream(CSV_PATH)) {
            run(input, System.out, loader, statistics, writer);
        } catch (FileNotFoundException e) {
            System.err.println("Error: CSV file not found at '" + CSV_PATH + "'.");
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error processing file input: " + e.getMessage());
        }

        System.out.println("\nRun 2: Resource InputStream - ByteArrayOutputStream");
        ByteArrayOutputStream memoryOutput = new ByteArrayOutputStream();
        try (InputStream input = Main.class.getResourceAsStream(CSV_RESOURCE)) {
            if (input == null) {
                System.err.println("Error: Classpath resource not found: '" + CSV_RESOURCE + "'.");
                return;
            }
            run(input, memoryOutput, loader, statistics, writer);
            System.out.print(memoryOutput.toString(StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error processing resource input: " + e.getMessage());
        }
    }

    private static void run(
            InputStream input,
            OutputStream output,
            GameLoader loader,
            GameStatistics statistics,
            SummaryWriter writer
    ) throws IOException {
        List<Game> games = loader.load(input);
        Map<String, Long> summary = statistics.countByPlatform(games);
        writer.write(summary, output);
    }
}
