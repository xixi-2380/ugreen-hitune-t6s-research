package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f20777b;
    public final b0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioManager f20778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B6.a f20779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20782h;

    public e0(Context context, Handler handler, b0 b0Var) {
        Context applicationContext = context.getApplicationContext();
        this.f20776a = applicationContext;
        this.f20777b = handler;
        this.c = b0Var;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        AbstractC0166a.j(audioManager);
        this.f20778d = audioManager;
        this.f20780f = 3;
        this.f20781g = b(audioManager, 3);
        int i3 = this.f20780f;
        this.f20782h = C4.G.f575a >= 23 ? audioManager.isStreamMute(i3) : b(audioManager, i3) == 0;
        B6.a aVar = new B6.a(this, 13);
        try {
            applicationContext.registerReceiver(aVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f20779e = aVar;
        } catch (RuntimeException e10) {
            AbstractC0166a.w("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    public static int b(AudioManager audioManager, int i3) {
        try {
            return audioManager.getStreamVolume(i3);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(i3);
            AbstractC0166a.w("StreamVolumeManager", sb2.toString(), e10);
            return audioManager.getStreamMaxVolume(i3);
        }
    }

    public final int a() {
        if (C4.G.f575a >= 28) {
            return this.f20778d.getStreamMinVolume(this.f20780f);
        }
        return 0;
    }

    public final void c(int i3) {
        if (this.f20780f == i3) {
            return;
        }
        this.f20780f = i3;
        d();
        d0 d0Var = this.c.f20738a;
        e0 e0Var = d0Var.f20765n;
        P3.a aVar = new P3.a(e0Var.a(), e0Var.f20778d.getStreamMaxVolume(e0Var.f20780f));
        if (aVar.equals(d0Var.f20756C)) {
            return;
        }
        d0Var.f20756C = aVar;
        Iterator it = d0Var.j.iterator();
        while (it.hasNext()) {
            ((T) it.next()).getClass();
        }
    }

    public final void d() {
        boolean zIsStreamMute;
        int i3 = this.f20780f;
        AudioManager audioManager = this.f20778d;
        int iB = b(audioManager, i3);
        int i10 = this.f20780f;
        if (C4.G.f575a >= 23) {
            zIsStreamMute = audioManager.isStreamMute(i10);
        } else {
            zIsStreamMute = b(audioManager, i10) == 0;
        }
        if (this.f20781g == iB && this.f20782h == zIsStreamMute) {
            return;
        }
        this.f20781g = iB;
        this.f20782h = zIsStreamMute;
        Iterator it = this.c.f20738a.j.iterator();
        while (it.hasNext()) {
            ((T) it.next()).getClass();
        }
    }
}
