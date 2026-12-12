
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.layout.Priority;
import java.util.Locale;
import javafx.geometry.Insets;

public class Calculator extends Application {

    String expression = "";
    boolean resultShown = false;

    @Override
    public void start(Stage primaryStage) {

        Stage stage = primaryStage;

        // Display fields
        TextField txt1 = new TextField();
        TextField txt2 = new TextField();

        txt1.setPromptText("0");
        txt2.setPromptText("0");

        txt1.setPrefSize(300, 70);
        txt2.setPrefSize(300, 45);

        txt1.setEditable(false);
        txt2.setEditable(false);

        // Buttons
        Button btn0 = new Button("AC");
        Button btn1 = new Button("⌫");
        Button btn2 = new Button("%");
        Button btn4 = new Button("/");

        Button btn5 = new Button("7");
        Button btn6 = new Button("8");
        Button btn7 = new Button("9");
        Button btn8 = new Button("*");

        Button btn9 = new Button("4");
        Button btn10 = new Button("5");
        Button btn11 = new Button("6");
        Button btn12 = new Button("-");

        Button btn13 = new Button("1");
        Button btn14 = new Button("2");
        Button btn15 = new Button("3");
        Button btn16 = new Button("+");

        Button btn17 = new Button("0");
        Button btn18 = new Button(".");
        Button btn19 = new Button("=");
       GridPane GP = new GridPane();
GP.add(txt1, 0, 0, 4, 1);
GP.add(txt2, 0, 1, 4, 1);

GP.addRow(2, btn0, btn1, btn2, btn4);
GP.addRow(3, btn5, btn6, btn7, btn8);
GP.addRow(4, btn9, btn10, btn11, btn12);
GP.addRow(5, btn13, btn14, btn15, btn16);

GP.add(btn17, 0, 6);
GP.add(btn18, 1, 6);
GP.add(btn19, 2, 6, 2, 1);

GP.setHgap(8);
GP.setVgap(8);
GP.setPadding(new Insets(10));
GP.setStyle(
    "-fx-background-color: #151922;"
);

txt1.setStyle(
    "-fx-background-color: #222936;" +
    "-fx-text-fill: white;" +
    "-fx-font-size: 28px;" +
    "-fx-font-weight: bold;" +
    "-fx-background-radius: 12;" +
    "-fx-border-radius: 12;" +
    "-fx-padding: 15;"
);

txt2.setStyle(
    "-fx-background-color: #222936;" +
    "-fx-text-fill: #00D9A6;" +
    "-fx-font-size: 22px;" +
    "-fx-background-radius: 12;" +
    "-fx-border-radius: 12;" +
    "-fx-padding: 12;"
);
// Number buttons
styleButton(btn5, "#303846");
styleButton(btn6, "#303846");
styleButton(btn7, "#303846");
styleButton(btn9, "#303846");
styleButton(btn10, "#303846");
styleButton(btn11, "#303846");
styleButton(btn13, "#303846");
styleButton(btn14, "#303846");
styleButton(btn15, "#303846");
styleButton(btn17, "#303846");
styleButton(btn18, "#303846");

// Operator buttons
styleButton(btn2, "#48566A");
styleButton(btn4, "#48566A");
styleButton(btn8, "#48566A");
styleButton(btn12, "#48566A");
styleButton(btn16, "#48566A");

// Special buttons
styleButton(btn0, "#D94C4C");
styleButton(btn1, "#D98B35");
styleButton(btn19, "#00A982");
       

        for (Node node : GP.getChildren()) {
            if (node instanceof Button) {
                ((Button) node).setMaxSize(
                    Double.MAX_VALUE,
                    Double.MAX_VALUE
                );
          ((Button) node).setPrefHeight(60);
                GridPane.setHgrow(node, Priority.ALWAYS);
                GridPane.setVgrow(node, Priority.ALWAYS);
            }
        }

        // Number buttons
        btn5.setOnAction(e -> addNumber(txt1, txt2, "7"));
        btn6.setOnAction(e -> addNumber(txt1, txt2, "8"));
        btn7.setOnAction(e -> addNumber(txt1, txt2, "9"));

        btn9.setOnAction(e -> addNumber(txt1, txt2, "4"));
        btn10.setOnAction(e -> addNumber(txt1, txt2, "5"));
        btn11.setOnAction(e -> addNumber(txt1, txt2, "6"));

        btn13.setOnAction(e -> addNumber(txt1, txt2, "1"));
        btn14.setOnAction(e -> addNumber(txt1, txt2, "2"));
        btn15.setOnAction(e -> addNumber(txt1, txt2, "3"));

        btn17.setOnAction(e -> addNumber(txt1, txt2, "0"));

        // AC button
        btn0.setOnAction(e -> {
            expression = "";
            txt1.clear();
            txt2.clear();
            resultShown = false;
        });

        // Delete button
      btn1.setOnAction(e -> {

    if (!expression.isEmpty()) {

        expression = expression.substring(
            0, expression.length() - 1
        );

        txt1.setText(expression);

        resultShown = false;

        updateResult(txt2);
    }
});

        // Decimal button
        btn18.setOnAction(e -> {

            if (resultShown) {
                expression = "";
                resultShown = false;
            }

            int i = expression.length() - 1;

            while (i >= 0 &&
                   !isOperator(expression.charAt(i))) {
                i--;
            }

            String currentNumber =
                expression.substring(i + 1);

            if (!currentNumber.contains(".")) {

                if (currentNumber.isEmpty()) {
                    expression += "0.";
                } else {
                    expression += ".";
                }

                txt1.setText(expression);
                txt2.clear();
            }
        });

        // Operator buttons
        btn16.setOnAction(e ->
            addOperator(txt1, txt2, "+"));

        btn12.setOnAction(e ->
            addOperator(txt1, txt2, "-"));

        btn8.setOnAction(e ->
            addOperator(txt1, txt2, "*"));

        btn4.setOnAction(e ->
            addOperator(txt1, txt2, "/"));

        btn2.setOnAction(e ->
            addOperator(txt1, txt2, "%"));

        // Equals button
        btn19.setOnAction(e -> {

            if (expression.isEmpty() ||
                isOperator(expression.charAt(expression.length() - 1))) {
                return;
            }

            try {
                double answer = calculate(expression);

                txt2.setText(formatResult(answer));

                resultShown = true;

            } catch (Exception ex) {
                txt2.setText("Error");
            }
        });

        // Scene and Stage
        Scene scene = new Scene(GP, 340, 460);

        stage.setScene(scene);
        stage.setTitle("Calculator");
        stage.show();
    }

    // Add numbers
    private void addNumber(
            TextField txt1, TextField txt2, String number) {

        if (resultShown) {
            expression = "";
            resultShown = false;
        }

        int i = expression.length() - 1;

        while (i >= 0 &&
               !isOperator(expression.charAt(i))) {
            i--;
        }

        String currentNumber = expression.substring(i + 1);

        if (currentNumber.equals("0")) {
            expression = expression.substring(0, i + 1);
        }

        expression += number;

        txt1.setText(expression);
       updateResult(txt2);
    }

    // Add operators
    private void addOperator(
            TextField txt1, TextField txt2, String operator) {

        if (resultShown) {
            expression = txt2.getText();
            resultShown = false;
        }

        if (expression.isEmpty()) {
            return;
        }

        char last = expression.charAt(expression.length() - 1);

        if (isOperator(last)) {
            expression = expression.substring(
                0, expression.length() - 1
            );
        }

        expression += operator;

        txt1.setText(expression);
        txt2.clear();
    }

    // Check operators
    private boolean isOperator(char c) {
        return c == '+' || c == '-' ||
               c == '*' || c == '/' || c == '%';
    }

    // Format result
    private String formatResult(double answer) {

        return String.format(Locale.US, "%.10f", answer)
                .replaceAll("0+$", "")
                .replaceAll("\\.$", "");
    }

    // BODMAS calculation
    private double calculate(String expression) {

        String number = "";
        double result = 0;
        double term = 0;
        char operator = '+';

        for (int i = 0; i <= expression.length(); i++) {

            char current = (i < expression.length())
                    ? expression.charAt(i) : '\0';

            if (i < expression.length()
                    && (Character.isDigit(current) || current == '.')) {

                number += current;

            } else {

                if (number.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Invalid expression"
                    );
                }

                double value = Double.parseDouble(number);
                number = "";

                switch (operator) {

                    case '+':
                        result += term;
                        term = value;
                        break;

                    case '-':
                        result += term;
                        term = -value;
                        break;

                    case '*':
                        term *= value;
                        break;

                    case '/':
                        if (value == 0) {
                            throw new ArithmeticException(
                                "Cannot divide by zero"
                            );
                        }
                        term /= value;
                        break;

                    case '%':
                        if (value == 0) {
                            throw new ArithmeticException(
                                "Cannot divide by zero"
                            );
                        }
                        term %= value;
                        break;
                }

                if (i < expression.length()) {
                    operator = current;
                }
            }
        }

        return result + term;
    }
    private void updateResult(TextField txt2) {

    if (expression.isEmpty()) {
        txt2.clear();
        return;
    }

    // An expression ending with an operator is incomplete
    if (isOperator(expression.charAt(expression.length() - 1))) {
        txt2.clear();
        return;
    }

    try {
        double answer = calculate(expression);
        txt2.setText(formatResult(answer));

    } catch (Exception e) {
        txt2.clear();
    }
}
    private void styleButton(Button button, String color) {

    String normalStyle =
        "-fx-background-color: " + color + ";" +
        "-fx-text-fill: white;" +
        "-fx-font-size: 20px;" +
        "-fx-font-weight: bold;" +
        "-fx-background-radius: 12;" +
        "-fx-cursor: hand;";

    button.setStyle(normalStyle);

    // Hover effect
    button.setOnMouseEntered(e -> {
        button.setStyle(
            "-fx-background-color: derive(" + color + ", 20%);" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 12;" +
            "-fx-cursor: hand;"
        );
    });

    // Return to normal color
    button.setOnMouseExited(e -> {
        button.setStyle(normalStyle);
    });

    // Pressed effect
    button.setOnMousePressed(e -> {
        button.setScaleX(0.95);
        button.setScaleY(0.95);
    });

    // Restore size
    button.setOnMouseReleased(e -> {
        button.setScaleX(1);
        button.setScaleY(1);
    });
}

    public static void main(String[] args) {
        launch(args);
    }
}
