package F9;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.ui.dev.ScanNestedScrollCoordinatorLayout;
import com.ugreen.uikit.widget.UButton;

/* JADX INFO: renamed from: F9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0220x implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScanNestedScrollCoordinatorLayout f2048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f2049b;
    public final UButton c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f2050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f2051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatImageView f2052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f2053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RecyclerView f2054h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RecyclerView f2055i;
    public final RecyclerView j;
    public final ConstraintLayout k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewStub f2056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewStub f2057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ViewStub f2058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ViewStub f2059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ViewStub f2060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TextView f2061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TextView f2062r;

    public C0220x(ScanNestedScrollCoordinatorLayout scanNestedScrollCoordinatorLayout, LinearLayout linearLayout, UButton uButton, LinearLayout linearLayout2, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout3, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, ConstraintLayout constraintLayout2, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3, ViewStub viewStub4, ViewStub viewStub5, TextView textView, TextView textView2) {
        this.f2048a = scanNestedScrollCoordinatorLayout;
        this.f2049b = linearLayout;
        this.c = uButton;
        this.f2050d = linearLayout2;
        this.f2051e = constraintLayout;
        this.f2052f = appCompatImageView;
        this.f2053g = linearLayout3;
        this.f2054h = recyclerView;
        this.f2055i = recyclerView2;
        this.j = recyclerView3;
        this.k = constraintLayout2;
        this.f2056l = viewStub;
        this.f2057m = viewStub2;
        this.f2058n = viewStub3;
        this.f2059o = viewStub4;
        this.f2060p = viewStub5;
        this.f2061q = textView;
        this.f2062r = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2048a;
    }
}
