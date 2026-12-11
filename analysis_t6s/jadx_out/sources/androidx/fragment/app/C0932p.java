package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: renamed from: androidx.fragment.app.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0932p extends AbstractC0923k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13072b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0932p(J0 j2, boolean z10, boolean z11) {
        super(j2);
        H h10 = j2.c;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = j2.f12924a;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        this.f13072b = specialEffectsController$Operation$State == specialEffectsController$Operation$State2 ? z10 ? h10.getReenterTransition() : h10.getEnterTransition() : z10 ? h10.getReturnTransition() : h10.getExitTransition();
        this.c = j2.f12924a == specialEffectsController$Operation$State2 ? z10 ? h10.getAllowReturnTransitionOverlap() : h10.getAllowEnterTransitionOverlap() : true;
        this.f13073d = z11 ? z10 ? h10.getSharedElementReturnTransition() : h10.getSharedElementEnterTransition() : null;
    }

    public final E0 b() {
        Object obj = this.f13072b;
        E0 e0C = c(obj);
        Object obj2 = this.f13073d;
        E0 e0C2 = c(obj2);
        if (e0C == null || e0C2 == null || e0C == e0C2) {
            return e0C == null ? e0C2 : e0C;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f13001a.c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    public final E0 c(Object obj) {
        if (obj == null) {
            return null;
        }
        C0 c10 = x0.f13132a;
        if (obj instanceof Transition) {
            return c10;
        }
        E0 e10 = x0.f13133b;
        if (e10 != null && e10.g(obj)) {
            return e10;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f13001a.c + " is not a valid framework Transition or AndroidX Transition");
    }
}
