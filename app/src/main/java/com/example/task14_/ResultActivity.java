package com.example.task14_;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    Spinner spSeries;
    TextView tvInfo;

    int[] decSeries = new int[20];
    String[] displaySeries = new String[20];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        spSeries = findViewById(R.id.spSeries);
        tvInfo = findViewById(R.id.tvInfo);

        Intent gi = getIntent();
        int startNum = gi.getIntExtra("startNum", 0);
        int step = gi.getIntExtra("step", 1);
        int base = gi.getIntExtra("base", 10);

        int currentNum = startNum;
        for (int i = 0; i < 20; i++) {
            decSeries[i] = currentNum;

            if (base == 10) {
                displaySeries[i] = String.valueOf(currentNum);
            } else if (base == 2) {
                displaySeries[i] = Integer.toBinaryString(currentNum);
            } else if (base == 16) {
                displaySeries[i] = Integer.toHexString(currentNum).toUpperCase();
            }

            currentNum += step;
        }

        ArrayAdapter<String> adp = new ArrayAdapter<>(
                this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                displaySeries
        );
        spSeries.setAdapter(adp);
        spSeries.setOnItemSelectedListener(this);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        int num = decSeries[position];

        String decStr = String.valueOf(num);
        String binStr = Integer.toBinaryString(num);
        String hexStr = Integer.toHexString(num).toUpperCase();

        String parityStr;
        if (num % 2 == 0) {
            parityStr = "זוגי";
        } else {
            parityStr = "אי-זוגי";
        }

        int onesCount = 0;
        for (int i = 0; i < binStr.length(); i++) {
            if (binStr.charAt(i) == '1') {
                onesCount++;
            }
        }

        String idCard = "תעודת זהות למספר (איבר #" + (position + 1) + "):\n\n" +
                "• עשרוני (DEC): " + decStr + "\n" +
                "• בינארי (BIN): " + binStr + "\n" +
                "• הקסדצימלי (HEX): " + hexStr + "\n\n" +
                "• זוגיות: המספר " + parityStr + "\n" +
                "• ביטים דולקים (1): " + onesCount;

        tvInfo.setText(idCard);
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
    }

    public void goBack(View view) {
        finish();
    }
}