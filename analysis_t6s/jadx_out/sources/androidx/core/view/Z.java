package androidx.core.view;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Z {
    public static int a(View view) {
        return view.getImportantForAutofill();
    }

    public static void b(View view, int i3) {
        view.setImportantForAutofill(i3);
    }
}
