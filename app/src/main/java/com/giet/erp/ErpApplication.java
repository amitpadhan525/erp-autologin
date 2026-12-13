package com.giet.erp;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;

/**
 * Application entry point.
 *
 * <p>The forced dark-mode test build ({@code -PforceDark=true}) switches AppCompat to night
 * mode before any activity is created, so the app always uses the {@code values-night}
 * resources regardless of the device's system theme. Normal builds keep following the
 * system setting.</p>
 */
public class ErpApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        if (BuildConfig.FORCE_DARK_MODE) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }
    }
}
