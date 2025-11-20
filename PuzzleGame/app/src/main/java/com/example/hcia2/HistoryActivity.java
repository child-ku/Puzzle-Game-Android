package com.example.hcia2;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

import com.example.hcia2.greendao.GameHistoryDao;

import org.greenrobot.greendao.query.QueryBuilder;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    private ListView historyListView;
    private List<GameHistory> gameHistoryList;
    private String phoneNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        initView();
        initData();
    }

    private void initView() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        historyListView = findViewById(R.id.historyListView);
    }

    private void initData() {
        // 获取当前用户的手机号码
        Intent intent = getIntent();
        phoneNumber = intent.getStringExtra("phoneNumber");

        // 查询数据库获取历史记录
        GameHistoryDao gameHistoryDao = GreenDaoManager.getInstance(this).getGameHistoryDao();
        QueryBuilder<GameHistory> queryBuilder = gameHistoryDao.queryBuilder();
        if (phoneNumber != null) {
            gameHistoryList = queryBuilder
                    .where(GameHistoryDao.Properties.PhoneNumber.eq(phoneNumber))
                    .orderDesc(GameHistoryDao.Properties.FinishTime)
                    .list();
        } else {
            gameHistoryList = queryBuilder
                    .orderDesc(GameHistoryDao.Properties.FinishTime)
                    .list();
        }

        // 设置适配器
        HistoryAdapter adapter = new HistoryAdapter();
        historyListView.setAdapter(adapter);
    }

    private class HistoryAdapter extends BaseAdapter {
        private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        @Override
        public int getCount() {
            return gameHistoryList != null ? gameHistoryList.size() : 0;
        }

        @Override
        public Object getItem(int position) {
            return gameHistoryList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            if (convertView == null) {
                convertView = LayoutInflater.from(HistoryActivity.this)
                        .inflate(R.layout.item_history, parent, false);
                holder = new ViewHolder();
                holder.levelTextView = convertView.findViewById(R.id.levelTextView);
                holder.stepTextView = convertView.findViewById(R.id.stepTextView);
                holder.timeTextView = convertView.findViewById(R.id.timeTextView);
                holder.scoreTextView = convertView.findViewById(R.id.scoreTextView);
                holder.dateTextView = convertView.findViewById(R.id.dateTextView);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }

            GameHistory history = gameHistoryList.get(position);
            holder.levelTextView.setText(String.valueOf(history.getLevel()));
            holder.stepTextView.setText(String.valueOf(history.getStep()));
            holder.timeTextView.setText(history.getTime() + "秒");
            holder.scoreTextView.setText(String.valueOf(history.getScore()));
            holder.dateTextView.setText(dateFormat.format(new Date(history.getFinishTime())));

            return convertView;
        }

        private class ViewHolder {
            TextView levelTextView;
            TextView stepTextView;
            TextView timeTextView;
            TextView scoreTextView;
            TextView dateTextView;
        }
    }
}