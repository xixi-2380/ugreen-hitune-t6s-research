package F8;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f1725b;

    public /* synthetic */ c(int i3) {
        this.f1724a = i3;
    }

    public byte[] a() {
        byte[] bArr = this.f1725b;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        bArr2[0] = 1;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 1, length);
        }
        return bArr2;
    }

    public String toString() {
        switch (this.f1724a) {
            case 1:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format("StartDfuCmd(0x%02X) {", (byte) 1));
                Locale locale = Locale.US;
                byte[] bArr = this.f1725b;
                sb2.append("\n\tparams=(" + bArr.length + ")" + com.th3rdwave.safeareacontext.g.d(bArr));
                sb2.append("\n}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
