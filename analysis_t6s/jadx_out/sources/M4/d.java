package M4;

import B4.z;
import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import android.view.View;
import androidx.core.view.AbstractC0872f0;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jmesh.blebase.state.BleScanState;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f3365f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3367b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f3369e;

    public /* synthetic */ d() {
        this.f3366a = 1;
    }

    public void a(int i3) {
        switch (this.f3366a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3369e;
                WeakReference weakReference = bottomSheetBehavior.f21080U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f3367b = i3;
                    if (!this.c) {
                        View view = (View) bottomSheetBehavior.f21080U.get();
                        z zVar = (z) this.f3368d;
                        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                        view.postOnAnimation(zVar);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3369e;
                WeakReference weakReference2 = sideSheetBehavior.f21349p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f3367b = i3;
                    if (!this.c) {
                        View view2 = (View) sideSheetBehavior.f21349p.get();
                        com.facebook.react.packagerconnection.a aVar = (com.facebook.react.packagerconnection.a) this.f3368d;
                        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                        view2.postOnAnimation(aVar);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public synchronized void b() {
        this.f3367b++;
        BleScanState bleScanState = (BleScanState) this.f3368d;
        BleScanState bleScanState2 = BleScanState.STATE_IDLE;
        if (bleScanState == bleScanState2) {
            if (this.c) {
                this.c = false;
                ((M5.d) this.f3369e).d();
            }
            return;
        }
        Log.e(LinkFormat.DOMAIN, "stop_scan");
        ((BluetoothAdapter) J5.d.f2913a.f2917d).stopLeScan((M5.d) this.f3369e);
        this.f3368d = bleScanState2;
        this.c = false;
        M5.d dVar = (M5.d) this.f3369e;
        dVar.f3400g = false;
        dVar.f3398e.quit();
        dVar.f3397d.removeCallbacksAndMessages(null);
        M5.c cVar = dVar.f3399f;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        dVar.f3397d.post(new z(dVar, 7));
    }

    public d(SideSheetBehavior sideSheetBehavior) {
        this.f3366a = 2;
        this.f3369e = sideSheetBehavior;
        this.f3368d = new com.facebook.react.packagerconnection.a(this, 25);
    }

    public d(BottomSheetBehavior bottomSheetBehavior) {
        this.f3366a = 0;
        this.f3369e = bottomSheetBehavior;
        this.f3368d = new z(this, 6);
    }
}
