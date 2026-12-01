package view;
import controller.PetController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import model.Pet;

public class GraphicsDemo extends Application{

    private Canvas canvas;
    private GraphicsContext graphicsContext;
    private Image petImage;
    private Pet pet = new Pet(100,100);

    @Override
    public void start(Stage primaryStage) throws Exception {
        PetController petcontroller = new PetController(pet);
        canvas = new Canvas (600,400);
        canvas.setOnMouseMoved(event -> {
            double x = event.getX();
            double y = event.getY();
            petcontroller.movePet(x,y);
            drawPet();
        }
        );
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setTitle("Graphics Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
        graphicsContext = canvas.getGraphicsContext2D();
        petImage = new Image(getClass().getResourceAsStream("/duck.jpg"));
        graphicsContext.drawImage(petImage, 100, 100, 80,80);
    }
    public void drawPet(){
        graphicsContext.clearRect(0,0,600,400);
        graphicsContext.drawImage(petImage, pet.getX(), pet.getY(), 80,80 );

    }
}
