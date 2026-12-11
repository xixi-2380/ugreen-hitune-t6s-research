package androidx.p011lifecycle;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Lifecycle$State f13144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0966y f13145b;

    public final void a(C c, Lifecycle$Event lifecycle$Event) {
        Lifecycle$State targetState = lifecycle$Event.getTargetState();
        Lifecycle$State state1 = this.f13144a;
        h.g(state1, "state1");
        if (targetState != null && targetState.compareTo(state1) < 0) {
            state1 = targetState;
        }
        this.f13144a = state1;
        this.f13145b.onStateChanged(c, lifecycle$Event);
        this.f13144a = targetState;
    }
}
