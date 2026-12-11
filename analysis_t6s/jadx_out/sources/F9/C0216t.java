package F9;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: F9.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0216t implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f2019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f2020b;

    public C0216t(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.f2019a = constraintLayout;
        this.f2020b = recyclerView;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2019a;
    }
}
