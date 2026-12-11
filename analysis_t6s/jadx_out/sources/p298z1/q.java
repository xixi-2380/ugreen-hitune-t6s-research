package p298z1;

import A3.a;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f39485i;

    public q(a aVar, Object obj) {
        super(Collections.EMPTY_LIST);
        k(aVar);
        this.f39485i = obj;
    }

    @Override // p298z1.d
    public final float c() {
        return 1.0f;
    }

    @Override // p298z1.d
    public final Object f() {
        a aVar = this.f39436e;
        Object obj = this.f39485i;
        float f10 = this.f39435d;
        return aVar.I0(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, obj, obj, f10, f10, f10);
    }

    @Override // p298z1.d
    public final Object g(J1.a aVar, float f10) {
        return f();
    }

    @Override // p298z1.d
    public final void i() {
        if (this.f39436e != null) {
            super.i();
        }
    }

    @Override // p298z1.d
    public final void j(float f10) {
        this.f39435d = f10;
    }
}
