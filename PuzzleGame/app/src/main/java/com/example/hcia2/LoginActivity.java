package com.example.hcia2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.hcia2.greendao.UserDao;

import java.util.Random;

public class LoginActivity extends AppCompatActivity {
    private EditText phoneEditText;
    private EditText codeEditText;
    private Button getCodeBtn;
    private Button loginBtn;

    private String verifyCode;
    private int countdown = 60;
    private Handler handler = new Handler();
    private Runnable countdownRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initView();
        initListener();
    }

    private void initView() {
        phoneEditText = findViewById(R.id.phoneEditText);
        codeEditText = findViewById(R.id.codeEditText);
        getCodeBtn = findViewById(R.id.getCodeBtn);
        loginBtn = findViewById(R.id.loginBtn);
    }

    private void initListener() {
        getCodeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = phoneEditText.getText().toString().trim();
                if (TextUtils.isEmpty(phoneNumber)) {
                    Toast.makeText(LoginActivity.this, "请输入手机号码", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (phoneNumber.length() != 11) {
                    Toast.makeText(LoginActivity.this, "请输入正确的手机号码", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 模拟发送验证码
                sendVerifyCode(phoneNumber);
            }
        });

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });
    }

    private void sendVerifyCode(String phoneNumber) {
        // 生成6位随机验证码
        verifyCode = String.format("%06d", new Random().nextInt(999999));
        Toast.makeText(LoginActivity.this, "验证码：" + verifyCode, Toast.LENGTH_SHORT).show();

        // 开始倒计时
        startCountdown();
    }

    private void startCountdown() {
        getCodeBtn.setEnabled(false);
        countdown = 60;

        countdownRunnable = new Runnable() {
            @Override
            public void run() {
                if (countdown > 0) {
                    getCodeBtn.setText(countdown + "秒后重发");
                    countdown--;
                    handler.postDelayed(this, 1000);
                } else {
                    getCodeBtn.setEnabled(true);
                    getCodeBtn.setText("获取验证码");
                }
            }
        };

        handler.post(countdownRunnable);
    }

    private void login() {
        String phoneNumber = phoneEditText.getText().toString().trim();
        String inputCode = codeEditText.getText().toString().trim();

        if (TextUtils.isEmpty(phoneNumber)) {
            Toast.makeText(this, "请输入手机号码", Toast.LENGTH_SHORT).show();
            return;
        }
        if (phoneNumber.length() != 11) {
            Toast.makeText(this, "请输入正确的手机号码", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(inputCode)) {
            Toast.makeText(this, "请输入验证码", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!inputCode.equals(verifyCode)) {
            Toast.makeText(this, "验证码错误", Toast.LENGTH_SHORT).show();
            return;
        }

        // 验证码正确，登录成功
        saveUserInfo(phoneNumber);
        Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();

        // 跳转到主界面
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        intent.putExtra("phoneNumber", phoneNumber);
        startActivity(intent);
        finish();
    }

    private void saveUserInfo(String phoneNumber) {
        UserDao userDao = GreenDaoManager.getInstance(this).getUserDao();
        User user = userDao.queryBuilder()
                .where(UserDao.Properties.PhoneNumber.eq(phoneNumber))
                .unique();

        if (user == null) {
            // 新用户，插入数据库
            user = new User();
            user.setPhoneNumber(phoneNumber);
            user.setLastLoginTime(System.currentTimeMillis());
            userDao.insert(user);
        } else {
            // 已有用户，更新最后登录时间
            user.setLastLoginTime(System.currentTimeMillis());
            userDao.update(user);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countdownRunnable != null) {
            handler.removeCallbacks(countdownRunnable);
        }
    }
}