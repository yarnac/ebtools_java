package com.eb.experimental.fxsamples;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdvancedTabExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();

        // Tab 1 mit Textfeld
        Tab tab1 = new Tab("Eingabe");
        VBox vbox1 = new VBox(10);
        vbox1.setPadding(new Insets(10));

        TextField textField = new TextField();
        textField.setPromptText("Text eingeben...");

        TextArea textArea = new TextArea();
        textArea.setPromptText("Mehrzeiliger Text...");

        vbox1.getChildren().addAll(textField, textArea);
        tab1.setContent(vbox1);

        // Tab 2 mit Button
        Tab tab2 = new Tab("Aktionen");
        HBox hbox2 = new HBox(10);
        hbox2.setPadding(new Insets(10));

        Button button1 = new Button("Drücken Sie mich");
        Button button2 = new Button("Noch ein Button");

        hbox2.getChildren().addAll(button1, button2);
        tab2.setContent(hbox2);

        // Tab 3 mit Tabelle
        Tab tab3 = new Tab("Daten");
        TableView<String> tableView = new TableView<>();

        TableColumn<String, String> column1 = new TableColumn<>("Spalte 1");
        TableColumn<String, String> column2 = new TableColumn<>("Spalte 2");

        tableView.getColumns().addAll(column1, column2);
        tab3.setContent(tableView);

        // Tabs hinzufügen
        tabPane.getTabs().addAll(tab1, tab2, tab3);

        // Layout
        BorderPane root = new BorderPane();
        root.setCenter(tabPane);

        Scene scene = new Scene(root, 500, 400);
        primaryStage.setTitle("Erweitertes TabPane Beispiel");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
