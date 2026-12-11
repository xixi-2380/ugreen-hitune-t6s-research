package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatEditText f1781b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f1782d;

    public C(LinearLayout linearLayout, AppCompatEditText appCompatEditText, TextView textView, TextView textView2) {
        this.f1780a = linearLayout;
        this.f1781b = appCompatEditText;
        this.c = textView;
        this.f1782d = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1780a;
    }
}
