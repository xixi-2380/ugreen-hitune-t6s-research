package p107i;

import Y6.m;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Intent;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.Window;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.C0354u0;
import androidx.core.view.AbstractC0872f0;
import com.baidu.platform.comapi.UIMsg;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Locale;
import java.util.WeakHashMap;
import p095h3.c;
import p127j7.b;
import p167n.j;
import p204q0.d;
import p254u6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f30867b;

    public /* synthetic */ G(Object obj, int i3) {
        this.f30866a = i3;
        this.f30867b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zG;
        switch (this.f30866a) {
            case 0:
                H h10 = (H) this.f30867b;
                Window.Callback callback = h10.f30869b;
                Menu menuT = h10.t();
                j jVar = menuT instanceof j ? (j) menuT : null;
                if (jVar != null) {
                    jVar.w();
                }
                try {
                    menuT.clear();
                    if (!callback.onCreatePanelMenu(0, menuT) || !callback.onPreparePanel(0, null, menuT)) {
                        menuT.clear();
                    }
                    if (jVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (jVar != null) {
                        jVar.v();
                    }
                }
                break;
            case 1:
                b bVar = (b) this.f30867b;
                if (bVar.f33485h != 512) {
                    bVar.f33485h = 512;
                }
                String str = bVar.f33496u;
                bVar.h(bVar.f33485h | 23);
                do {
                    if (bVar.f33499z.c(str, bVar.f33476H, bVar.f33478J)) {
                        synchronized (bVar.f33484g) {
                            if (!bVar.f33499z.g(str)) {
                                F6.b.j("wait connect result", bVar.f33480b);
                                try {
                                    bVar.f33484g.wait(30000L);
                                    break;
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    } else {
                        F6.b.l("connect failed", bVar.f33479a);
                    }
                    bVar.f33482e--;
                    zG = bVar.f33499z.g(str);
                    if (!zG) {
                    }
                    if (zG || bVar.f33469A == null) {
                        bVar.h(4098);
                        return;
                    }
                    if (bVar.f33486i != 536) {
                        try {
                            Thread.sleep(1600L);
                            break;
                        } catch (InterruptedException unused2) {
                        }
                        if (bVar.f33469A == null) {
                            bVar.h(4098);
                            return;
                        }
                        c cVar = bVar.f33481d;
                        if (cVar != null && cVar.i().f3891a) {
                            a.b(bVar.f33469A);
                        }
                        bVar.h(536);
                        bVar.f33481d.getClass();
                        BluetoothGatt bluetoothGatt = bVar.f33469A;
                        boolean z10 = bVar.f33479a;
                        if (bVar.f33486i != 537) {
                            if (bluetoothGatt == null) {
                                F6.b.k("gatt can not be null");
                            } else {
                                bVar.h(537);
                                if (bluetoothGatt.discoverServices()) {
                                    F6.b.j("wait discover service complete", false);
                                    synchronized (bVar.f33484g) {
                                        try {
                                            bVar.f33484g.wait(30000L);
                                            break;
                                        } catch (InterruptedException unused3) {
                                        }
                                        break;
                                    }
                                    if (bVar.f33474F) {
                                        F6.b.e("service discovery complete", bVar.f33480b);
                                    } else {
                                        F6.b.l("discoverServices timeout or failed", z10);
                                    }
                                } else {
                                    F6.b.e("discoverServices failed", z10);
                                }
                            }
                            bVar.h(4098);
                            bVar.d();
                            return;
                        }
                        F6.b.l("discoverServices already started", z10);
                        if (bVar.f33476H != 1) {
                            BluetoothGatt bluetoothGatt2 = bVar.f33469A;
                            if (bluetoothGatt2 == null) {
                                F6.b.k("gatt can not be null");
                            } else {
                                bVar.h(688);
                                if (bVar.f33480b) {
                                    F6.b.i("requestMtu: 256");
                                }
                                bVar.f33475G = false;
                                if (bluetoothGatt2.requestMtu(256)) {
                                    try {
                                        synchronized (bVar.f33484g) {
                                            try {
                                                if (!bVar.f33475G) {
                                                    bVar.f33484g.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    } catch (InterruptedException e10) {
                                        F6.b.l("requestMtu: Sleeping interrupted, e = " + e10, bVar.f33479a);
                                    }
                                    if (!bVar.f33475G && bVar.f33480b) {
                                        F6.b.d("requestMtu No CallBack");
                                    }
                                } else {
                                    F6.b.k("requestMtu failed");
                                }
                            }
                            break;
                        }
                        if (bVar.f33473E == null) {
                            bVar.c(0);
                            return;
                        }
                        F6.b.j("find CHARACTERISTIC_PROTOCOL_TYPE = " + m.f6357f, false);
                        bVar.h(UIMsg.MsgDefine.MSG_NETWORK_CHANNEL);
                        BluetoothGattCharacteristic bluetoothGattCharacteristic = bVar.f33473E;
                        if (bVar.f33480b) {
                            Locale locale = Locale.US;
                            F6.b.i("readCharacteristic:(" + bluetoothGattCharacteristic.getInstanceId() + ") " + bluetoothGattCharacteristic.getUuid().toString());
                        }
                        bVar.f33499z.i(bVar.f33496u, bluetoothGattCharacteristic);
                        return;
                    }
                    return;
                } while (bVar.f33482e > 0);
                if (zG) {
                }
                bVar.h(4098);
                return;
            case 2:
                p159m6.b bVar2 = (p159m6.b) this.f30867b;
                if (bVar2.f35875f) {
                    bVar2.f35872b.sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                    bVar2.f35874e.postDelayed(bVar2.f35873d, OkHttpUtils.DEFAULT_MILLISECONDS);
                    return;
                }
                return;
            case 3:
                p173n7.c cVar2 = (p173n7.c) this.f30867b;
                if (cVar2.f5337m == 513) {
                    cVar2.X();
                    return;
                }
                return;
            default:
                d dVar = (d) this.f30867b;
                C0354u0 c0354u0 = dVar.c;
                p204q0.a aVar = dVar.f37334a;
                if (dVar.f37345o) {
                    if (dVar.f37343m) {
                        dVar.f37343m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f37328e = jCurrentAnimationTimeMillis;
                        aVar.f37330g = -1L;
                        aVar.f37329f = jCurrentAnimationTimeMillis;
                        aVar.f37331h = 0.5f;
                    }
                    if ((aVar.f37330g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f37330g + ((long) aVar.f37332i)) || !dVar.e()) {
                        dVar.f37345o = false;
                        return;
                    }
                    if (dVar.f37344n) {
                        dVar.f37344n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                        c0354u0.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f37329f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - aVar.f37329f;
                    aVar.f37329f = jCurrentAnimationTimeMillis2;
                    dVar.f37347q.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.f37327d));
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    c0354u0.postOnAnimation(this);
                    return;
                }
                return;
        }
    }
}
