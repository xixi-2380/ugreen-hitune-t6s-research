package androidx.drawerlayout.widget;

import B4.z;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends com.th3rdwave.safeareacontext.g {
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.customview.widget.g f12867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final z f12868m = new z(this, 16);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f12869n;

    public g(h hVar, int i3) {
        this.f12869n = hVar;
        this.k = i3;
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int B(View view) {
        if (this.f12869n.isDrawerView(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void H(int i3, int i10) {
        int i11 = i3 & 1;
        h hVar = this.f12869n;
        View viewFindDrawerWithGravity = i11 == 1 ? hVar.findDrawerWithGravity(3) : hVar.findDrawerWithGravity(5);
        if (viewFindDrawerWithGravity == null || hVar.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
            return;
        }
        this.f12867l.c(i10, viewFindDrawerWithGravity);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void I() {
        this.f12869n.postDelayed(this.f12868m, 160L);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void J(int i3, View view) {
        ((e) view.getLayoutParams()).c = false;
        int i10 = this.k == 3 ? 5 : 3;
        h hVar = this.f12869n;
        View viewFindDrawerWithGravity = hVar.findDrawerWithGravity(i10);
        if (viewFindDrawerWithGravity != null) {
            hVar.closeDrawer(viewFindDrawerWithGravity);
        }
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void K(int i3) {
        this.f12869n.updateDrawerState(i3, this.f12867l.f12855t);
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void L(View view, int i3, int i10, int i11, int i12) {
        int width = view.getWidth();
        h hVar = this.f12869n;
        float width2 = (hVar.checkDrawerViewAbsoluteGravity(view, 3) ? i3 + width : hVar.getWidth() - i3) / width;
        hVar.setDrawerViewOffset(view, width2);
        view.setVisibility(width2 == CropImageView.DEFAULT_ASPECT_RATIO ? 4 : 0);
        hVar.invalidate();
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final void M(float f10, float f11, View view) {
        int i3;
        h hVar = this.f12869n;
        float drawerViewOffset = hVar.getDrawerViewOffset(view);
        int width = view.getWidth();
        if (hVar.checkDrawerViewAbsoluteGravity(view, 3)) {
            i3 = (f10 > CropImageView.DEFAULT_ASPECT_RATIO || (f10 == CropImageView.DEFAULT_ASPECT_RATIO && drawerViewOffset > 0.5f)) ? 0 : -width;
        } else {
            int width2 = hVar.getWidth();
            if (f10 < CropImageView.DEFAULT_ASPECT_RATIO || (f10 == CropImageView.DEFAULT_ASPECT_RATIO && drawerViewOffset > 0.5f)) {
                width2 -= width;
            }
            i3 = width2;
        }
        this.f12867l.r(i3, view.getTop());
        hVar.invalidate();
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final boolean a0(int i3, View view) {
        h hVar = this.f12869n;
        return hVar.isDrawerView(view) && hVar.checkDrawerViewAbsoluteGravity(view, this.k) && hVar.getDrawerLockMode(view) == 0;
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int f(View view, int i3, int i10) {
        h hVar = this.f12869n;
        if (hVar.checkDrawerViewAbsoluteGravity(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i3, 0));
        }
        int width = hVar.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i3, width));
    }

    @Override // com.th3rdwave.safeareacontext.g
    public final int g(int i3, View view) {
        return view.getTop();
    }
}
