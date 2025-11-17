package com.example.hcia2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private GameRecordDatabase mDatabase;
    private ListView mHistoryListView;
    private Button mBackButton;
    private List<GameRecord> mGameRecords;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // Initialize database
        mDatabase = new GameRecordDatabase(this);

        // Initialize views
        mHistoryListView = findViewById(R.id.history_list_view);
        mBackButton = findViewById(R.id.back_button);

        // Load game records
        loadGameRecords();

        // Set up back button listener
        mBackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Set up list view item click listener
        mHistoryListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Start replay activity
                GameRecord record = mGameRecords.get(position);
                Intent intent = new Intent(HistoryActivity.this, ReplayActivity.class);
                intent.putExtra("game_record_id", record.getId());
                startActivity(intent);
            }
        });
    }

    private void loadGameRecords() {
        mGameRecords = mDatabase.getAllGameRecords();

        // Create an adapter to display the records
        ArrayAdapter<GameRecord> adapter = new ArrayAdapter<GameRecord>(this, android.R.layout.simple_list_item_2, android.R.id.text1, mGameRecords) {
            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                GameRecord record = mGameRecords.get(position);
                TextView text1 = (TextView) view.findViewById(android.R.id.text1);
                TextView text2 = (TextView) view.findViewById(android.R.id.text2);
                text1.setText("Difficulty: " + record.getDifficulty() + "x" + record.getDifficulty() + " | " + record.getResult());
                text2.setText(record.getFormattedTimestamp() + " | Time: " + record.getTimeUsed() + "s | Steps: " + record.getSteps() + " | Score: " + record.getScore());
                return view;
            }
        };

        mHistoryListView.setAdapter(adapter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mDatabase.close();
    }
}