package Q8;

import B4.C0165e;
import C4.C0171f;
import Nb.o;
import Nb.x;
import R1.z;
import Z5.t;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.os.Build;
import androidx.appcompat.widget.y1;
import com.google.android.exoplayer2.P;
import com.polidea.rxandroidble3.exceptions.BleAlreadyConnectedException;
import com.polidea.rxandroidble3.exceptions.BleGattCallbackTimeoutException;
import com.swmansion.rnscreens.Y;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1880n;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.C1884s;
import io.reactivex.rxjava3.internal.operators.observable.C1888w;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.E;
import io.reactivex.rxjava3.internal.operators.observable.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p045d6.A;
import p045d6.AbstractC1746b;
import p045d6.C1745a;
import p045d6.InterfaceC1747c;
import p045d6.q;
import p045d6.y;
import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Ob.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4304b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(int i3, Object obj, Object obj2) {
        this.f4303a = i3;
        this.c = obj;
        this.f4304b = obj2;
    }

    @Override // Ob.j
    public final Object get() {
        Set setSingleton;
        switch (this.f4303a) {
            case 0:
                BluetoothProfile proxy = (BluetoothProfile) this.c;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f4304b;
                kotlin.jvm.internal.h.g(proxy, "$proxy");
                int connectionState = proxy.getConnectionState(bluetoothDevice);
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("BondProfileHelper");
                bVar.e("profileConnectionState(%s): %d", bluetoothDevice.getAddress(), Integer.valueOf(connectionState));
                return connectionState == 2 ? io.reactivex.rxjava3.internal.operators.completable.d.f32758a : new O8.a(new C1888w(new C1891z(new r(o.i(500L, 500L, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b).k(new E8.e(2, bluetoothDevice, proxy)), new C0165e(bluetoothDevice, 9), io.reactivex.rxjava3.internal.functions.c.f32733d, io.reactivex.rxjava3.internal.functions.c.c), i.f4309a, 0)), 1).i(10L, TimeUnit.SECONDS);
            case 1:
                Context context = (Context) this.c;
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) this.f4304b;
                kotlin.jvm.internal.h.g(context, "$context");
                int i3 = Build.VERSION.SDK_INT;
                io.reactivex.rxjava3.internal.operators.completable.d dVar = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                if (i3 >= 31 && T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") != 0) {
                    Ne.b bVar2 = Ne.d.f3853a;
                    bVar2.o("BondProfileHelper");
                    bVar2.e("removeBond(%s) no permission", bluetoothDevice2.getAddress());
                    return dVar;
                }
                int bondState = bluetoothDevice2.getBondState();
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o("BondProfileHelper");
                bVar3.e("removeBond(%s) start:%d", bluetoothDevice2.getAddress(), Integer.valueOf(bondState));
                return bondState == 10 ? dVar : new io.reactivex.rxjava3.internal.operators.completable.c(new g(0, bluetoothDevice2), 3).b(new io.reactivex.rxjava3.internal.operators.completable.a(new io.reactivex.rxjava3.internal.operators.completable.c(new e(context, bluetoothDevice2, 1), 0).i(1000L, TimeUnit.MILLISECONDS).e(new O8.b(750L, null, 0)), io.reactivex.rxjava3.internal.functions.c.f32735f, 3).c(new g(1, bluetoothDevice2)));
            case 2:
                p019b6.d dVar2 = (p019b6.d) this.c;
                C0171f c0171f = (C0171f) this.f4304b;
                if (!dVar2.f13886d.compareAndSet(false, true)) {
                    return o.f(new BleAlreadyConnectedException(dVar2.f13884a.getAddress()));
                }
                p045d6.d dVar3 = dVar2.f13885b;
                dVar3.getClass();
                return new C1882p(new C1869c(new f(4, dVar3, c0171f), 2), new E8.a(dVar2, 2), 0);
            case 3:
                p034c8.a aVar = (p034c8.a) this.c;
                L8.c cVar = (L8.c) this.f4304b;
                Context context2 = aVar.f14148a;
                BluetoothAdapter bluetoothAdapter = aVar.f14149b;
                if (Build.VERSION.SDK_INT >= 31 && T4.c.a(context2, "android.permission.BLUETOOTH_CONNECT") != 0) {
                    return new io.reactivex.rxjava3.internal.operators.completable.c(new com.topstep.fitcloud.sdk.internal.i("Need BLUETOOTH_CONNECT permission", null, 2, null), 2);
                }
                if (bluetoothAdapter == null) {
                    return new io.reactivex.rxjava3.internal.operators.completable.c(new com.topstep.fitcloud.sdk.internal.i("adapter is null", null, 2, null), 2);
                }
                BluetoothDevice bluetoothDeviceG = ((M8.j) cVar).g();
                String strA = aVar.c.f37667d.a(0, 6);
                if (bluetoothDeviceG == null || !strA.equals("00000000527D")) {
                    return io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                }
                kotlin.jvm.internal.h.g(context2, "context");
                return new O8.a(new io.reactivex.rxjava3.internal.operators.completable.c(new d(context2, bluetoothDeviceG, bluetoothAdapter, 0), 1), 0);
            case 4:
                p045d6.d dVar4 = (p045d6.d) this.c;
                C0171f c0171f2 = (C0171f) this.f4304b;
                x xVar = dVar4.c;
                U2.a aVar2 = dVar4.f30043b;
                aVar2.f5076d = Boolean.valueOf(c0171f2.f600b);
                aVar2.f5077e = Boolean.TRUE;
                aVar2.f5078f = (t) c0171f2.c;
                p289y3.a.j(Boolean.class, (Boolean) aVar2.f5077e);
                p289y3.a.j(t.class, (t) aVar2.f5078f);
                Z5.i iVar = (Z5.i) aVar2.f5075b;
                Z5.j jVar = (Z5.j) aVar2.c;
                Boolean bool = (Boolean) aVar2.f5076d;
                Boolean bool2 = (Boolean) aVar2.f5077e;
                t tVar = (t) aVar2.f5078f;
                U2.j jVar2 = new U2.j();
                jVar2.f5132a = bleshadow.dagger.internal.a.a(AbstractC1746b.f30040a);
                p123j1.a aVarA = bleshadow.dagger.internal.a.a(new p045d6.j(jVar.f6610d, iVar.f6596m, iVar.f6600q, 0));
                jVar2.f5133b = aVarA;
                jVar2.c = bleshadow.dagger.internal.a.a(new p045d6.j(iVar.f6607z, (p123j1.a) jVar2.f5132a, aVarA, 1));
                jVar2.f5134d = bleshadow.dagger.internal.a.a(new p019b6.e(jVar.f6610d, (p123j1.a) jVar2.f5133b, iVar.f6582A, iVar.f6598o, 3));
                jVar2.f5135e = new P((p123j1.a) jVar2.f5132a, 6);
                jVar2.f5136f = new com.facebook.imagepipeline.cache.g(19);
                p289y3.a.m(tVar, "instance cannot be null");
                p056e1.h hVar = new p056e1.h(new bleshadow.dagger.internal.c(tVar), 27);
                p123j1.a aVar3 = (p123j1.a) jVar2.c;
                P p3 = (P) jVar2.f5135e;
                U2.a aVar4 = new U2.a(aVar3, p3, (com.facebook.imagepipeline.cache.g) jVar2.f5136f, hVar, iVar.f6598o, new com.google.common.reflect.x(28, aVar3, p3, hVar));
                jVar2.f5137g = aVar4;
                jVar2.f5138h = bleshadow.dagger.internal.a.a(new com.google.common.reflect.x(27, (p123j1.a) jVar2.f5134d, p3, aVar4));
                p123j1.a aVarA2 = bleshadow.dagger.internal.a.a(new Z5.g((p123j1.a) jVar2.f5134d, (U2.a) jVar2.f5137g, 2));
                jVar2.f5139i = aVarA2;
                jVar2.j = bleshadow.dagger.internal.a.a(new Z5.e((P) jVar2.f5135e, (p123j1.a) jVar2.c, aVarA2, 1));
                jVar2.k = bleshadow.dagger.internal.a.a(new Z5.c((p123j1.a) jVar2.c, 1));
                Z5.h hVar2 = new Z5.h();
                jVar2.f5140l = hVar2;
                jVar2.f5141m = new p019b6.e((p123j1.a) jVar2.f5134d, bleshadow.dagger.internal.a.a(new P(hVar2, 7)), (Z5.h) jVar2.f5140l, (U2.a) jVar2.f5137g, 1);
                p289y3.a.m(bool2, "instance cannot be null");
                bleshadow.dagger.internal.c cVar2 = new bleshadow.dagger.internal.c(bool2);
                p183o6.a aVar5 = new p183o6.a(18);
                com.ugreen.unisdk.h6magic.utlis.f fVar = new com.ugreen.unisdk.h6magic.utlis.f(new com.ugreen.unisdk.h6magic.jl.operate.c(28, cVar2, new Y(aVar5, 6), new com.ugreen.unisdk.h6magic.utlis.f(aVar5, 2)), 1);
                Z5.h hVar3 = (Z5.h) jVar2.f5140l;
                p123j1.a aVarA3 = bleshadow.dagger.internal.a.a(new y((p123j1.a) jVar2.f5134d, (p123j1.a) jVar2.c, (P) jVar2.f5135e, (p123j1.a) jVar2.f5138h, (p123j1.a) jVar2.j, (p123j1.a) jVar2.k, (p123j1.a) jVar2.f5139i, (U2.a) jVar2.f5137g, (p019b6.e) jVar2.f5141m, iVar.f6598o, fVar));
                if (hVar3.f6581b != null) {
                    throw new IllegalStateException();
                }
                hVar3.f6581b = aVarA3;
                p123j1.a aVar6 = (p123j1.a) jVar2.c;
                p123j1.a aVar7 = (p123j1.a) jVar2.f5132a;
                bleshadow.dagger.internal.c cVar3 = jVar.f6610d;
                Z5.d dVar5 = iVar.k;
                p123j1.a aVar8 = iVar.f6598o;
                p183o6.a aVar9 = jVar.j;
                p123j1.a aVar10 = jVar.f6615i;
                y1 y1Var = new y1();
                y1Var.f8007a = aVar6;
                y1Var.f8008b = aVar7;
                y1Var.c = cVar3;
                y1Var.f8009d = dVar5;
                y1Var.f8010e = aVar8;
                y1Var.f8011f = aVar9;
                y1Var.f8012g = aVar10;
                jVar2.f5142n = bleshadow.dagger.internal.a.a(new com.bumptech.glide.load.resource.bitmap.y(23, iVar.f6599p, y1Var));
                ArrayList arrayList = new ArrayList(3);
                InterfaceC1747c interfaceC1747c = (InterfaceC1747c) ((p123j1.a) jVar2.k).get();
                p289y3.a.m(interfaceC1747c, "Set contributions cannot be null");
                arrayList.add(interfaceC1747c);
                InterfaceC1747c interfaceC1747c2 = (InterfaceC1747c) ((p123j1.a) jVar2.f5142n).get();
                p289y3.a.m(interfaceC1747c2, "Set contributions cannot be null");
                arrayList.add(interfaceC1747c2);
                InterfaceC1747c interfaceC1747c3 = (InterfaceC1747c) ((p123j1.a) jVar2.f5134d).get();
                p289y3.a.m(interfaceC1747c3, "Set contributions cannot be null");
                arrayList.add(interfaceC1747c3);
                if (arrayList.isEmpty()) {
                    setSingleton = Collections.EMPTY_SET;
                } else {
                    setSingleton = arrayList.size() == 1 ? Collections.singleton(arrayList.get(0)) : Collections.unmodifiableSet(new HashSet(arrayList));
                }
                E e10 = new E(new com.facebook.imagepipeline.cache.c(jVar2, 1));
                o oVar = ((A) ((p123j1.a) jVar2.c).get()).c.c;
                Objects.requireNonNull(oVar, "other is null");
                o oVarL = o.l(e10, oVar);
                p098h6.a aVar11 = dVar4.f30042a;
                String str = jVar.f6608a;
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter == null) {
                    throw s.f31111b;
                }
                BluetoothDevice remoteDevice = defaultAdapter.getRemoteDevice(str);
                p289y3.a.n(remoteDevice);
                z zVar = new z(iVar.f6587a, 3);
                A a2 = (A) ((p123j1.a) jVar2.c).get();
                C1745a c1745a = (C1745a) ((p123j1.a) jVar2.f5132a).get();
                io.reactivex.rxjava3.internal.schedulers.d dVar6 = io.reactivex.rxjava3.schedulers.e.f33111b;
                p289y3.a.n(dVar6);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                return new C1882p(new C1884s(new C1880n(0, oVarL, aVar11.b(new p074f6.f(remoteDevice, zVar, a2, c1745a, new p074f6.o(35L, dVar6), bool.booleanValue(), (p019b6.a) jVar.f6615i.get()))), new D4.k(setSingleton, 27), io.reactivex.rxjava3.internal.functions.c.c), new E8.a(setSingleton, 3), 0).p(xVar).t(xVar);
            default:
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.c;
                x xVar2 = (x) this.f4304b;
                if (bluetoothGatt.getServices().size() == 0) {
                    return Nb.y.b(new BleGattCallbackTimeoutException(bluetoothGatt, p005a6.a.c));
                }
                Objects.requireNonNull(TimeUnit.SECONDS, "unit is null");
                Objects.requireNonNull(xVar2, "scheduler is null");
                return new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.b(xVar2), new q(bluetoothGatt, 3), 0);
        }
    }
}
