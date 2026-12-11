package Y4;

import Y0.C0276b;
import android.animation.ObjectAnimator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends S1.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0276b f6218i = new C0276b("animationFraction", 8, Float.class);
    public ObjectAnimator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B0.a f6219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f6220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6223h;

    public m(p pVar) {
        super(3);
        this.f6221f = 1;
        this.f6220e = pVar;
        this.f6219d = new B0.a(1);
    }

    @Override // S1.c
    public final void c() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // S1.c
    public final void o() {
        x();
    }

    @Override // S1.c
    public final void v() {
        if (this.c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f6218i, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            this.c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.c.setInterpolator(null);
            this.c.setRepeatCount(-1);
            this.c.addListener(new J4.a(this, 4));
        }
        x();
        this.c.start();
    }

    public final void x() {
        this.f6222g = true;
        this.f6221f = 1;
        for (i iVar : (ArrayList) this.f4634b) {
            p pVar = this.f6220e;
            iVar.c = pVar.c[0];
            iVar.f6210d = pVar.f6239g / 2;
        }
    }

    @Override // S1.c
    public final void t() {
    }

    @Override // S1.c
    public final void w() {
    }

    @Override // S1.c
    public final void s(c cVar) {
    }
}
