package A4;

import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f57b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(Object obj, boolean z10, int i3) {
        this.f56a = i3;
        this.c = obj;
        this.f57b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f56a;
        Object obj = this.c;
        switch (i3) {
            case 0:
                this.f57b = false;
                int i10 = AspectRatioFrameLayout.f20879d;
                ((AspectRatioFrameLayout) obj).getClass();
                break;
            case 1:
                boolean z10 = this.f57b;
                y yVar = ((M5.d) ((M5.d) obj).f3401h.f3369e).f3396b;
                if (yVar != null) {
                    yVar.z(z10);
                }
                break;
            default:
                boolean z11 = this.f57b;
                p071f2.n.a();
                E4.c cVar = (E4.c) ((Z1.o) obj).f6469b;
                boolean z12 = cVar.f1245a;
                cVar.f1245a = z11;
                if (z12 != z11) {
                    ((Z1.n) cVar.f1246b).a(z11);
                }
                break;
        }
    }

    public b(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.f56a = 0;
        this.c = aspectRatioFrameLayout;
    }
}
