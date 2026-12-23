package software.ulpgc.kata2;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class SummaryWriter {
    public void write(Map<String, Long> summary, OutputStream output) throws IOException {
        if (summary == null) {
            throw new IllegalArgumentException("Summary cannot be null");
        }
        if(output == null){
            throw new IllegalArgumentException("OutputStream cannot be null");
        }

        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(output, StandardCharsets.UTF_8));
        if (summary.isEmpty()){
            writer.write("No games found to summarize.");
            writer.newLine();;
            writer.flush();
            return;
        }

        writer.write("Games by platform:");
        writer.newLine();
        for (Map.Entry<String, Long> entry : summary.entrySet()){
            writer.write(entry.getKey() + ": " + entry.getValue());
            writer.newLine();
        }
        writer.flush();
    }
}
