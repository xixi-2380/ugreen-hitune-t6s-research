package M4;

import android.view.View;
import androidx.core.view.AbstractC0888n0;
import androidx.core.view.C0886m0;
import androidx.core.view.L0;
import androidx.core.view.w0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends AbstractC0888n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3388b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f3389d;

    public k(View view) {
        super(0);
        this.f3389d = new int[2];
        this.f3387a = view;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onEnd(w0 w0Var) {
        this.f3387a.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onPrepare(w0 w0Var) {
        View view = this.f3387a;
        int[] iArr = this.f3389d;
        view.getLocationOnScreen(iArr);
        this.f3388b = iArr[1];
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final L0 onProgress(L0 l3, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            if ((w0Var.f12802a.c() & 8) != 0) {
                this.f3387a.setTranslationY(G4.a.c(this.c, w0Var.f12802a.b(), 0));
                break;
            }
        }
        return l3;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final C0886m0 onStart(w0 w0Var, C0886m0 c0886m0) {
        View view = this.f3387a;
        int[] iArr = this.f3389d;
        view.getLocationOnScreen(iArr);
        int i3 = this.f3388b - iArr[1];
        this.c = i3;
        view.setTranslationY(i3);
        return c0886m0;
    }
}
