package com.example.whakecocoon;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import android.view.View;
import android.widget.Toast;

import androidx.core.view.WindowInsetsCompat;

import com.example.whakecocoon.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private ImageButton[] buttons = new ImageButton[9];
    private int currentButterflyIndex = -1;
    private int score = 0;
    private CountDownTimer gameTimer;
    private CountDownTimer ButterflyTimer;
    private Random random = new Random();
    private MediaPlayer whackSound;
    private CountDownTimer butterflyTimer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initButtons();
        whackSound = MediaPlayer.create(this, R.raw.whack);

        //Tombol Mulai
        binding.btnStart.setOnClickListener(v-> {
            binding.btnStart.setVisibility(View.GONE); //sembunyikan tombol mulai saat
            startGame();
        });

        //Tombol Restart
        binding.btnRestart.setOnClickListener(v -> {
            binding.btnRestart.setVisibility(View.GONE); // sembunyikan tombol restart
            binding.btnStart.setVisibility(View.GONE);   // sembunyikan tombol start
            startGame();
        });
    }

    private void initButtons() {
        for (int i = 0; i<9; i++) {
            String btnId = "button" + i;
            int resID = getResources().getIdentifier(btnId, "id", getPackageName());
            buttons[i] = findViewById(resID);
            int finalI = i;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkHit(finalI);
                }
            });        }
    }

    private void startGame() {
        score = 0;
        binding.tvScore.setText("Score: 0");
        binding.tvTime.setText("Time: 30");
        binding.btnRestart.setVisibility(View.GONE);

        // Reset semua gambar
        for (ImageButton b : buttons) {
            b.setImageResource(R.drawable.cocoons);
        }

        gameTimer = new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                binding.tvTime.setText("Time: " + millisUntilFinished / 1000);
            }

            @Override
            public void onFinish() {
                if (butterflyTimer != null) butterflyTimer.cancel();
                for (ImageButton b : buttons) {
                    b.setImageResource(R.drawable.cocoons);
                }
                Toast.makeText(MainActivity.this, "Game over! Your score: " + score, Toast.LENGTH_SHORT).show();
                binding.btnRestart.setVisibility(View.VISIBLE);
                binding.btnStart.setVisibility(View.GONE); //pastikan tombol mulai tetap disembunyikan
            }
        }.start();

        butterflyTimer = new CountDownTimer(30000, 1000) {
            public void onTick(long millisUntilFinished) { showButterfly(); }

            public void onFinish() {}
        }.start();
    }

    private void showButterfly() {
        if (currentButterflyIndex != -1) {
            buttons[currentButterflyIndex].setImageResource(R.drawable.cocoons);
        }
        currentButterflyIndex = random.nextInt(9);
        buttons[currentButterflyIndex].setImageResource(R.drawable.butterfly);
    }

    private void checkHit(int index) {
        if (index == currentButterflyIndex) {
            score++;
            binding.tvScore.setText(("Score: " + score));
            buttons[index].setImageResource(R.drawable.cocoons);
            currentButterflyIndex = -1;

            if (whackSound != null) {
                whackSound.start();
            }
        }
    }

    @Override
    protected  void onDestroy() {
        super.onDestroy();
        if (whackSound != null) {
            whackSound.release();
            whackSound = null;
        }
    }
}