package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.uikit.widget.UListItemView;
import com.ugreen.uikit.widget.UStateInputView;
import com.ugreen.uikit.widget.UTermsView;

/* JADX INFO: renamed from: F9.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0218v implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f2028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f2029b;
    public final UListItemView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f2030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UTermsView f2031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f2032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UStateInputView f2033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final UStateInputView f2034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final UStateInputView f2035i;

    public C0218v(ConstraintLayout constraintLayout, View view, UListItemView uListItemView, RecyclerView recyclerView, UTermsView uTermsView, TextView textView, UStateInputView uStateInputView, UStateInputView uStateInputView2, UStateInputView uStateInputView3) {
        this.f2028a = constraintLayout;
        this.f2029b = view;
        this.c = uListItemView;
        this.f2030d = recyclerView;
        this.f2031e = uTermsView;
        this.f2032f = textView;
        this.f2033g = uStateInputView;
        this.f2034h = uStateInputView2;
        this.f2035i = uStateInputView3;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2028a;
    }
}
