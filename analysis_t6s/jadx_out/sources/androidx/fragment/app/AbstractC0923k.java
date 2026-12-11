package androidx.fragment.app;

import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0923k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J0 f13001a;

    public AbstractC0923k(J0 operation) {
        kotlin.jvm.internal.h.g(operation, "operation");
        this.f13001a = operation;
    }

    public final boolean a() {
        SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA;
        J0 j2 = this.f13001a;
        View view = j2.c.mView;
        if (view != null) {
            SpecialEffectsController$Operation$State.Companion.getClass();
            specialEffectsController$Operation$StateA = K0.a(view);
        } else {
            specialEffectsController$Operation$StateA = null;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = j2.f12924a;
        if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State) {
            return true;
        }
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
        return (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State2 || specialEffectsController$Operation$State == specialEffectsController$Operation$State2) ? false : true;
    }
}
