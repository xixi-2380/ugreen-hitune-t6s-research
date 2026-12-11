package F9;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: F9.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0208k implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f1939b;

    public C0208k(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.f1938a = constraintLayout;
        this.f1939b = recyclerView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1938a;
    }
}
