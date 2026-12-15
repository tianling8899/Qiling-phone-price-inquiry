package com.maomao.phoneprice;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView web;

    public class DeviceBridge {
        @JavascriptInterface
        public String getDeviceInfo() {
            try {
                JSONObject o = new JSONObject();
                o.put("brand", Build.BRAND == null ? "" : Build.BRAND);
                o.put("manufacturer", Build.MANUFACTURER == null ? "" : Build.MANUFACTURER);
                o.put("model", Build.MODEL == null ? "" : Build.MODEL);
                o.put("android", Build.VERSION.RELEASE == null ? "" : Build.VERSION.RELEASE);
                ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
                ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
                if (am != null) am.getMemoryInfo(mi);
                o.put("ramGB", Math.round(mi.totalMem / 1073741824.0));
                StatFs sf = new StatFs(Environment.getDataDirectory().getPath());
                o.put("storageGB", Math.round(sf.getTotalBytes() / 1073741824.0));
                Intent bat = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
                int level = -1, health = BatteryManager.BATTERY_HEALTH_UNKNOWN;
                if (bat != null) {
                    int l = bat.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                    int sc = bat.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
                    if (l >= 0 && sc > 0) level = Math.round(l * 100f / sc);
                    health = bat.getIntExtra(BatteryManager.EXTRA_HEALTH, BatteryManager.BATTERY_HEALTH_UNKNOWN);
                }
                o.put("batteryLevel", level);
                o.put("batteryHealth", health == BatteryManager.BATTERY_HEALTH_GOOD ? "良好"
                    : health == BatteryManager.BATTERY_HEALTH_DEAD ? "损坏"
                    : health == BatteryManager.BATTERY_HEALTH_OVERHEAT ? "过热"
                    : health == BatteryManager.BATTERY_HEALTH_COLD ? "低温" : "未知");
                return o.toString();
            } catch (Exception e) {
                return "{}";
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        web.addJavascriptInterface(new DeviceBridge(), "AndroidDevice");
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (url.startsWith("file://")) return false;
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (Exception ignored) {
                }
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (web != null && web.canGoBack()) {
            web.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
