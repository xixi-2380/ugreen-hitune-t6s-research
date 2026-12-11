package com.ugreen.aiaudio.platform.android;

import android.media.AudioTrack;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f27245b;

    public /* synthetic */ j(k kVar, int i3) {
        this.f27244a = i3;
        this.f27245b = kVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f27244a) {
            case 0:
                k kVar = this.f27245b;
                kotlin.m mVar = kotlin.m.f33901a;
                try {
                    AudioTrack audioTrack = kVar.f27251g;
                    if (kVar.f27253i.get() && audioTrack != null && audioTrack.getPlayState() == 3) {
                        audioTrack.pause();
                        kVar.j.set(true);
                    }
                    Result.m708constructorimpl(mVar);
                    break;
                } catch (Throwable th) {
                    Result.m708constructorimpl(kotlin.f.a(th));
                }
                return mVar;
            default:
                k kVar2 = this.f27245b;
                kotlin.m mVar2 = kotlin.m.f33901a;
                try {
                    AudioTrack audioTrack2 = kVar2.f27251g;
                    if (!kVar2.f27252h.get() && kVar2.f27253i.get() && audioTrack2 != null && kVar2.j.compareAndSet(true, false)) {
                        audioTrack2.play();
                    }
                    Result.m708constructorimpl(mVar2);
                    break;
                } catch (Throwable th2) {
                    Result.m708constructorimpl(kotlin.f.a(th2));
                }
                return mVar2;
        }
    }
}
