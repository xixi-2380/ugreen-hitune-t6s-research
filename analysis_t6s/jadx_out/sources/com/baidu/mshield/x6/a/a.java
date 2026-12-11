package com.baidu.mshield.x6.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.x6.e.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f18517a;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f18517a = sharedPreferences;
            sharedPreferences.edit();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public String a(String str) {
        return this.f18517a.getString(str, "");
    }
}
