package com.app.cheers;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPricePerNight, editTextNights;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textHotelStayCostResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPricePerNight = findViewById(R.id.editTextPricePerNight);
        editTextNights = findViewById(R.id.editTextNights);
        btnCalculate = findViewById(R.id.btnCalculateHotelStayCost);
        btnCopy = findViewById(R.id.btnCopyHotelStayCost);
        btnShare = findViewById(R.id.btnShareHotelStayCost);
        btnReset = findViewById(R.id.btnResetHotelStayCost);
        resultCard = findViewById(R.id.resultCardHotelStayCost);
        textHotelStayCostResult = findViewById(R.id.textHotelStayCostResult);

        resultCard.setVisibility(View.VISIBLE);
        textHotelStayCostResult.setText("Total stay cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateHotelStayCost();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateHotelStayCost() {
        String priceStr = editTextPricePerNight.getText().toString().trim();
        String nightsStr = editTextNights.getText().toString().trim();

        if (priceStr.isEmpty() || nightsStr.isEmpty()) {
            Toast.makeText(this, "Enter price per night and nights.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double price = Double.parseDouble(priceStr);
            int nights = Integer.parseInt(nightsStr);

            if (price <= 0 || nights <= 0) {
                resultText = "Price and nights must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double total = price * nights;
                resultText = "Total Stay Cost: " + String.format("%.2f", total);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textHotelStayCostResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textHotelStayCostResult.setText("Total stay cost will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("HotelStayCost Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPricePerNight.setText("");
        editTextNights.setText("");
        resultText = "";
        textHotelStayCostResult.setText("Total stay cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}