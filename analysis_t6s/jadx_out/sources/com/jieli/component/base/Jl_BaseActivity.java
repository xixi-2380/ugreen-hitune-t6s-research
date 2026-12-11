package com.jieli.component.base;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import com.jieli.component.Logcat;
import p107i.AbstractActivityC1757j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Jl_BaseActivity extends AbstractActivityC1757j {
    public String TAG = getClass().getSimpleName();
    private CustomBackPress mCustomBackPress;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface CustomBackPress {
        boolean onBack();
    }

    public void changeFragment(int i3, H h10, String str) {
        if (h10 == null || isFinishing()) {
            return;
        }
        changeFragment(i3, getSupportFragmentManager().D(i3), h10, str);
    }

    public CustomBackPress getCustomBackPress() {
        return this.mCustomBackPress;
    }

    public void onBack(View view) {
        onBackPressed();
    }

    @Override // androidx.activity.o, android.app.Activity
    public void onBackPressed() {
        CustomBackPress customBackPress = this.mCustomBackPress;
        if (customBackPress == null || !customBackPress.onBack()) {
            setResult(-1);
            finish();
        }
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logcat.i(this.TAG, "---------------------------onCreate----------------  ");
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public void onDestroy() {
        Logcat.i(this.TAG, "---------------------------onDestroy----------------  ");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public void onResume() {
        Logcat.i(this.TAG, "---------------------------onResume----------------  ");
        super.onResume();
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public void onStart() throws IllegalAccessException {
        Logcat.i(this.TAG, "---------------------------onStart----------------  ");
        super.onStart();
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public void onStop() {
        Logcat.i(this.TAG, "---------------------------onStop----------------  ");
        super.onStop();
    }

    public void setCustomBackPress(CustomBackPress customBackPress) {
        this.mCustomBackPress = customBackPress;
    }

    public void changeFragment(int i3, H h10, H h11, String str) {
        if (h11 == null || isFinishing()) {
            return;
        }
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0903a c0903a = new C0903a(supportFragmentManager);
        if (!h11.isAdded()) {
            if (!TextUtils.isEmpty(str)) {
                c0903a.d(i3, h11, str, 1);
            } else {
                c0903a.d(i3, h11, null, 1);
            }
        }
        if (h10 != null) {
            c0903a.n(h10);
        }
        c0903a.c(null);
        c0903a.q(h11);
        c0903a.j(true, true);
    }

    public void changeFragment(int i3, H h10) {
        changeFragment(i3, h10, null);
    }
}
