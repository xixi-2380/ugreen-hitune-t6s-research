package N3;

import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3546b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0240e f3548e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0240e f3549f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0240e f3550g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0240e f3551h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3552i;
    public C j;
    public ByteBuffer k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ShortBuffer f3553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ByteBuffer f3554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f3555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3557p;

    @Override // N3.f
    public final ByteBuffer a() {
        C c = this.j;
        if (c != null) {
            int i3 = c.f3528b;
            int i10 = c.f3536m * i3 * 2;
            if (i10 > 0) {
                if (this.k.capacity() < i10) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.f3553l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.f3553l.clear();
                }
                ShortBuffer shortBuffer = this.f3553l;
                int iMin = Math.min(shortBuffer.remaining() / i3, c.f3536m);
                int i11 = iMin * i3;
                shortBuffer.put(c.f3535l, 0, i11);
                int i12 = c.f3536m - iMin;
                c.f3536m = i12;
                short[] sArr = c.f3535l;
                System.arraycopy(sArr, i11, sArr, 0, i12 * i3);
                this.f3556o += (long) i10;
                this.k.limit(i10);
                this.f3554m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.f3554m;
        this.f3554m = f.f3589a;
        return byteBuffer;
    }

    @Override // N3.f
    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C c = this.j;
            c.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f3555n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i3 = c.f3528b;
            int i10 = iRemaining2 / i3;
            short[] sArrC = c.c(c.j, c.k, i10);
            c.j = sArrC;
            shortBufferAsShortBuffer.get(sArrC, c.k * i3, ((i10 * i3) * 2) / 2);
            c.k += i10;
            c.f();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // N3.f
    public final C0240e c(C0240e c0240e) throws AudioProcessor$UnhandledAudioFormatException {
        if (c0240e.c != 2) {
            throw new AudioProcessor$UnhandledAudioFormatException(c0240e);
        }
        int i3 = this.f3546b;
        if (i3 == -1) {
            i3 = c0240e.f3586a;
        }
        this.f3548e = c0240e;
        C0240e c0240e2 = new C0240e(i3, c0240e.f3587b, 2);
        this.f3549f = c0240e2;
        this.f3552i = true;
        return c0240e2;
    }

    @Override // N3.f
    public final void d() {
        C c = this.j;
        if (c != null) {
            int i3 = c.k;
            float f10 = c.c;
            float f11 = c.f3529d;
            int i10 = c.f3536m + ((int) ((((i3 / (f10 / f11)) + c.f3538o) / (c.f3530e * f11)) + 0.5f));
            short[] sArr = c.j;
            int i11 = c.f3533h * 2;
            c.j = c.c(sArr, i3, i11 + i3);
            int i12 = 0;
            while (true) {
                int i13 = c.f3528b;
                if (i12 >= i11 * i13) {
                    break;
                }
                c.j[(i13 * i3) + i12] = 0;
                i12++;
            }
            c.k = i11 + c.k;
            c.f();
            if (c.f3536m > i10) {
                c.f3536m = i10;
            }
            c.k = 0;
            c.f3541r = 0;
            c.f3538o = 0;
        }
        this.f3557p = true;
    }

    @Override // N3.f
    public final boolean e() {
        if (!this.f3557p) {
            return false;
        }
        C c = this.j;
        return c == null || (c.f3536m * c.f3528b) * 2 == 0;
    }

    @Override // N3.f
    public final void flush() {
        if (isActive()) {
            C0240e c0240e = this.f3548e;
            this.f3550g = c0240e;
            C0240e c0240e2 = this.f3549f;
            this.f3551h = c0240e2;
            if (this.f3552i) {
                this.j = new C(this.c, this.f3547d, c0240e.f3586a, c0240e.f3587b, c0240e2.f3586a);
            } else {
                C c = this.j;
                if (c != null) {
                    c.k = 0;
                    c.f3536m = 0;
                    c.f3538o = 0;
                    c.f3539p = 0;
                    c.f3540q = 0;
                    c.f3541r = 0;
                    c.f3542s = 0;
                    c.f3543t = 0;
                    c.f3544u = 0;
                    c.f3545v = 0;
                }
            }
        }
        this.f3554m = f.f3589a;
        this.f3555n = 0L;
        this.f3556o = 0L;
        this.f3557p = false;
    }

    @Override // N3.f
    public final boolean isActive() {
        if (this.f3549f.f3586a != -1) {
            return Math.abs(this.c - 1.0f) >= 1.0E-4f || Math.abs(this.f3547d - 1.0f) >= 1.0E-4f || this.f3549f.f3586a != this.f3548e.f3586a;
        }
        return false;
    }

    @Override // N3.f
    public final void reset() {
        this.c = 1.0f;
        this.f3547d = 1.0f;
        C0240e c0240e = C0240e.f3585e;
        this.f3548e = c0240e;
        this.f3549f = c0240e;
        this.f3550g = c0240e;
        this.f3551h = c0240e;
        ByteBuffer byteBuffer = f.f3589a;
        this.k = byteBuffer;
        this.f3553l = byteBuffer.asShortBuffer();
        this.f3554m = byteBuffer;
        this.f3546b = -1;
        this.f3552i = false;
        this.j = null;
        this.f3555n = 0L;
        this.f3556o = 0L;
        this.f3557p = false;
    }
}
