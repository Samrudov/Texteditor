import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {

        TextArea textArea = new TextArea();
        EditorController controller = new EditorController(textArea, primaryStage);

        MenuBarCreator menuBarCreator = new MenuBarCreator(controller);
        ToolBarCreator toolBarCreator = new ToolBarCreator(controller);

        // Kontextmenü hinzufügen
        ContextMenuCreator contextMenuCreator = new ContextMenuCreator(controller);
        textArea.setContextMenu(contextMenuCreator.createContextMenu());



        VBox topContainer = new VBox(
                menuBarCreator.createMenuBar(),
                toolBarCreator.createToolBar()
        );

        BorderPane root = new BorderPane();
        root.setTop(topContainer);
        root.setCenter(textArea);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        primaryStage.setTitle("Ein einfacher Texteditor von Semen Rudov");
        primaryStage.setScene(scene);

        primaryStage.setOnCloseRequest(event -> {
            event.consume(); // Anhalten der Schließung
            controller.exitRequest(primaryStage);
        });

        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
