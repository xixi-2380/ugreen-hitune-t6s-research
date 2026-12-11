package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.exoplayer2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1134c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f20739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1133b f20740b;
    public b0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f20742e = 1.0f;

    public C1134c(Context context, Handler handler, b0 b0Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f20739a = audioManager;
        this.c = b0Var;
        this.f20740b = new C1133b(this, handler);
        this.f20741d = 0;
    }

    public final void a() {
        if (this.f20741d == 0) {
            return;
        }
        if (C4.G.f575a < 26) {
            this.f20739a.abandonAudioFocus(this.f20740b);
        }
        b(0);
    }

    public final void b(int i3) {
        if (this.f20741d == i3) {
            return;
        }
        this.f20741d = i3;
        float f10 = i3 == 3 ? 0.2f : 1.0f;
        if (this.f20742e == f10) {
            return;
        }
        this.f20742e = f10;
        b0 b0Var = this.c;
        if (b0Var != null) {
            d0 d0Var = b0Var.f20738a;
            d0Var.H1(1, 2, Float.valueOf(d0Var.x * d0Var.f20764m.f20742e));
        }
    }

    public final int c(int i3, boolean z10) {
        a();
        return z10 ? 1 : -1;
    }
}
