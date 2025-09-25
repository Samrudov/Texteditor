import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.control.Tooltip;

public class ToolBarCreator {
    private final EditorController controller;

    public ToolBarCreator(EditorController controller) {
        this.controller = controller;
    }

    private Button createButton(String imageName, String tooltip) {
        try {
            Image image = new Image(getClass().getResourceAsStream("/images/" + imageName + ".png"));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(20);
            imageView.setFitHeight(20);
            Button button = new Button("", imageView);
            button.setTooltip(new Tooltip(tooltip));
            button.getStyleClass().add("tool-bar-button");
            return button;
        } catch (Exception e) {
            System.err.println("Image not found: " + imageName);
            return new Button(imageName);
        }
    }

    public HBox createToolBar() {
        HBox toolBar = new HBox(5);
        toolBar.getStyleClass().add("tool-bar");

        Button newBtn = createButton("new", "Neu");
        Button openBtn = createButton("open", "Datei öffnen");
        Button saveBtn = createButton("save", "Datei speichern");
        Button copyBtn = createButton("copy", "Kopieren");
        Button cutBtn = createButton("cut", "Ausschneiden");
        Button pasteBtn = createButton("paste", "Einfügen");
        Button undoBtn = createButton("undo", "Rückgängig");
        Button redoBtn = createButton("redo", "Wiederholen");

        Button findPrevBtn = createButton("fb", "Vorheriges finden");
        Button findNextBtn = createButton("fn", "Nächstes finden");

        TextField searchField = new TextField();
        searchField.setPromptText("Suchen...");
        searchField.getStyleClass().add("search-field");

        // Aktionen
        newBtn.setOnAction(e -> controller.newFile());
        openBtn.setOnAction(e -> controller.openFile());
        saveBtn.setOnAction(e -> controller.saveFile());
        copyBtn.setOnAction(e -> controller.getTextArea().copy());
        cutBtn.setOnAction(e -> controller.getTextArea().cut());
        pasteBtn.setOnAction(e -> controller.getTextArea().paste());
        undoBtn.setOnAction(e -> controller.undo());
        redoBtn.setOnAction(e -> controller.redo());
        findNextBtn.setOnAction(e -> controller.findText(searchField.getText(), true));
        findPrevBtn.setOnAction(e -> controller.findText(searchField.getText(), false));

        toolBar.getChildren().addAll(
                newBtn, openBtn, saveBtn,
                copyBtn, cutBtn, pasteBtn,
                undoBtn, redoBtn,
                findPrevBtn, findNextBtn,
                searchField
        );

        return toolBar;
    }
}
