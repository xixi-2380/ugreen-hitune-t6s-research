package N3;

import C4.G;
import android.app.Activity;
import android.os.Handler;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.Q0;
import com.facebook.react.devsupport.DebugOverlayController;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.google.android.exoplayer2.C1140i;
import com.google.android.exoplayer2.T;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.d0;
import com.jieli.jl_bt_ota.impl.RcspAuth;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.rnscreens.ScreenFragment;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f3594b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(Object obj, boolean z10, int i3) {
        this.f3593a = i3;
        this.c = obj;
        this.f3594b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f3593a;
        boolean z10 = this.f3594b;
        Object obj = this.c;
        switch (i3) {
            case 0:
                b0 b0Var = ((D4.u) obj).f915b;
                int i10 = G.f575a;
                d0 d0Var = b0Var.f20738a;
                if (d0Var.f20774y != z10) {
                    d0Var.f20774y = z10;
                    d0Var.k.k(z10);
                    Iterator it = d0Var.f20760g.iterator();
                    while (it.hasNext()) {
                        ((T) it.next()).k(d0Var.f20774y);
                    }
                    break;
                }
                break;
            case 1:
                ((P5.f) obj).c.e(z10);
                break;
            case 2:
                DebugOverlayController.setFpsDebugViewVisible$lambda$0(z10, (DebugOverlayController) obj);
                break;
            case 3:
                JavaTimerManager.setSendIdleEvents$lambda$7((JavaTimerManager) obj, z10);
                break;
            case 4:
                StatusBarModule.setHidden$lambda$1((Activity) obj, z10);
                break;
            case 5:
                ((RcspAuth) obj).lambda$onInitResult$1(z10);
                break;
            case 6:
                ((WindowsInsetsManager) obj).lambda$updateWindowDecor$0(z10);
                break;
            case 7:
                ScreenFragment screenFragment = (ScreenFragment) obj;
                if (!z10) {
                    screenFragment.k(ScreenFragment.ScreenLifecycleEvent.WILL_APPEAR, screenFragment);
                    screenFragment.l(CropImageView.DEFAULT_ASPECT_RATIO, false);
                } else {
                    screenFragment.k(ScreenFragment.ScreenLifecycleEvent.DID_APPEAR, screenFragment);
                    screenFragment.l(1.0f, false);
                }
                break;
            case 8:
                AbstractC0880j0 abstractC0880j0 = ((Q0) obj).f12727a;
                if (!z10) {
                    abstractC0880j0.m(1);
                } else {
                    abstractC0880j0.e(1);
                }
                break;
            case 9:
                ((p158m5.a) obj).f35862a.e(z10);
                break;
            case 10:
                C1140i c1140i = (C1140i) ((B6.a) obj).f322b;
                c1140i.f20825b = z10;
                if (c1140i.f20824a) {
                    Handler handler = (Handler) c1140i.f20827e;
                    handler.removeCallbacksAndMessages(null);
                    if (c1140i.f20825b) {
                        handler.postDelayed((com.journeyapps.barcodescanner.h) c1140i.f20828f, 300000L);
                    }
                }
                break;
            default:
                p175na.b bVar = (p175na.b) obj;
                bVar.f36128e = z10;
                D1.e eVar = bVar.f36125a;
                if (!z10) {
                    eVar.H();
                } else {
                    eVar.I();
                }
                break;
        }
    }

    public /* synthetic */ h(boolean z10, Object obj, int i3) {
        this.f3593a = i3;
        this.f3594b = z10;
        this.c = obj;
    }
}
