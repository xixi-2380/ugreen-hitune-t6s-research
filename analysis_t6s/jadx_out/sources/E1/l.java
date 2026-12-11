package E1;

import android.graphics.PointF;
import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f1214b;
    public boolean c;

    public l(PointF pointF, boolean z10, List list) {
        this.f1214b = pointF;
        this.c = z10;
        this.f1213a = new ArrayList(list);
    }

    public final void a(float f10, float f11) {
        if (this.f1214b == null) {
            this.f1214b = new PointF();
        }
        this.f1214b.set(f10, f11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f1213a.size());
        sb2.append("closed=");
        return d1.u(sb2, this.c, '}');
    }

    public l() {
        this.f1213a = new ArrayList();
    }
}
