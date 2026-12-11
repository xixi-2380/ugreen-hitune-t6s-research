package Me;

import android.media.AudioTrack;
import android.util.Log;
import com.google.android.exoplayer2.P;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioTrack f3488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3489b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ba.b f3490d;
    public P j;
    public volatile boolean c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue f3491e = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f3495i = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3492f = 16000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3493g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3494h = 2;

    public b() {
        a();
        new Ba.c(this, 6).start();
    }

    public final synchronized void a() {
        try {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f3492f, this.f3493g, this.f3494h);
            this.f3489b = minBufferSize;
            if (minBufferSize <= 0) {
                this.f3489b = this.f3492f * 2;
            }
            AudioTrack audioTrack = this.f3488a;
            if (audioTrack != null) {
                audioTrack.release();
            }
            this.f3488a = new AudioTrack(3, this.f3492f, this.f3493g, this.f3494h, this.f3489b, 1);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        P p3 = this.j;
        if (p3 == null || this.c) {
            return;
        }
        p082g1.b bVar = (p082g1.b) p3.f20693b;
        bVar.f30461g.removeMessages(104);
        bVar.f30461g.sendEmptyMessageDelayed(104, OkHttpUtils.DEFAULT_MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[Catch: all -> 0x0012, TryCatch #0 {, blocks: (B:4:0x0002, B:7:0x0009, B:13:0x002c, B:14:0x002e, B:16:0x0032, B:17:0x0035, B:12:0x0015), top: B:22:0x0002, inners: #1 }] */
    public final synchronized void c() {
        Ba.b bVar;
        this.c = false;
        AudioTrack audioTrack = this.f3488a;
        if (audioTrack != null) {
            try {
                audioTrack.stop();
                this.f3488a.release();
            } catch (Exception e10) {
                Log.d("AudioPlayer", "AudioTrack release error: " + e10.getMessage());
            }
            this.f3488a = null;
            bVar = this.f3490d;
            if (bVar != null) {
                bVar.removeCallbacksAndMessages(null);
            }
            this.f3491e.clear();
            b();
        } else {
            bVar = this.f3490d;
            if (bVar != null) {
                bVar.removeCallbacksAndMessages(null);
            }
            this.f3491e.clear();
            b();
        }
        throw th;
    }
}
