package E5;

import android.view.View;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.ReactRoot;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlay;
import com.google.android.exoplayer2.C1133b;
import com.google.android.exoplayer2.C1134c;
import com.google.android.exoplayer2.b0;
import com.google.android.exoplayer2.d0;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import com.jieli.jl_rcsp.task.GetFileTask;
import com.jieli.jl_rcsp.watch.rcsp.RcspWatch;
import com.ugreen.rnmodule.ear.UGRNBluetoothBridge;
import com.ugreen.rnmodule.ear.w;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1318b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(int i3, ReactRoot reactRoot) {
        this.f1317a = 3;
        this.f1318b = i3;
        this.c = reactRoot;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1317a) {
            case 0:
                FatFileSystem.a((OnFatFsOpResultListener) this.c, this.f1318b);
                break;
            case 1:
                w wVar = ((V9.c) this.c).f5371d;
                if (wVar != null) {
                    wVar.f29616a.showLog(UGRNBluetoothBridge.MODULE_NAME, "扫描失败: errorCode=" + this.f1318b);
                }
                break;
            case 2:
                ((X8.c) this.c).f5753a.S(this.f1318b);
                break;
            case 3:
                ReactInstanceManager.lambda$attachRootViewToInstance$6(this.f1318b, (ReactRoot) this.c);
                break;
            case 4:
                ReactHostImpl.createMemoryPressureListener$lambda$13$lambda$12((WeakReference) this.c, this.f1318b);
                break;
            case 5:
                C1134c c1134c = ((C1133b) this.c).f20737b;
                int i3 = this.f1318b;
                if (i3 == -3 || i3 == -2) {
                    if (i3 == -2) {
                        b0 b0Var = c1134c.c;
                        if (b0Var != null) {
                            d0 d0Var = b0Var.f20738a;
                            d0Var.L1();
                            boolean z10 = d0Var.f20758e.f20856y.f20681l;
                            d0Var.K1(0, z10 ? 2 : 1, z10);
                        }
                        c1134c.b(2);
                    } else {
                        c1134c.b(3);
                    }
                } else if (i3 == -1) {
                    b0 b0Var2 = c1134c.c;
                    if (b0Var2 != null) {
                        d0 d0Var2 = b0Var2.f20738a;
                        d0Var2.L1();
                        boolean z11 = d0Var2.f20758e.f20856y.f20681l;
                        d0Var2.K1(-1, z11 ? 2 : 1, z11);
                    }
                    c1134c.a();
                } else if (i3 == 1) {
                    c1134c.b(1);
                    b0 b0Var3 = c1134c.c;
                    if (b0Var3 != null) {
                        d0 d0Var3 = b0Var3.f20738a;
                        d0Var3.L1();
                        d0Var3.K1(1, 1, d0Var3.f20758e.f20856y.f20681l);
                    }
                } else {
                    androidx.media3.common.d.t(38, i3, "Unknown focus change type: ", "AudioFocusManager");
                }
                break;
            case 6:
                ((GetFileTask) this.c).a(this.f1318b);
                break;
            case 7:
                ((RcspWatch) this.c).c(this.f1318b);
                break;
            case 8:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.c;
                View view = (View) sideSheetBehavior.f21349p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, this.f1318b, false);
                }
                break;
            case 9:
                ((p081g0.b) this.c).g(this.f1318b);
                break;
            case 10:
                ((p139ka.e) this.c).f33800a.S(this.f1318b);
                break;
            case 11:
                ((p150la.d) this.c).f35667a.S(this.f1318b);
                break;
            case 12:
                ((D1.e) ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i) this.c).f34681a).S(this.f1318b);
                break;
            case 13:
                ((p175na.b) this.c).f36125a.S(this.f1318b);
                break;
            default:
                DebuggingOverlay.onDraw$lambda$1((DebuggingOverlay) this.c, this.f1318b);
                break;
        }
    }

    public /* synthetic */ h(Object obj, int i3, int i10) {
        this.f1317a = i10;
        this.c = obj;
        this.f1318b = i3;
    }
}
