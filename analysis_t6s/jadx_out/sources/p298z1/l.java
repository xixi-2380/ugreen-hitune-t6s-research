package p298z1;

import I1.d;
import I1.h;
import J1.a;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import p287y1.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E1.l f39454i;
    public final Path j;
    public Path k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Path f39455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f39456m;

    public l(List list) {
        super(list);
        this.f39454i = new E1.l();
        this.j = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x016f  */
    @Override // p298z1.d
    public final Object g(a aVar, float f10) {
        E1.l lVar;
        E1.l lVar2;
        int i3;
        int i10;
        E1.l lVar3;
        E1.l lVar4;
        E1.l lVar5 = (E1.l) aVar.f2847b;
        E1.l lVar6 = (E1.l) aVar.c;
        E1.l lVar7 = lVar6 == null ? lVar5 : lVar6;
        E1.l lVar8 = this.f39454i;
        ArrayList arrayList = lVar8.f1213a;
        if (lVar8.f1214b == null) {
            lVar8.f1214b = new PointF();
        }
        boolean z10 = lVar5.c;
        ArrayList arrayList2 = lVar5.f1213a;
        boolean z11 = true;
        lVar8.c = z10 || lVar7.c;
        int size = arrayList2.size();
        ArrayList arrayList3 = lVar7.f1213a;
        if (size != arrayList3.size()) {
            d.b("Curves must have the same number of control points. Shape 1: " + arrayList2.size() + "\tShape 2: " + arrayList3.size());
        }
        int iMin = Math.min(arrayList2.size(), arrayList3.size());
        if (arrayList.size() < iMin) {
            for (int size2 = arrayList.size(); size2 < iMin; size2++) {
                arrayList.add(new C1.a());
            }
        } else if (arrayList.size() > iMin) {
            for (int size3 = arrayList.size() - 1; size3 >= iMin; size3--) {
                arrayList.remove(arrayList.size() - 1);
            }
        }
        PointF pointF = lVar5.f1214b;
        PointF pointF2 = lVar7.f1214b;
        lVar8.a(h.f(pointF.x, pointF2.x, f10), h.f(pointF.y, pointF2.y, f10));
        int size4 = arrayList.size() - 1;
        while (size4 >= 0) {
            C1.a aVar2 = (C1.a) arrayList2.get(size4);
            C1.a aVar3 = (C1.a) arrayList3.get(size4);
            PointF pointF3 = aVar2.f527a;
            PointF pointF4 = aVar2.f528b;
            PointF pointF5 = aVar2.c;
            boolean z12 = z11;
            PointF pointF6 = aVar3.f527a;
            PointF pointF7 = aVar3.f528b;
            PointF pointF8 = aVar3.c;
            ((C1.a) arrayList.get(size4)).f527a.set(h.f(pointF3.x, pointF6.x, f10), h.f(pointF3.y, pointF6.y, f10));
            ((C1.a) arrayList.get(size4)).f528b.set(h.f(pointF4.x, pointF7.x, f10), h.f(pointF4.y, pointF7.y, f10));
            ((C1.a) arrayList.get(size4)).c.set(h.f(pointF5.x, pointF8.x, f10), h.f(pointF5.y, pointF8.y, f10));
            size4--;
            z11 = z12;
            arrayList2 = arrayList2;
            lVar8 = lVar8;
            arrayList3 = arrayList3;
        }
        E1.l lVar9 = lVar8;
        boolean z13 = z11;
        ArrayList arrayList4 = this.f39456m;
        if (arrayList4 != null) {
            int size5 = arrayList4.size() - 1;
            lVar = lVar9;
            while (true) {
                ArrayList arrayList5 = lVar.f1213a;
                if (size5 < 0) {
                    break;
                }
                s sVar = (s) this.f39456m.get(size5);
                sVar.getClass();
                if (arrayList5.size() <= 2) {
                    i3 = size5;
                } else {
                    float fFloatValue = ((Float) sVar.f39280b.f()).floatValue();
                    if (fFloatValue == CropImageView.DEFAULT_ASPECT_RATIO) {
                        i3 = size5;
                    } else {
                        boolean z14 = lVar.c;
                        int size6 = arrayList5.size() - 1;
                        int i11 = 0;
                        while (size6 >= 0) {
                            C1.a aVar4 = (C1.a) arrayList5.get(size6);
                            C1.a aVar5 = (C1.a) arrayList5.get(s.d(size6 - 1, arrayList5.size()));
                            PointF pointF9 = (size6 != 0 || z14) ? aVar5.c : lVar.f1214b;
                            int i12 = size5;
                            i11 = (((size6 != 0 || z14) ? aVar5.f528b : pointF9).equals(pointF9) && aVar4.f527a.equals(pointF9) && !((lVar.c || (size6 != 0 && size6 != arrayList5.size() + (-1))) ? false : z13)) ? i11 + 2 : i11 + 1;
                            size6--;
                            size5 = i12;
                        }
                        i3 = size5;
                        E1.l lVar10 = sVar.c;
                        if (lVar10 == null || lVar10.f1213a.size() != i11) {
                            ArrayList arrayList6 = new ArrayList(i11);
                            for (int i13 = 0; i13 < i11; i13++) {
                                arrayList6.add(new C1.a());
                            }
                            i10 = 0;
                            sVar.c = new E1.l(new PointF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO), false, arrayList6);
                        } else {
                            i10 = 0;
                        }
                        E1.l lVar11 = sVar.c;
                        lVar11.c = z14;
                        PointF pointF10 = lVar.f1214b;
                        lVar11.a(pointF10.x, pointF10.y);
                        ArrayList arrayList7 = lVar11.f1213a;
                        boolean z15 = lVar.c;
                        int i14 = i10;
                        int i15 = i14;
                        while (i14 < arrayList5.size()) {
                            C1.a aVar6 = (C1.a) arrayList5.get(i14);
                            C1.a aVar7 = (C1.a) arrayList5.get(s.d(i14 - 1, arrayList5.size()));
                            C1.a aVar8 = (C1.a) arrayList5.get(s.d(i14 - 2, arrayList5.size()));
                            PointF pointF11 = (i14 != 0 || z15) ? aVar7.c : lVar.f1214b;
                            PointF pointF12 = (i14 != 0 || z15) ? aVar7.f528b : pointF11;
                            float f11 = fFloatValue;
                            PointF pointF13 = aVar6.f527a;
                            PointF pointF14 = aVar8.c;
                            boolean z16 = z15;
                            PointF pointF15 = aVar6.c;
                            boolean z17 = (lVar.c || !(i14 == 0 || i14 == arrayList5.size() + (-1))) ? false : z13;
                            if (pointF12.equals(pointF11) && pointF13.equals(pointF11) && !z17) {
                                float f12 = pointF11.x;
                                float f13 = f12 - pointF14.x;
                                float f14 = pointF11.y;
                                float f15 = f14 - pointF14.y;
                                float f16 = pointF15.x - f12;
                                float f17 = pointF15.y - f14;
                                double d10 = f13;
                                E1.l lVar12 = lVar11;
                                E1.l lVar13 = lVar;
                                float fHypot = (float) Math.hypot(d10, f15);
                                float fHypot2 = (float) Math.hypot(f16, f17);
                                float fMin = Math.min(f11 / fHypot, 0.5f);
                                float fMin2 = Math.min(f11 / fHypot2, 0.5f);
                                float f18 = pointF11.x;
                                float fA = d1.a(pointF14.x, f18, fMin, f18);
                                float f19 = pointF11.y;
                                float fA2 = d1.a(pointF14.y, f19, fMin, f19);
                                float fA3 = d1.a(pointF15.x, f18, fMin2, f18);
                                float fA4 = d1.a(pointF15.y, f19, fMin2, f19);
                                float f20 = fA - ((fA - f18) * 0.5519f);
                                float f21 = fA2 - ((fA2 - f19) * 0.5519f);
                                float f22 = fA3 - ((fA3 - f18) * 0.5519f);
                                float f23 = fA4 - ((fA4 - f19) * 0.5519f);
                                C1.a aVar9 = (C1.a) arrayList7.get(s.d(i15 - 1, arrayList7.size()));
                                C1.a aVar10 = (C1.a) arrayList7.get(i15);
                                lVar4 = lVar13;
                                aVar9.f528b.set(fA, fA2);
                                aVar9.c.set(fA, fA2);
                                lVar3 = lVar12;
                                if (i14 == 0) {
                                    lVar3.a(fA, fA2);
                                }
                                aVar10.f527a.set(f20, f21);
                                C1.a aVar11 = (C1.a) arrayList7.get(i15 + 1);
                                aVar10.f528b.set(f22, f23);
                                aVar10.c.set(fA3, fA4);
                                aVar11.f527a.set(fA3, fA4);
                                i15 += 2;
                            } else {
                                lVar3 = lVar11;
                                lVar4 = lVar;
                                C1.a aVar12 = (C1.a) arrayList7.get(s.d(i15 - 1, arrayList7.size()));
                                C1.a aVar13 = (C1.a) arrayList7.get(i15);
                                PointF pointF16 = aVar7.f528b;
                                aVar12.f528b.set(pointF16.x, pointF16.y);
                                PointF pointF17 = aVar7.c;
                                aVar12.c.set(pointF17.x, pointF17.y);
                                PointF pointF18 = aVar6.f527a;
                                aVar13.f527a.set(pointF18.x, pointF18.y);
                                i15++;
                            }
                            i14++;
                            lVar11 = lVar3;
                            lVar5 = lVar5;
                            arrayList5 = arrayList5;
                            fFloatValue = f11;
                            z15 = z16;
                            lVar6 = lVar6;
                            lVar = lVar4;
                        }
                        lVar = lVar11;
                    }
                }
                size5 = i3 - 1;
                lVar5 = lVar5;
                lVar6 = lVar6;
            }
        } else {
            lVar = lVar9;
        }
        E1.l lVar14 = lVar5;
        E1.l lVar15 = lVar6;
        Path path = this.j;
        h.e(lVar, path);
        if (this.f39436e == null) {
            return path;
        }
        if (this.k == null) {
            this.k = new Path();
            this.f39455l = new Path();
        }
        h.e(lVar14, this.k);
        if (lVar15 != null) {
            lVar2 = lVar15;
            h.e(lVar2, this.f39455l);
        } else {
            lVar2 = lVar15;
        }
        A3.a aVar14 = this.f39436e;
        float f24 = aVar.f2851g;
        float fFloatValue2 = aVar.f2852h.floatValue();
        E1.l lVar16 = lVar2;
        Path path2 = this.k;
        return (Path) aVar14.I0(f24, fFloatValue2, path2, lVar16 == null ? path2 : this.f39455l, f10, e(), this.f39435d);
    }

    @Override // p298z1.d
    public final boolean l() {
        ArrayList arrayList = this.f39456m;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }
}
