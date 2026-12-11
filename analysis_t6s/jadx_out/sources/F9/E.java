package F9;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.uikit.widget.UStateView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1790b;
    public final Group c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f1791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f1792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Eb.f f1793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RecyclerView f1794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SmartRefreshLayout f1795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AppCompatTextView f1796i;
    public final TextView j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextView f1797l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final UStateView f1798m;

    public E(ConstraintLayout constraintLayout, View view, Group group, Group group2, ImageView imageView, Eb.f fVar, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, AppCompatTextView appCompatTextView, TextView textView, TextView textView2, TextView textView3, UStateView uStateView) {
        this.f1789a = constraintLayout;
        this.f1790b = view;
        this.c = group;
        this.f1791d = group2;
        this.f1792e = imageView;
        this.f1793f = fVar;
        this.f1794g = recyclerView;
        this.f1795h = smartRefreshLayout;
        this.f1796i = appCompatTextView;
        this.j = textView;
        this.k = textView2;
        this.f1797l = textView3;
        this.f1798m = uStateView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1789a;
    }
}
