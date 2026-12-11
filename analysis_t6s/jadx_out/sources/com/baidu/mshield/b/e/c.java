package com.baidu.mshield.b.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.baidu.sec.privacy.c.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static PackageInfo a(Context context, String str, int i3) {
        try {
            com.baidu.mshield.b.c.a.a("---privacy getPackageInfo---" + System.currentTimeMillis());
            return i.a(context).a(str, i3);
        } catch (PackageManager.NameNotFoundException e10) {
            com.baidu.mshield.b.c.a.a(e10);
            return null;
        }
    }
}
