package H9;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f2514b;
    public final /* synthetic */ f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2516e;

    public /* synthetic */ d(View view, f fVar, RecyclerView recyclerView, int i3, int i10) {
        this.f2513a = i10;
        this.f2514b = view;
        this.c = fVar;
        this.f2515d = recyclerView;
        this.f2516e = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2513a) {
            case 0:
                int i3 = this.f2516e;
                f fVar = this.c;
                RecyclerView recyclerView = this.f2515d;
                if (f.e(fVar, recyclerView, i3)) {
                    f.g(fVar, recyclerView);
                    fVar.f2524g = true;
                    recyclerView.setVisibility(0);
                }
                break;
            default:
                int i10 = this.f2516e;
                f fVar2 = this.c;
                RecyclerView recyclerView2 = this.f2515d;
                if (f.e(fVar2, recyclerView2, i10)) {
                    f.g(fVar2, recyclerView2);
                }
                break;
        }
    }
}
