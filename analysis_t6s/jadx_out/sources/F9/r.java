package F9;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f2008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f2009b;

    public r(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.f2008a = recyclerView;
        this.f2009b = recyclerView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f2008a;
    }
}
