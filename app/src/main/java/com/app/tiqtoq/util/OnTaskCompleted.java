package com.app.tiqtoq.util;

import org.json.JSONException;

/**
 * Created by rahul on 01-Jan-17.
 */

public interface OnTaskCompleted {
    void onTaskCompleted(String response, String forwhat) throws JSONException;
}
