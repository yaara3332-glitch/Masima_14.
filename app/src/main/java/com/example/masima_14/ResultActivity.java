package com.example.masima_14;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ResultActivity extends AppCompatActivity {

    public Spinner spSeries;
    public TextView tvDetails;
    public Button btnBack;

    private ArrayList<Integer> rawNumbers;
    private ArrayList<String> displayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        spSeries = findViewById(R.id.spSeries);
        tvDetails = findViewById(R.id.tvDetails);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();
        int startNum = intent.getIntExtra("START_NUM", 0);
        int step = intent.getIntExtra("STEP", 1);
        int base = intent.getIntExtra("BASE", 10);

        rawNumbers = new ArrayList<>();
        displayList = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            int val = startNum + (i * step);
            rawNumbers.add(val);
            displayList.add((i + 1) + ". " + formatByBase(val, base));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                displayList
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSeries.setAdapter(adapter);

        spSeries.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                int num = rawNumbers.get(position);
                showIdCard(num, position + 1);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private String formatByBase(int number, int base) {
        if (base == 2) {
            return Integer.toBinaryString(number);
        } else if (base == 16) {
            return "0x" + Integer.toHexString(number).toUpperCase();
        } else {
            return String.valueOf(number);
        }
    }

    private void showIdCard(int num, int index) {
        String dec = String.valueOf(num);
        String bin = Integer.toBinaryString(num);
        String hex = Integer.toHexString(num).toUpperCase();
        String parity = (num % 2 == 0) ? "זוגי" : "אי-זוגי";
        int onesCount = Integer.bitCount(num);

        String text = "תעודת זהות (איבר" + index + ")\n\n" +
                "DEC: " + dec + "\n" +
                "BIN: " + bin + "\n" +
                "HEX: 0x" + hex + "\n" +
                "זוגיות: " + parity + "\n" +
                " דולקים (1): " + onesCount;

        tvDetails.setText(text);
    }
}