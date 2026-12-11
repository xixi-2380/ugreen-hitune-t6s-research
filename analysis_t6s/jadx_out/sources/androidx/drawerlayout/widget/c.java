package androidx.drawerlayout.widget;

import android.view.View;
import androidx.core.view.C0863b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends C0863b {
    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        if (h.includeChildForAccessibility(view)) {
            return;
        }
        eVar.f36229b = -1;
        eVar.f36228a.setParent(null);
    }
}
