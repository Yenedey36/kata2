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
                games.add(paserLine(line, lineNumber));
            }
        }
        return games;
    }

    private Game paserLine(String line, int lineNumber) {
        return null;
    }
}
