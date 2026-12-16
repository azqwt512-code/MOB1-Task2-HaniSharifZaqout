package com.mob1.hani.task2.tipcalculator;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mob1.hani.task2.tipcalculator.databinding.ActivityMainBinding;
import android.text.Editable;
import android.text.TextWatcher;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding mainBinding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(mainBinding.getRoot(), (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable text) {}
        };

        mainBinding.billAmount.addTextChangedListener(watcher);
        mainBinding.tipPercentage.addTextChangedListener(watcher);
        mainBinding.roundUp.setOnCheckedChangeListener((button, checked) -> calculateTip());
        calculateTip();
    }

    private void calculateTip() {
        BigDecimal bill = readNumber(mainBinding.billAmount.getText());
        BigDecimal percent = readNumber(mainBinding.tipPercentage.getText());
        BigDecimal tip = bill.multiply(percent).movePointLeft(2);
        if (mainBinding.roundUp.isChecked()) {
            tip = tip.setScale(0, RoundingMode.CEILING);
        }

        String amount = NumberFormat.getCurrencyInstance(Locale.US).format(tip);
        mainBinding.tipResult.setText(getString(R.string.tip_amount, amount));
    }

    private BigDecimal readNumber(CharSequence text) {
        if (text == null || text.length() == 0) {
            return BigDecimal.ZERO;
        }
        try {
            return new BigDecimal(text.toString().trim().replace(',', '.').replace('٫', '.'));
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }
}
