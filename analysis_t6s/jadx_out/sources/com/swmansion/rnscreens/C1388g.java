package com.swmansion.rnscreens;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.swmansion.rnscreens.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1388g implements androidx.core.view.B, LifecycleEventListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f26168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f26169e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1388g f26166a = new C1388g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f26167b = new HashSet();
    public static WeakReference c = new WeakReference(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f26170f = true;

    @Override // androidx.core.view.B
    public final L0 onApplyWindowInsets(View v3, L0 l3) {
        kotlin.jvm.internal.h.g(v3, "v");
        L0 l0J = f26170f ? AbstractC0872f0.j(v3, l3) : l3;
        kotlin.jvm.internal.h.d(l0J);
        Iterator it = f26167b.iterator();
        while (it.hasNext()) {
            l0J = ((androidx.core.view.B) it.next()).onApplyWindowInsets(v3, l3);
            kotlin.jvm.internal.h.f(l0J, "onApplyWindowInsets(...)");
        }
        return l0J;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        View view = (View) c.get();
        if (f26168d && view != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            androidx.core.view.W.m(view, null);
            f26168d = false;
            c.clear();
        }
        f26169e = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }
}
