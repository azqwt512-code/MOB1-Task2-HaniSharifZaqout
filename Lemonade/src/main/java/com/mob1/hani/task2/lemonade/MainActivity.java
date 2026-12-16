package com.mob1.hani.task2.lemonade;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mob1.hani.task2.lemonade.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding mainBinding;
    private final Random random = new Random();
    private int step = 1;
    private int squeezesLeft;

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
        if (savedInstanceState != null) {
            step = savedInstanceState.getInt("step", 1);
            squeezesLeft = savedInstanceState.getInt("squeezesLeft");
        }
        showStep();

        mainBinding.lemonImage.setOnClickListener(view -> nextStep());
    }

    private void nextStep() {
        if (step == 1) {
            squeezesLeft = random.nextInt(3) + 2;
            step = 2;
        } else if (step == 2) {
            squeezesLeft--;
            if (squeezesLeft == 0) {
                step = 3;
            }
        } else if (step == 3) {
            step = 4;
        } else {
            step = 1;
        }
        showStep();
    }

    private void showStep() {
        if (step == 1) {
            setScreen(R.drawable.lemon_tree, R.string.pick, R.string.tree_image);
        } else if (step == 2) {
            setScreen(R.drawable.lemon_squeeze, R.string.squeeze, R.string.squeeze_image);
        } else if (step == 3) {
            setScreen(R.drawable.lemon_drink, R.string.drink, R.string.drink_image);
        } else {
            setScreen(R.drawable.lemon_restart, R.string.restart, R.string.restart_image);
        }
    }

    private void setScreen(int picture, int instruction, int description) {
        mainBinding.lemonImage.setImageResource(picture);
        mainBinding.instruction.setText(instruction);
        mainBinding.lemonImage.setContentDescription(getString(description));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("step", step);
        outState.putInt("squeezesLeft", squeezesLeft);
        super.onSaveInstanceState(outState);
    }
}
