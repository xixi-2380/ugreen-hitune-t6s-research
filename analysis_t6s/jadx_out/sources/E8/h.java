package E8;

import Nb.AbstractC0241a;
import Nb.o;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import com.topstep.fitcloud.sdk.v2.operation.a$a;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p113i6.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1335b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1336d;

    public /* synthetic */ h(int i3, Object obj, Object obj2, Object obj3) {
        this.f1334a = i3;
        this.f1335b = obj;
        this.c = obj2;
        this.f1336d = obj3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f1334a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it instanceof a$a) {
                    return ((i) this.f1335b).d((p161m8.d) this.c, (z) this.f1336d);
                }
                throw new IllegalStateException(it.toString());
            case 1:
                BluetoothProfile proxy = (BluetoothProfile) obj;
                Context context = (Context) this.c;
                kotlin.jvm.internal.h.g(proxy, "proxy");
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f1335b;
                int bondState = bluetoothDevice.getBondState();
                int connectionState = proxy.getConnectionState(bluetoothDevice);
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("BondProfileHelper");
                bVar.e("bindConnect(%s) bond:%d connection:%d", bluetoothDevice.getAddress(), Integer.valueOf(bondState), Integer.valueOf(connectionState));
                AbstractC0241a abstractC0241aB = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                if (bondState != 12 || connectionState != 2) {
                    if (connectionState != 2) {
                        kotlin.jvm.internal.h.g(context, "context");
                        int i3 = 1;
                        abstractC0241aB = new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.f(i3, context, bluetoothDevice), i3);
                    }
                    abstractC0241aB = abstractC0241aB.b(new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.e(context, bluetoothDevice, 0), 0).i(10L, TimeUnit.SECONDS)).b(new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.f(0, proxy, bluetoothDevice), 1));
                }
                return new io.reactivex.rxjava3.internal.operators.completable.a(abstractC0241aB, new Q8.b(1, (BluetoothAdapter) this.f1336d, proxy), 1);
            default:
                o oVar = (o) obj;
                p056e1.h hVar = new p056e1.h((r) this.f1335b, 29);
                oVar.getClass();
                return new C1891z(new C1891z(oVar, hVar, 1).k(new F8.m((ByteBuffer) this.c, 7)).a((p192p2.c) this.f1336d), new p192p2.c(), 1);
        }
    }
}
