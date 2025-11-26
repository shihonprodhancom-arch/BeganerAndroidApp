package com.shihon.mygame;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView ball;
    TextView scoreText;
    int score = 0;
    Random random = new Random();
    RelativeLayout layout;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ball = findViewById(R.id.ball);
        scoreText = findViewById(R.id.scoreText);
        layout = findViewById(R.id.layout);

        ball.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                score++;
                scoreText.setText("Score: " + score);
                moveBall();
            }
        });
    }

    private void moveBall() {
        int maxX = layout.getWidth() - ball.getWidth();
        int maxY = layout.getHeight() - ball.getHeight();

        int randomX = random.nextInt(Math.max(maxX, 1));
        int randomY = random.nextInt(Math.max(maxY, 1));

        ball.setX(randomX);
        ball.setY(randomY);
    }
}
