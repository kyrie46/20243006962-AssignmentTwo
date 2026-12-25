package com.example.whackamole;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton leaderboard. Scores are sorted from highest to lowest and the
 * top five players are persisted in SharedPreferences.
 */
public class Leaderboard {

    private static final Leaderboard leaderboardInstance = new Leaderboard();
    private static final int MAX_LEADERBOARD_SIZE = 5;
    private static final String PREFS_NAME = "whack_a_mole_leaderboard";
    private static final String KEY_LEADERBOARD = "leaderboard_json";

    private final List<Player> leaderboard = new ArrayList<>();

    private Leaderboard() {
    }

    public static Leaderboard getInstance() {
        return leaderboardInstance;
    }

    public void load(Context context) {
        leaderboard.clear();
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = preferences.getString(KEY_LEADERBOARD, null);
        if (json == null) {
            return;
        }

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);
                Player player = new Player(
                        object.getString("name"),
                        object.getInt("avatar"),
                        object.getInt("score")
                );
                leaderboard.add(player);
            }
        } catch (JSONException e) {
            leaderboard.clear();
        }
    }

    public void updateLeaderboard(Player player) {
        leaderboard.add(player);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    public void save(Context context) {
        SharedPreferences preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(KEY_LEADERBOARD, toJson());
        editor.apply();
    }

    public List<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }

    private String toJson() {
        JSONArray array = new JSONArray();
        for (Player player : leaderboard) {
            JSONObject object = new JSONObject();
            try {
                object.put("name", player.getPlayerName());
                object.put("avatar", player.getPlayerAvatar());
                object.put("score", player.getPlayerScore());
                array.put(object);
            } catch (JSONException ignored) {
                // Ignore an invalid entry rather than failing the whole save.
            }
        }
        return array.toString();
    }
}
