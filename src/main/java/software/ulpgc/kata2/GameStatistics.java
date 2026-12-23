package software.ulpgc.kata2;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class GameStatistics {
    public Map<String, Long> countByPlatform(List<Game> games){
        if(games == null) {
            throw new IllegalArgumentException("Games list cannot be null");
        }
        return games.stream()
                .collect(Collectors.groupingBy(
                        Game::platform,
                        TreeMap::new,
                        Collectors.counting()
                ));
    }
}
