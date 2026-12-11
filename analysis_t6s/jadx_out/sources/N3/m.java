package N3;

import C4.G;
import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3608A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3609B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f3610C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f3611D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f3612E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f3613F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p056e1.h f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3615b;
    public AudioTrack c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f3618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3621i;
    public float j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Method f3624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3625o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3629s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3630t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3631u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3632v;
    public int w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3633y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3634z;

    public m(p056e1.h hVar) {
        this.f3614a = hVar;
        if (G.f575a >= 18) {
            try {
                this.f3624n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f3615b = new long[10];
    }

    public final long a() {
        AudioTrack audioTrack = this.c;
        audioTrack.getClass();
        if (this.x != -9223372036854775807L) {
            return Math.min(this.f3608A, this.f3634z + ((((SystemClock.elapsedRealtime() * 1000) - this.x) * ((long) this.f3619g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f3620h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f3631u = this.f3629s;
            }
            playbackHeadPosition += this.f3631u;
        }
        if (G.f575a <= 29) {
            if (playbackHeadPosition == 0 && this.f3629s > 0 && playState == 3) {
                if (this.f3633y == -9223372036854775807L) {
                    this.f3633y = SystemClock.elapsedRealtime();
                }
                return this.f3629s;
            }
            this.f3633y = -9223372036854775807L;
        }
        if (this.f3629s > playbackHeadPosition) {
            this.f3630t++;
        }
        this.f3629s = playbackHeadPosition;
        return playbackHeadPosition + (this.f3630t << 32);
    }

    public final boolean b(long j) {
        if (j > a()) {
            return true;
        }
        if (!this.f3620h) {
            return false;
        }
        AudioTrack audioTrack = this.c;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 2 && a() == 0;
    }
}
