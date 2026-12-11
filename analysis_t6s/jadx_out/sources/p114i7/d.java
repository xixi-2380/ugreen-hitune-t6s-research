package p114i7;

import com.realsil.sdk.bbpro.core.transportlayer.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static Command a(int i3, int i10, byte[] bArr) {
        if (bArr.length >= i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, i10);
            bArr = bArr2;
        }
        return new Command.Builder().writeType(i3).packet(1539, bArr).build();
    }

    public static Command b(int i3, byte[] bArr) {
        if (bArr.length >= i3) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 0, bArr2, 0, i3);
            bArr = bArr2;
        }
        return new Command.Builder().writeType(2).packet(1539, bArr).build();
    }
}
