package N3;

import C4.G;
import android.media.AudioTrack;
import com.startburst.sdk.common.okhttp.OkHttpUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3604b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3607f;

    public l(AudioTrack audioTrack) {
        if (G.f575a >= 19) {
            this.f3603a = new k(audioTrack);
            a();
        } else {
            this.f3603a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.f3603a != null) {
            b(0);
        }
    }

    public final void b(int i3) {
        this.f3604b = i3;
        if (i3 == 0) {
            this.f3606e = 0L;
            this.f3607f = -1L;
            this.c = System.nanoTime() / 1000;
            this.f3605d = OkHttpUtils.DEFAULT_MILLISECONDS;
            return;
        }
        if (i3 == 1) {
            this.f3605d = OkHttpUtils.DEFAULT_MILLISECONDS;
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.f3605d = 10000000L;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException();
            }
            this.f3605d = 500000L;
        }
    }
}
