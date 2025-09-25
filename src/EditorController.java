import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import java.util.Optional;
import java.util.Stack;

public class EditorController {
    private TextArea textArea;
    private Stage stage;
    private int lastMatchIndex = -1;
    private boolean isModified = false;
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();
    private boolean isPerformingUndoRedo = false; // Flagge zur Verhinderung einer Rekursion

    public EditorController(TextArea textArea, Stage stage) {
        this.textArea = textArea;
        this.stage = stage;

        // Nur auf Textänderungen achten, wenn es sich nicht um Undo/Redo handelt
        textArea.textProperty().addListener((observable, oldText, newText) -> {
            if (!isPerformingUndoRedo && !newText.equals(oldText)) {
                undoStack.push(oldText);
                redoStack.clear();
                setTextModified(true);
            }
        });
    }

    public TextArea getTextArea() {
        return textArea;
    }

    // Öffnen einer Datei
    public void openFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] data = new byte[(int) file.length()];
                fis.read(data);
                textArea.setText(new String(data));
                setTextModified(false);
                undoStack.clear();
                redoStack.clear();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Speichern der Datei
    public void saveFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(textArea.getText().getBytes());
                setTextModified(false);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    //Speichern unter von Text
    public void saveFileAs() {
        saveFile();
    }


    //Prüfung der Textänderung
    public boolean isTextModified() {
        return isModified;
    }

    public void setTextModified(boolean isModified) {
        this.isModified = isModified;
    }


//Neues Dokument
    public void newFile() {
        if (confirmSaveIfNeeded()) {
            textArea.clear();
            setTextModified(false);
            undoStack.clear();
            redoStack.clear();
        }
    }

    // undo
    public void undo() {
        if (!undoStack.isEmpty()) {
            isPerformingUndoRedo = true;
            redoStack.push(textArea.getText());
            textArea.setText(undoStack.pop());
            isPerformingUndoRedo = false;
        }
    }

    // redo
    public void redo() {
        if (!redoStack.isEmpty()) {
            isPerformingUndoRedo = true;
            undoStack.push(textArea.getText());
            textArea.setText(redoStack.pop());
            isPerformingUndoRedo = false;
        }
    }

    // Beendet die Anwendung nach Bestätigung ggf. zu speichern.
    public void exitRequest(Stage stage) {
        if (confirmSaveIfNeeded()) {
            stage.close();
        }
    }
    // Fragt bei Änderungen, ob gespeichert werden soll.
    public boolean confirmSaveIfNeeded() {
        if (!isModified) {
            return true;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Datei speichern");
        alert.setHeaderText("Das Dokument wurde geändert.");
        alert.setContentText("Möchten Sie die Änderungen speichern?");

        ButtonType buttonSave = new ButtonType("Speichern");
        ButtonType buttonDontSave = new ButtonType("Nicht speichern");
        ButtonType buttonCancel = new ButtonType("Abbrechen", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(buttonSave, buttonDontSave, buttonCancel);


        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            if (result.get() == buttonSave) {
                saveFile();
                return true;
            } else if (result.get() == buttonDontSave) {
                return true;
            }
        }
        return false;
    }
    // Sucht Text vorwärts oder rückwärts im Textbereich.
    public void findText(String searchText, boolean forward) {
        if (searchText == null || searchText.isEmpty()) return;

        String content = textArea.getText();
        int caretPos = textArea.getCaretPosition();
        int index;

        if (forward) {
            index = content.indexOf(searchText, caretPos);
            if (index == -1 && caretPos > 0) {
                index = content.indexOf(searchText, 0);
            }
        } else {
            index = content.lastIndexOf(searchText, caretPos - searchText.length() - 1);
            if (index == -1 && caretPos < content.length()) {
                index = content.lastIndexOf(searchText);
            }
        }

        if (index != -1) {
            textArea.selectRange(index, index + searchText.length());
            lastMatchIndex = index;
        }
    }
    // Zeigt ein Infofenster über das Programm an.
    public void showInfoDialog() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Über das Programm");
        alert.setHeaderText("Text Editor");
        alert.setContentText("Ein einfacher Texteditor von Semen Rudov.\nVersion +100500 \nEntwickelt mit JavaFX.");


        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(getClass().getResource("/styles/style.css").toExternalForm());

        alert.showAndWait();
    }
}
