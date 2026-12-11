package M2;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f3335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O2.b f3336b;

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            O2.b bVar = this.f3336b;
            if (bVar != null && !bVar.f3867a) {
                p252u2.a.r(I2.c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(bVar)), Integer.valueOf(System.identityHashCode(bVar.f3870e)), bVar.toString());
                bVar.f3868b = true;
                bVar.c = true;
                bVar.b();
            }
            super.draw(canvas);
            Drawable drawable = this.f3335a;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f3335a.draw(canvas);
            }
        }
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        O2.b bVar = this.f3336b;
        if (bVar != null) {
            bVar.e(z10);
        }
        return super.setVisible(z10, z11);
    }
}
