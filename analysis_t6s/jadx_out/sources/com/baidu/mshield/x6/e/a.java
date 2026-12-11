package com.baidu.mshield.x6.e;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                f.a(th);
            }
            int iP = new com.baidu.mshield.x6.a.b(context).p();
            com.baidu.mshield.b.c.a.b("finger alarm interval=" + iP + " Min");
            alarmManager.set(1, (((long) iP) * 60000) + System.currentTimeMillis(), broadcast);
        } catch (Throwable th2) {
            f.a(th2);
        }
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, intent, 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                f.a(th);
            }
            com.baidu.mshield.b.c.a.b("zid alarm interval=" + com.baidu.mshield.x6.d.a.a(context) + " HOUR");
            alarmManager.set(1, (((long) com.baidu.mshield.x6.d.a.a(context)) * 3600000) + System.currentTimeMillis(), broadcast);
        } catch (Throwable th2) {
            f.a(th2);
        }
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public static void c(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, 134217728));
            Intent intent2 = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent2.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 101, intent2, 134217728));
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
    }
}
