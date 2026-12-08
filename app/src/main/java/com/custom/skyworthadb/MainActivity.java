package com.custom.skyworthadb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    private void sendSysCtlBroadcast(String action) {
        Intent intent = new Intent(action);
        intent.setPackage("com.skyworth.sysctl.provider");
        intent.putExtra("status", "true");
        sendBroadcast(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sendSysCtlBroadcast("com.skyworth.sysctl.action.ENABLE_ADB");
        sendSysCtlBroadcast("com.skyworth.sysctl.action.ENABLE_CLEARDATA_UNINSTALL");
        sendSysCtlBroadcast("com.skyworth.sysctl.action.ENABLE_FORCESTOP");

        Toast.makeText(this, "Skyworth ADB & App Controls Enabled (String true)!", Toast.LENGTH_LONG).show();
        finish();
    }
}
