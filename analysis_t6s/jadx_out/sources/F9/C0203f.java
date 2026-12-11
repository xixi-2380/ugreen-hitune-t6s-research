package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: F9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0203f implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f1903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f1904b;
    public final LinearLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f1905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1908g;

    public C0203f(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, TextView textView3) {
        this.f1903a = linearLayout;
        this.f1904b = linearLayout2;
        this.c = linearLayout3;
        this.f1905d = linearLayout4;
        this.f1906e = textView;
        this.f1907f = textView2;
        this.f1908g = textView3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1903a;
    }
}
