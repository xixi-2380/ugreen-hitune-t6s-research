package androidx.appcompat.widget;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0317c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f7799b;

    public /* synthetic */ RunnableC0317c(ActionBarOverlayLayout actionBarOverlayLayout, int i3) {
        this.f7798a = i3;
        this.f7799b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7798a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f7799b;
                actionBarOverlayLayout.b();
                actionBarOverlayLayout.w = actionBarOverlayLayout.f7573d.animate().translationY(CropImageView.DEFAULT_ASPECT_RATIO).setListener(actionBarOverlayLayout.x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f7799b;
                actionBarOverlayLayout2.b();
                actionBarOverlayLayout2.w = actionBarOverlayLayout2.f7573d.animate().translationY(-actionBarOverlayLayout2.f7573d.getHeight()).setListener(actionBarOverlayLayout2.x);
                break;
        }
    }
}
