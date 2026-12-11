package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RelativeLayout f1839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1840b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f1841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f1845h;

    public N(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f1839a = relativeLayout;
        this.f1840b = imageView;
        this.c = imageView2;
        this.f1841d = imageView3;
        this.f1842e = textView;
        this.f1843f = textView2;
        this.f1844g = textView3;
        this.f1845h = view;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1839a;
    }
}
