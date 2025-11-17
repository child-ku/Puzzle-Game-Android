package com.example.hcia2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReplayActivity extends AppCompatActivity {

    private long mGameRecordId;
    private GameRecord mGameRecord;
    private Button mBackButton;
    private TextView mRecordInfoTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_replay);

        // Get game record ID from intent
        mGameRecordId = getIntent().getLongExtra("game_record_id", -1);

        // Initialize database and load game record
        GameRecordDatabase database = new GameRecordDatabase(this);
        mGameRecord = database.getGameRecordById(mGameRecordId);
        database.close();

        // Initialize views
        mBackButton = findViewById(R.id.back_button);
        mRecordInfoTextView = findViewById(R.id.record_info_text_view);

        // Display record information
        if (mGameRecord != null) {
            String info = "Difficulty: " + mGameRecord.getDifficulty() + "x" + mGameRecord.getDifficulty() + "\n"
                    + "Result: " + mGameRecord.getResult() + "\n"
                    + "Date: " + mGameRecord.getFormattedTimestamp() + "\n"
                    + "Time Used: " + mGameRecord.getTimeUsed() + " seconds\n"
                    + "Steps: " + mGameRecord.getSteps() + "\n"
                    + "Score: " + mGameRecord.getScore() + "\n";
            mRecordInfoTextView.setText(info);
        }

        // Set up back button listener
        mBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}