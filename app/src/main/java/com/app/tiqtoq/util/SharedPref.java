package com.app.tiqtoq.util;


import android.content.Context;
import android.content.SharedPreferences;

public class SharedPref {

    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;

    private static final String AUTH_KEY = "auth_key";
    private static final String USER_ID_KEY = "user_id_key";
    private static final String USER_ID_NAME_KEY = "user_id_name_key";

    private static SharedPref instance;

    public static SharedPref getPrefsHelper() {
        return instance;
    }

    public SharedPref(Context context) {
        instance = this;
        String prefsFile = context.getPackageName();
        sharedPreferences = context.getSharedPreferences(prefsFile, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void delete(String key) {
        if (sharedPreferences.contains(key)) {
            editor.remove(key).commit();
        }
    }

    public void saveAuth(String auth) {
        editor.putString(AUTH_KEY, auth);
        editor.commit();
    }

    public String getAuth() {
        return sharedPreferences.getString(AUTH_KEY, "");
    }

    public void saveIdName(String name) {
        editor.putString(USER_ID_NAME_KEY, name);
        editor.commit();
    }

    public String getIdName() {
        return sharedPreferences.getString(USER_ID_NAME_KEY, "");
    }

    public void saveUserId(int userId) {
        editor.putInt(USER_ID_KEY, userId);
        editor.commit();
    }

    public int getUserId() {
        return sharedPreferences.getInt(USER_ID_KEY, -1);
    }

    public void savePref(String key, Object value) {
        delete(key);
        if (value instanceof Boolean) {
            editor.putBoolean(key, (Boolean) value);
        } else if (value instanceof Integer) {
            editor.putInt(key, (Integer) value);
        } else if (value instanceof Float) {
            editor.putFloat(key, (Float) value);
        } else if (value instanceof Long) {
            editor.putLong(key, (Long) value);
        } else if (value instanceof String) {
            editor.putString(key, (String) value);
        } else if (value instanceof Enum) {
            editor.putString(key, value.toString());
        } else if (value != null) {
            throw new RuntimeException("Attempting to save non-primitive preference");
        }
        editor.commit();
    }

    @SuppressWarnings("unchecked")
    public <T> T getPref(String key) {
        return (T) sharedPreferences.getAll().get(key);
    }

    @SuppressWarnings("unchecked")
    public <T> T getPref(String key, T defValue) {
        T returnValue = (T) sharedPreferences.getAll().get(key);
        return returnValue == null ? defValue : returnValue;
    }

    public boolean isPrefExists(String key) {
        return sharedPreferences.contains(key);
    }


    public void clearAll() {
        editor.clear();
        editor.apply();
    }

}
