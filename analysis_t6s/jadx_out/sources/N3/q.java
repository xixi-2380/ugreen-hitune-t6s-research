package N3;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioTrack f3642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f3643b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, AudioTrack audioTrack) {
        super("ExoPlayer:AudioTrackReleaseThread");
        this.f3643b = wVar;
        this.f3642a = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        w wVar = this.f3643b;
        AudioTrack audioTrack = this.f3642a;
        try {
            audioTrack.flush();
            audioTrack.release();
        } finally {
            wVar.f3689h.open();
        }
    }
}
