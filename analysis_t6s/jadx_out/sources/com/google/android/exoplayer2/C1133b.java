package com.google.android.exoplayer2;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.exoplayer2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1133b implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f20736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1134c f20737b;

    public C1133b(C1134c c1134c, Handler handler) {
        this.f20737b = c1134c;
        this.f20736a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i3) {
        this.f20736a.post(new E5.h(this, i3, 5));
    }
}
