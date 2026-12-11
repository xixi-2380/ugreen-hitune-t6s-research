package p107i;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.U;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import p095h3.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0880j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M f30883f;

    public /* synthetic */ K(M m2, int i3) {
        this.f30882e = i3;
        this.f30883f = m2;
    }

    @Override // androidx.core.view.InterfaceC0884l0
    public final void onAnimationEnd() {
        View view;
        int i3 = this.f30882e;
        M m2 = this.f30883f;
        switch (i3) {
            case 0:
                if (m2.f30901o && (view = m2.f30895g) != null) {
                    view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                    m2.f30892d.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
                }
                m2.f30892d.setVisibility(8);
                m2.f30892d.setTransitioning(false);
                m2.f30905s = null;
                c cVar = m2.k;
                if (cVar != null) {
                    cVar.a(m2.j);
                    m2.j = null;
                    m2.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = m2.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    U.c(actionBarOverlayLayout);
                }
                break;
            default:
                m2.f30905s = null;
                m2.f30892d.requestLayout();
                break;
        }
    }
}
