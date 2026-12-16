package com.msa.tankassault;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final String SETTINGS = "tank_assault_settings";
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        applySavedBrightness();
        applyImmersiveMode();

        webView = new WebView(this);
        webView.setBackgroundColor(0xFF101A17);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (url != null && url.contains("/game.html")) {
                    applyPersianBattleText(view);
                } else if (url != null && url.contains("/index.html")) {
                    applyPersianMenuText(view);
                }
            }
        });

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);

        webView.addJavascriptInterface(new TankNativeBridge(), "TankNative");
        setContentView(webView);
        if (savedInstanceState == null) {
            webView.loadUrl("file:///android_asset/index.html");
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    private void applyPersianBattleText(WebView view) {
        String script = "(function(){"
            + "var id=Math.max(1,Math.min(10,parseInt(new URLSearchParams(location.search).get('mission')||'1',10)||1));"
            + "var titles=['میدان تمرین','حمله به پایگاه مرزی','نبرد زرهی','دژ بیابانی','فرماندهی جنگل','گذرگاه کوهستانی','جبهه یخ‌زده','محاصره شهری','نفوذ آتشفشانی','یورش شبانه'];"
            + "var shortText=["
            + "'مأموریت ۰۱: تانک خود و چهار خودروی پشتیبانی را هدایت کنید. چهار ساختمان پایگاه را نابود کنید و شش تانک دشمن را از کار بیندازید.',"
            + "'مأموریت ۰۲: به پایگاه مرزی یورش ببرید. چهار سازه مستحکم و شش تانک تقویت‌شده دشمن را نابود کنید.',"
            + "'مأموریت ۰۳: شش موضع مستحکم را نابود کنید و هشت تانک سنگین دشمن را از کار بیندازید. مراقب آتش سنگین دشمن باشید.',"
            + "'مأموریت ۰۴: از میدان بیابانی عبور کنید، شش سازه دفاعی را نابود کنید و هشت مدافع دشمن را شکست دهید.',"
            + "'مأموریت ۰۵: از جنگل انبوه عبور کنید، شش موضع استتارشده را پاکسازی کنید و هشت تانک دشمن را از کار بیندازید.',"
            + "'مأموریت ۰۶: از گذرگاه کوهستانی عبور کنید، شش موضع صخره‌ای را نابود کنید و هشت مدافع را شکست دهید.',"
            + "'مأموریت ۰۷: از جبهه برفی عبور کنید، شش موضع مستحکم یخی را نابود کنید و هشت مدافع دشمن را شکست دهید.',"
            + "'مأموریت ۰۸: در خیابان‌های شهر ویران پیشروی کنید، شش موضع دفاعی را نابود کنید و هشت مدافع را شکست دهید.',"
            + "'مأموریت ۰۹: از میدان خاکستر و گدازه عبور کنید، شش موضع مستحکم را نابود کنید و نه تانک دشمن را از کار بیندازید.',"
            + "'مأموریت ۱۰: در بندر صنعتی شبانه پیشروی کنید، شش موضع مستحکم را نابود کنید و ده مدافع دشمن را شکست دهید.'"
            + "];"
            + "var longText=["
            + "'فرماندهی تانک خود و چهار خودروی پشتیبانی را بر عهده بگیرید. ساختمان‌های پایگاه دشمن قابل تخریب هستند. پایگاه را نابود کنید و تانک‌های ازکارافتاده دشمن را به تصرف درآورید.',"
            + "'دشمن مواضع مرزی خود را تقویت کرده است. با زره مقاوم‌تر و آتش سریع‌تر روبه‌رو می‌شوید. چهار سازه پایگاه و تمام تانک‌های مدافع را نابود کنید.',"
            + "'تانک‌های سنگین دشمن خط دفاعی مستحکمی تشکیل داده‌اند. هر شش موضع و هشت تانک زرهی را نابود کنید. انتظار آتش متقابل سریع و سنگین را داشته باشید.',"
            + "'از میدان آفتاب‌سوخته عبور کنید، شش سازه مستحکم بیابانی را نابود کنید و هشت مدافع را از کار بیندازید. از صخره‌ها برای پناه گرفتن استفاده کنید.',"
            + "'قرارگاه فرماندهی دشمن در جنگلی انبوه و میان دفاع‌های استتارشده پنهان شده است. شش موضع را پاکسازی کنید و هشت مدافع را از کار بیندازید.',"
            + "'میان خط‌الرأس‌های سنگی پیشروی کنید، شش موضع کوهستانی را نابود کنید و هشت مدافع را شکست دهید. از صخره‌ها برای پوشش استفاده کنید.',"
            + "'دشمن گذرگاه کوهستانی یخ‌زده را مستحکم کرده است. شش موضع دفاعی یخی را نابود کنید و هشت مدافع را از کار بیندازید.',"
            + "'در خیابان‌های ویران شهر پیشروی کنید و از ساختمان‌های متروکه برای پناه گرفتن استفاده کنید. شش موضع مستحکم و هشت مدافع را نابود کنید.',"
            + "'از میان خاکستر آتشفشانی سیاه، صخره‌های بازالتی و مسیرهای گدازه عبور کنید. شش موضع مستحکم و نه مدافع را نابود کنید.',"
            + "'در بندر صنعتی زیر نور ماه پیشروی کنید. میان کانتینرها و جرثقیل‌ها پناه بگیرید، شش موضع مستحکم را نابود کنید و ده مدافع را شکست دهید.'"
            + "];"
            + "var title=document.getElementById('dialog-title');if(title)title.textContent=titles[id-1];"
            + "var mission=document.getElementById('mission');if(mission)mission.textContent=shortText[id-1];"
            + "var copy=document.getElementById('dialog-copy');if(copy)copy.textContent=longText[id-1];"
            + "var stage=document.getElementById('stage');if(stage)stage.textContent=new Intl.NumberFormat('fa-IR').format(id);"
            + "})();";
        view.evaluateJavascript(script, null);
    }

    private void applyPersianMenuText(WebView view) {
        String script = "(function(){"
            + "var footer=document.querySelector('footer');if(footer)footer.textContent='پروژه مستقل بازی اندرویدی مانی تانک سوار؛ پیشرفت کمپین و ارتقاهای تعمیرگاه روی همین دستگاه ذخیره می‌شوند.';"
            + "function fix(){['armor','cannon','engine'].forEach(function(k){var b=document.getElementById('kit-'+k+'-buy');if(b&&b.textContent.indexOf('INSTALL')===0){b.textContent='نصب · '+b.textContent.replace(/[^0-9]/g,'')+' سکه';}});}"
            + "fix();var root=document.getElementById('garage');if(root)new MutationObserver(fix).observe(root,{childList:true,subtree:true,characterData:true});"
            + "})();";
        view.evaluateJavascript(script, null);
    }

    private final class TankNativeBridge {
        @JavascriptInterface
        public void showMenu() {
            runOnUiThread(() -> showGameMenu());
        }
    }

    private void showGameMenu() {
        final String[] items = {"تنظیمات", "راهنمای بازی", "درباره سازنده", "صفحه بازی در مایکت", "ثبت نظر در مایکت"};
        new AlertDialog.Builder(this)
            .setTitle("مانی تانک سوار")
            .setItems(items, (dialog, which) -> {
                if (which == 0) showSettings();
                else if (which == 1) showHelp();
                else if (which == 2) showAbout();
                else if (which == 3) openMyketPage();
                else openMyketComment();
            })
            .setNegativeButton("بستن", null)
            .show();
    }

    private void showSettings() {
        int current = getSharedPreferences(SETTINGS, MODE_PRIVATE).getInt("brightness", 85);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(48, 24, 48, 8);
        TextView label = new TextView(this);
        label.setText("روشنایی صفحه");
        layout.addView(label);
        SeekBar slider = new SeekBar(this);
        slider.setMax(80);
        slider.setProgress(Math.max(0, Math.min(80, current - 20)));
        layout.addView(slider);
        TextView value = new TextView(this);
        value.setText(current + "٪");
        layout.addView(value);
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int percent = progress + 20;
                value.setText(percent + "٪");
                setBrightness(percent);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) { }
            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });
        new AlertDialog.Builder(this)
            .setTitle("تنظیمات بازی")
            .setView(layout)
            .setPositiveButton("ذخیره", (dialog, which) -> {
                int percent = slider.getProgress() + 20;
                getSharedPreferences(SETTINGS, MODE_PRIVATE).edit().putInt("brightness", percent).apply();
                setBrightness(percent);
            })
            .setNegativeButton("انصراف", null)
            .show();
    }

    private void setBrightness(int percent) {
        WindowManager.LayoutParams params = getWindow().getAttributes();
        params.screenBrightness = Math.max(0.2f, Math.min(1.0f, percent / 100.0f));
        getWindow().setAttributes(params);
    }

    private void applySavedBrightness() {
        int percent = getSharedPreferences(SETTINGS, MODE_PRIVATE).getInt("brightness", 85);
        setBrightness(percent);
    }

    private void showHelp() {
        new AlertDialog.Builder(this)
            .setTitle("راهنمای بازی")
            .setMessage("با کنترل‌های روی صفحه تانک را حرکت دهید و شلیک کنید. پایگاه‌ها و تانک‌های دشمن را نابود کنید، سکه بگیرید و از گاراژ برای ارتقای زره، توپ و موتور استفاده کنید. پیشرفت مراحل روی همین دستگاه ذخیره می‌شود.")
            .setPositiveButton("متوجه شدم", null)
            .show();
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
            .setTitle("درباره سازنده و عرضه‌کننده")
            .setMessage("مانی تانک سوار\nاستودیو: MSA Game Studio\nطراح و توسعه‌دهنده: میلاد صیادی اصل\nویرایش و عرضه: MSA Game Studio\nمنبع و مالک پروژه: MSA Game Studio\nنسخه ۰٫۱٫۳")
            .setPositiveButton("بستن", null)
            .show();
    }

    private void openMyketPage() {
        openMyketUri("myket://details?id=" + getPackageName());
    }

    private void openMyketComment() {
        openMyketUri("myket://comment?id=" + getPackageName());
    }

    private void openMyketUri(String uri) {
        Intent myketIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
        myketIntent.setPackage("ir.mservices.market");
        try {
            if (myketIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(myketIntent);
                return;
            }
        } catch (Exception ignored) {
            // Continue to the official web fallback below.
        }

        try {
            Intent webIntent = new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://myket.ir/app/" + getPackageName()));
            startActivity(webIntent);
        } catch (Exception unavailable) {
            Toast.makeText(this, "امکان باز کردن صفحه مایکت وجود ندارد.", Toast.LENGTH_SHORT).show();
        }
    }

    private void applyImmersiveMode() {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_FULLSCREEN
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) applyImmersiveMode();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        if (webView != null) webView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.loadUrl("about:blank");
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
