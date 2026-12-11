package p085g5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends p031c5.g {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f30500z = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e f30501y;

    @Override // p031c5.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f30501y = new e(this.f30501y);
        return this;
    }

    public final void o(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f30501y.f30499q;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }
}
