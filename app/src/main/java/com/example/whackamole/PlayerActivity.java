package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_FINAL_SCORE = "final_score";

    private TextView playerScoreTextView;
    private EditText playerNameEditText;
    private RadioGroup avatarRadioGroup;
    private int finalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        playerScoreTextView = findViewById(R.id.tv_playerscore);
        playerNameEditText = findViewById(R.id.et_playername);
        avatarRadioGroup = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        playerScoreTextView.setText(getString(R.string.player_score, finalScore));
        avatarRadioGroup.check(R.id.rb_purple);
    }

    public void onclickSubmit(View view) {
        String playerName = playerNameEditText.getText().toString().trim();
        if (TextUtils.isEmpty(playerName)) {
            Toast.makeText(this, R.string.please_enter_name, Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarResId = getSelectedAvatar();
        Player player = new Player(playerName, avatarResId, finalScore);

        // Load existing records first so a fresh process does not overwrite them.
        Leaderboard.getInstance().load(this);
        Leaderboard.getInstance().updateLeaderboard(player);
        Leaderboard.getInstance().save(this);

        Intent intent = new Intent(PlayerActivity.this, LeaderboardActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    private int getSelectedAvatar() {
        int selectedId = avatarRadioGroup.getCheckedRadioButtonId();
        if (selectedId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (selectedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (selectedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (selectedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (selectedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return R.drawable.img_purple_mole;
    }
}
