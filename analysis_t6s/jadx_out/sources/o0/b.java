package o0;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import androidx.core.view.AbstractC0872f0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p085g5.j f36208a;

    public b(p085g5.j jVar) {
        this.f36208a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f36208a.equals(((b) obj).f36208a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f36208a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z10) {
        p085g5.k kVar = (p085g5.k) this.f36208a.f30506b;
        AutoCompleteTextView autoCompleteTextView = kVar.f30510h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        CheckableImageButton checkableImageButton = kVar.f30542d;
        int i3 = z10 ? 2 : 1;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        checkableImageButton.setImportantForAccessibility(i3);
    }
}
