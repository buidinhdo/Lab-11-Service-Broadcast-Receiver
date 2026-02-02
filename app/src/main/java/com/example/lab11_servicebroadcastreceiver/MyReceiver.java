package com.example.lab11_servicebroadcastreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {

            boolean isOn = intent.getBooleanExtra("state", false);

            if (isOn) {
                Toast.makeText(
                        context,
                        "Đã bật chế độ máy bay ✈️",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Toast.makeText(
                        context,
                        "Đã tắt chế độ máy bay 📶",
                        Toast.LENGTH_SHORT
                ).show();
            }
        }
    }
}
