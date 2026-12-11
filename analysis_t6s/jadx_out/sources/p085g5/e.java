package p085g5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p031c5.f;
import p031c5.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f30499q;

    public e(k kVar, RectF rectF) {
        super(kVar);
        this.f30499q = rectF;
    }

    @Override // p031c5.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        f fVar = new f(this);
        fVar.f30501y = this;
        fVar.invalidateSelf();
        return fVar;
    }

    public e(e eVar) {
        super(eVar);
        this.f30499q = eVar.f30499q;
    }
}
