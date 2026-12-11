package com.baidu.xclient.gdid.d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.e.d;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f19212a = 60000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f19213b = 3600000;
    public static long c = 86400000;

    public static void a(Context context, long j) {
        if (j <= 0) {
            return;
        }
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent(b.f19214a);
            intent.setPackage(com.baidu.xclient.gdid.c.a().a(context));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 134217728);
            alarmManager.cancel(broadcast);
            alarmManager.set(1, System.currentTimeMillis() + j, broadcast);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
