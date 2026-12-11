package N4;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.button.MaterialButton;
import com.ugreen.iot.R;
import java.util.WeakHashMap;
import p031c5.f;
import p031c5.g;
import p031c5.k;
import p031c5.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f3722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f3723b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f3729i;
    public ColorStateList j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f3730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f3731m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3735q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f3737s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3738t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3732n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3733o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3734p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3736r = true;

    public c(MaterialButton materialButton, k kVar) {
        this.f3722a = materialButton;
        this.f3723b = kVar;
    }

    public final u a() {
        RippleDrawable rippleDrawable = this.f3737s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f3737s.getNumberOfLayers() > 2 ? (u) this.f3737s.getDrawable(2) : (u) this.f3737s.getDrawable(1);
    }

    public final g b(boolean z10) {
        RippleDrawable rippleDrawable = this.f3737s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f3737s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f3723b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i3, int i10) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        MaterialButton materialButton = this.f3722a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i11 = this.f3725e;
        int i12 = this.f3726f;
        this.f3726f = i10;
        this.f3725e = i3;
        if (!this.f3733o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i3) - i11, paddingEnd, (paddingBottom + i10) - i12);
    }

    public final void e() {
        g gVar = new g(this.f3723b);
        MaterialButton materialButton = this.f3722a;
        gVar.i(materialButton.getContext());
        gVar.setTintList(this.j);
        PorterDuff.Mode mode = this.f3729i;
        if (mode != null) {
            gVar.setTintMode(mode);
        }
        float f10 = this.f3728h;
        ColorStateList colorStateList = this.k;
        gVar.f14079a.j = f10;
        gVar.invalidateSelf();
        f fVar = gVar.f14079a;
        if (fVar.f14068d != colorStateList) {
            fVar.f14068d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f3723b);
        gVar2.setTint(0);
        float f11 = this.f3728h;
        int iX = this.f3732n ? J.c.x(R.attr.colorSurface, materialButton) : 0;
        gVar2.f14079a.j = f11;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iX);
        f fVar2 = gVar2.f14079a;
        if (fVar2.f14068d != colorStateListValueOf) {
            fVar2.f14068d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f3723b);
        this.f3731m = gVar3;
        gVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(p004a5.a.c(this.f3730l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.c, this.f3725e, this.f3724d, this.f3726f), this.f3731m);
        this.f3737s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.j(this.f3738t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f10 = this.f3728h;
            ColorStateList colorStateList = this.k;
            gVarB.f14079a.j = f10;
            gVarB.invalidateSelf();
            f fVar = gVarB.f14079a;
            if (fVar.f14068d != colorStateList) {
                fVar.f14068d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f11 = this.f3728h;
                int iX = this.f3732n ? J.c.x(R.attr.colorSurface, this.f3722a) : 0;
                gVarB2.f14079a.j = f11;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iX);
                f fVar2 = gVarB2.f14079a;
                if (fVar2.f14068d != colorStateListValueOf) {
                    fVar2.f14068d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
