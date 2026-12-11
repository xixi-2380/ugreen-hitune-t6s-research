package com.baidu.mshield.x0.b;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.az;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f18463a;

    public static int a(Context context) {
        try {
            String strA = new com.baidu.mshield.x0.j.a(context).a("plc33");
            if (!TextUtils.isEmpty(strA)) {
                return new JSONObject(strA).optJSONObject("5").optInt(az.aH, 60);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return 60;
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, 134217728));
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void c(Context context) {
        int iK = new com.baidu.mshield.x0.j.a(context).k();
        if (iK == 0) {
            iK = 24;
        }
        a(context, "com.baidu.mshield.x0.detect.app.fr", ((long) iK) * 3600000, 1);
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void a(Context context, long j) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                d.a(th);
            }
            alarmManager.set(1, System.currentTimeMillis() + j, broadcast);
        } catch (Throwable th2) {
            d.a(th2);
        }
    }

    public static void a(Context context, boolean z10) {
        f18463a = z10;
        a(context, new com.baidu.mshield.x0.j.a(context));
        c(context);
        f18463a = false;
    }

    public static void a(Context context, String str, long j, int i3) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j;
            a aVar = new a();
            aVar.f18454a = str;
            aVar.c = jCurrentTimeMillis;
            aVar.f18455b = i3;
            a aVarA = com.baidu.mshield.x0.d.a.a(context).a(str);
            if (aVarA != null) {
                long j2 = aVarA.c;
                long jI = new com.baidu.mshield.x0.j.a(context).i();
                if (!f18463a && j2 >= jI) {
                    aVar.c = j2;
                }
            }
            com.baidu.mshield.x0.d.a.a(context).a(aVar);
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void a(Context context, com.baidu.mshield.x0.j.a aVar) {
        if (aVar == null) {
            aVar = new com.baidu.mshield.x0.j.a(context);
        }
        a(context, "com.baidu.mshield.x0.timer.pp.action", ((long) aVar.a()) * 60000, 0);
    }
}
