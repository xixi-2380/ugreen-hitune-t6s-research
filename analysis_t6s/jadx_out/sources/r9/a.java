package r9;

import android.view.View;
import androidx.core.view.AbstractC0888n0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import androidx.core.view.w0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AbstractC0888n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37522b;
    public final /* synthetic */ View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f37523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, View view2) {
        super(0);
        this.c = view;
        this.f37523d = view2;
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final void onPrepare(w0 animation) {
        h.g(animation, "animation");
        super.onPrepare(animation);
        this.f37522b = this.c.getTranslationY();
        int[] iArr = new int[2];
        View view = this.f37523d;
        view.getLocationOnScreen(iArr);
        this.f37521a = (int) ((view.getHeight() + iArr[1]) - this.f37522b);
    }

    @Override // androidx.core.view.AbstractC0888n0
    public final L0 onProgress(L0 insets, List runningAnimations) {
        Object next;
        h.g(insets, "insets");
        I0 i3 = insets.f12715a;
        h.g(runningAnimations, "runningAnimations");
        Iterator it = runningAnimations.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while ((((w0) next).f12802a.c() & 8) == 0);
        w0 w0Var = (w0) next;
        if (w0Var == null) {
            return insets;
        }
        int i10 = i3.g(8).f30717d;
        int i11 = i3.g(2).f30717d;
        int i12 = i10 - i11;
        if (i12 < 0) {
            i12 = 0;
        }
        View view = this.c;
        int height = this.f37521a - ((view.getRootView().getHeight() - i11) - i12);
        int i13 = height >= 0 ? height : 0;
        float fB = w0Var.f12802a.b();
        float f10 = this.f37522b;
        view.setTranslationY((((-i13) - f10) * fB) + f10);
        return insets;
    }
}
