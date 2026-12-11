package H9;

import L3.i;
import androidx.recyclerview.widget.AbstractC1014x0;
import androidx.recyclerview.widget.C1017z;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AbstractC1014x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2518b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f2517a = i3;
        this.f2518b = obj;
    }

    @Override // androidx.recyclerview.widget.AbstractC1014x0
    public final void onScrolled(RecyclerView recyclerView, int i3, int i10) {
        switch (this.f2517a) {
            case 0:
                f.g((f) this.f2518b, recyclerView);
                break;
            case 1:
                ((i) this.f2518b).b();
                break;
            default:
                C1017z c1017z = (C1017z) this.f2518b;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i11 = c1017z.f13559a;
                int iComputeVerticalScrollRange = c1017z.f13574s.computeVerticalScrollRange();
                int i12 = c1017z.f13573r;
                c1017z.f13575t = iComputeVerticalScrollRange - i12 > 0 && i12 >= i11;
                int iComputeHorizontalScrollRange = c1017z.f13574s.computeHorizontalScrollRange();
                int i13 = c1017z.f13572q;
                boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= i11;
                c1017z.f13576u = z10;
                boolean z11 = c1017z.f13575t;
                if (z11 || z10) {
                    if (z11) {
                        float f10 = i12;
                        c1017z.f13567l = (int) ((((f10 / 2.0f) + iComputeVerticalScrollOffset) * f10) / iComputeVerticalScrollRange);
                        c1017z.k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
                    }
                    if (c1017z.f13576u) {
                        float f11 = iComputeHorizontalScrollOffset;
                        float f12 = i13;
                        c1017z.f13570o = (int) ((((f12 / 2.0f) + f11) * f12) / iComputeHorizontalScrollRange);
                        c1017z.f13569n = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
                    }
                    int i14 = c1017z.f13577v;
                    if (i14 == 0 || i14 == 1) {
                        c1017z.d(1);
                    }
                } else if (c1017z.f13577v != 0) {
                    c1017z.d(0);
                }
                break;
        }
    }
}
