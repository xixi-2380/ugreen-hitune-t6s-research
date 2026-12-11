package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.C;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f11190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f11191i;
    public final float[] j;

    public f(o oVar, o oVar2) {
        float[] fArrG;
        super(oVar2, oVar, oVar2, null);
        this.f11190h = oVar;
        this.f11191i = oVar2;
        float[] fArr = a.f11164b.f11165a;
        q qVar = oVar.f11214d;
        float[] fArrG2 = oVar.f11219i;
        q qVar2 = oVar2.f11214d;
        float[] fArrF = oVar2.j;
        if (i.d(qVar, qVar2)) {
            fArrG = i.g(fArrF, fArrG2);
        } else {
            float[] fArrA = qVar.a();
            float[] fArrA2 = qVar2.a();
            q qVar3 = i.f11199b;
            boolean zD = i.d(qVar, qVar3);
            float[] fArr2 = i.f11201e;
            if (!zD) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, 3);
                kotlin.jvm.internal.h.f(fArrCopyOf, "copyOf(this, size)");
                fArrG2 = i.g(i.c(fArr, fArrA, fArrCopyOf), fArrG2);
            }
            if (!i.d(qVar2, qVar3)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr2, 3);
                kotlin.jvm.internal.h.f(fArrCopyOf2, "copyOf(this, size)");
                fArrF = i.f(i.g(i.c(fArr, fArrA2, fArrCopyOf2), oVar2.f11219i));
            }
            fArrG = i.g(fArrF, fArrG2);
        }
        this.j = fArrG;
    }

    @Override // androidx.compose.ui.graphics.colorspace.g
    public final long a(float f10, float f11, float f12, float f13) {
        l lVar = this.f11190h.f11224p;
        float fB = (float) lVar.b(f10);
        float fB2 = (float) lVar.b(f11);
        float fB3 = (float) lVar.b(f12);
        float[] fArr = this.j;
        float fI = i.i(fB, fB2, fB3, fArr);
        float fJ = i.j(fB, fB2, fB3, fArr);
        float fK = i.k(fB, fB2, fB3, fArr);
        o oVar = this.f11191i;
        float fB4 = (float) oVar.f11221m.b(fI);
        l lVar2 = oVar.f11221m;
        return C.b(fB4, (float) lVar2.b(fJ), (float) lVar2.b(fK), f13, oVar);
    }
}
