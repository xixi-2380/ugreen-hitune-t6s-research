package androidx.compose.animation;

import androidx.compose.animation.core.W;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/animation/z;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class EnterExitTransitionElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f8103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.S f8104b;
    public final androidx.compose.animation.core.S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.S f8105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final A f8106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C f8107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f8108g;

    public EnterExitTransitionElement(W w, androidx.compose.animation.core.S s10, androidx.compose.animation.core.S s11, androidx.compose.animation.core.S s12, A a2, C c, t tVar) {
        this.f8103a = w;
        this.f8104b = s10;
        this.c = s11;
        this.f8105d = s12;
        this.f8106e = a2;
        this.f8107f = c;
        this.f8108g = tVar;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        return new z(this.f8103a, this.f8104b, this.c, this.f8105d, this.f8106e, this.f8107f, this.f8108g);
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        z zVar = (z) oVar;
        zVar.f8311n = this.f8103a;
        zVar.f8312o = this.f8104b;
        zVar.f8313p = this.c;
        zVar.f8314q = this.f8105d;
        zVar.f8315r = this.f8106e;
        zVar.f8316s = this.f8107f;
        zVar.f8317t = this.f8108g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return kotlin.jvm.internal.h.b(this.f8103a, enterExitTransitionElement.f8103a) && kotlin.jvm.internal.h.b(this.f8104b, enterExitTransitionElement.f8104b) && kotlin.jvm.internal.h.b(this.c, enterExitTransitionElement.c) && kotlin.jvm.internal.h.b(this.f8105d, enterExitTransitionElement.f8105d) && kotlin.jvm.internal.h.b(this.f8106e, enterExitTransitionElement.f8106e) && kotlin.jvm.internal.h.b(this.f8107f, enterExitTransitionElement.f8107f) && kotlin.jvm.internal.h.b(this.f8108g, enterExitTransitionElement.f8108g);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iHashCode = this.f8103a.hashCode() * 31;
        androidx.compose.animation.core.S s10 = this.f8104b;
        int iHashCode2 = (iHashCode + (s10 == null ? 0 : s10.hashCode())) * 31;
        androidx.compose.animation.core.S s11 = this.c;
        int iHashCode3 = (iHashCode2 + (s11 == null ? 0 : s11.hashCode())) * 31;
        androidx.compose.animation.core.S s12 = this.f8105d;
        return this.f8108g.hashCode() + ((this.f8107f.hashCode() + ((this.f8106e.hashCode() + ((iHashCode3 + (s12 != null ? s12.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f8103a + ", sizeAnimation=" + this.f8104b + ", offsetAnimation=" + this.c + ", slideAnimation=" + this.f8105d + ", enter=" + this.f8106e + ", exit=" + this.f8107f + ", graphicsLayerBlock=" + this.f8108g + ')';
    }
}
