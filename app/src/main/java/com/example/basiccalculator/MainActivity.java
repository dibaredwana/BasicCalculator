package com.example.basiccalculator;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText number1, number2;
    Button addButton, subtractButton, multiplyButton, divideButton;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        result = findViewById(R.id.result);

        addButton = findViewById(R.id.addButton);
        subtractButton = findViewById(R.id.subtractButton);
        multiplyButton = findViewById(R.id.multiplyButton);
        divideButton = findViewById(R.id.divideButton);

        addButton.setOnClickListener(v -> calculate("+"));
        subtractButton.setOnClickListener(v -> calculate("-"));
        multiplyButton.setOnClickListener(v -> calculate("*"));
        divideButton.setOnClickListener(v -> calculate("/"));
    }

    private void calculate(String operator) {
        String input1 = number1.getText().toString().trim();
        String input2 = number2.getText().toString().trim();

        if (TextUtils.isEmpty(input1) || TextUtils.isEmpty(input2)) {
            result.setText(getString(R.string.error_empty_input));
            return;
        }

        try {
            double num1 = Double.parseDouble(input1);
            double num2 = Double.parseDouble(input2);
            double output;

            switch (operator) {
                case "+": output = num1 + num2; break;
                case "-": output = num1 - num2; break;
                case "*": output = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        result.setText(getString(R.string.error_divide_by_zero));
                        return;
                    }
                    output = num1 / num2;
                    break;
                default:
                    result.setText(getString(R.string.error_unknown_operation));
                    return;
            }

            result.setText(getString(R.string.result_prefix, String.valueOf(output)));
        } catch (NumberFormatException e) {
            result.setText(getString(R.string.error_invalid_input));
        }
    }
}
