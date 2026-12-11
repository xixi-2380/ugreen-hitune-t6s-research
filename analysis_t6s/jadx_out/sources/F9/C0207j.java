package F9;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: F9.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C0207j implements p015b1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f1934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecyclerView f1935b;

    public C0207j(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.f1934a = recyclerView;
        this.f1935b = recyclerView2;
    }

    @Override // p015b1.a
    public final View getRoot() {
        return this.f1934a;
    }
}
