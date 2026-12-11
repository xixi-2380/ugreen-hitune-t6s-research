package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f1779b;
    public final TextView c;

    public B(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f1778a = linearLayout;
        this.f1779b = textView;
        this.c = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1778a;
    }
}
