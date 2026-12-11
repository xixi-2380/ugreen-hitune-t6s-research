package Qd;

import Y0.C0283i;
import android.media.AudioManager;
import android.view.KeyEvent;
import com.swmansion.rnscreens.Y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements t, Z1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4348b;
    public Object c;

    public m() {
        this.c = Collections.newSetFromMap(new WeakHashMap());
    }

    public static void i(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        D0.c.B("UGREENBleConnect ", str, "UGREENBleConnect");
    }

    public void a(int i3) {
        AudioManager audioManager = (AudioManager) this.c;
        audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i3));
        audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i3));
    }

    public void b() {
        synchronized (this) {
            try {
                if (this.f4347a) {
                    return;
                }
                this.f4347a = true;
                this.f4348b = true;
                C0283i c0283i = (C0283i) this.c;
                if (c0283i != null) {
                    try {
                        Runnable runnable = (Runnable) c0283i.f5997a;
                        Y0.x xVar = (Y0.x) c0283i.c;
                        Runnable runnable2 = (Runnable) c0283i.f5998b;
                        if (runnable == null) {
                            xVar.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f4348b = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (this) {
                    this.f4348b = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void c(String mac) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(mac, "mac");
        i("disconnect mac: ".concat(mac));
        this.f4348b = false;
        if (this.f4347a) {
            I5.i.d(mac, false);
        }
        try {
            HashMap map = I5.f.f2672a;
            I5.f.b(mac);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            i("disconnect error: " + thM711exceptionOrNullimpl.getMessage());
        }
    }

    public boolean d(String mac) {
        Object objM708constructorimpl;
        boolean z10 = this.f4347a;
        kotlin.jvm.internal.h.g(mac, "mac");
        boolean z11 = false;
        if (mac.length() == 0) {
            return false;
        }
        try {
            HashMap map = I5.f.f2672a;
            if (I5.f.e(mac)) {
                boolean z12 = this.f4348b;
                i("isConnectedAndNotify local: " + z12);
                boolean z13 = z10 && I5.i.c(mac);
                i("isConnectedAndNotify reconcileNotifyWithUgBleLink: " + z10 + ", fromAppLink: " + z13);
                if (z12 || z13) {
                    z11 = true;
                }
            }
            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z11));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = bool;
        }
        return ((Boolean) objM708constructorimpl).booleanValue();
    }

    @Override // Z1.f
    public void e(Z1.h hVar) {
        ((Set) this.c).remove(hVar);
    }

    @Override // Z1.f
    public void f(Z1.h hVar) {
        ((Set) this.c).add(hVar);
        if (this.f4348b) {
            hVar.onDestroy();
        } else if (this.f4347a) {
            hVar.onStart();
        } else {
            hVar.onStop();
        }
    }

    @Override // Qd.t
    public u g(u uVar) {
        q qVar = (q) this.c;
        v vVar = uVar instanceof v ? (v) uVar : null;
        if (vVar == null) {
            vVar = new v();
            vVar.f4361a = false;
            vVar.f4362b = false;
            vVar.c = false;
        }
        if (!vVar.f4361a) {
            if (!vVar.f4362b) {
                if (!this.f4347a && !qVar.q()) {
                    vVar.f4361a = true;
                    return vVar;
                }
                vVar.f4362b = true;
            }
            if (this.f4348b && !vVar.c) {
                if (!qVar.r()) {
                    vVar.f4361a = true;
                    return vVar;
                }
                vVar.c = true;
            }
        }
        return vVar;
    }

    public void h() {
        this.f4348b = true;
        Iterator it = p071f2.n.e((Set) this.c).iterator();
        while (it.hasNext()) {
            ((Z1.h) it.next()).onDestroy();
        }
    }

    public void j(String str, String str2, String serviceId, String characteristicId) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(serviceId, "serviceId");
        kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
        i("write data: ".concat(str2));
        try {
            HashMap map = I5.f.f2672a;
            int length = str2.length() / 2;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                int i10 = i3 * 2;
                String strSubstring = str2.substring(i10, i10 + 2);
                kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                F0.a.l(16);
                int i11 = Integer.parseInt(strSubstring, 16);
                if (i11 >= 128) {
                    i11 -= 256;
                }
                bArr[i3] = (byte) i11;
            }
            I5.f.i(str, serviceId, characteristicId, bArr, new com.ugreen.rnmodule.ear.controller.p(this, str));
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            i("write error: " + thM711exceptionOrNullimpl.getMessage());
            Y y6 = (Y) this.c;
            if (y6 != null) {
                ((com.ugreen.rnmodule.ear.controller.m) y6.f26121b).getClass();
                com.ugreen.rnmodule.ear.controller.m.m("salver write result: false");
            }
        }
    }

    public m(boolean z10) {
        this.f4347a = z10;
    }
}
