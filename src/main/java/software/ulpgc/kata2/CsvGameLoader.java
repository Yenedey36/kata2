package software.ulpgc.kata2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvGameLoader implements GameLoader {

    @Override
    public List<Game> load(InputStream input) throws IOException {
        if(input == null){
            throw new IllegalArgumentException("InputStream cannot be null");
        }

        List<Game> games = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))){
            String header = reader.readLine();
            if(header == null){
                return games;
            }

            String line;
            int lineNumber = 1;
            while((line = reader.readLine()) != null){
                lineNumber++;
                if(line.isBlank()) {
                    continue;
                }
                games.add(parseLine(line, lineNumber));
            }
        }
        return games;
    }

    private Game parseLine(String line, int lineNumber) {
        String[] parts = line.split(",", -1);
        if(parts.length != 5){
            throw new IllegalArgumentException(
                    "Malformed CSV row at line " + lineNumber + ": expected 5 columns, got " +parts.length
            );
        }

        try {
            String title = parts[0].trim();
            String platform = parts[1].trim();
            String genre = parts[2].trim();
            int year = Integer.parseInt(parts[3].trim());
            double salesMillions = Double.parseDouble(parts[4].trim());
            return new Game(title, platform, genre, year, salesMillions);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException(
                    "Invalid number format at line " + lineNumber + ": " + line, e
            );
        }
    }
}
