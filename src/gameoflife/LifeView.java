package gameoflife;

import javafx.animation.Animation;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class LifeView extends Application {

    private LifeModel model;

    private VBox root;
    private GridPane board;

    private Rectangle[][] cells;

    private Label genNum;

    private Button resetButton;
    private Button startNPauseButton;

    private Timeline timeline;

    @Override
    public void start(Stage stage) {

        model = new LifeModel();

        initializeBoard();
        initializeControls();
        initializeLayout();

        Scene scene = new Scene(root, 500, 500);

        stage.setScene(scene);
        stage.setTitle("Conway's Game of Life");
        stage.show();
    }

   
    private void initializeBoard() {

        board = new GridPane();

        cells = new Rectangle[model.getSize()][model.getSize()];

        for(int row = 0; row < model.getSize(); row++) {
            for(int col = 0; col < model.getSize(); col++) {

                cells[row][col] = new Rectangle(10, 10);

                cells[row][col].setFill(Color.WHITE);

                int r = row;
                int c = col;

                cells[row][col].setOnMouseClicked(event -> {
                    toggleLife(r, c);
                });

                board.add(cells[row][col], col, row);
            }
        }

        board.setHgap(1);
        board.setVgap(1);
        board.setAlignment(Pos.CENTER);
    }

    private void initializeControls() {

        genNum = new Label(model.getGenNum());

        resetButton = new Button("Reset");
        resetButton.setOnAction(event -> reset());

        startNPauseButton = new Button("Start");
        startNPauseButton.setOnAction(event -> togglePause());
    }

    private void initializeLayout() {

        root = new VBox(15);

        root.getChildren().addAll(
            board,
            genNum,
            resetButton,
            startNPauseButton
        );

        root.setAlignment(Pos.CENTER);
    }


    private void toggleLife(int row, int col) {

        boolean alive = model.getLife(row, col);

        model.setCell(row, col, !alive);

        updateCell(row, col);
    }

    private void reset() {

        if(timeline != null) {
            timeline.stop();
            timeline = null;
        }

        model.reset();

        startNPauseButton.setText("Start");

        updateBoard();
    }



    private void togglePause() {

        if(timeline == null) {
            startSimulation();
        }
        else if(timeline.getStatus() == Animation.Status.RUNNING) {
            timeline.pause();
            startNPauseButton.setText("Resume");
        }
        else {
            timeline.play();
            startNPauseButton.setText("Pause");
        }
    }

    private void startSimulation() {

        timeline = new Timeline(
            new KeyFrame(Duration.millis(500), event -> {

                model.updateGeneration();

                updateBoard();

            })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);

        timeline.play();

        startNPauseButton.setText("Pause");
    }


    private void updateBoard() {

        for(int row = 0; row < model.getSize(); row++) {
            for(int col = 0; col < model.getSize(); col++) {

                updateCell(row, col);

            }
        }

        genNum.setText(model.getGenNum());
    }

    private void updateCell(int row, int col) {

        if(model.getLife(row, col)) {
            cells[row][col].setFill(Color.BLACK);
        }
        else {
            cells[row][col].setFill(Color.WHITE);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
