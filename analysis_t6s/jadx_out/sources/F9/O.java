package F9;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aitsuki.swipe.SwipeLayout;
import com.ugreen.uikit.widget.UCheckBox;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class O implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwipeLayout f1846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UCheckBox f1847b;
    public final RelativeLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f1848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1850f;

    public O(SwipeLayout swipeLayout, UCheckBox uCheckBox, RelativeLayout relativeLayout, View view, TextView textView, TextView textView2) {
        this.f1846a = swipeLayout;
        this.f1847b = uCheckBox;
        this.c = relativeLayout;
        this.f1848d = view;
        this.f1849e = textView;
        this.f1850f = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1846a;
    }
}
