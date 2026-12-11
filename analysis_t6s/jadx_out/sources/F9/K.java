package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aitsuki.swipe.SwipeLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwipeLayout f1828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f1829b;
    public final SwipeLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f1830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RelativeLayout f1831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RelativeLayout f1832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f1833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f1834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f1835i;
    public final TextView j;
    public final TextView k;

    public K(SwipeLayout swipeLayout, ImageView imageView, SwipeLayout swipeLayout2, ImageView imageView2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f1828a = swipeLayout;
        this.f1829b = imageView;
        this.c = swipeLayout2;
        this.f1830d = imageView2;
        this.f1831e = relativeLayout;
        this.f1832f = relativeLayout2;
        this.f1833g = view;
        this.f1834h = textView;
        this.f1835i = textView2;
        this.j = textView3;
        this.k = textView4;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1828a;
    }
}
