import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

public class MenuBarCreator {
    private final EditorController controller;

    public MenuBarCreator(EditorController controller) {
        this.controller = controller;
    }

    public MenuBar createMenuBar() {
        // --- Menü Datei ---
        Menu fileMenu = new Menu("Datei");

        MenuItem newFile = new MenuItem("Neu");
        newFile.setOnAction(e -> controller.newFile());
        newFile.setAccelerator(new KeyCodeCombination(KeyCode.N, KeyCombination.CONTROL_DOWN));

        MenuItem open = new MenuItem("Öffnen");
        open.setOnAction(e -> controller.openFile());
        open.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.CONTROL_DOWN));

        MenuItem save = new MenuItem("Speichern");
        save.setOnAction(e -> controller.saveFile());
        save.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN));

        MenuItem saveAs = new MenuItem("Speichern unter");
        saveAs.setOnAction(e -> controller.saveFileAs());
        saveAs.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN, KeyCombination.SHIFT_DOWN));

        MenuItem exit = new MenuItem("Schließen");
        exit.setOnAction(e -> controller.getTextArea().getScene().getWindow().hide());
        exit.setAccelerator(new KeyCodeCombination(KeyCode.Q, KeyCombination.CONTROL_DOWN));

        fileMenu.getItems().addAll(newFile,open, save, saveAs, new SeparatorMenuItem(), exit);

        // --- Menü Bearbeiten ---
        Menu editMenu = new Menu("Bearbeiten");

        MenuItem copy = new MenuItem("Kopieren");
        copy.setOnAction(e -> controller.getTextArea().copy());
        copy.setAccelerator(new KeyCodeCombination(KeyCode.C, KeyCombination.CONTROL_DOWN));

        MenuItem cut = new MenuItem("Ausschneiden");
        cut.setOnAction(e -> controller.getTextArea().cut());
        cut.setAccelerator(new KeyCodeCombination(KeyCode.X, KeyCombination.CONTROL_DOWN));

        MenuItem paste = new MenuItem("Einfügen");
        paste.setOnAction(e -> controller.getTextArea().paste());
        paste.setAccelerator(new KeyCodeCombination(KeyCode.V, KeyCombination.CONTROL_DOWN));

        MenuItem undoItem = new MenuItem("Rückgängig");
        undoItem.setOnAction(e -> controller.undo());
        undoItem.setAccelerator(new KeyCodeCombination(KeyCode.Z, KeyCombination.CONTROL_DOWN));

        MenuItem redoItem = new MenuItem("Wiederholen");
        redoItem.setOnAction(e -> controller.redo());
        redoItem.setAccelerator(new KeyCodeCombination(KeyCode.Y, KeyCombination.CONTROL_DOWN));

        editMenu.getItems().addAll(copy, cut, paste, undoItem, redoItem);

        // --- Menü Info ---
        Menu infoMenu = new Menu("Info");

        MenuItem about = new MenuItem("Über das Programm");
        about.setOnAction(e -> controller.showInfoDialog());

        infoMenu.getItems().add(about);

        // Menüleiste
        MenuBar menuBar = new MenuBar();
        menuBar.getStyleClass().add("menu-bar");
        menuBar.getMenus().addAll(fileMenu, editMenu, infoMenu);

        return menuBar;
    }
}
