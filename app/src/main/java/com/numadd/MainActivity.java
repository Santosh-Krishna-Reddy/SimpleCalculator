package com.numadd;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvResult;
    MaterialButton btnClear, btnDelete, btnDivide, btnMultiply, btnMinus, btnPlus, btnSquare, btnSquareRoot, btnPercent, btnEquals, btnDot;
    MaterialButton btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;


    MaterialButton btnSin, btnCos, btnTan, btnLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        assignId(btnClear, R.id.btn_clear);
        assignId(btnDelete, R.id.btn_delete);
        assignId(btnDivide, R.id.btn_divide);
        assignId(btnMultiply, R.id.btn_multiply);
        assignId(btnMinus, R.id.btn_minus);
        assignId(btnPlus, R.id.btn_plus);
        assignId(btnSquare, R.id.btn_square);
        assignId(btnSquareRoot, R.id.btn_squareRoot);
        assignId(btnPercent, R.id.btn_percent);
        assignId(btnEquals, R.id.btn_equals);
        assignId(btnDot, R.id.btn_dot);

        assignId(btn0, R.id.btn0);
        assignId(btn1, R.id.btn1);
        assignId(btn2, R.id.btn2);
        assignId(btn3, R.id.btn3);
        assignId(btn4, R.id.btn4);
        assignId(btn5, R.id.btn5);
        assignId(btn6, R.id.btn6);
        assignId(btn7, R.id.btn7);
        assignId(btn8, R.id.btn8);
        assignId(btn9, R.id.btn9);


        assignId(btnSin, R.id.btn_sin);
        assignId(btnCos, R.id.btn_cos);
        assignId(btnTan, R.id.btn_tan);
        assignId(btnLog, R.id.btn_log);
    }

    void assignId(MaterialButton btn, int id) {
        btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        MaterialButton button = (MaterialButton) view;
        String buttonText = button.getText().toString();
        String dataToCalculate = tvResult.getText().toString();

        if (buttonText.equals("C")) {
            tvResult.setText("");
            return;
        }
        if (buttonText.equals("=")) {
            tvResult.setText(getResult(dataToCalculate));
            return;
        }
        if (buttonText.equals("x")) {
            if (!dataToCalculate.isEmpty()) {
                dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
            }
        } else if (buttonText.equals("²")) {
            if (!dataToCalculate.isEmpty()) {
                dataToCalculate = "Math.pow(" + dataToCalculate + ", 2)";
            }
        } else if (buttonText.equals("√")) {
            if (!dataToCalculate.isEmpty()) {
                dataToCalculate = "Math.sqrt(" + dataToCalculate + ")";
            }
        } else if (buttonText.equals("%")) {
            if (!dataToCalculate.isEmpty()) {
                dataToCalculate = "(" + dataToCalculate + ")/100";
            }
        }
        else if (buttonText.equals("sin")) {
            dataToCalculate = "Math.sin(" + dataToCalculate + ")";
        } else if (buttonText.equals("cos")) {
            dataToCalculate = "Math.cos(" + dataToCalculate + ")";
        } else if (buttonText.equals("tan")) {
            dataToCalculate = "Math.tan(" + dataToCalculate + ")";
        } else if(buttonText.equals("log")){
            dataToCalculate = "Math.log(" + dataToCalculate + ")";
        }
        else {
            dataToCalculate = dataToCalculate + buttonText;
        }
        tvResult.setText(dataToCalculate);
    }

    String getResult(String data) {
        try {
            Context rhino = Context.enter();
            rhino.setOptimizationLevel(-1);
            Scriptable scriptable = rhino.initStandardObjects();
            String finalResult = rhino.evaluateString(scriptable, data, "Javascript", 1, null).toString();
            if (finalResult.endsWith(".0")) {
                finalResult = finalResult.replace(".0", "");
            }
            return finalResult;
        } catch (Exception e) {
            return "Err";
        }
    }
}
