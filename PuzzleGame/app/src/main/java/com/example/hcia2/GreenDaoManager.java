package com.example.hcia2;

import android.content.Context;

import com.example.hcia2.greendao.DaoMaster;
import com.example.hcia2.greendao.DaoSession;
import com.example.hcia2.greendao.GameHistoryDao;
import com.example.hcia2.greendao.UserDao;

import org.greenrobot.greendao.database.Database;

public class GreenDaoManager {
    private static final String DB_NAME = "puzzle_game.db";
    private static volatile GreenDaoManager instance;
    private DaoSession daoSession;

    private GreenDaoManager(Context context) {
        // 创建数据库
        DaoMaster.DevOpenHelper helper = new DaoMaster.DevOpenHelper(context, DB_NAME);
        // 获取可写数据库
        Database db = helper.getWritableDb();
        // 获取DaoSession
        daoSession = new DaoMaster(db).newSession();
    }

    public static GreenDaoManager getInstance(Context context) {
        if (instance == null) {
            synchronized (GreenDaoManager.class) {
                if (instance == null) {
                    instance = new GreenDaoManager(context);
                }
            }
        }
        return instance;
    }

    public UserDao getUserDao() {
        return daoSession.getUserDao();
    }

    public GameHistoryDao getGameHistoryDao() {
        return daoSession.getGameHistoryDao();
    }

    public DaoSession getDaoSession() {
        return daoSession;
    }
}