package Z3;

import C4.w;
import R3.o;
import com.google.android.exoplayer2.C1155y;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o f6513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public c f6514o;

    @Override // Z3.j
    public final long b(w wVar) {
        byte[] bArr = wVar.f646b;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i3 = (bArr[2] & 255) >> 4;
        if (i3 == 6 || i3 == 7) {
            wVar.B(4);
            wVar.w();
        }
        int iM = p289y3.a.M(i3, wVar);
        wVar.A(0);
        return iM;
    }

    @Override // Z3.j
    public final boolean c(w wVar, long j, X1.b bVar) {
        byte[] bArr = wVar.f646b;
        o oVar = this.f6513n;
        if (oVar == null) {
            o oVar2 = new o(bArr, 17);
            this.f6513n = oVar2;
            bVar.f5600b = oVar2.d(Arrays.copyOfRange(bArr, 9, wVar.f647d), null);
            return true;
        }
        byte b10 = bArr[0];
        if ((b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT) != 3) {
            if (b10 != -1) {
                return true;
            }
            c cVar = this.f6514o;
            if (cVar != null) {
                cVar.f6510a = j;
                bVar.c = cVar;
            }
            ((C1155y) bVar.f5600b).getClass();
            return false;
        }
        A3.a aVarV = F0.a.V(wVar);
        o oVar3 = new o(oVar.f4472a, oVar.f4473b, oVar.c, oVar.f4474d, oVar.f4475e, oVar.f4477g, oVar.f4478h, oVar.j, aVarV, oVar.f4480l);
        this.f6513n = oVar3;
        c cVar2 = new c();
        cVar2.c = oVar3;
        cVar2.f6512d = aVarV;
        cVar2.f6510a = -1L;
        cVar2.f6511b = -1L;
        this.f6514o = cVar2;
        return true;
    }

    @Override // Z3.j
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f6513n = null;
            this.f6514o = null;
        }
    }
}
