package F9;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class P implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f1851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f1852b;
    public final View c;

    public P(RelativeLayout relativeLayout, TextView textView, View view) {
        this.f1851a = relativeLayout;
        this.f1852b = textView;
        this.c = view;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1851a;
    }
}
