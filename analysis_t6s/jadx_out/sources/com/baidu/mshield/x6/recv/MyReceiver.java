package com.baidu.mshield.x6.recv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.b.a.d;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.a.b;
import com.baidu.mshield.x6.d.i;
import com.baidu.mshield.x6.e.a.c;
import com.baidu.mshield.x6.e.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MyReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f18585a = true;

    public static void a(Context context, Intent intent) {
        if (EngineImpl.isUnload || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (f18585a) {
                f18585a = false;
                return;
            } else {
                c(context, intent);
                return;
            }
        }
        if (action.equals("android.intent.action.SIM_STATE_CHANGED")) {
            d(context, intent);
        } else {
            b(context, intent);
        }
    }

    public static void b(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!EngineImpl.isUnload && intent.getPackage().equals(context.getPackageName())) {
                String action = intent.getAction();
                if (action.equals("com.baidu.mshield.x6.alarm.work.finger")) {
                    try {
                        i.a(context).a(1, false);
                        com.baidu.mshield.b.c.a.a("report static alive for ALARM_WORK_DO_FINGER");
                        com.baidu.mshield.x6.e.a.a(context);
                        return;
                    } catch (Throwable th) {
                        f.a(th);
                        return;
                    }
                }
                if (action.equals("com.baidu.mshield.x6.alarm.work.zid")) {
                    new b(context).d(false);
                    i.a(context).a(1);
                    com.baidu.mshield.b.c.a.a("report static alive for ALARM_WORK_DO_ZID");
                    com.baidu.mshield.x6.e.a.b(context);
                }
            }
        } catch (Throwable th2) {
            f.a(th2);
        }
    }

    public static synchronized void c(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        try {
            if (d.b(context)) {
                if (!new b(context).h() && !i.f18555b) {
                    i.a(context).a(5);
                }
                i.a(context).a(1, false);
            }
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static void d(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            i.a(context).a();
        } catch (Throwable th) {
            f.a(th);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        c.a().a(new a(this, context, intent));
    }
}
