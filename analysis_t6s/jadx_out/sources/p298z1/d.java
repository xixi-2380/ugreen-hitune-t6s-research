package p298z1;

import A3.a;
import android.view.animation.Interpolator;
import com.airbnb.lottie.AbstractC1027c;
import com.airbnb.lottie.AsyncUpdates;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import w2.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final b c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f39436e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f39433a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39434b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f39435d = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f39437f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f39438g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39439h = -1.0f;

    public d(List list) {
        b aVar;
        if (list.isEmpty()) {
            aVar = new c(27);
        } else {
            aVar = list.size() == 1 ? new L3.a(list) : new c(list);
        }
        this.c = aVar;
    }

    public final void a(a aVar) {
        this.f39433a.add(aVar);
    }

    public final J1.a b() {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        return this.c.e();
    }

    public float c() {
        if (this.f39439h == -1.0f) {
            this.f39439h = this.c.n();
        }
        return this.f39439h;
    }

    public final float d() {
        Interpolator interpolator;
        J1.a aVarB = b();
        return (aVarB == null || aVarB.c() || (interpolator = aVarB.f2848d) == null) ? CropImageView.DEFAULT_ASPECT_RATIO : interpolator.getInterpolation(e());
    }

    public final float e() {
        if (this.f39434b) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        J1.a aVarB = b();
        return aVarB.c() ? CropImageView.DEFAULT_ASPECT_RATIO : (this.f39435d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.f39436e == null && this.c.c(fE) && !l()) {
            return this.f39437f;
        }
        J1.a aVarB = b();
        Interpolator interpolator = aVarB.f2849e;
        Interpolator interpolator2 = aVarB.f2850f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f39437f = objG;
        return objG;
    }

    public abstract Object g(J1.a aVar, float f10);

    public Object h(J1.a aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f39433a;
            if (i3 >= arrayList.size()) {
                AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
                return;
            } else {
                ((a) arrayList.get(i3)).a();
                i3++;
            }
        }
    }

    public void j(float f10) {
        AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
        b bVar = this.c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f39438g == -1.0f) {
            this.f39438g = bVar.h();
        }
        float f11 = this.f39438g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f39438g = bVar.h();
            }
            f10 = this.f39438g;
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f39435d) {
            return;
        }
        this.f39435d = f10;
        if (bVar.f(f10)) {
            i();
        }
    }

    public final void k(a aVar) {
        a aVar2 = this.f39436e;
        if (aVar2 != null) {
            aVar2.getClass();
        }
        this.f39436e = aVar;
    }

    public boolean l() {
        return false;
    }
}
