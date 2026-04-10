package com.example.week11_lab2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

//        //problem 1
//        Circle redLight = new Circle(30);
//        redLight.setFill(Color.RED);
//        redLight.setStroke(Color.DARKGRAY);
//        redLight.setStrokeWidth(2);
//        redLight.setOpacity(1.0); // active
//
//        Circle yellowLight = new Circle(30);
//        yellowLight.setFill(Color.YELLOW);
//        yellowLight.setStroke(Color.DARKGRAY);
//        yellowLight.setStrokeWidth(2);
//        yellowLight.setOpacity(0.3);
//
//        Circle greenLight = new Circle(30);
//        greenLight.setFill(Color.GREEN);
//        greenLight.setStroke(Color.DARKGRAY);
//        greenLight.setStrokeWidth(2);
//        greenLight.setOpacity(0.3);
//
//        Text label = new Text("Stop");
//        label.setFont(Font.font("System", FontWeight.BOLD, 18));
//        label.setFill(Color.WHITE);
//
//        VBox root = new VBox(5);
//        root.setPadding(new Insets(20));
//        root.setAlignment(Pos.CENTER);
//        root.getChildren().addAll(redLight, yellowLight, greenLight, label);
//
//        Scene scene = new Scene(root, 200, 300);
//        scene.setFill(Color.DARKGRAY);
//
//        stage.setTitle("Traffic Light");
//        stage.setScene(scene);
//        stage.show();

//        //problem 2
//        double r = 0.23;
//        double g = 0.50;
//        double b = 0.80;
//        Rectangle rect = new Rectangle(200, 200);
//        Color color = new Color(r, g, b, 1);
//        rect.setFill(color);
//        Text rText = new Text(String.format("R: %.2f", r));
//        Text gText = new Text(String.format("G: %.2f", g));
//        Text bText = new Text(String.format("B: %.2f", b));
//        int R = (int)(r * 255);
//        int G = (int)(g * 255);
//        int B = (int)(b * 255);
//        String hex = String.format("#%02X%02X%02X", R, G, B);
//        Text hexText = new Text(hex);
//        hexText.setFont(Font.font("System", FontWeight.BOLD, 16));
//        VBox root = new VBox(8);
//        root.setPadding(new Insets(20));
//        root.setAlignment(Pos.CENTER);
//        root.getChildren().addAll(rect, rText, gText, bText, hexText);
//
//        Scene scene = new Scene(root, 300, 350);
//
//        stage.setTitle("Color Display");
//        stage.setScene(scene);
//        stage.show();

//          //problem 3
//        Label nameLabel = new Label("Asadbek Umidullayev");
//        nameLabel.setTextFill(Color.WHITE);
//        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
//
//        HBox topBox = new HBox(nameLabel);
//        topBox.setPadding(new Insets(12));
//        topBox.setStyle("-fx-background-color: #2C3E50;");
//
//        GridPane grid = new GridPane();
//        grid.setHgap(10);
//        grid.setVgap(10);
//        grid.setPadding(new Insets(20));
//
//        grid.add(new Label("Department:"), 0, 0);
//        grid.add(new Label("Computer Science"), 1, 0);
//
//        grid.add(new Label("Year:"), 0, 1);
//        grid.add(new Label("2"), 1, 1);
//
//        grid.add(new Label("GPA:"), 0, 2);
//        grid.add(new Label("3.75"), 1, 2);
//
//
//        Label uniLabel = new Label("New Uzbekistan University");
//        uniLabel.setPadding(new Insets(8));
//        uniLabel.setMaxWidth(Double.MAX_VALUE);
//        uniLabel.setAlignment(Pos.CENTER);
//        uniLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
//
//        BorderPane root = new BorderPane();
//        root.setTop(topBox);
//        root.setCenter(grid);
//        root.setBottom(uniLabel);
//
//        Scene scene = new Scene(root, 400, 250);
//
//        stage.setTitle("Profile Card");
//        stage.setScene(scene);
//        stage.show();

//       //problem 4
//        Pane pane = new Pane();
//        Line line = new Line();
//        line.setStartX(0);
//        line.setStartY(0);
//        line.endXProperty().bind(pane.widthProperty());
//        line.endYProperty().bind(pane.heightProperty());
//        line.setStroke(Color.GREEN);
//        line.setStrokeWidth(3);
//        pane.getChildren().add(line);
//        Scene scene = new Scene(pane, 400, 300);
//        stage.setTitle("Diagonal Line");
//        stage.setScene(scene);
//        stage.show();

        EllipsePane pane = new EllipsePane();

        Scene scene = new Scene(pane, 500, 500);

        stage.setTitle("Rotating Ellipses");
        stage.setScene(scene);
        stage.show();

    } }
    class EllipsePane extends Pane {

        @Override
        public void setWidth(double width) {
            super.setWidth(width);
            paintEllipses();
        }

        @Override
        public void setHeight(double height) {
            super.setHeight(height);
            paintEllipses();
        }

        private void paintEllipses() {
            getChildren().clear();

            double w = getWidth();
            double h = getHeight();

            for (int i = 0; i < 16; i++) {
                Ellipse ellipse = new Ellipse();

                ellipse.setCenterX(w / 2);
                ellipse.setCenterY(h / 2);
                ellipse.setRadiusX(w / 2 - 50);
                ellipse.setRadiusY(h / 2 - 50);

                ellipse.setFill(Color.WHITE);
                ellipse.setStroke(Color.color(Math.random(), Math.random(), Math.random()));

                ellipse.setRotate(i * 180.0 / 16);

                getChildren().add(ellipse);
            } }
}
