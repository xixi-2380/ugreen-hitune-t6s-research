package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.commonui.view.ShapeTextView;

/* JADX INFO: renamed from: F9.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0211n implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Group f1963b;
    public final Group c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f1964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f1965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f1966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RecyclerView f1967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Eb.b f1968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f1969i;
    public final ShapeTextView j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f1970l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ShapeTextView f1971m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f1972n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TextView f1973o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final TextView f1974p;

    public C0211n(ConstraintLayout constraintLayout, Group group, Group group2, Group group3, ImageView imageView, ImageView imageView2, RecyclerView recyclerView, Eb.b bVar, TextView textView, ShapeTextView shapeTextView, TextView textView2, TextView textView3, ShapeTextView shapeTextView2, TextView textView4, TextView textView5, TextView textView6) {
        this.f1962a = constraintLayout;
        this.f1963b = group;
        this.c = group2;
        this.f1964d = group3;
        this.f1965e = imageView;
        this.f1966f = imageView2;
        this.f1967g = recyclerView;
        this.f1968h = bVar;
        this.f1969i = textView;
        this.j = shapeTextView;
        this.k = textView2;
        this.f1970l = textView3;
        this.f1971m = shapeTextView2;
        this.f1972n = textView4;
        this.f1973o = textView5;
        this.f1974p = textView6;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1962a;
    }
}
