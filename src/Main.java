import java.awt.Dimension;
import java.awt.Graphics;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Main extends JFrame {
    public static void main(String[] args) throws Exception {
      Main window = new Main();
      window.run();
    }

    class Canvas extends JPanel {
      Stage stage = new Stage();
      public Canvas() {
        setPreferredSize(new Dimension(1024, 720));
        try {
          stage = StageReader.readStage("data/stage2_alt.rvb");
        } catch (IOException e) {
          e.printStackTrace();
          System.out.println("Sir, something is wrong with your filepath or IO to send and IO exception");
          
        } catch (NumberFormatException e) {
          System.out.println("Dude your format is wrong for the file, it doesn't split good and the number format is all wrong");
        }
      }

      @Override
      public void paint(Graphics g) {
        stage.paint(g, getMousePosition());
      }
    }

    private Main() {
      this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      Canvas canvas = new Canvas();
      this.setContentPane(canvas);
      this.pack();
      this.setVisible(true);
    }

    public void run() {
      while(true) {
        repaint();
      }
    }
}
