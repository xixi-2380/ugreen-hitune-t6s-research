package D4;

import C4.AbstractC0166a;
import C4.w;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f815b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f818f;

    public a(ArrayList arrayList, int i3, int i10, int i11, float f10, String str) {
        this.f814a = arrayList;
        this.f815b = i3;
        this.c = i10;
        this.f816d = i11;
        this.f817e = f10;
        this.f818f = str;
    }

    public static a a(w wVar) throws ParserException {
        float f10;
        String str;
        int i3;
        int i10;
        byte[] bArr = AbstractC0166a.f583a;
        try {
            wVar.B(4);
            int iQ = (wVar.q() & 3) + 1;
            if (iQ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iQ2 = wVar.q() & 31;
            for (int i11 = 0; i11 < iQ2; i11++) {
                int iV = wVar.v();
                int i12 = wVar.c;
                wVar.B(iV);
                byte[] bArr2 = wVar.f646b;
                byte[] bArr3 = new byte[iV + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i12, bArr3, 4, iV);
                arrayList.add(bArr3);
            }
            int iQ3 = wVar.q();
            for (int i13 = 0; i13 < iQ3; i13++) {
                int iV2 = wVar.v();
                int i14 = wVar.c;
                wVar.B(iV2);
                byte[] bArr4 = wVar.f646b;
                byte[] bArr5 = new byte[iV2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i14, bArr5, 4, iV2);
                arrayList.add(bArr5);
            }
            if (iQ2 > 0) {
                C4.s sVarT = AbstractC0166a.t(iQ, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i15 = sVarT.f627e;
                int i16 = sVarT.f628f;
                f10 = sVarT.f629g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(sVarT.f624a), Integer.valueOf(sVarT.f625b), Integer.valueOf(sVarT.c));
                i3 = i15;
                i10 = i16;
            } else {
                f10 = 1.0f;
                str = null;
                i3 = -1;
                i10 = -1;
            }
            return new a(arrayList, iQ, i3, i10, f10, str);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e10);
        }
    }
}
