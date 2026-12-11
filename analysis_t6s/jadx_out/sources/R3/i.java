package R3;

import C4.w;
import com.google.android.exoplayer2.C1155y;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f4467a = new byte[4096];

    @Override // R3.v
    public final int b(B4.i iVar, int i3, boolean z10) throws EOFException {
        byte[] bArr = this.f4467a;
        int i10 = iVar.read(bArr, 0, Math.min(bArr.length, i3));
        if (i10 != -1) {
            return i10;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // R3.v
    public final void c(int i3, w wVar) {
        wVar.B(i3);
    }

    @Override // R3.v
    public final void a(C1155y c1155y) {
    }

    @Override // R3.v
    public final void d(long j, int i3, int i10, int i11, u uVar) {
    }
}
