package p085g5;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends g {
    @Override // p031c5.g
    public final void f(Canvas canvas) {
        if (this.f30501y.f30499q.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f30501y.f30499q);
        } else {
            canvas.clipRect(this.f30501y.f30499q, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }
}
