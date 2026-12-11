package F9;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: F9.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0198a implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f1874b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f1875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f1876e;

    public C0198a(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, RecyclerView recyclerView, TextView textView2) {
        this.f1873a = constraintLayout;
        this.f1874b = constraintLayout2;
        this.c = textView;
        this.f1875d = recyclerView;
        this.f1876e = textView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1873a;
    }
}
