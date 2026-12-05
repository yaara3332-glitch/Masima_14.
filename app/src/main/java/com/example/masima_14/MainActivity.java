package com.example.masima_14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public EditText Snum, Jnum;
    public RadioGroup rgBase;
    public Button btnCal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Snum = findViewById(R.id.StartNum);
        Jnum = findViewById(R.id.Step);
        rgBase = findViewById(R.id.rgBasePick);
        btnCal = findViewById(R.id.btnCal);
    }

    private boolean isValidSignedInt(String str) {
        if (str == null || str.isEmpty()) {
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

        int digitCount = str.length() - startIndex;
        if (digitCount > 10) {
            return false;
        }
        long checkVal = Long.parseLong(str);
        return checkVal >= Integer.MIN_VALUE && checkVal <= Integer.MAX_VALUE;
    }

    public void newSc(View view) {
        String SStr = Snum.getText().toString().trim();
        String JStr = Jnum.getText().toString().trim();

        if (!isValidSignedInt(SStr)) {
            Snum.setError("מספר התחלתי לא תקין");
            Snum.requestFocus();
            return;
        }
        if (!isValidSignedInt(JStr)) {
            Jnum.setError("מספר קפיצה לא תקין");
            Jnum.requestFocus();
            return;
        }

        int startNum = Integer.parseInt(SStr);
        int step = Integer.parseInt(JStr);

        if (step == 0) {
            Jnum.setError("קפיצה לא יכולה להיות 0");
            Jnum.requestFocus();
            return;
        }

        long maxVal = (long) startNum + 19L * step;
        if (maxVal > Integer.MAX_VALUE || maxVal < Integer.MIN_VALUE) {
            Toast.makeText(MainActivity.this, "המספרים גדולים מדי", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedId = rgBase.getCheckedRadioButtonId();
        int base = 10;
        if (selectedId == R.id.rbB) {
            base = 2;
        } else if (selectedId == R.id.rbH) {
            base = 16;
        }

        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("START_NUM", startNum);
        intent.putExtra("STEP", step);
        intent.putExtra("BASE", base);
        startActivity(intent);
    }
}