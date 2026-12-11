package com.ugreen.unisdk.ai.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.h;
import p055e0.j;
import p117ia.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/unisdk/ai/service/AiAudioRecordService;", "Landroid/app/Service;", "<init>", "()V", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AiAudioRecordService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f29874a = new Object();

    public final Notification a() {
        j jVar = new j(this, "ai_recorder_channel");
        jVar.f30163e = j.b(getString(R.string.ai_recorder_notification_title));
        jVar.f30164f = j.b(getString(R.string.ai_recorder_notification_text));
        jVar.f30168l.icon = android.R.drawable.ic_btn_speak_now;
        jVar.f30165g = -1;
        jVar.c();
        Notification notificationA = jVar.a();
        h.f(notificationA, "build(...)");
        return notificationA;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        boolean z10 = l.f27667a;
        Log.i("AiAudioRecordService", "onCreate");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Object systemService = getSystemService("notification");
                h.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationChannel notificationChannel = new NotificationChannel("ai_recorder_channel", getString(R.string.ai_recorder_channel_name), 2);
                notificationChannel.setDescription(getString(R.string.ai_recorder_channel_desc));
                notificationChannel.setSound(null, null);
                notificationChannel.enableVibration(false);
                notificationChannel.setShowBadge(false);
                ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
            } catch (Exception e10) {
                boolean z11 = l.f27667a;
                Log.e("AiAudioRecordService", "createNotificationChannel error: ".concat(d.d(e10)));
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        boolean z10 = l.f27667a;
        Log.i("AiAudioRecordService", "onDestroy");
        synchronized (f29874a) {
        }
        synchronized (a.f31138a) {
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i10) {
        boolean z10 = l.f27667a;
        Log.i("AiAudioRecordService", "onStartCommand");
        try {
            Notification notificationA = a();
            if (Build.VERSION.SDK_INT >= 30) {
                startForeground(1002, notificationA, 128);
            } else {
                startForeground(1002, notificationA);
            }
            synchronized (f29874a) {
            }
            return 1;
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            Log.e("AiAudioRecordService", "startForeground error: ".concat(d.d(e10)));
            synchronized (f29874a) {
                stopSelf(i10);
                return 2;
            }
        }
    }
}
