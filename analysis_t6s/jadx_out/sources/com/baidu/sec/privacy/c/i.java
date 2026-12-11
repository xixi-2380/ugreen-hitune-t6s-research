package com.baidu.sec.privacy.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile i f19148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f19149b;

    public i(Context context) {
        f19149b = context;
    }

    public static i a(Context context) {
        if (f19148a == null) {
            synchronized (i.class) {
                f19148a = new i(context);
            }
        }
        return f19148a;
    }

    public PackageInfo a(String str, int i3) throws PackageManager.NameNotFoundException {
        try {
            if (com.baidu.sec.privacy.b.a.a(19)) {
                return f19149b.getPackageManager().getPackageInfo(str, i3);
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return null;
        }
    }
}
