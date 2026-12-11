package H7;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.facebook.react.uimanager.RootView;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends G7.e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ k f2493M;

    public j(k kVar, int i3) {
        this.f2493M = kVar;
        this.f2171d = i3;
    }

    public final void J(MotionEvent motionEvent) {
        G7.g gVar;
        ArrayList arrayList;
        if (this.f2173f == 0) {
            k kVar = this.f2493M;
            if (kVar.f2497e && (gVar = this.f2160A) != null && ((arrayList = gVar.f2198d) == null || !arrayList.isEmpty())) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        d();
                        kVar.f2497e = false;
                        break;
                    }
                } while (((G7.e) it.next()).f2173f != 4);
            } else {
                d();
                kVar.f2497e = false;
                break;
            }
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
            k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // G7.e
    public final void t() {
        k kVar = this.f2493M;
        kVar.f2497e = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        motionEventObtain.setAction(3);
        ViewGroup viewGroup = kVar.f2496d;
        if (viewGroup instanceof RootView) {
            ((RootView) viewGroup).onChildStartedNativeGesture(viewGroup, motionEventObtain);
        }
        motionEventObtain.recycle();
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        J(motionEvent);
    }

    @Override // G7.e
    public final void w(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        J(motionEvent);
    }
}
