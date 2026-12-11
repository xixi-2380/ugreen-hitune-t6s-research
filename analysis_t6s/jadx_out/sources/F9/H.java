package F9;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.uikit.widget.UStateView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f1814b;
    public final Eb.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SmartRefreshLayout f1816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AppCompatTextView f1817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f1818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final UStateView f1819h;

    public H(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Eb.f fVar, RecyclerView recyclerView, SmartRefreshLayout smartRefreshLayout, AppCompatTextView appCompatTextView, TextView textView, UStateView uStateView) {
        this.f1813a = constraintLayout;
        this.f1814b = constraintLayout2;
        this.c = fVar;
        this.f1815d = recyclerView;
        this.f1816e = smartRefreshLayout;
        this.f1817f = appCompatTextView;
        this.f1818g = textView;
        this.f1819h = uStateView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1813a;
    }
}
