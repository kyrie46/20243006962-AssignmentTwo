package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity implements GameLogic.GameCallback {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView timerTextView = findViewById(R.id.tv_timer_text);
        TextView scoreTextView = findViewById(R.id.tv_score_text);

        ImageView[] holes = new ImageView[]{
                findViewById(R.id.iv_without_mole_01),
                findViewById(R.id.iv_without_mole_02),
                findViewById(R.id.iv_without_mole_03),
                findViewById(R.id.iv_without_mole_04),
                findViewById(R.id.iv_without_mole_05),
                findViewById(R.id.iv_without_mole_06),
                findViewById(R.id.iv_without_mole_07),
                findViewById(R.id.iv_without_mole_08),
                findViewById(R.id.iv_without_mole_09)
        };

        gameLogic = new GameLogic(this, holes, scoreTextView, timerTextView, this);
        gameLogic.startGame();
    }

    @Override
    public void onGameFinished(int finalScore) {
        Intent intent = new Intent(GameActivity.this, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, finalScore);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) {
            gameLogic.release();
        }
    }
}
