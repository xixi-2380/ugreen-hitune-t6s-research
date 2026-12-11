package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: F9.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0215s implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f2010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Eb.b f2011b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f2012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinearLayout f2013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f2014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f2015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f2016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f2017i;
    public final TextView j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f2018l;

    public C0215s(LinearLayout linearLayout, Eb.b bVar, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, TextView textView, TextView textView2, TextView textView3) {
        this.f2010a = linearLayout;
        this.f2011b = bVar;
        this.c = imageView;
        this.f2012d = linearLayout2;
        this.f2013e = linearLayout3;
        this.f2014f = linearLayout4;
        this.f2015g = linearLayout5;
        this.f2016h = linearLayout6;
        this.f2017i = linearLayout7;
        this.j = textView;
        this.k = textView2;
        this.f2018l = textView3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2010a;
    }
}
