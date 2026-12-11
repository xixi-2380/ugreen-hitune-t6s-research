package F9;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.commonui.view.ScanLoadingView;

/* JADX INFO: renamed from: F9.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0219w implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f2036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f2037b;
    public final ImageView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScanLoadingView f2038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Eb.a f2039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayoutCompat f2040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SmartRefreshLayout f2041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RecyclerView f2042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RecyclerView f2043i;
    public final RecyclerView j;
    public final ViewStub k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewStub f2044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextView f2045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TextView f2046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final View f2047o;

    public C0219w(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ScanLoadingView scanLoadingView, Eb.a aVar, LinearLayoutCompat linearLayoutCompat, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, ViewStub viewStub, ViewStub viewStub2, TextView textView, TextView textView2, View view) {
        this.f2036a = constraintLayout;
        this.f2037b = constraintLayout2;
        this.c = imageView;
        this.f2038d = scanLoadingView;
        this.f2039e = aVar;
        this.f2040f = linearLayoutCompat;
        this.f2041g = smartRefreshLayout;
        this.f2042h = recyclerView;
        this.f2043i = recyclerView2;
        this.j = recyclerView3;
        this.k = viewStub;
        this.f2044l = viewStub2;
        this.f2045m = textView;
        this.f2046n = textView2;
        this.f2047o = view;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2036a;
    }
}
