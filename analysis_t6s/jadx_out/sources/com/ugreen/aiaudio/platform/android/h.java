package com.ugreen.aiaudio.platform.android;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.ugreen.aiaudio.contract.AiRecordingKeepAliveType;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27235a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f27239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f27240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f27241h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f27236b = new AtomicBoolean(false);
    public final AtomicReference c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f27237d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f27238e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final S8.a f27242i = new S8.a(this, 4);

    public h(Context context) {
        this.f27235a = context.getApplicationContext();
    }

    public final G a(AiRecordingKeepAliveType aiRecordingKeepAliveType) {
        Object objM708constructorimpl;
        try {
            Context context = this.f27235a;
            Intent intentPutExtra = new Intent(this.f27235a, (Class<?>) AiAudioForegroundService.class).putExtra("ai_audio_keep_alive_type", aiRecordingKeepAliveType.name());
            if (Build.VERSION.SDK_INT >= 26) {
                A6.a.m(context, intentPutExtra);
            } else {
                context.startService(intentPutExtra);
            }
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new F(kotlin.m.f33901a);
        }
        synchronized (AiAudioForegroundService.f27205a) {
            AiAudioForegroundService.c = false;
            AiAudioForegroundService.f27207d = false;
        }
        this.f27236b.set(false);
        this.c.set(null);
        synchronized (this.f27237d) {
            this.f27241h = false;
        }
        S8.a listener = this.f27242i;
        kotlin.jvm.internal.h.g(listener, "listener");
        AiAudioForegroundService.f27206b.remove(listener);
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to start audio foreground service";
        }
        return new E(new C1456m(message));
    }

    public final G b(AiRecordingKeepAliveType type) {
        Set setS;
        kotlin.jvm.internal.h.g(type, "type");
        int i3 = Build.VERSION.SDK_INT;
        int i10 = i.f27243a[type.ordinal()];
        if (i10 == 1) {
            setS = ve.a.S("android.permission.RECORD_AUDIO");
        } else if (i10 == 2) {
            SetBuilder setBuilder = new SetBuilder();
            if (i3 >= 31) {
                setBuilder.add("android.permission.BLUETOOTH_CONNECT");
            }
            setS = setBuilder.build();
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            SetBuilder setBuilder2 = new SetBuilder();
            setBuilder2.add("android.permission.RECORD_AUDIO");
            if (i3 >= 31) {
                setBuilder2.add("android.permission.BLUETOOTH_CONNECT");
            }
            setS = setBuilder2.build();
        }
        Set set = setS;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (T4.c.a(this.f27235a, (String) it.next()) != 0) {
                    return new E(new C1456m("Foreground keep-alive permission is unavailable"));
                }
            }
        }
        if (!this.f27236b.compareAndSet(false, true)) {
            return this.c.get() == type ? new F(kotlin.m.f33901a) : new E(new com.ugreen.aiaudio.contract.r("Foreground keep-alive type cannot change while active"));
        }
        this.c.set(type);
        synchronized (this.f27237d) {
            try {
                this.f27241h = true;
                this.f27240g++;
                Runnable runnable = this.f27239f;
                if (runnable != null) {
                    this.f27238e.removeCallbacks(runnable);
                }
                this.f27239f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object obj = AiAudioForegroundService.f27205a;
        S8.a listener = this.f27242i;
        kotlin.jvm.internal.h.g(listener, "listener");
        AiAudioForegroundService.f27206b.add(listener);
        return !p058e3.a.t() ? new F(kotlin.m.f33901a) : a(type);
    }

    public final F c() {
        if (!this.f27236b.compareAndSet(true, false)) {
            return new F(kotlin.m.f33901a);
        }
        this.c.set(null);
        synchronized (this.f27237d) {
            try {
                this.f27241h = false;
                long j = this.f27240g + 1;
                this.f27240g = j;
                Runnable runnable = this.f27239f;
                if (runnable != null) {
                    this.f27238e.removeCallbacks(runnable);
                }
                g gVar = new g(this, j, 0);
                this.f27239f = gVar;
                this.f27238e.postDelayed(gVar, 1500L);
            } catch (Throwable th) {
                throw th;
            }
        }
        return new F(kotlin.m.f33901a);
    }

    public final void d(long j) {
        Object objM708constructorimpl;
        synchronized (this.f27237d) {
            if (j != this.f27240g) {
                return;
            }
            this.f27239f = null;
            if (this.f27241h) {
                return;
            }
            Object obj = AiAudioForegroundService.f27205a;
            boolean z10 = AiAudioForegroundService.c || AiAudioForegroundService.f27207d;
            if (z10 && AiAudioForegroundService.c) {
                long j2 = this.f27240g + 1;
                this.f27240g = j2;
                g gVar = new g(this, j2, 1);
                this.f27239f = gVar;
                this.f27238e.postDelayed(gVar, 300L);
                return;
            }
            if (!z10) {
                S8.a listener = this.f27242i;
                kotlin.jvm.internal.h.g(listener, "listener");
                AiAudioForegroundService.f27206b.remove(listener);
                return;
            }
            try {
                objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(this.f27235a.stopService(new Intent(this.f27235a, (Class<?>) AiAudioForegroundService.class))));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                Log.e("AiAudioForegroundKeeper", "stop foreground service failed", thM711exceptionOrNullimpl);
            }
        }
    }
}
