package com.baidu.mshield.x0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x0.b.b;
import com.baidu.mshield.x0.b.d;
import com.quick.qt.analytics.autotrack.r;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ReceiverWork extends BroadcastReceiver {
    public static void a(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        com.baidu.mshield.x0.i.a.a(context, intent);
    }

    public static void b(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload || intent == null || !"com.baidu.mshield.x0.alarm.action".equals(intent.getAction())) {
                return;
            }
            com.baidu.mshield.x0.j.a aVar = new com.baidu.mshield.x0.j.a(context);
            long jA = ((long) b.a(context)) * 60000;
            aVar.c(System.currentTimeMillis() + jA);
            b.a(context, jA);
            List<com.baidu.mshield.x0.b.a> listA = com.baidu.mshield.x0.d.a.a(context).a();
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            for (com.baidu.mshield.x0.b.a aVar2 : listA) {
                com.baidu.mshield.b.c.a.b("rec t:" + d.a(aVar2.c, r.c) + " ac:" + aVar2.f18454a);
                if (jCurrentTimeMillis >= aVar2.c) {
                    com.baidu.mshield.x0.i.a.a(context, aVar2.f18454a);
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.baidu.mshield.x0.b.a.d.a().a(new a(this, context, intent));
    }
}
