import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class StageReader {
  public static Stage readStage(String path) throws IOException {
    Stage stage = new Stage();
    List<String> lines = Files.readAllLines(Paths.get(path));
    for (String line : lines) {
      String[] split = line.split("=");
      char col = split[0].charAt(0);
      Integer row = Integer.valueOf(split[0].substring(1));
        switch (split[1]) {
            case "dog" -> stage.actors.add(new Dog(stage.grid.cellAtColRow(col, row).get()));
            case "cat" -> stage.actors.add(new Cat(stage.grid.cellAtColRow(col,row).get()));
            default -> stage.actors.add(new Bird(stage.grid.cellAtColRow(col,row).get()));
        }
    }

    return stage;
  }
}