package S3;

import C4.AbstractC0166a;
import C4.G;
import R3.g;
import R3.j;
import R3.k;
import R3.l;
import R3.m;
import R3.n;
import R3.v;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.ParserException;
import com.google.common.base.h;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f4648m = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f4649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f4650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f4651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f4652q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4654b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4657f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l f4660i;
    public v j;
    public n k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4661l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4653a = new byte[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4658g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f4649n = iArr;
        int i3 = G.f575a;
        Charset charset = h.c;
        f4650o = "#!AMR\n".getBytes(charset);
        f4651p = "#!AMR-WB\n".getBytes(charset);
        f4652q = iArr[8];
    }

    @Override // R3.j
    public final void a(l lVar) {
        this.f4660i = lVar;
        this.j = lVar.n(0, 1);
        lVar.k();
    }

    @Override // R3.j
    public final void b(long j, long j2) {
        this.c = 0L;
        this.f4655d = 0;
        this.f4656e = 0;
        this.f4659h = 0L;
    }

    public final int c(k kVar) throws ParserException {
        boolean z10;
        kVar.f();
        byte[] bArr = this.f4653a;
        kVar.a(0, 1, bArr);
        byte b10 = bArr[0];
        if ((b10 & Mmi.AU_MMI_AUDIO_ANC_APT_ALL_OFF) > 0) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("Invalid padding bits for frame header ");
            sb2.append((int) b10);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        int i3 = (b10 >> 3) & 15;
        if (i3 >= 0 && i3 <= 15 && (((z10 = this.f4654b) && (i3 < 10 || i3 > 13)) || (!z10 && (i3 < 12 || i3 > 14)))) {
            return z10 ? f4649n[i3] : f4648m[i3];
        }
        String str = this.f4654b ? "WB" : "NB";
        StringBuilder sb3 = new StringBuilder(str.length() + 35);
        sb3.append("Illegal AMR ");
        sb3.append(str);
        sb3.append(" frame type ");
        sb3.append(i3);
        throw ParserException.createForMalformedContainer(sb3.toString(), null);
    }

    public final boolean d(k kVar) {
        kVar.f();
        byte[] bArr = f4650o;
        byte[] bArr2 = new byte[bArr.length];
        kVar.a(0, bArr.length, bArr2);
        if (Arrays.equals(bArr2, bArr)) {
            this.f4654b = false;
            kVar.m(bArr.length);
            return true;
        }
        kVar.f();
        byte[] bArr3 = f4651p;
        byte[] bArr4 = new byte[bArr3.length];
        kVar.a(0, bArr3.length, bArr4);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f4654b = true;
        kVar.m(bArr3.length);
        return true;
    }

    @Override // R3.j
    public final boolean g(k kVar) {
        return d(kVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    @Override // R3.j
    public final int h(k kVar, m mVar) throws ParserException {
        int iB;
        int i3;
        AbstractC0166a.j(this.j);
        int i10 = G.f575a;
        if (((g) kVar).f4461d == 0 && !d(kVar)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        if (!this.f4661l) {
            this.f4661l = true;
            boolean z10 = this.f4654b;
            String str = z10 ? "audio/amr-wb" : "audio/3gpp";
            int i11 = z10 ? 16000 : 8000;
            v vVar = this.j;
            C1154x c1154x = new C1154x();
            c1154x.k = str;
            c1154x.f20942l = f4652q;
            c1154x.x = 1;
            c1154x.f20953y = i11;
            vVar.a(new C1155y(c1154x));
        }
        int i12 = -1;
        if (this.f4656e == 0) {
            try {
                int iC = c(kVar);
                this.f4655d = iC;
                this.f4656e = iC;
                if (this.f4658g == -1) {
                    this.f4658g = iC;
                }
                iB = this.j.b(kVar, this.f4656e, true);
                if (iB != -1) {
                    i3 = this.f4656e - iB;
                    this.f4656e = i3;
                    i12 = 0;
                    if (i3 <= 0) {
                        this.j.d(this.c + this.f4659h, 1, this.f4655d, 0, null);
                        this.c += 20000;
                    }
                }
            } catch (EOFException unused) {
            }
        } else {
            iB = this.j.b(kVar, this.f4656e, true);
            if (iB != -1) {
                i3 = this.f4656e - iB;
                this.f4656e = i3;
                i12 = 0;
                if (i3 <= 0) {
                    this.j.d(this.c + this.f4659h, 1, this.f4655d, 0, null);
                    this.c += 20000;
                }
            }
        }
        if (!this.f4657f) {
            n nVar = new n(-9223372036854775807L);
            this.k = nVar;
            this.f4660i.l(nVar);
            this.f4657f = true;
        }
        return i12;
    }

    @Override // R3.j
    public final void release() {
    }
}
