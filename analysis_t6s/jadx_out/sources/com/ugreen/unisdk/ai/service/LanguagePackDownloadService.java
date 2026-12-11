package com.ugreen.unisdk.ai.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p055e0.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/unisdk/ai/service/LanguagePackDownloadService;", "Landroid/app/Service;", "<init>", "()V", "A6/a", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguagePackDownloadService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f29875a;

    public final Notification a() {
        j jVar = new j(this, "language_pack_download_channel");
        jVar.f30163e = j.b(getString(R.string.download_service_title));
        jVar.f30164f = j.b(getString(R.string.download_service_text));
        jVar.f30168l.icon = android.R.drawable.stat_sys_download;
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
        Log.i("LangPackDLService", "onCreate");
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Object systemService = getSystemService("notification");
                h.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager notificationManager = (NotificationManager) systemService;
                if (notificationManager.getNotificationChannel("language_pack_download_channel") != null) {
                    return;
                }
                NotificationChannel notificationChannel = new NotificationChannel("language_pack_download_channel", "Language pack download", 2);
                notificationChannel.setDescription("Keeps the language pack download running in the background");
                notificationChannel.setSound(null, null);
                notificationChannel.enableVibration(false);
                notificationChannel.setShowBadge(false);
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Exception e10) {
                boolean z11 = l.f27667a;
                AbstractC1141j.z("createNotificationChannel error: ", e10.getMessage(), "LangPackDLService");
            }
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        boolean z10 = l.f27667a;
        Log.i("LangPackDLService", "onDestroy");
        f29875a = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i10) {
        boolean z10 = l.f27667a;
        Log.i("LangPackDLService", "onStartCommand");
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(1003, a(), 1);
            } else {
                startForeground(1003, a());
            }
            f29875a = true;
            return 1;
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("startForeground error: ", e10.getMessage(), "LangPackDLService");
            f29875a = false;
            stopSelf();
            return 2;
        }
    }
}
