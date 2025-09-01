package ticTacToe;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.Window;

public class TicTacToeApplication extends Application {

    private ArrayList<Button> buttons;
    private String currentPlayer = "X";
    private int checkWinner = 0;

    public TicTacToeApplication() {
        this.buttons = new ArrayList<>();
    }

    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch(TicTacToeApplication.class);
    }

    @Override
    public void start(Stage window) throws Exception {

        //Game set up
        Label label = new Label("Turn: " + currentPlayer);
        label.setFont(Font.font("MonoSpaced", 40));
        BorderPane view = new BorderPane();
        GridPane game = new GridPane();
        view.setCenter(game);
        view.setTop(label);

        //Creating the buttons
        for (int i = 0; i < 9; i++) {
            Button btn = new Button(" ");
            btn.setFont(Font.font("Monospaced", 40));
            this.buttons.add(btn);
        }

        game.add(buttons.get(0), 0, 0);
        game.add(buttons.get(1), 0, 1);
        game.add(buttons.get(2), 0, 2);
        game.add(buttons.get(3), 1, 0);
        game.add(buttons.get(4), 1, 1);
        game.add(buttons.get(5), 1, 2);
        game.add(buttons.get(6), 2, 0);
        game.add(buttons.get(7), 2, 1);
        game.add(buttons.get(8), 2, 2);

        //Adding action to the buttons
        for (Button btn : buttons) {
            btn.setOnAction((event) -> {
                if (btn.getText().equals(" ") && !(checkWinner == 9)) {
                    btn.setText(currentPlayer);
                    checkWinner++;
                    changePlayer();
                    label.setText("Turn: " + currentPlayer);
                }
                if (checkVertical() == true) {
                    label.setText("The end!");
                    checkWinner = 9;
                } else if (checkHorizontal() == true){
                    label.setText("The end!");
                    checkWinner = 9;
                } else if (checkDiagonal() == true) {
                    label.setText("The end!");
                    checkWinner = 9;
                } 

                if (checkWinner == 9) {
                    label.setText("The end!");
                }

                
            });
        }

        //Finalising the program
        Scene scene = new Scene(view);
        window.setTitle("Tic Tac Toe");
        window.setScene(scene);
        window.show();
    }

    public void changePlayer() {
        if (currentPlayer.equals("X")) {
            currentPlayer = "O";
        } else if (currentPlayer.equals("O")) {
            currentPlayer = "X";
        }
    }

    public String returnCurrentPlayer() {
        return currentPlayer;
    }

    public boolean checkVertical() {
        if (!(buttons.get(0).getText().equals(" ")) && buttons.get(0).getText().equals(buttons.get(1).getText()) && buttons.get(0).getText().equals(buttons.get(2).getText())) {
            return true;
        }
        if (!(buttons.get(3).getText().equals(" ")) && buttons.get(3).getText().equals(buttons.get(4).getText()) && buttons.get(3).getText().equals(buttons.get(5).getText())) {
            return true;
        }
        if (!(buttons.get(6).getText().equals(" ")) && buttons.get(6).getText().equals(buttons.get(7).getText()) && buttons.get(6).getText().equals(buttons.get(8).getText())) {
            return true;
        }
        return false;
    }
    
    public boolean checkHorizontal() {
        if (!(buttons.get(0).getText().equals(" ")) && buttons.get(0).getText().equals(buttons.get(3).getText()) && buttons.get(0).getText().equals(buttons.get(6).getText())) {
            return true;
        }
        if (!(buttons.get(1).getText().equals(" ")) && buttons.get(1).getText().equals(buttons.get(4).getText()) && buttons.get(1).getText().equals(buttons.get(7).getText())) {
            return true;
        }
        if (!(buttons.get(2).getText().equals(" ")) && buttons.get(2).getText().equals(buttons.get(5).getText()) && buttons.get(2).getText().equals(buttons.get(8).getText())) {
            return true;
        }
        return false;
    }
    
    public boolean checkDiagonal() {
        if (!(buttons.get(0).getText().equals(" ")) && buttons.get(0).getText().equals(buttons.get(4).getText()) && buttons.get(0).getText().equals(buttons.get(8).getText())) {
            return true;
        }
        if (!(buttons.get(2).getText().equals(" ")) && buttons.get(2).getText().equals(buttons.get(4).getText()) && buttons.get(2).getText().equals(buttons.get(6).getText())) {
            return true;
        }
        return false;
    }

}
