package com.ugreen.aiaudio.platform.android;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.ugreen.aiaudio.contract.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N.a f27282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioFocusRequest f27283b;

    public y(N.a aVar, AudioFocusRequest audioFocusRequest) {
        this.f27282a = aVar;
        this.f27283b = audioFocusRequest;
    }

    public static int b(N.a aVar, AudioFocusRequest audioFocusRequest) {
        return ((AudioManager) aVar.f3506a).abandonAudioFocusRequest(audioFocusRequest);
    }

    @Override // com.ugreen.aiaudio.platform.android.z
    public final G a() {
        AudioFocusRequest audioFocusRequest = this.f27283b;
        N.a aVar = this.f27282a;
        return N.a.a(aVar, new Y5.f(3, aVar, audioFocusRequest));
    }
}
