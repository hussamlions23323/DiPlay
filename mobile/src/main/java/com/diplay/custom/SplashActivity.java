package com.diplay.custom;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class SplashActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView splashBg = findViewById(R.id.splash_bg);
        LinearLayout welcomeContainer = findViewById(R.id.welcome_container);

        // حركة ظهور ناعمة للخلفية (الباثفندر في صحراء دبي)
        splashBg.animate()
                .alpha(1f)
                .setDuration(1000)
                .start();

        // حركة ظهور وتكبير للنص الترحيبي
        welcomeContainer.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(1200)
                .setStartDelay(300)
                .start();

        // الانتقال للواجهة الرئيسية بعد 3 ثوانٍ
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // ملاحظة: سنضع هنا اسم الـ Activity الرئيسية بعد ما نراجع ملف AndroidManifest.xml
            // startActivity(new Intent(SplashActivity.this, MainActivity.class));
            // finish();
        }, 3000);
    }
}
