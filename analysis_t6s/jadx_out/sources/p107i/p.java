package p107i;

import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0882k0;
import com.jieli.lib.gif.GifError;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f30975b;

    public /* synthetic */ p(y yVar, int i3) {
        this.f30974a = i3;
        this.f30975b = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f30974a) {
            case 0:
                y yVar = this.f30975b;
                if ((yVar.f31026Z & 1) != 0) {
                    yVar.C(0);
                }
                if ((yVar.f31026Z & 4096) != 0) {
                    yVar.C(GifError.ERR_D_DATA_TOO_BIG);
                }
                yVar.f31025Y = false;
                yVar.f31026Z = 0;
                break;
            default:
                y yVar2 = this.f30975b;
                yVar2.w.showAtLocation(yVar2.f31044v, 55, 0, 0);
                C0882k0 c0882k0 = yVar2.f31045y;
                if (c0882k0 != null) {
                    c0882k0.b();
                }
                if (yVar2.f31046z && (viewGroup = yVar2.f31002A) != null && viewGroup.isLaidOut()) {
                    yVar2.f31044v.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    C0882k0 c0882k0A = AbstractC0872f0.a(yVar2.f31044v);
                    c0882k0A.a(1.0f);
                    yVar2.f31045y = c0882k0A;
                    c0882k0A.d(new q(this, 0));
                } else {
                    yVar2.f31044v.setAlpha(1.0f);
                    yVar2.f31044v.setVisibility(0);
                }
                break;
        }
    }
}
