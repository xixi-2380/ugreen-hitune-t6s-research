package p138k9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f33782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f33783b;
    public final TextView c;

    public a(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f33782a = linearLayout;
        this.f33783b = textView;
        this.c = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f33782a;
    }
}
