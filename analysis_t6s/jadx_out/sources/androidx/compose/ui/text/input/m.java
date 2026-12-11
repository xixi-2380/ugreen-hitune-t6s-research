package androidx.compose.ui.text.input;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f12325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12326b = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.text.input.InputMethodManagerImpl$imm$2
        {
            super(0);
        }

        @Override // p051dc.a
        public final InputMethodManager invoke() {
            Object systemService = this.this$0.f12325a.getContext().getSystemService("input_method");
            kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    });
    public final G1.b c;

    public m(View view) {
        this.f12325a = view;
        this.c = new G1.b(view);
    }
}
