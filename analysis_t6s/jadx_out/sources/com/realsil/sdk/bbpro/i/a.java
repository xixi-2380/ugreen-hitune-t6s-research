package com.realsil.sdk.bbpro.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f25525b;
    public String c;

    public a(Context context, String str) {
        this.f25524a = context;
        this.c = str;
        this.f25525b = context.getSharedPreferences(str, 0);
    }

    public final SharedPreferences.Editor a() {
        return b().edit();
    }

    public SharedPreferences b() {
        if (this.f25525b == null) {
            if (p078fc.b.I(this.c)) {
                this.f25525b = PreferenceManager.getDefaultSharedPreferences(this.f25524a);
            } else {
                this.f25525b = this.f25524a.getSharedPreferences(this.c, 0);
            }
        }
        return this.f25525b;
    }

    public String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f25525b;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    public void b(String str, String str2) {
        if (p078fc.b.I(str)) {
            return;
        }
        SharedPreferences.Editor editorA = a();
        editorA.putString(str, str2);
        editorA.commit();
    }
}
