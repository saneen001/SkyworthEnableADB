package com.custom.skyworthadb;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    private void sendAllVariants(String action, String specificKey) {
        // Variant 1: Boolean extras
        Intent i1 = new Intent(action);
        i1.setPackage("com.skyworth.sysctl.provider");
        i1.putExtra("status", true);
        i1.putExtra(specificKey, true);
        i1.putExtra("enable", true);
        i1.putExtra("state", true);
        sendBroadcast(i1);

        // Variant 2: Integer extras (1)
        Intent i2 = new Intent(action);
        i2.setPackage("com.skyworth.sysctl.provider");
        i2.putExtra("status", 1);
        i2.putExtra(specificKey, 1);
        i2.putExtra("enable", 1);
        i2.putExtra("state", 1);
        sendBroadcast(i2);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sendAllVariants("com.skyworth.sysctl.action.ENABLE_ADB", "adb_status");
        sendAllVariants("com.skyworth.sysctl.action.ENABLE_CLEARDATA_UNINSTALL", "cleardata_uninstall_status");
        sendAllVariants("com.skyworth.sysctl.action.ENABLE_FORCESTOP", "forcestop_status");

        Toast.makeText(this, "Sent all Skyworth ADB variants!", Toast.LENGTH_LONG).show();
        finish();
    }
}
