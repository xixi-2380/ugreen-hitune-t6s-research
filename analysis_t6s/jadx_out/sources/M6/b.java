package M6;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends BufferedInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f3408f = p195p6.a.f37125d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3410b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f3411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3412e;

    public final boolean a() throws IOException {
        byte[] bArr = new byte[12];
        read(bArr, 0, 12);
        int iL0 = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr);
        this.f3409a = iL0;
        if (iL0 != -1768442424) {
            return false;
        }
        this.f3410b = com.facebook.imagepipeline.nativecode.b.l0(4, 0, bArr);
        this.c = com.facebook.imagepipeline.nativecode.b.l0(8, 0, bArr);
        this.f3411d = new ArrayList();
        int i3 = (this.c * 8) + 12;
        byte[] bArr2 = new byte[8];
        for (int i10 = 0; i10 < this.c; i10++) {
            read(bArr2, 0, 8);
            String str = this.f3412e;
            int iL1 = com.facebook.imagepipeline.nativecode.b.l0(0, 0, bArr2);
            byte b10 = bArr2[4];
            a aVar = new a();
            aVar.f3405a = str;
            aVar.f3406b = i3;
            aVar.c = iL1;
            aVar.f3407d = b10;
            F6.b.i(aVar.toString());
            this.f3411d.add(aVar);
            i3 += iL1;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Multi-pack {");
        sb2.append("\n\tsignature=" + String.format("0x%04X", Integer.valueOf(this.f3409a)) + ", version=" + String.format(Locale.US, "0x%08x(%d)", Integer.valueOf(this.f3410b), Integer.valueOf(this.f3410b)) + ", num=" + String.format("0x%04x", Integer.valueOf(this.c)));
        ArrayList arrayList = this.f3411d;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.f3411d;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                sb2.append("\n\t\t".concat(((a) obj).toString()));
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
