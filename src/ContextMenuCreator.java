import javafx.scene.control.*;
import javafx.scene.control.ContextMenu;

public class ContextMenuCreator {

    private final EditorController controller;

    public ContextMenuCreator(EditorController controller) {
        this.controller = controller;
    }

    public ContextMenu createContextMenu() {
        ContextMenu contextMenu = new ContextMenu();

        MenuItem undoItem = new MenuItem("Rückgängig");
        undoItem.setOnAction(e -> controller.undo());

        MenuItem redoItem = new MenuItem("Wiederholen");
        redoItem.setOnAction(e -> controller.redo());

        MenuItem cutItem = new MenuItem("Ausschneiden");
        cutItem.setOnAction(e -> controller.getTextArea().cut());

        MenuItem copyItem = new MenuItem("Kopieren");
        copyItem.setOnAction(e -> controller.getTextArea().copy());

        MenuItem pasteItem = new MenuItem("Einfügen");
        pasteItem.setOnAction(e -> controller.getTextArea().paste());

        contextMenu.getItems().addAll(
                undoItem,
                redoItem,
                new SeparatorMenuItem(),
                cutItem,
                copyItem,
                pasteItem
        );

        return contextMenu;
    }
}
