package org.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.models.Patient;
import org.scheduler.PriorityQueueManager;

import java.util.*;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> severityBox;
    @FXML private TextArea queueArea;

    private final PriorityQueueManager scheduler = new PriorityQueueManager();
    private final Timer timer = new Timer(true);

    @FXML
    public void initialize() {
        // Populate severity options
        severityBox.getItems().addAll("Critical", "Serious", "Stable");

        // Apply aging every 5 seconds
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                scheduler.applyAging();
                Platform.runLater(RegisterController.this::updateDisplay);
            }
        }, 5000, 5000);
    }

    @FXML
    public void addPatient() {
        try {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String severity = severityBox.getValue();

            if (name.isEmpty() || severity == null) {
                showAlert("Please fill all fields.");
                return;
            }

            Patient p = new Patient(name, age, severity);
            scheduler.addPatient(p);
            updateDisplay();

            // Clear input fields
            nameField.clear();
            ageField.clear();
            severityBox.getSelectionModel().clearSelection();
        } catch (NumberFormatException e) {
            showAlert("Please enter a valid age.");
        }
    }

    private void updateDisplay() {
        StringBuilder sb = new StringBuilder();
        Map<String, List<Patient>> queues = scheduler.getAllQueues();

        for (var entry : queues.entrySet()) {
            sb.append(entry.getKey()).append(" Queue:\n");
            for (Patient p : entry.getValue()) {
                sb.append("   - ").append(p).append("\n");
            }
            sb.append("\n");
        }
        queueArea.setText(sb.toString());
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        alert.showAndWait();
    }
}
