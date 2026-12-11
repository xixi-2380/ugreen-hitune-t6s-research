package H9;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2509a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2510b;
    public final /* synthetic */ ViewGroup c;

    public b(f fVar, RecyclerView recyclerView) {
        this.f2510b = fVar;
        this.c = recyclerView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        switch (this.f2509a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                f.f((f) this.f2510b, (RecyclerView) this.c);
                break;
            default:
                View view2 = (View) this.f2510b;
                if (view2.getVisibility() == 0) {
                    ((f5.g) this.c).c(view2);
                }
                break;
        }
    }

    public b(f5.g gVar, View view) {
        this.c = gVar;
        this.f2510b = view;
    }
}
