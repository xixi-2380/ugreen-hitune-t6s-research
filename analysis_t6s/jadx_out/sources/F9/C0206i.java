package F9;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.uikit.widget.UButton;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: renamed from: F9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0206i implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1928b;
    public final RecyclerView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UButton f1929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UStateInputView f1930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final UStateInputView f1931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UStateInputView f1932g;

    public C0206i(ConstraintLayout constraintLayout, View view, RecyclerView recyclerView, UButton uButton, UStateInputView uStateInputView, UStateInputView uStateInputView2, UStateInputView uStateInputView3) {
        this.f1927a = constraintLayout;
        this.f1928b = view;
        this.c = recyclerView;
        this.f1929d = uButton;
        this.f1930e = uStateInputView;
        this.f1931f = uStateInputView2;
        this.f1932g = uStateInputView3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1927a;
    }
}
