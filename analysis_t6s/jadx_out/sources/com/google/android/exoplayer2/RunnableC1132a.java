package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.exoplayer2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC1132a extends BroadcastReceiver implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f20721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f20722b;
    public final /* synthetic */ Z1.p c;

    public RunnableC1132a(Z1.p pVar, Handler handler, b0 b0Var) {
        this.c = pVar;
        this.f20722b = handler;
        this.f20721a = b0Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f20722b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.f6472b) {
            this.f20721a.f20738a.K1(-1, 3, false);
        }
    }
}
