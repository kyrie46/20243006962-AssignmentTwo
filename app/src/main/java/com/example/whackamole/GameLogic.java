package com.example.whackamole;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Contains the core Whack-a-Mole gameplay logic.
 */
public class GameLogic {

    public static final long GAME_DURATION = 30000L;
    public static final long MOLE_DISPLAY_TIME = 1100L;
    private static final long MOLE_INTERVAL = 900L;

    private final Context context;
    private final List<Mole> moles = new ArrayList<>();
    private final TextView scoreTextView;
    private final TextView timerTextView;
    private final Random random = new Random();
    private final Handler moleHandler = new Handler(Looper.getMainLooper());

    private int currentScore = 0;
    private long timeRemaining = GAME_DURATION;
    private int currentMoleIndex = -1;
    private boolean isGameRunning = false;

    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private GameCallback gameCallback;

    public interface GameCallback {
        void onGameFinished(int finalScore);
    }

    public GameLogic(Context context,
                     ImageView[] holeImageViews,
                     TextView scoreTextView,
                     TextView timerTextView,
                     GameCallback gameCallback) {
        this.context = context;
        this.scoreTextView = scoreTextView;
        this.timerTextView = timerTextView;
        this.gameCallback = gameCallback;

        for (int i = 0; i < holeImageViews.length; i++) {
            final int holeIndex = i;
            moles.add(new Mole(holeIndex, holeImageViews[holeIndex]));
            holeImageViews[holeIndex].setOnClickListener(v -> whackMole(holeIndex));
        }
    }

    public void startGame() {
        currentScore = 0;
        timeRemaining = GAME_DURATION;
        isGameRunning = true;
        updateScoreText();
        updateTimerText();
        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                timeRemaining = 0L;
                updateTimerText();
                finishGame();
            }
        };
        gameTimer.start();
    }

    public void startMoleLoop() {
        hideMole();
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(() -> {
                    if (isGameRunning) {
                        hideMole();
                        moleHandler.postDelayed(this, MOLE_INTERVAL);
                    }
                }, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    public void stopMoleLoop() {
        isGameRunning = false;
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        moleHandler.removeCallbacksAndMessages(null);
        hideMole();
    }

    public void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }

        hideMole();
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    public void hideMole() {
        for (Mole mole : moles) {
            mole.setVisible(false);
            mole.getImageView().setImageResource(R.drawable.img_without_mole);
        }
        currentMoleIndex = -1;
    }

    public void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_label, currentScore));
    }

    public void updateTimerText() {
        int seconds = (int) Math.ceil(timeRemaining / 1000.0);
        timerTextView.setText(context.getString(R.string.timer_label, seconds));
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public long getTimeRemaining() {
        return timeRemaining;
    }

    public boolean isGameRunning() {
        return isGameRunning;
    }

    public void release() {
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
    }

    private void whackMole(int index) {
        if (!isGameRunning) {
            return;
        }

        Mole mole = moles.get(index);
        if (mole.isVisible() && index == currentMoleIndex) {
            currentScore++;
            updateScoreText();
            hideMole();
        }
    }

    private void finishGame() {
        stopMoleLoop();
        if (gameCallback != null) {
            gameCallback.onGameFinished(currentScore);
        }
    }
}
