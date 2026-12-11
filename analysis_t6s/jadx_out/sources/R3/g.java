package R3;

import C4.G;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B4.i f4460b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4461d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4464g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4462e = new byte[DataUtil.SIZE_64K];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4459a = new byte[4096];

    public g(B4.i iVar, long j, long j2) {
        this.f4460b = iVar;
        this.f4461d = j;
        this.c = j2;
    }

    @Override // R3.k
    public final void a(int i3, int i10, byte[] bArr) {
        d(bArr, i3, i10, false);
    }

    @Override // R3.k
    public final int c(int i3, int i10, byte[] bArr) throws EOFException, InterruptedIOException {
        g gVar;
        int iMin;
        l(i10);
        int i11 = this.f4464g;
        int i12 = this.f4463f;
        int i13 = i11 - i12;
        if (i13 == 0) {
            gVar = this;
            iMin = gVar.n(i12, i10, 0, this.f4462e, true);
            if (iMin == -1) {
                return -1;
            }
            gVar.f4464g += iMin;
        } else {
            gVar = this;
            iMin = Math.min(i10, i13);
        }
        System.arraycopy(gVar.f4462e, gVar.f4463f, bArr, i3, iMin);
        gVar.f4463f += iMin;
        return iMin;
    }

    @Override // R3.k
    public final boolean d(byte[] bArr, int i3, int i10, boolean z10) {
        if (!k(i10, z10)) {
            return false;
        }
        System.arraycopy(this.f4462e, this.f4463f - i10, bArr, i3, i10);
        return true;
    }

    @Override // R3.k
    public final void f() {
        this.f4463f = 0;
    }

    @Override // R3.k
    public final boolean g(byte[] bArr, int i3, int i10, boolean z10) throws EOFException, InterruptedIOException {
        int iMin;
        int i11 = this.f4464g;
        if (i11 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i11, i10);
            System.arraycopy(this.f4462e, 0, bArr, i3, iMin);
            p(iMin);
        }
        int iN = iMin;
        while (iN < i10 && iN != -1) {
            iN = n(i3, i10, iN, bArr, z10);
        }
        if (iN != -1) {
            this.f4461d += (long) iN;
        }
        return iN != -1;
    }

    @Override // R3.k
    public final long getLength() {
        return this.c;
    }

    @Override // R3.k
    public final long getPosition() {
        return this.f4461d;
    }

    @Override // R3.k
    public final long i() {
        return this.f4461d + ((long) this.f4463f);
    }

    @Override // R3.k
    public final void j(int i3) throws EOFException, InterruptedIOException {
        k(i3, false);
    }

    public final boolean k(int i3, boolean z10) throws EOFException, InterruptedIOException {
        l(i3);
        int iN = this.f4464g - this.f4463f;
        while (iN < i3) {
            int i10 = i3;
            boolean z11 = z10;
            iN = n(this.f4463f, i10, iN, this.f4462e, z11);
            if (iN == -1) {
                return false;
            }
            this.f4464g = this.f4463f + iN;
            i3 = i10;
            z10 = z11;
        }
        this.f4463f += i3;
        return true;
    }

    public final void l(int i3) {
        int i10 = this.f4463f + i3;
        byte[] bArr = this.f4462e;
        if (i10 > bArr.length) {
            this.f4462e = Arrays.copyOf(this.f4462e, G.g(bArr.length * 2, DataUtil.SIZE_64K + i10, i10 + 524288));
        }
    }

    @Override // R3.k
    public final void m(int i3) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.f4464g, i3);
        p(iMin);
        int iN = iMin;
        while (iN < i3 && iN != -1) {
            byte[] bArr = this.f4459a;
            iN = n(-iN, Math.min(i3, bArr.length + iN), iN, bArr, false);
        }
        if (iN != -1) {
            this.f4461d += (long) iN;
        }
    }

    public final int n(int i3, int i10, int i11, byte[] bArr, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i12 = this.f4460b.read(bArr, i3 + i11, i10 - i11);
        if (i12 != -1) {
            return i11 + i12;
        }
        if (i11 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // R3.k
    public final int o() throws EOFException, InterruptedIOException {
        g gVar;
        int iMin = Math.min(this.f4464g, 1);
        p(iMin);
        if (iMin == 0) {
            byte[] bArr = this.f4459a;
            gVar = this;
            iMin = gVar.n(0, Math.min(1, bArr.length), 0, bArr, true);
        } else {
            gVar = this;
        }
        if (iMin != -1) {
            gVar.f4461d += (long) iMin;
        }
        return iMin;
    }

    public final void p(int i3) {
        int i10 = this.f4464g - i3;
        this.f4464g = i10;
        this.f4463f = 0;
        byte[] bArr = this.f4462e;
        byte[] bArr2 = i10 < bArr.length - 524288 ? new byte[DataUtil.SIZE_64K + i10] : bArr;
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        this.f4462e = bArr2;
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws EOFException, InterruptedIOException {
        g gVar;
        int i11 = this.f4464g;
        int iN = 0;
        if (i11 != 0) {
            int iMin = Math.min(i11, i10);
            System.arraycopy(this.f4462e, 0, bArr, i3, iMin);
            p(iMin);
            iN = iMin;
        }
        if (iN == 0) {
            gVar = this;
            iN = gVar.n(i3, i10, 0, bArr, true);
        } else {
            gVar = this;
        }
        if (iN != -1) {
            gVar.f4461d += (long) iN;
        }
        return iN;
    }

    @Override // R3.k
    public final void readFully(byte[] bArr, int i3, int i10) throws EOFException, InterruptedIOException {
        g(bArr, i3, i10, false);
    }
}
