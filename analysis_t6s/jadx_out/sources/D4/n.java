package D4;

import C4.G;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f883e = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f884a = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f885b;
    public Choreographer c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f886d;

    public n() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        int i3 = G.f575a;
        Handler handler = new Handler(looper, this);
        this.f885b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f884a = j;
        Choreographer choreographer = this.c;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i3 = message.what;
        if (i3 == 0) {
            this.c = Choreographer.getInstance();
            return true;
        }
        if (i3 == 1) {
            int i10 = this.f886d + 1;
            this.f886d = i10;
            if (i10 == 1) {
                Choreographer choreographer = this.c;
                choreographer.getClass();
                choreographer.postFrameCallback(this);
            }
            return true;
        }
        if (i3 != 2) {
            return false;
        }
        int i11 = this.f886d - 1;
        this.f886d = i11;
        if (i11 == 0) {
            Choreographer choreographer2 = this.c;
            choreographer2.getClass();
            choreographer2.removeFrameCallback(this);
            this.f884a = -9223372036854775807L;
        }
        return true;
    }
}
