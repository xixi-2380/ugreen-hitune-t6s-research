package p003a4;

import C4.AbstractC0166a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7309b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f7310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7311e;

    public t(int i3) {
        this.f7308a = i3;
        byte[] bArr = new byte[131];
        this.f7310d = bArr;
        bArr[2] = 1;
    }

    public final void a(int i3, int i10, byte[] bArr) {
        if (this.f7309b) {
            int i11 = i10 - i3;
            byte[] bArr2 = this.f7310d;
            int length = bArr2.length;
            int i12 = this.f7311e;
            if (length < i12 + i11) {
                this.f7310d = Arrays.copyOf(bArr2, (i12 + i11) * 2);
            }
            System.arraycopy(bArr, i3, this.f7310d, this.f7311e, i11);
            this.f7311e += i11;
        }
    }

    public final boolean b(int i3) {
        if (!this.f7309b) {
            return false;
        }
        this.f7311e -= i3;
        this.f7309b = false;
        this.c = true;
        return true;
    }

    public final void c() {
        this.f7309b = false;
        this.c = false;
    }

    public final void d(int i3) {
        AbstractC0166a.i(!this.f7309b);
        boolean z10 = i3 == this.f7308a;
        this.f7309b = z10;
        if (z10) {
            this.f7311e = 3;
            this.c = false;
        }
    }
}
