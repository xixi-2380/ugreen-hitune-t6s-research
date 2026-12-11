package p298z1;

import J1.a;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f39451i;
    public final float[] j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final PathMeasure f39452l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f39453m;

    public k(ArrayList arrayList) {
        super(arrayList);
        this.f39451i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.f39452l = new PathMeasure();
    }

    @Override // p298z1.d
    public final Object g(a aVar, float f10) {
        float f11;
        j jVar = (j) aVar;
        Path path = jVar.f39449q;
        A3.a aVar2 = this.f39436e;
        if (aVar2 == null || aVar.f2852h == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) aVar2.I0(jVar.f2851g, jVar.f2852h.floatValue(), (PointF) jVar.f2847b, (PointF) jVar.c, e(), f11, this.f39435d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) aVar.f2847b;
        }
        j jVar2 = this.f39453m;
        PathMeasure pathMeasure = this.f39452l;
        if (jVar2 != jVar) {
            pathMeasure.setPath(path, false);
            this.f39453m = jVar;
        }
        float length = pathMeasure.getLength();
        float f12 = f11 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f12, fArr, fArr2);
        float f13 = fArr[0];
        float f14 = fArr[1];
        PointF pointF2 = this.f39451i;
        pointF2.set(f13, f14);
        if (f12 < CropImageView.DEFAULT_ASPECT_RATIO) {
            pointF2.offset(fArr2[0] * f12, fArr2[1] * f12);
            return pointF2;
        }
        if (f12 > length) {
            float f15 = f12 - length;
            pointF2.offset(fArr2[0] * f15, fArr2[1] * f15);
        }
        return pointF2;
    }
}
