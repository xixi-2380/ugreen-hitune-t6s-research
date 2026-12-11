package com.baidu.sec.privacy.b;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f19130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19131b;

    public c(b bVar, SharedPreferences sharedPreferences, String str) {
        this.f19130a = sharedPreferences;
        this.f19131b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.b(this.f19130a.getString(this.f19131b, ""));
    }
}
