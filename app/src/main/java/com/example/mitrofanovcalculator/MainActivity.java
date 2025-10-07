package com.example.mitrofanovcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView display;
    private TextView operationHistory;
    private Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9;
    private Button buttonAdd, buttonSubtract, buttonMultiply, buttonDivide, buttonEquals, buttonClear, buttonDot, buttonPlusMinus, buttonPercent;

    private String currentInput = "";
    private double operand1 = Double.NaN;
    private double operand2 = Double.NaN;
    private String currentOperator = "";
    private boolean shouldResetInput = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setClickListeners();
    }

    private void initializeViews() {
        display = findViewById(R.id.display);
        operationHistory = findViewById(R.id.operationHistory);

        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);

        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonEquals = findViewById(R.id.buttonEquals);
        buttonClear = findViewById(R.id.buttonClear);
        buttonDot = findViewById(R.id.buttonDot);
        buttonPlusMinus = findViewById(R.id.buttonPlusMinus);
        buttonPercent = findViewById(R.id.buttonPercent);
    }

    private void setClickListeners() {
        button0.setOnClickListener(this);
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);
        button7.setOnClickListener(this);
        button8.setOnClickListener(this);
        button9.setOnClickListener(this);

        buttonAdd.setOnClickListener(this);
        buttonSubtract.setOnClickListener(this);
        buttonMultiply.setOnClickListener(this);
        buttonDivide.setOnClickListener(this);
        buttonEquals.setOnClickListener(this);
        buttonClear.setOnClickListener(this);
        buttonDot.setOnClickListener(this);
        buttonPlusMinus.setOnClickListener(this);
        buttonPercent.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int id = view.getId();

        if (id == R.id.button0) appendNumber("0");
        else if (id == R.id.button1) appendNumber("1");
        else if (id == R.id.button2) appendNumber("2");
        else if (id == R.id.button3) appendNumber("3");
        else if (id == R.id.button4) appendNumber("4");
        else if (id == R.id.button5) appendNumber("5");
        else if (id == R.id.button6) appendNumber("6");
        else if (id == R.id.button7) appendNumber("7");
        else if (id == R.id.button8) appendNumber("8");
        else if (id == R.id.button9) appendNumber("9");

        else if (id == R.id.buttonAdd) setOperator("+");
        else if (id == R.id.buttonSubtract) setOperator("-");
        else if (id == R.id.buttonMultiply) setOperator("×");
        else if (id == R.id.buttonDivide) setOperator("÷");

        else if (id == R.id.buttonDot) appendDecimal();
        else if (id == R.id.buttonEquals) calculateResult();
        else if (id == R.id.buttonClear) clearCalculator();
        else if (id == R.id.buttonPlusMinus) toggleSign();
        else if (id == R.id.buttonPercent) applyPercent();
    }

    private void appendNumber(String number) {
        if (shouldResetInput) {
            currentInput = "";
            shouldResetInput = false;
        }

        if (currentInput.equals("0")) {
            currentInput = number;
        } else {
            currentInput += number;
        }
        display.setText(currentInput);
    }

    private void appendDecimal() {
        if (shouldResetInput) {
            currentInput = "0.";
            shouldResetInput = false;
        } else if (currentInput.isEmpty()) {
            currentInput = "0.";
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        display.setText(currentInput);
    }

    private void setOperator(String operator) {
        if (!currentInput.isEmpty()) {
            if (!Double.isNaN(operand1)) {
                operand2 = Double.parseDouble(currentInput);
                calculate();
            } else {
                operand1 = Double.parseDouble(currentInput);
            }
            currentOperator = operator;

            updateOperationHistory();

            shouldResetInput = true;
        }
    }

    private void calculateResult() {
        if (!Double.isNaN(operand1) && !currentOperator.isEmpty() && !currentInput.isEmpty()) {
            operand2 = Double.parseDouble(currentInput);
            calculate();
            currentOperator = "";
        }
    }

    private void calculate() {
        if (Double.isNaN(operand1) || Double.isNaN(operand2) || currentOperator.isEmpty()) return;

        double result = 0;
        switch (currentOperator) {
            case "+":
                result = operand1 + operand2;
                break;
            case "-":
                result = operand1 - operand2;
                break;
            case "×":
                result = operand1 * operand2;
                break;
            case "÷":
                if (operand2 != 0) {
                    result = operand1 / operand2;
                } else {
                    display.setText("Error");
                    operationHistory.setText("");
                    clearCalculator();
                    return;
                }
                break;
        }

        operationHistory.setText(formatNumber(operand1) + " " + currentOperator + " " + formatNumber(operand2) + " =");

        operand1 = result;
        operand2 = Double.NaN;
        currentInput = String.valueOf(result);

        display.setText(formatNumber(result));
        shouldResetInput = true;
    }

    private void updateOperationHistory() {
        if (!Double.isNaN(operand1) && !currentOperator.isEmpty()) {
            operationHistory.setText(formatNumber(operand1) + " " + currentOperator);
        }
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            String formatted = String.valueOf(number);
            if (formatted.length() > 10) {
                formatted = String.format("%.6f", number).replaceAll("0*$", "").replaceAll("\\.$", "");
            }
            return formatted;
        }
    }

    private void clearCalculator() {
        currentInput = "";
        operand1 = Double.NaN;
        operand2 = Double.NaN;
        currentOperator = "";
        display.setText("0");
        operationHistory.setText("");
        shouldResetInput = false;
    }

    private void toggleSign() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            if (currentInput.startsWith("-")) {
                currentInput = currentInput.substring(1);
            } else {
                currentInput = "-" + currentInput;
            }
            display.setText(currentInput);
        }
    }

    private void applyPercent() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100.0;
            currentInput = String.valueOf(value);
            display.setText(formatNumber(value));
        }
    }
}