package androidx.p011lifecycle;

import android.os.Bundle;
import androidx.p012savedstate.e;
import androidx.p012savedstate.f;
import java.util.Map;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.internal.h;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f13200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13201b;
    public Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13202d;

    public e0(f savedStateRegistry, final o0 o0Var) {
        h.g(savedStateRegistry, "savedStateRegistry");
        this.f13200a = savedStateRegistry;
        this.f13202d = d.b(new a() { // from class: androidx.lifecycle.SavedStateHandlesProvider$viewModel$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final f0 invoke() {
                return A.i(o0Var);
            }
        });
    }

    public final void a() {
        if (this.f13201b) {
            return;
        }
        Bundle bundleA = this.f13200a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleA != null) {
            bundle.putAll(bundleA);
        }
        this.c = bundle;
        this.f13201b = true;
    }

    @Override // androidx.p012savedstate.e
    public final Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((f0) this.f13202d.getValue()).f13203b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleSaveState = ((b0) entry.getValue()).f13190e.saveState();
            if (!h.b(bundleSaveState, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleSaveState);
            }
        }
        this.f13201b = false;
        return bundle;
    }
}
