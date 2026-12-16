package com.mob1.hani.task2.diceroller;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.mob1.hani.task2.diceroller.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding mainBinding;
    private final Random random = new Random();
    private final int[] diceImages = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };
    private int face = 1;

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
            face = savedInstanceState.getInt("face", 1);
        }
        showDice();

        mainBinding.rollButton.setOnClickListener(view -> {
            face = random.nextInt(6) + 1;
            showDice();
        });
    }

    private void showDice() {
        mainBinding.diceImage.setImageResource(diceImages[face - 1]);
        mainBinding.diceImage.setContentDescription(getString(R.string.face, face));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("face", face);
        super.onSaveInstanceState(outState);
    }
}
