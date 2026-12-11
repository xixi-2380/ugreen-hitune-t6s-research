package com.ugreen.aiaudio.platform.android;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/aiaudio/platform/android/AiAudioForegroundService;", "Landroid/app/Service;", "<init>", "()V", "e3/a", "ai-platform-android_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AiAudioForegroundService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f27205a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final CopyOnWriteArraySet f27206b = new CopyOnWriteArraySet();
    public static volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f27207d;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        Object systemService = getSystemService("notification");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel("ai_audio_capture", "AI audio recording", 2);
        notificationChannel.setDescription("Keeps AI audio capture active");
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        synchronized (f27205a) {
            c = false;
            f27207d = false;
        }
        Iterator it = f27206b.iterator();
        while (it.hasNext()) {
            ((p051dc.a) it.next()).invoke();
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i10) {
        String stringExtra;
        Object objM708constructorimpl;
        String str;
        Object objM708constructorimpl2;
        int i11;
        Object obj = 2;
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("ai_audio_keep_alive_type");
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
        } else {
            stringExtra = null;
        }
        if (stringExtra == null) {
            stringExtra = "";
        }
        objM708constructorimpl = Result.m708constructorimpl(AiRecordingKeepAliveType.valueOf(stringExtra));
        AiRecordingKeepAliveType aiRecordingKeepAliveType = AiRecordingKeepAliveType.MICROPHONE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = aiRecordingKeepAliveType;
        }
        AiRecordingKeepAliveType aiRecordingKeepAliveType2 = (AiRecordingKeepAliveType) objM708constructorimpl;
        p055e0.j jVar = new p055e0.j(this, "ai_audio_capture");
        jVar.f30163e = p055e0.j.b("AI audio recording");
        int i12 = AbstractC1480a.f27210a[aiRecordingKeepAliveType2.ordinal()];
        if (i12 == 1) {
            str = "Microphone capture is active";
        } else if (i12 == 2) {
            str = "Connected audio device is active";
        } else {
            if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Connected microphone capture is active";
        }
        jVar.f30164f = p055e0.j.b(str);
        jVar.f30168l.icon = R.drawable.ic_btn_speak_now;
        jVar.f30165g = -1;
        jVar.c();
        Notification notificationA = jVar.a();
        kotlin.jvm.internal.h.f(notificationA, "build(...)");
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                int i13 = i.f27243a[aiRecordingKeepAliveType2.ordinal()];
                if (i13 == 1) {
                    i11 = 128;
                } else if (i13 == 2) {
                    i11 = 16;
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i11 = 144;
                }
                startForeground(1012, notificationA, i11);
            } else {
                startForeground(1012, notificationA);
            }
            synchronized (f27205a) {
                c = false;
                f27207d = true;
            }
            objM708constructorimpl2 = Result.m708constructorimpl(obj);
        } catch (Throwable th2) {
            objM708constructorimpl2 = Result.m708constructorimpl(kotlin.f.a(th2));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl2);
        if (thM711exceptionOrNullimpl == null) {
            obj = objM708constructorimpl2;
        } else {
            Log.e("AiAudioForeground", "code=AI_AUDIO_FGS_REJECTED,type=" + aiRecordingKeepAliveType2 + ",error=" + thM711exceptionOrNullimpl.getClass().getSimpleName());
            synchronized (f27205a) {
                c = false;
                f27207d = false;
            }
            stopSelf(i10);
        }
        return ((Number) obj).intValue();
    }
}
