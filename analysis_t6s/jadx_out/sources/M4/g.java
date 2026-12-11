package M4;

import android.view.KeyEvent;
import android.view.View;
import com.swmansion.rnscreens.C1401u;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f3374b;

    public /* synthetic */ g(KeyEvent.Callback callback, int i3) {
        this.f3373a = i3;
        this.f3374b = callback;
    }

    @Override // M4.a
    public final void b(View view, float f10) {
        switch (this.f3373a) {
            case 0:
                break;
            default:
                C1401u c1401u = (C1401u) this.f3374b;
                c1401u.f26204d = Math.max(f10, CropImageView.DEFAULT_ASPECT_RATIO);
                if (!c1401u.c) {
                    c1401u.d(c1401u.f26203b, c1401u.getReactHeight(), C1401u.c(c1401u, c1401u.f26204d), c1401u.f26205e);
                }
                break;
        }
    }

    @Override // M4.a
    public final void c(int i3, View view) {
        switch (this.f3373a) {
            case 0:
                if (i3 == 5) {
                    ((i) this.f3374b).cancel();
                }
                break;
            default:
                C1401u c1401u = (C1401u) this.f3374b;
                if (i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6) {
                    if (i3 == 3 || i3 == 4 || i3 == 6) {
                        c1401u.d(c1401u.f26203b, c1401u.getReactHeight(), c1401u.g(i3), c1401u.f26205e);
                    }
                }
                break;
        }
    }

    private final void d(View view, float f10) {
    }
}
