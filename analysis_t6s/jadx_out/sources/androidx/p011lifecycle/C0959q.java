package androidx.p011lifecycle;

import kotlin.jvm.internal.h;

/* JADX INFO: renamed from: androidx.lifecycle.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0959q {
    public static Lifecycle$Event a(Lifecycle$State state) {
        h.g(state, "state");
        int i3 = AbstractC0958p.f13218a[state.ordinal()];
        if (i3 == 1) {
            return Lifecycle$Event.ON_DESTROY;
        }
        if (i3 == 2) {
            return Lifecycle$Event.ON_STOP;
        }
        if (i3 != 3) {
            return null;
        }
        return Lifecycle$Event.ON_PAUSE;
    }

    public static Lifecycle$Event b(Lifecycle$State state) {
        h.g(state, "state");
        int i3 = AbstractC0958p.f13218a[state.ordinal()];
        if (i3 == 1) {
            return Lifecycle$Event.ON_START;
        }
        if (i3 == 2) {
            return Lifecycle$Event.ON_RESUME;
        }
        if (i3 != 5) {
            return null;
        }
        return Lifecycle$Event.ON_CREATE;
    }

    public static Lifecycle$Event c(Lifecycle$State state) {
        h.g(state, "state");
        int i3 = AbstractC0958p.f13218a[state.ordinal()];
        if (i3 == 1) {
            return Lifecycle$Event.ON_CREATE;
        }
        if (i3 == 2) {
            return Lifecycle$Event.ON_START;
        }
        if (i3 != 3) {
            return null;
        }
        return Lifecycle$Event.ON_RESUME;
    }
}
