package view;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class GraphicsDemo extends Application{

    private Canvas canvas;
    private GraphicsContext graphicsContext;
    private Image petImage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        canvas = new Canvas (600,400);
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Graphics Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
        graphicsContext = canvas.getGraphicsContext2D();
        petImage = new Image(getClass().getResourceAsStream("/duck.jpg"));
        graphicsContext.drawImage(petImage, 100, 100, 80,80);

    }
}
