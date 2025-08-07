package com.app.tiqtoq.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;

/**
 * Created by Admin on 15-06-2017.
 */

public class QuickActionCustomDialog implements View.OnTouchListener {

    private View triggerView;
    private PopupWindow window;
    protected final WindowManager windowManager;

    public QuickActionCustomDialog(View triggerView, String text, int resourceId) {
        this.triggerView = triggerView;
        window = new PopupWindow(triggerView.getContext());
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        window.setTouchable(true);
        window.setTouchInterceptor(this);
        windowManager = (WindowManager) triggerView.getContext()
                .getSystemService(Context.WINDOW_SERVICE);
        TextView textView = new TextView(triggerView.getContext());
        textView.setBackgroundResource(resourceId);
        textView.setText(text);
        textView.setTextColor(Color.parseColor("#ffffff"));
        textView.setPadding(0, 20, 0, 0);
        window.setContentView(textView);
        window.setWidth(WindowManager.LayoutParams.WRAP_CONTENT);
        window.setHeight(WindowManager.LayoutParams.WRAP_CONTENT);
        window.setTouchable(true);
        window.setFocusable(true);
        window.setOutsideTouchable(true);
    }

    public boolean onTouch(View v, MotionEvent event) {
        if (MotionEvent.ACTION_OUTSIDE == event.getAction()) {
            this.window.dismiss();
            return true;
        }
        return false;
    }

    public void show() {
        int[] location = new int[2];
        triggerView.getLocationOnScreen(location);
        window.showAtLocation(triggerView, Gravity.NO_GRAVITY,
                location[0] + 50, location[1] + (triggerView.getHeight() / 2));
    }

}