package software.ulpgc.kata2;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface GameLoader {
    List<Game> load(InputStream input) throws IOException;
}
