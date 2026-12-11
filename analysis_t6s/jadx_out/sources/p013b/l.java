package p013b;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f13767a = {"raw", "raw", "raw", "ogg", "wav", "mp3"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f13768b;

    public l(m mVar) {
        this.f13768b = mVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Looper.prepare();
        this.f13768b.f13770b = new k(this);
        Looper.loop();
    }
}
