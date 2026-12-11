package com.ugreen.aiaudio.platform.android;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f27228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f27229b;
    public final j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f27231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AudioFocusRequest f27232f;

    public f(AudioManager audioManager, AudioAttributes audioAttributes, j jVar, j jVar2) {
        this.f27228a = audioManager;
        this.f27229b = jVar;
        this.c = jVar2;
        e eVar = new e(this, 0);
        this.f27231e = eVar;
        this.f27232f = Build.VERSION.SDK_INT >= 26 ? new AudioFocusRequest.Builder(2).setAudioAttributes(audioAttributes).setOnAudioFocusChangeListener(eVar).build() : null;
    }

    public final G a() {
        Object objM708constructorimpl;
        int iAbandonAudioFocus;
        boolean z10 = this.f27230d;
        kotlin.m mVar = kotlin.m.f33901a;
        if (!z10) {
            return new F(mVar);
        }
        this.f27230d = false;
        try {
            int i3 = Build.VERSION.SDK_INT;
            AudioManager audioManager = this.f27228a;
            if (i3 >= 26) {
                AudioFocusRequest audioFocusRequest = this.f27232f;
                if (audioFocusRequest == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                iAbandonAudioFocus = audioManager.abandonAudioFocusRequest(audioFocusRequest);
            } else {
                iAbandonAudioFocus = audioManager.abandonAudioFocus(this.f27231e);
            }
            objM708constructorimpl = Result.m708constructorimpl(Integer.valueOf(iAbandonAudioFocus));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            ((Number) objM708constructorimpl).intValue();
            return new F(mVar);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to abandon audio focus";
        }
        return new E(new C1456m(message));
    }

    public final G b() {
        int iRequestAudioFocus;
        boolean z10 = this.f27230d;
        kotlin.m mVar = kotlin.m.f33901a;
        if (z10) {
            return new F(mVar);
        }
        int i3 = Build.VERSION.SDK_INT;
        AudioManager audioManager = this.f27228a;
        if (i3 >= 26) {
            AudioFocusRequest audioFocusRequest = this.f27232f;
            if (audioFocusRequest == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            iRequestAudioFocus = audioManager.requestAudioFocus(audioFocusRequest);
        } else {
            iRequestAudioFocus = audioManager.requestAudioFocus(this.f27231e, 3, 2);
        }
        if (iRequestAudioFocus != 1) {
            return new E(new C1456m("Audio focus request was denied"));
        }
        this.f27230d = true;
        return new F(mVar);
    }
}
