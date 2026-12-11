package androidx.core.view;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N0 extends M0 {
    @Override // androidx.core.view.AbstractC0880j0
    public final void i(boolean z10) {
        if (!z10) {
            o(16);
            return;
        }
        Window window = this.f12716e;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        n(16);
    }
}
