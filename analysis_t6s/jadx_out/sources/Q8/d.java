package Q8;

import Nb.AbstractC0241a;
import Nb.o;
import Nb.s;
import Y0.v;
import Z5.n;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import com.bumptech.glide.load.resource.bitmap.y;
import com.polidea.rxandroidble3.NotificationSetupMode;
import com.polidea.rxandroidble3.exceptions.BleScanException;
import io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import io.reactivex.rxjava3.internal.operators.completable.c;
import io.reactivex.rxjava3.internal.operators.observable.C1882p;
import io.reactivex.rxjava3.internal.operators.observable.C1888w;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.O;
import io.reactivex.rxjava3.internal.operators.observable.U;
import io.reactivex.rxjava3.internal.operators.observable.X;
import io.reactivex.rxjava3.internal.operators.observable.Y;
import io.reactivex.rxjava3.internal.operators.observable.Z;
import io.reactivex.rxjava3.internal.operators.observable.r;
import io.reactivex.rxjava3.subjects.f;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p045d6.A;
import p045d6.q;
import p045d6.u;
import p113i6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Ob.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4299b;
    public final /* synthetic */ Parcelable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4300d;

    public /* synthetic */ d(Object obj, Parcelable parcelable, Object obj2, int i3) {
        this.f4298a = i3;
        this.f4299b = obj;
        this.c = parcelable;
        this.f4300d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ob.j
    public final Object get() {
        U u3;
        int i3 = 3;
        final int i10 = 0;
        switch (this.f4298a) {
            case 0:
                Context context = (Context) this.f4299b;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.c;
                BluetoothAdapter adapter = (BluetoothAdapter) this.f4300d;
                kotlin.jvm.internal.h.g(context, "$context");
                kotlin.jvm.internal.h.g(adapter, "$adapter");
                if (Build.VERSION.SDK_INT < 31 || T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) {
                    io.reactivex.rxjava3.internal.operators.maybe.b bVar = new io.reactivex.rxjava3.internal.operators.maybe.b(new F8.d(2, adapter, context), i10);
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    return new io.reactivex.rxjava3.internal.operators.maybe.e(bVar.d(3L), new E8.h(1, bluetoothDevice, context, adapter)).e(new O8.b(750L, new M3.a(21), i10));
                }
                Ne.b bVar2 = Ne.d.f3853a;
                bVar2.o("BondProfileHelper");
                bVar2.e("bindConnect(%s) no permission", bluetoothDevice.getAddress());
                return new io.reactivex.rxjava3.internal.operators.completable.c(new RuntimeException("Need BLUETOOTH_CONNECT permission"), 2);
            case 1:
                n nVar = (n) this.f4299b;
                p126j6.d dVar = (p126j6.d) this.c;
                p126j6.a[] aVarArr = (p126j6.a[]) this.f4300d;
                nVar.f6626d.a(dVar.f33465g);
                y yVarA = nVar.c.a(dVar, aVarArr);
                r rVar = new r(nVar.f6624a.b((p074f6.k) yVarA.f19568b).t(nVar.f6629g).a((s) yVarA.c).k(nVar.f6627e), new v(3), io.reactivex.rxjava3.internal.functions.c.f32733d, io.reactivex.rxjava3.internal.functions.c.c);
                o oVar = nVar.f6631i;
                v vVar = new v(4);
                oVar.getClass();
                io.reactivex.rxjava3.internal.operators.maybe.g gVar = new io.reactivex.rxjava3.internal.operators.maybe.g(new C1888w(new C1891z(oVar, vVar, i10)), new Ob.h() { // from class: Z5.m
                    @Override // Ob.h
                    public final Object apply(Object obj) {
                        switch (i10) {
                            case 0:
                                return new io.reactivex.rxjava3.internal.operators.maybe.b(new BleScanException(1), 1);
                            default:
                                return ((p113i6.d) obj).f31082a;
                        }
                    }
                }, 0);
                return o.l(rVar, gVar instanceof Qb.a ? ((Qb.a) gVar).a() : new io.reactivex.rxjava3.internal.operators.maybe.m(gVar));
            default:
                final u uVar = (u) this.f4299b;
                final BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.c;
                final NotificationSetupMode notificationSetupMode = (NotificationSetupMode) this.f4300d;
                synchronized (uVar.f30085f) {
                    try {
                        final p113i6.e eVar = new p113i6.e(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()));
                        p113i6.a aVar = (p113i6.a) uVar.f30085f.get(eVar);
                        if (aVar != null) {
                            u3 = aVar.f31079a;
                        } else {
                            byte[] bArr = uVar.f30081a;
                            final io.reactivex.rxjava3.subjects.f fVar = new io.reactivex.rxjava3.subjects.f();
                            io.reactivex.rxjava3.internal.operators.completable.c cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new p045d6.s(uVar.c, bluetoothGattCharacteristic, true), i3);
                            A a2 = uVar.f30083d;
                            final int i11 = 1;
                            C1882p c1882p = new C1882p(new io.reactivex.rxjava3.internal.operators.mixed.a(i10, cVar, o.b(o.j(new C1891z(o.l(a2.c.c, a2.f30026i).c(0L, TimeUnit.SECONDS, a2.f30019a), new D4.k(eVar, 28), i10).k(new Ob.h() { // from class: Z5.m
                                @Override // Ob.h
                                public final Object apply(Object obj) {
                                    switch (i11) {
                                        case 0:
                                            return new io.reactivex.rxjava3.internal.operators.maybe.b(new BleScanException(1), 1);
                                        default:
                                            return ((p113i6.d) obj).f31082a;
                                    }
                                }
                            })), O.f32875a)).a(new com.jieli.bluetooth_connect.tool.c(notificationSetupMode, bluetoothGattCharacteristic, uVar.f30084e, bArr, 2)).k(new q(fVar, 2)), new Ob.a() { // from class: d6.r
                                @Override // Ob.a
                                public final void run() {
                                    u uVar2 = uVar;
                                    f fVar2 = fVar;
                                    e eVar2 = eVar;
                                    BluetoothGattCharacteristic bluetoothGattCharacteristic2 = bluetoothGattCharacteristic;
                                    NotificationSetupMode notificationSetupMode2 = notificationSetupMode;
                                    uVar2.getClass();
                                    fVar2.onComplete();
                                    synchronized (uVar2.f30085f) {
                                        uVar2.f30085f.remove(eVar2);
                                    }
                                    AbstractC0241a cVar2 = new c(new s(uVar2.c, bluetoothGattCharacteristic2, false), 3);
                                    e eVar3 = uVar2.f30084e;
                                    byte[] bArr2 = uVar2.f30082b;
                                    if (notificationSetupMode2 != NotificationSetupMode.COMPAT) {
                                        cVar2 = cVar2.b(u.a(bluetoothGattCharacteristic2, eVar3, bArr2));
                                    }
                                    cVar2.g(new CallbackCompletableObserver(io.reactivex.rxjava3.internal.functions.c.f32733d, io.reactivex.rxjava3.internal.functions.c.c));
                                }
                            }, i10);
                            o oVar2 = uVar.f30083d.c.c;
                            Objects.requireNonNull(oVar2, "other is null");
                            o oVarL = o.l(c1882p, oVar2);
                            io.reactivex.rxjava3.internal.functions.c.a(1, "bufferSize");
                            X x = new X(0);
                            AtomicReference atomicReference = new AtomicReference();
                            u3 = new U(new Z(new Y(atomicReference, x), oVarL, atomicReference, x));
                            uVar.f30085f.put(eVar, new p113i6.a(u3));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return u3;
        }
    }
}
