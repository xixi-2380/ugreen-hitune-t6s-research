package androidx.compose.animation.core;

/* JADX INFO: renamed from: androidx.compose.animation.core.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0377e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0380h f8231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimationEndReason f8232b;

    public C0377e(C0380h c0380h, AnimationEndReason animationEndReason) {
        this.f8231a = c0380h;
        this.f8232b = animationEndReason;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + this.f8232b + ", endState=" + this.f8231a + ')';
    }
}
