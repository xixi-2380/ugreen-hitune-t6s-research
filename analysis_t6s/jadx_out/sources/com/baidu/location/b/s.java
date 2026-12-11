package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f16375a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s f16376b;
    private SharedPreferences c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SharedPreferences f16377d = null;

    public s() {
        this.c = null;
        try {
            if (com.baidu.location.f.getServiceContext() != null) {
                this.c = com.baidu.location.f.getServiceContext().getSharedPreferences("MapCoreServicePreIA", 0);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            this.c = null;
        }
    }

    public SharedPreferences a(Context context) {
        if (this.f16377d == null && context != null) {
            try {
                this.f16377d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e10) {
                e10.printStackTrace();
                this.f16377d = null;
            }
        }
        return this.f16377d;
    }

    public static s a() {
        s sVar;
        synchronized (f16375a) {
            try {
                if (f16376b == null) {
                    f16376b = new s();
                }
                sVar = f16376b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    public synchronized String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
