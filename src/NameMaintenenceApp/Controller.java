package NameMaintenenceApp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    @FXML
    private ListView<String> nameListView;

    @FXML
    private TextField nameTextField;

    // ObservableList to hold the names displayed in the ListView
    private ObservableList<String> nameList = FXCollections.observableArrayList();
    // List to hold the original names loaded from the file for reset functionality
    private List<String> originalList = new ArrayList<>();

    @FXML
    public void initialize() {
        // Set the ListView to allow multiple selection and bind it to the nameList
        nameListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        nameListView.setItems(nameList);
    }

    @FXML
    private void handleLoad() {
        // Open file chooser to select a name file
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Name File");
        File file = fileChooser.showOpenDialog(new Stage());

        // Load names from the selected file
        if (file != null) {
            nameList.clear();
            originalList.clear();

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    // Add each name to the list and original list for reset functionality
                    nameList.add(line.trim());
                    originalList.add(line.trim());
                }
            } catch (IOException e) {
                showAlert("Error loading file.");
            }
        }
    }

    @FXML
    private void handleAdd() {
        // Get the name from the text field and add it to the list
        String newName = nameTextField.getText().trim();

        if (!newName.isEmpty()) {
            nameList.add(newName);
            nameTextField.clear();
        } else {
            showAlert("Please enter a name to add.");
        }
    }

    @FXML
    private void handleRemove() {
        // Get the selected names from the list view and remove them from the list
        ObservableList<String> selected = nameListView.getSelectionModel().getSelectedItems();

        if (!selected.isEmpty()) {
            nameList.removeAll(selected);
        } else {
            showAlert("Please select name(s) to remove.");
        }
    }

    @FXML
    private void handleSelect() {
        // Get the selected names from the list view and display them in an alert
        ObservableList<String> selected = nameListView.getSelectionModel().getSelectedItems();

        if (!selected.isEmpty()) {
            String message = String.join(", ", selected);
            showAlert("Selected Name(s): " + message);
        } else {
            showAlert("No names selected.");
        }
    }

    @FXML
    private void handleReset() {
        // Reset the name list to the original loaded names
        nameList.setAll(originalList);
    }

    @FXML
    private void handleExit() {
        // Exit the application
        System.exit(0);
    }

    private void showAlert(String message) {
        // Show an alert with the given message
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Name Maintenance");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
