package p298z1;

import C1.b;
import I1.h;
import J1.a;
import android.graphics.PointF;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f39440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(List list, int i3) {
        super(list);
        this.f39440i = i3;
    }

    @Override // p298z1.d
    public final Object g(a aVar, float f10) {
        int i3;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.f39440i) {
            case 0:
                return Integer.valueOf(m(aVar, f10));
            case 1:
                Object obj2 = aVar.f2847b;
                if (obj2 == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                Object obj3 = aVar.c;
                if (obj3 == null) {
                    if (aVar.k == 784923401) {
                        aVar.k = ((Integer) obj2).intValue();
                    }
                    i3 = aVar.k;
                } else {
                    if (aVar.f2854l == 784923401) {
                        aVar.f2854l = ((Integer) obj3).intValue();
                    }
                    i3 = aVar.f2854l;
                }
                int i10 = i3;
                A3.a aVar2 = this.f39436e;
                if (aVar2 == null || (num = (Integer) aVar2.I0(aVar.f2851g, aVar.f2852h.floatValue(), (Integer) obj2, Integer.valueOf(i10), f10, e(), this.f39435d)) == null) {
                    if (aVar.k == 784923401) {
                        aVar.k = ((Integer) obj2).intValue();
                    }
                    int i11 = aVar.k;
                    PointF pointF = h.f2581a;
                    iIntValue = (int) (((i10 - i11) * f10) + i11);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = aVar.f2847b;
                A3.a aVar3 = this.f39436e;
                if (aVar3 == null) {
                    return (f10 != 1.0f || (obj = aVar.c) == null) ? (b) obj4 : (b) obj;
                }
                float f11 = aVar.f2851g;
                Float f12 = aVar.f2852h;
                float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
                b bVar = (b) obj4;
                Object obj5 = aVar.c;
                return (b) aVar3.I0(f11, fFloatValue, bVar, obj5 == null ? bVar : (b) obj5, f10, d(), this.f39435d);
        }
    }

    public int m(a aVar, float f10) {
        float f11;
        Float f12;
        Object obj = aVar.f2847b;
        Object obj2 = aVar.f2847b;
        if (obj == null || aVar.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        A3.a aVar2 = this.f39436e;
        if (aVar2 == null || (f12 = aVar.f2852h) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) aVar2.I0(aVar.f2851g, f12.floatValue(), (Integer) obj2, (Integer) aVar.c, f11, e(), this.f39435d);
            if (num != null) {
                return num.intValue();
            }
        }
        return com.ugreen.unisdk.h6magic.custom.ota.a.s(((Integer) obj2).intValue(), h.b(f11, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f), ((Integer) aVar.c).intValue());
    }
}
