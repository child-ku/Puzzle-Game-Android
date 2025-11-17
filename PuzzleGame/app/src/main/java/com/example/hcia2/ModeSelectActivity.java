package com.example.hcia2;

import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ModeSelectActivity extends AppCompatActivity {

    public static final String EXTRA_GAME_MODE = "game_mode";
    public static final int MODE_CLASSIC = 0;
    public static final int MODE_STEP_LIMIT = 1;
    public static final int MODE_TIME_LIMIT = 2;
    public static final int MODE_REVERSE = 3;

    private Button mClassicBtn;
    private Button mStepLimitBtn;
    private Button mTimeLimitBtn;
    private Button mReverseBtn;
    private Button mBackBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mode_select);

        mClassicBtn = findViewById(R.id.btn_classic);
        mStepLimitBtn = findViewById(R.id.btn_step_limit);
        mTimeLimitBtn = findViewById(R.id.btn_time_limit);
        mReverseBtn = findViewById(R.id.btn_reverse);
        mBackBtn = findViewById(R.id.btn_back);

        mClassicBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(MODE_CLASSIC);
            }
        });

        mStepLimitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(MODE_STEP_LIMIT);
            }
        });

        mTimeLimitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(MODE_TIME_LIMIT);
            }
        });

        mReverseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startGame(MODE_REVERSE);
            }
        });

        mBackBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void startGame(int mode) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra(EXTRA_GAME_MODE, mode);
        startActivity(intent);
    }
}
