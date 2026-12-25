package com.example.whackamole;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    private final ImageView[] avatarViews = new ImageView[5];
    private final TextView[] nameViews = new TextView[5];
    private final TextView[] scoreViews = new TextView[5];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        avatarViews[0] = findViewById(R.id.iv_leaderboard_avatar1);
        avatarViews[1] = findViewById(R.id.iv_leaderboard_avatar2);
        avatarViews[2] = findViewById(R.id.iv_leaderboard_avatar3);
        avatarViews[3] = findViewById(R.id.iv_leaderboard_avatar4);
        avatarViews[4] = findViewById(R.id.iv_leaderboard_avatar5);

        nameViews[0] = findViewById(R.id.tv_leaderboard_name1);
        nameViews[1] = findViewById(R.id.tv_leaderboard_name2);
        nameViews[2] = findViewById(R.id.tv_leaderboard_name3);
        nameViews[3] = findViewById(R.id.tv_leaderboard_name4);
        nameViews[4] = findViewById(R.id.tv_leaderboard_name5);

        scoreViews[0] = findViewById(R.id.tv_leaderboard_score1);
        scoreViews[1] = findViewById(R.id.tv_leaderboard_score2);
        scoreViews[2] = findViewById(R.id.tv_leaderboard_score3);
        scoreViews[3] = findViewById(R.id.tv_leaderboard_score4);
        scoreViews[4] = findViewById(R.id.tv_leaderboard_score5);

        Leaderboard.getInstance().load(this);
        displayLeaderboard();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Leaderboard.getInstance().load(this);
        displayLeaderboard();
    }

    private void displayLeaderboard() {
        List<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < 5; i++) {
            if (i < players.size()) {
                Player player = players.get(i);
                avatarViews[i].setImageResource(player.getPlayerAvatar());
                nameViews[i].setText(player.getPlayerName());
                scoreViews[i].setText(getString(R.string.player_score, player.getPlayerScore()));
            } else {
                avatarViews[i].setImageResource(R.drawable.img_grey_mole);
                nameViews[i].setText(R.string.empty_leaderboard);
                scoreViews[i].setText("");
            }
        }
    }
}
