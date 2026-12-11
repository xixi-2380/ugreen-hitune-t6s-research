package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f9590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputMethodManager f9591b;

    public f(View view) {
        this.f9590a = view;
    }

    public final InputMethodManager a() {
        InputMethodManager inputMethodManager = this.f9591b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = this.f9590a.getContext().getSystemService("input_method");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.f9591b = inputMethodManager2;
        return inputMethodManager2;
    }

    @Override // androidx.compose.foundation.text2.input.internal.e
    public final void sendKeyEvent(KeyEvent keyEvent) {
        a().dispatchKeyEventFromInputMethod(this.f9590a, keyEvent);
    }
}
