package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public L0 f12732a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12733b;
    public final /* synthetic */ B c;

    public V(View view, B b10) {
        this.f12733b = view;
        this.c = b10;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        L0 l0G = L0.g(view, windowInsets);
        int i3 = Build.VERSION.SDK_INT;
        B b10 = this.c;
        if (i3 < 30) {
            W.a(windowInsets, this.f12733b);
            if (l0G.equals(this.f12732a)) {
                return b10.onApplyWindowInsets(view, l0G).f();
            }
        }
        this.f12732a = l0G;
        L0 l0OnApplyWindowInsets = b10.onApplyWindowInsets(view, l0G);
        if (i3 >= 30) {
            return l0OnApplyWindowInsets.f();
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        U.c(view);
        return l0OnApplyWindowInsets.f();
    }
}
