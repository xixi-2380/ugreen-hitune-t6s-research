package X1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5602b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f5601a = i3;
        this.f5602b = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f5601a) {
            case 1:
                return ((Drawable.ConstantState) this.f5602b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f5601a) {
            case 0:
                return 0;
            default:
                return ((Drawable.ConstantState) this.f5602b).getChangingConfigurations();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f5601a) {
            case 0:
                return new d(this);
            default:
                Z0.f fVar = new Z0.f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5602b).newDrawable();
                fVar.f6399b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f6397g);
                return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f5601a) {
            case 0:
                return new d(this);
            default:
                Z0.f fVar = new Z0.f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5602b).newDrawable(resources);
                fVar.f6399b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f6397g);
                return fVar;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f5601a) {
            case 1:
                Z0.f fVar = new Z0.f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f5602b).newDrawable(resources, theme);
                fVar.f6399b = drawableNewDrawable;
                drawableNewDrawable.setCallback(fVar.f6397g);
                return fVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
