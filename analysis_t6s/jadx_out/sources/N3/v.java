package N3;

import android.media.AudioTrack;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f3657a = new Handler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f3658b = new u(this);
    public final /* synthetic */ w c;

    public v(w wVar) {
        this.c = wVar;
    }

    public final void a(AudioTrack audioTrack) {
        audioTrack.unregisterStreamEventCallback(this.f3658b);
        this.f3657a.removeCallbacksAndMessages(null);
    }
}
