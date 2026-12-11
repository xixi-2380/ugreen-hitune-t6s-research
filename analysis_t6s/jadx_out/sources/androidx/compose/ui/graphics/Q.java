package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RenderEffect f11129a;

    public final RenderEffect a() {
        RenderEffect renderEffect = this.f11129a;
        if (renderEffect != null) {
            return renderEffect;
        }
        C0733p c0733p = (C0733p) this;
        RenderEffect renderEffectA = S.f11130a.a(null, c0733p.f11248b, c0733p.c, c0733p.f11249d);
        this.f11129a = renderEffectA;
        return renderEffectA;
    }
}
