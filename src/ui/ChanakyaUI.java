package ui;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Map;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Room;
import model.SeatingPlan;
import model.Student;
import util.FileUtil;
import model.Room;
import model.SeatingPlan;
import model.Student;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class ChanakyaUI extends Application {

    private List<Student> students = new ArrayList<>();
    private List<Room> rooms = new ArrayList<>();
    private SeatingPlan seatingPlan;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Chanakya - Strategic Seating");

        TabPane tabPane = new TabPane();

        Tab tabAddStudents = new Tab("Add Students", createAddStudentsPane());
        Tab tabAddRooms = new Tab("Add Rooms", createAddRoomsPane());
        Tab tabGeneratePlan = new Tab("Generate Plan", createGeneratePlanPane());
        Tab tabViewPlan = new Tab("View Plan", createViewPlanPane());

        tabPane.getTabs().addAll(tabAddStudents, tabAddRooms, tabGeneratePlan, tabViewPlan);
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Scene scene = new Scene(tabPane, 800, 600);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Pane createAddStudentsPane() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(20));
        Label lbl = new Label("Enter students (Roll-Dept, comma-separated):");
        TextArea txtStudents = new TextArea();
        Button btnAdd = new Button("Add Students");
        Label status = new Label();

        btnAdd.setOnAction(e -> {
            String input = txtStudents.getText();
            String[] entries = input.split(",");
            for (String entry : entries) {
                String[] parts = entry.trim().split("-");
                if (parts.length == 2) {
                    students.add(new Student(parts[0].trim(), parts[1].trim()));
                }
            }
            status.setText("Students added: " + students.size());
            txtStudents.clear();
        });

        vbox.getChildren().addAll(lbl, txtStudents, btnAdd, status);
        return vbox;
    }

    private Pane createAddRoomsPane() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(20));
        Label lbl = new Label("Enter rooms (RoomID-Capacity, comma-separated):");
        TextArea txtRooms = new TextArea();
        Button btnAdd = new Button("Add Rooms");
        Label status = new Label();

        btnAdd.setOnAction(e -> {
            String input = txtRooms.getText();
            String[] entries = input.split(",");
            for (String entry : entries) {
                String[] parts = entry.trim().split("-");
                if (parts.length == 2) {
                    try {
                        rooms.add(new Room(parts[0].trim(), Integer.parseInt(parts[1].trim())));
                    } catch (NumberFormatException ex) {
                        status.setText("Invalid capacity: " + parts[1]);
                    }
                }
            }
            status.setText("Rooms added: " + rooms.size());
            txtRooms.clear();
        });

        vbox.getChildren().addAll(lbl, txtRooms, btnAdd, status);
        return vbox;
    }

    private Pane createGeneratePlanPane() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(20));
        Label lbl = new Label("Students per bench:");
        TextField tfBench = new TextField();
        Button btnGenerate = new Button("Generate Seating Plan");
        Label status = new Label();

        btnGenerate.setOnAction(e -> {
            if (students.isEmpty() || rooms.isEmpty()) {
                status.setText("Add students and rooms first!");
                return;
            }
            seatingPlan = new SeatingPlan(students, rooms);
            try {
                int perBench = Integer.parseInt(tfBench.getText());
                seatingPlan.setStudentsPerBench(perBench);
            } catch (NumberFormatException ex) {
                seatingPlan.setStudentsPerBench(1);
            }
            seatingPlan.generatePlan();
            status.setText("Seating plan generated successfully!");
        });

        vbox.getChildren().addAll(lbl, tfBench, btnGenerate, status);
        return vbox;
    }

    private Pane createViewPlanPane() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new Insets(20));
        TableView<Map.Entry<String,String>> table = new TableView<>();
        TableColumn<Map.Entry<String,String>, String> colSeat = new TableColumn<>("Seat");
        colSeat.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getKey()));
        TableColumn<Map.Entry<String,String>, String> colStudent = new TableColumn<>("Student Roll");
        colStudent.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getValue()));
        table.getColumns().addAll(colSeat, colStudent);

        Button btnRefresh = new Button("Refresh Table");
        btnRefresh.setOnAction(e -> {
            table.getItems().clear();
            if (seatingPlan != null) {
                table.getItems().addAll(seatingPlan.getPlan().entrySet());
            }
        });

        Button btnExportTxt = new Button("Export TXT");
        btnExportTxt.setOnAction(e -> {
            if (seatingPlan != null) {
                FileUtil.exportSeatingPlanToText(seatingPlan, "SeatingPlan.txt");
            }
        });

        Button btnExportCSV = new Button("Export CSV");
        btnExportCSV.setOnAction(e -> {
            if (seatingPlan != null) {
                FileUtil.exportSeatingPlanToCSV(seatingPlan, "SeatingPlan.csv");
            }
        });

        HBox hbox = new HBox(10, btnRefresh, btnExportTxt, btnExportCSV);
        vbox.getChildren().addAll(table, hbox);
        return vbox;
    }
}
