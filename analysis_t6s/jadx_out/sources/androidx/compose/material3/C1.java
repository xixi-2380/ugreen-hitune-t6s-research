package androidx.compose.material3;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1 implements AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener, androidx.compose.runtime.Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0682i0 f9817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f9818b;

    public C1() {
        Boolean bool = Boolean.FALSE;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9817a = C0663c.J(bool, t3);
        this.f9818b = C0663c.J(bool, t3);
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return Boolean.valueOf(((Boolean) this.f9817a.getValue()).booleanValue() && ((Boolean) this.f9818b.getValue()).booleanValue());
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z10) {
        this.f9817a.setValue(Boolean.valueOf(z10));
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        this.f9818b.setValue(Boolean.valueOf(z10));
    }
}
