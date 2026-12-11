package P5;

import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ArrayList f4033g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4035b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Camera f4036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f4037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f4038f;

    static {
        ArrayList arrayList = new ArrayList(2);
        f4033g = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public c(Camera camera, i iVar) {
        a aVar = new a(this, 0);
        this.f4038f = new b(this);
        this.f4037e = new Handler(aVar);
        this.f4036d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        iVar.getClass();
        boolean zContains = f4033g.contains(focusMode);
        this.c = zContains;
        Log.i(az.aF, "Current focus mode '" + focusMode + "'; use auto focus? " + zContains);
        this.f4034a = false;
        b();
    }

    public final synchronized void a() {
        if (!this.f4034a && !this.f4037e.hasMessages(1)) {
            Handler handler = this.f4037e;
            handler.sendMessageDelayed(handler.obtainMessage(1), 2000L);
        }
    }

    public final void b() {
        if (!this.c || this.f4034a || this.f4035b) {
            return;
        }
        try {
            this.f4036d.autoFocus(this.f4038f);
            this.f4035b = true;
        } catch (RuntimeException e10) {
            Log.w(az.aF, "Unexpected exception while focusing", e10);
            a();
        }
    }

    public final void c() {
        this.f4034a = true;
        this.f4035b = false;
        this.f4037e.removeMessages(1);
        if (this.c) {
            try {
                this.f4036d.cancelAutoFocus();
            } catch (RuntimeException e10) {
                Log.w(az.aF, "Unexpected exception while cancelling focusing", e10);
            }
        }
    }
}
