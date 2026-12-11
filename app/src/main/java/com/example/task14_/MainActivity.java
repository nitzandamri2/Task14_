package com.example.task14_;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etStartNum, etStep;
    RadioGroup rgBase;
    RadioButton rbDec, rbBin, rbHex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStartNum = findViewById(R.id.etStartNum);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
        rbDec = findViewById(R.id.rbDec);
        rbBin = findViewById(R.id.rbBin);
        rbHex = findViewById(R.id.rbHex);
    }

    public boolean isValidInteger(String str) {
        if (str.isEmpty()) {
            return false;
        }
        int startIndex = 0;
        if (str.charAt(0) == '-' || str.charAt(0) == '+') {
            if (str.length() == 1) {
                return false;
            }
            startIndex = 1;
        }
        for (int i = startIndex; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public void goNext(View view) {
        String strStart = etStartNum.getText().toString().trim();
        String strStep = etStep.getText().toString().trim();

        if (!isValidInteger(strStart) || !isValidInteger(strStep)) {
            Toast.makeText(this, "שגיאה: יש להזין מספרים שלמים תקינים בלבד!", Toast.LENGTH_SHORT).show();
            return;
        }

        int startNum = Integer.parseInt(strStart);
        int step = Integer.parseInt(strStep);

        int base = 10;
        int checkedId = rgBase.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "שגיאה: יש לבחור בסיס ספירה!", Toast.LENGTH_SHORT).show();
            return;
        } else if (checkedId == R.id.rbDec) {
            base = 10;
        } else if (checkedId == R.id.rbBin) {
            base = 2;
        } else if (checkedId == R.id.rbHex) {
            base = 16;
        }

        Intent si = new Intent(this, ResultActivity.class);
        si.putExtra("startNum", startNum);
        si.putExtra("step", step);
        si.putExtra("base", base);
        startActivity(si);
    }
}