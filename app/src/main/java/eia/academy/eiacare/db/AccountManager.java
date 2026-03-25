package eia.academy.eiacare.db;

import android.content.Context;
import android.content.SharedPreferences;

public class AccountManager {

    private static AccountManager instance;
    private SharedPreferences prefs;
    private String DB = "DB_care";

    private AccountManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(DB, Context.MODE_PRIVATE);
    }

    public static synchronized AccountManager getInstance(Context context) {
        if (instance == null) {
            instance = new AccountManager(context);
        }
        return instance;
    }




}
