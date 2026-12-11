package F8;

import Nb.s;
import Nb.x;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.google.android.exoplayer2.P;
import com.polidea.rxandroidble3.RxBleClient$State;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleGattCannotStartException;
import com.polidea.rxandroidble3.exceptions.BleGattCharacteristicException;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.reactivex.rxjava3.internal.operators.flowable.C1866m;
import io.reactivex.rxjava3.internal.operators.flowable.E;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.G;
import io.reactivex.rxjava3.internal.operators.observable.J;
import io.reactivex.rxjava3.internal.operators.observable.a0;
import java.nio.ByteBuffer;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p045d6.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1749b;

    public /* synthetic */ m(Object obj, int i3) {
        this.f1748a = i3;
        this.f1749b = obj;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        Ob.i iVar;
        int i3 = this.f1748a;
        Z5.l lVar = Z5.l.c;
        int i10 = 1;
        Object obj2 = this.f1749b;
        switch (i3) {
            case 0:
                ((Number) obj).longValue();
                return Nb.o.j((Z5.p) obj2);
            case 1:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.h.g(it, "it");
                O8.b bVar = (O8.b) obj2;
                Ne.d.f3853a.n(it, "retryNum:%d", Integer.valueOf(bVar.f3909d));
                int i11 = bVar.f3909d + 1;
                bVar.f3909d = i11;
                if (i11 > 3 || !((iVar = bVar.c) == null || iVar.test(it))) {
                    int i12 = Nb.g.f3826a;
                    return new C1866m(new io.reactivex.rxjava3.internal.functions.b(it), i10);
                }
                long j = bVar.f3908b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                int i13 = Nb.g.f3826a;
                io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(dVar, "scheduler is null");
                return new E(Math.max(0L, j), dVar);
            case 2:
                Throwable it2 = (Throwable) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                O8.b bVar2 = (O8.b) obj2;
                Ne.d.f3853a.n(it2, "retryNum:%d", Integer.valueOf(bVar2.f3909d));
                int i14 = bVar2.f3909d + 1;
                bVar2.f3909d = i14;
                return (i14 > 3 || !bVar2.c.test(it2)) ? Nb.o.f(it2) : Nb.o.s(bVar2.f3908b, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b);
            case 3:
                kotlin.jvm.internal.h.g((ConnectorState) obj, "it");
                p034c8.e eVar = (p034c8.e) obj2;
                return new J(new a0(eVar.a(eVar.f14174s), new O8.b(1000L, p034c8.c.f14153d, i10)));
            case 4:
                return BleDisconnectedException.adapterDisabled((String) obj2);
            case 5:
                p045d6.n nVar = (p045d6.n) obj2;
                p098h6.e eVar2 = nVar.f30060a;
                p074f6.j jVar = nVar.c;
                return eVar2.b(new p074f6.c(jVar.f30372b, jVar.f30371a, jVar.f30374e, jVar.f30373d, (BluetoothGattCharacteristic) obj, nVar.f30063e, nVar.f30064f, nVar.f30065g, nVar.f30066h));
            case 6:
                C c = (C) obj2;
                p074f6.j jVar2 = c.c;
                long j2 = ((p074f6.o) obj).f30385a;
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                return new C1876j(c.f30034a.b(new p074f6.d(jVar2.f30371a, jVar2.f30372b, jVar2.c, new p074f6.o(j2, jVar2.f30375f))), 1);
            case 7:
                return Boolean.valueOf(((ByteBuffer) obj2).hasRemaining());
            case 8:
                Throwable th = (Throwable) obj;
                if (!(th instanceof BleGattCharacteristicException) && !(th instanceof BleGattCannotStartException)) {
                    return Nb.o.f(th);
                }
                A.n nVar2 = ((p074f6.b) obj2).f30340b;
                return Nb.o.j(new Z5.p(((int) Math.ceil(((ByteBuffer) nVar2.c).position() / nVar2.f32b)) - 1, (BleGattException) th));
            case 9:
                return (BluetoothGatt) ((p074f6.g) obj2).f30362b;
            case 10:
                He.b bVar3 = (He.b) obj2;
                return ((Nb.o) obj).c(bVar3.c, TimeUnit.MILLISECONDS, (x) ((D1.e) bVar3.f2549d).f801b);
            case 11:
                return ((G) obj).a((s) ((P) obj2).f20693b);
            case 12:
                Nb.o oVar = (Nb.o) obj;
                D1.e eVar3 = (D1.e) ((com.ugreen.unisdk.h6magic.custom.ota.e) obj2).f29885b;
                return Nb.o.l(oVar.a((D1.e) eVar3.c), oVar.a((p082g1.a) eVar3.f802d));
            case 13:
                return ((Z5.l) obj) != lVar ? Nb.o.j(RxBleClient$State.BLUETOOTH_NOT_ENABLED) : ((Nb.o) obj2).k(new p045d6.h(11));
            case 14:
                Boolean bool = (Boolean) obj;
                p113i6.j jVar3 = (p113i6.j) obj2;
                p113i6.s sVar = jVar3.f31091a;
                Nb.o oVar2 = jVar3.f31092b;
                Nb.o oVar3 = jVar3.c;
                BluetoothAdapter bluetoothAdapter = sVar.f31112a;
                if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
                    lVar = Z5.l.f6618d;
                }
                oVar2.getClass();
                C1875i c1875i = new C1875i(Nb.o.b(Nb.o.j(lVar), oVar2).q(new m(oVar3, 13)), 1);
                return bool.booleanValue() ? new C1875i(c1875i, 4) : c1875i;
            case 15:
                p235s8.g gVar = (p235s8.g) obj2;
                kotlin.jvm.internal.h.g((io.reactivex.rxjava3.disposables.b) obj, "it");
                return gVar.a((byte) 1).c(new E8.a(gVar, 4));
            default:
                Q8.m optional = (Q8.m) obj;
                kotlin.jvm.internal.h.g(optional, "optional");
                z zVar = (z) obj2;
                int i15 = (int) (((long) Calendar.getInstance(Locale.getDefault()).get(15)) / 3600000);
                Double dValueOf = Double.valueOf(0.0d);
                Ne.b bVar4 = Ne.d.f3853a;
                bVar4.o("GpsHotStartFeature");
                bVar4.e("set gps info timeZone:%d, lng=%f, lat=%f, signal=%d", Integer.valueOf(i15), dValueOf, dValueOf, 0);
                byte b10 = (byte) (i15 + 12);
                float f10 = (float) 0.0d;
                int iFloatToIntBits = Float.floatToIntBits(f10);
                byte[] bArr = new byte[4];
                for (int i16 = 0; i16 < 4; i16++) {
                    bArr[i16] = (byte) (iFloatToIntBits >> (24 - (i16 * 8)));
                }
                byte b11 = bArr[0];
                byte b12 = bArr[1];
                byte b13 = bArr[2];
                byte b14 = bArr[3];
                int iFloatToIntBits2 = Float.floatToIntBits(f10);
                byte[] bArr2 = new byte[4];
                for (int i17 = 0; i17 < 4; i17++) {
                    bArr2[i17] = (byte) (iFloatToIntBits2 >> (24 - (i17 * 8)));
                }
                return p058e3.a.b((byte) 2, (byte) -83, new byte[]{b10, b11, b12, b13, b14, bArr2[0], bArr2[1], bArr2[2], bArr2[3], (byte) 0}, (p034c8.e) zVar.f34331b);
        }
    }
}
