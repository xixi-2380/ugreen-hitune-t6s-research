package androidx.fragment.app;

import android.os.Bundle;
import androidx.p011lifecycle.Lifecycle$Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements androidx.p012savedstate.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12919b;

    public /* synthetic */ I(Object obj, int i3) {
        this.f12918a = i3;
        this.f12919b = obj;
    }

    @Override // androidx.p012savedstate.e
    public final Bundle saveState() {
        switch (this.f12918a) {
            case 0:
                M m2 = (M) this.f12919b;
                m2.markFragmentsCreated();
                m2.mFragmentLifecycleRegistry.f(Lifecycle$Event.ON_STOP);
                return new Bundle();
            default:
                return ((AbstractC0924k0) this.f12919b).b0();
        }
    }
}
