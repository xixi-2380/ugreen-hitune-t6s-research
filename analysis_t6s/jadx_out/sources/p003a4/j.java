package p003a4;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f7199f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7201b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f7203e;

    public final void a(int i3, int i10, byte[] bArr) {
        if (this.f7200a) {
            int i11 = i10 - i3;
            byte[] bArr2 = this.f7203e;
            int length = bArr2.length;
            int i12 = this.c + i11;
            if (length < i12) {
                this.f7203e = Arrays.copyOf(bArr2, i12 * 2);
            }
            System.arraycopy(bArr, i3, this.f7203e, this.c, i11);
            this.c += i11;
        }
    }
}
