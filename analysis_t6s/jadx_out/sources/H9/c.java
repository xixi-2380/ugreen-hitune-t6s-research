package H9;

import Ba.l;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f2511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2512b;
    public final /* synthetic */ int c;

    public c(f fVar, RecyclerView recyclerView, int i3) {
        this.f2511a = fVar;
        this.f2512b = recyclerView;
        this.c = i3;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        view.removeOnLayoutChangeListener(this);
        f fVar = this.f2511a;
        RecyclerView recyclerView = this.f2512b;
        f.f(fVar, recyclerView);
        recyclerView.post(new l(fVar, recyclerView, this.c, 1));
    }
}
