package uk.family.ytredirect;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/** Opens SmartTube straight away, then closes. Shows nothing itself. */
public class RedirectActivity extends Activity {
    private static final String[] TARGETS = {"org.smarttube.stable", "org.smarttube.beta"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.i("YTREDIRECT", "started by " + getIntent());
        PackageManager pm = getPackageManager();
        for (String pkg : TARGETS) {
            Intent i = pm.getLeanbackLaunchIntentForPackage(pkg);
            if (i == null) i = pm.getLaunchIntentForPackage(pkg);
            if (i == null) continue;
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try {
                startActivity(i);
                Log.i("YTREDIRECT", "opened " + pkg);
                break;
            } catch (Exception e) {
                Log.w("YTREDIRECT", "could not open " + pkg, e);
            }
        }
        finish();
    }
}
