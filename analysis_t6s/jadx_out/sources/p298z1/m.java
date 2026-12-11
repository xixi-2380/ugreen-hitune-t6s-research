package p298z1;

import A3.a;
import android.graphics.PointF;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f39457i;
    public final PointF j;
    public final g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f39458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f39459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f39460n;

    public m(g gVar, g gVar2) {
        super(Collections.EMPTY_LIST);
        this.f39457i = new PointF();
        this.j = new PointF();
        this.k = gVar;
        this.f39458l = gVar2;
        j(this.f39435d);
    }

    @Override // p298z1.d
    public final Object f() {
        return m();
    }

    @Override // p298z1.d
    public final /* bridge */ /* synthetic */ Object g(J1.a aVar, float f10) {
        return m();
    }

    @Override // p298z1.d
    public final void j(float f10) {
        g gVar = this.k;
        gVar.j(f10);
        g gVar2 = this.f39458l;
        gVar2.j(f10);
        this.f39457i.set(((Float) gVar.f()).floatValue(), ((Float) gVar2.f()).floatValue());
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39433a;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i3)).a();
            i3++;
        }
    }

    public final PointF m() {
        Float f10;
        g gVar;
        J1.a aVarB;
        g gVar2;
        J1.a aVarB2;
        Float f11 = null;
        if (this.f39459m == null || (aVarB2 = (gVar2 = this.k).b()) == null) {
            f10 = null;
        } else {
            Float f12 = aVarB2.f2852h;
            a aVar = this.f39459m;
            float f13 = aVarB2.f2851g;
            f10 = (Float) aVar.I0(f13, f12 == null ? f13 : f12.floatValue(), (Float) aVarB2.f2847b, (Float) aVarB2.c, gVar2.d(), gVar2.e(), gVar2.f39435d);
        }
        if (this.f39460n != null && (aVarB = (gVar = this.f39458l).b()) != null) {
            Float f14 = aVarB.f2852h;
            a aVar2 = this.f39460n;
            float f15 = aVarB.f2851g;
            f11 = (Float) aVar2.I0(f15, f14 == null ? f15 : f14.floatValue(), (Float) aVarB.f2847b, (Float) aVarB.c, gVar.d(), gVar.e(), gVar.f39435d);
        }
        PointF pointF = this.f39457i;
        PointF pointF2 = this.j;
        if (f10 == null) {
            pointF2.set(pointF.x, CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            pointF2.set(f10.floatValue(), CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if (f11 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f11.floatValue());
        return pointF2;
    }
}
