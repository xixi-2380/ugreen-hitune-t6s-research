package F9;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: renamed from: F9.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0204g implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NestedScrollView f1911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UButton f1912b;
    public final UButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f1913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f1915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f1917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f1918i;

    public C0204g(NestedScrollView nestedScrollView, UButton uButton, UButton uButton2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f1911a = nestedScrollView;
        this.f1912b = uButton;
        this.c = uButton2;
        this.f1913d = linearLayout;
        this.f1914e = textView;
        this.f1915f = textView2;
        this.f1916g = textView3;
        this.f1917h = textView4;
        this.f1918i = textView5;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1911a;
    }
}
