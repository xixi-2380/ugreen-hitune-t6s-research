package J1;

import android.graphics.Matrix;
import android.graphics.Path;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import p031c5.o;
import p031c5.p;
import p031c5.q;
import p031c5.r;
import p031c5.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2860b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f2861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2863f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2864g = new ArrayList();

    public b() {
        d(CropImageView.DEFAULT_ASPECT_RATIO, 270.0f, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public void a(float f10) {
        float f11 = this.f2861d;
        if (f11 == f10) {
            return;
        }
        float f12 = ((f10 - f11) + 360.0f) % 360.0f;
        if (f12 > 180.0f) {
            return;
        }
        float f13 = this.f2860b;
        float f14 = this.c;
        q qVar = new q(f13, f14, f13, f14);
        qVar.f14134f = this.f2861d;
        qVar.f14135g = f12;
        ((ArrayList) this.f2864g).add(new o(qVar));
        this.f2861d = f10;
    }

    public void b(Matrix matrix, Path path) {
        ArrayList arrayList = (ArrayList) this.f2863f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((s) arrayList.get(i3)).a(matrix, path);
        }
    }

    public void c(float f10, float f11) {
        r rVar = new r();
        rVar.f14136b = f10;
        rVar.c = f11;
        ((ArrayList) this.f2863f).add(rVar);
        p pVar = new p(rVar, this.f2860b, this.c);
        float fB = pVar.b() + 270.0f;
        float fB2 = pVar.b() + 270.0f;
        a(fB);
        ((ArrayList) this.f2864g).add(pVar);
        this.f2861d = fB2;
        this.f2860b = f10;
        this.c = f11;
    }

    public void d(float f10, float f11, float f12) {
        this.f2859a = f10;
        this.f2860b = CropImageView.DEFAULT_ASPECT_RATIO;
        this.c = f10;
        this.f2861d = f11;
        this.f2862e = (f11 + f12) % 360.0f;
        ((ArrayList) this.f2863f).clear();
        ((ArrayList) this.f2864g).clear();
    }
}
