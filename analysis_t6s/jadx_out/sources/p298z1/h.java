package p298z1;

import J1.a;
import J1.c;
import android.graphics.PointF;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f39448i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(List list, int i3) {
        super(list);
        this.f39448i = i3;
        switch (i3) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new c();
                break;
            default:
                int iMax = 0;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    E1.c cVar = (E1.c) ((a) list.get(i10)).f2847b;
                    if (cVar != null) {
                        iMax = Math.max(iMax, cVar.f1175b.length);
                    }
                }
                this.j = new E1.c(new int[iMax], new float[iMax]);
                break;
        }
    }

    @Override // p298z1.d
    public final Object g(a aVar, float f10) {
        Object obj;
        float f11;
        switch (this.f39448i) {
            case 0:
                E1.c cVar = (E1.c) this.j;
                E1.c cVar2 = (E1.c) aVar.f2847b;
                E1.c cVar3 = (E1.c) aVar.c;
                int[] iArr = cVar.f1175b;
                float[] fArr = cVar.f1174a;
                boolean zEquals = cVar2.equals(cVar3);
                int[] iArr2 = cVar2.f1175b;
                if (zEquals || f10 <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    cVar.a(cVar2);
                } else if (f10 >= 1.0f) {
                    cVar.a(cVar3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = cVar3.f1175b;
                    if (length != iArr3.length) {
                        StringBuilder sb2 = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb2.append(iArr2.length);
                        sb2.append(" vs ");
                        throw new IllegalArgumentException(o.p(sb2, iArr3.length, ")"));
                    }
                    for (int i3 = 0; i3 < iArr2.length; i3++) {
                        fArr[i3] = I1.h.f(cVar2.f1174a[i3], cVar3.f1174a[i3], f10);
                        iArr[i3] = com.ugreen.unisdk.h6magic.custom.ota.a.s(iArr2[i3], f10, iArr3[i3]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return cVar;
            case 1:
                return m(aVar, f10, f10, f10);
            default:
                c cVar4 = (c) this.j;
                Object obj2 = aVar.f2847b;
                if (obj2 == null || (obj = aVar.c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                c cVar5 = (c) obj2;
                c cVar6 = (c) obj;
                A3.a aVar2 = this.f39436e;
                if (aVar2 != null) {
                    f11 = f10;
                    c cVar7 = (c) aVar2.I0(aVar.f2851g, aVar.f2852h.floatValue(), cVar5, cVar6, f11, e(), this.f39435d);
                    if (cVar7 != null) {
                        return cVar7;
                    }
                } else {
                    f11 = f10;
                }
                float f12 = I1.h.f(cVar5.f2865a, cVar6.f2865a, f11);
                float f13 = I1.h.f(cVar5.f2866b, cVar6.f2866b, f11);
                cVar4.f2865a = f12;
                cVar4.f2866b = f13;
                return cVar4;
        }
    }

    @Override // p298z1.d
    public /* bridge */ /* synthetic */ Object h(a aVar, float f10, float f11, float f12) {
        switch (this.f39448i) {
            case 1:
                return m(aVar, f10, f11, f12);
            default:
                return super.h(aVar, f10, f11, f12);
        }
    }

    public PointF m(a aVar, float f10, float f11, float f12) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = aVar.f2847b;
        if (obj2 == null || (obj = aVar.c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        A3.a aVar2 = this.f39436e;
        if (aVar2 != null && (pointF = (PointF) aVar2.I0(aVar.f2851g, aVar.f2852h.floatValue(), pointF3, pointF4, f10, e(), this.f39435d)) != null) {
            return pointF;
        }
        float f13 = pointF3.x;
        float fA = d1.a(pointF4.x, f13, f11, f13);
        float f14 = pointF3.y;
        pointF2.set(fA, d1.a(pointF4.y, f14, f12, f14));
        return pointF2;
    }
}
