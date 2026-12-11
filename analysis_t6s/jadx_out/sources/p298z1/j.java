package p298z1;

import I1.l;
import J1.a;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f39449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f39450r;

    public j(com.airbnb.lottie.j jVar, a aVar) {
        super(jVar, (PointF) aVar.f2847b, (PointF) aVar.c, aVar.f2848d, aVar.f2849e, aVar.f2850f, aVar.f2851g, aVar.f2852h);
        this.f39450r = aVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.c;
        Object obj3 = this.f2847b;
        boolean z10 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.c) == null || z10) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        a aVar = this.f39450r;
        PointF pointF3 = aVar.f2857o;
        PointF pointF4 = aVar.f2858p;
        Matrix matrix = l.f2607a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == CropImageView.DEFAULT_ASPECT_RATIO && pointF4.length() == CropImageView.DEFAULT_ASPECT_RATIO)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF3.x + pointF.x;
            float f11 = pointF.y + pointF3.y;
            float f12 = pointF2.x;
            float f13 = f12 + pointF4.x;
            float f14 = pointF2.y;
            path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        }
        this.f39449q = path;
    }
}
