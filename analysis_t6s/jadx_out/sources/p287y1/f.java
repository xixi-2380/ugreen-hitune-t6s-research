package p287y1;

import C1.e;
import F1.b;
import Y1.c;
import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import p298z1.a;
import p298z1.d;
import p298z1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements n, a, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39201b;
    public final w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f39202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f39203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E1.a f39204f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39206h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f39200a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f39205g = new c(1);

    public f(w wVar, b bVar, E1.a aVar) {
        this.f39201b = aVar.f1170a;
        this.c = wVar;
        d dVarL0 = aVar.c.L0();
        this.f39202d = (h) dVarL0;
        d dVarL1 = aVar.f1171b.L0();
        this.f39203e = dVarL1;
        this.f39204f = aVar;
        bVar.g(dVarL0);
        bVar.g(dVarL1);
        dVarL0.a(this);
        dVarL1.a(this);
    }

    @Override // p298z1.a
    public final void a() {
        this.f39206h = false;
        this.c.invalidateSelf();
    }

    @Override // p287y1.c
    public final void b(List list, List list2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i3 >= arrayList.size()) {
                return;
            }
            c cVar = (c) arrayList.get(i3);
            if (cVar instanceof v) {
                v vVar = (v) cVar;
                if (vVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.f39205g.f6055a.add(vVar);
                    vVar.d(this);
                }
            }
            i3++;
        }
    }

    @Override // C1.f
    public final void d(A3.a aVar, Object obj) {
        if (obj == z.f14736f) {
            this.f39202d.k(aVar);
        } else if (obj == z.f14739i) {
            this.f39203e.k(aVar);
        }
    }

    @Override // C1.f
    public final void e(e eVar, int i3, ArrayList arrayList, e eVar2) {
        I1.h.g(eVar, i3, arrayList, eVar2, this);
    }

    @Override // p287y1.c
    public final String getName() {
        return this.f39201b;
    }

    @Override // p287y1.n
    public final Path getPath() {
        boolean z10 = this.f39206h;
        Path path = this.f39200a;
        if (z10) {
            return path;
        }
        path.reset();
        E1.a aVar = this.f39204f;
        if (aVar.f1173e) {
            this.f39206h = true;
            return path;
        }
        PointF pointF = (PointF) this.f39202d.f();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = f11 * 0.55228f;
        path.reset();
        if (aVar.f1172d) {
            float f14 = -f11;
            path.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, f14);
            float f15 = CropImageView.DEFAULT_ASPECT_RATIO - f12;
            float f16 = -f10;
            float f17 = CropImageView.DEFAULT_ASPECT_RATIO - f13;
            path.cubicTo(f15, f14, f16, f17, f16, CropImageView.DEFAULT_ASPECT_RATIO);
            float f18 = f13 + CropImageView.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f16, f18, f15, f11, CropImageView.DEFAULT_ASPECT_RATIO, f11);
            float f19 = f12 + CropImageView.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f19, f11, f10, f18, f10, CropImageView.DEFAULT_ASPECT_RATIO);
            path.cubicTo(f10, f17, f19, f14, CropImageView.DEFAULT_ASPECT_RATIO, f14);
        } else {
            float f20 = -f11;
            path.moveTo(CropImageView.DEFAULT_ASPECT_RATIO, f20);
            float f21 = f12 + CropImageView.DEFAULT_ASPECT_RATIO;
            float f22 = CropImageView.DEFAULT_ASPECT_RATIO - f13;
            path.cubicTo(f21, f20, f10, f22, f10, CropImageView.DEFAULT_ASPECT_RATIO);
            float f23 = f13 + CropImageView.DEFAULT_ASPECT_RATIO;
            path.cubicTo(f10, f23, f21, f11, CropImageView.DEFAULT_ASPECT_RATIO, f11);
            float f24 = CropImageView.DEFAULT_ASPECT_RATIO - f12;
            float f25 = -f10;
            path.cubicTo(f24, f11, f25, f23, f25, CropImageView.DEFAULT_ASPECT_RATIO);
            path.cubicTo(f25, f22, f24, f20, CropImageView.DEFAULT_ASPECT_RATIO, f20);
        }
        PointF pointF2 = (PointF) this.f39203e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.f39205g.a(path);
        this.f39206h = true;
        return path;
    }
}
