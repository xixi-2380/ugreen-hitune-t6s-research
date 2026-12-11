package p074f6;

import A.n;
import E8.h;
import Nb.o;
import Nb.p;
import Nb.x;
import Z5.q;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.DeadObjectException;
import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.P;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.polidea.rxandroidble3.exceptions.BleGattCallbackTimeoutException;
import com.polidea.rxandroidble3.exceptions.BleGattCannotStartException;
import com.ugreen.aiaudio.vendor.joygem.s;
import e6.b;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.observable.V;
import io.reactivex.rxjava3.internal.operators.observable.a0;
import io.reactivex.rxjava3.internal.operators.observable.l0;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p005a6.a;
import p019b6.g;
import p045d6.A;
import p045d6.v;
import p113i6.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends p019b6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothGatt f30342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f30343b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f30344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BluetoothGattCharacteristic f30345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f30346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p192p2.c f30347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f30348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f30349i;
    public byte[] j;

    public c(BluetoothGatt bluetoothGatt, A a2, x xVar, o oVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, v vVar, p192p2.c cVar, q qVar, byte[] bArr) {
        this.f30342a = bluetoothGatt;
        this.f30343b = a2;
        this.c = xVar;
        this.f30344d = oVar;
        this.f30345e = bluetoothGattCharacteristic;
        this.f30346f = vVar;
        this.f30347g = cVar;
        this.f30348h = qVar;
        this.f30349i = bArr;
    }

    @Override // p019b6.c
    public final void a(p pVar, s sVar) {
        int iD = this.f30346f.d();
        if (iD <= 0) {
            throw new IllegalArgumentException(d1.m(iD, "batchSizeProvider value must be greater than zero (now: ", ")"));
        }
        C1869c c1869cF = o.f(new BleGattCallbackTimeoutException(this.f30342a, a.f7356f));
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f30349i);
        r rVar = new r(pVar, sVar);
        n nVar = new n(byteBufferWrap, iD, 17);
        A a2 = this.f30343b;
        o oVarB = a2.b(a2.f30025h);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l0 l0VarC = oVarB.c(0L, timeUnit, a2.f30019a);
        Y6.a aVar = new Y6.a();
        aVar.f6289e = this;
        aVar.f6287b = l0VarC;
        aVar.c = byteBufferWrap;
        aVar.f6286a = iD;
        aVar.f6288d = nVar;
        C1875i c1875i = new C1875i(new C1891z(new C1869c(aVar, 1).p(this.c), new P(this.f30345e, 9), 0), 5);
        o oVar = this.f30344d;
        long j = oVar.f30385a;
        x xVar = oVar.f30386b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(xVar, "scheduler is null");
        new a0(new V(new l0(c1875i, j, xVar, c1869cF), new h(2, rVar, byteBufferWrap, this.f30347g)), new b(this.f30348h, nVar, iD, byteBufferWrap)).subscribe(new a(this, rVar));
    }

    @Override // p019b6.c
    public final BleException b(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f30342a.getDevice().getAddress(), -1);
    }

    public final void c(byte[] bArr, n nVar) {
        if (g.d(3)) {
            g.a("Writing batch #%04d: %s", Integer.valueOf(((int) Math.ceil(((ByteBuffer) nVar.c).position() / nVar.f32b)) - 1), b.a(bArr));
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f30345e;
        bluetoothGattCharacteristic.setValue(bArr);
        BluetoothGatt bluetoothGatt = this.f30342a;
        if (!bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
            throw new BleGattCannotStartException(bluetoothGatt, a.f7356f);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CharacteristicLongWriteOperation{");
        sb2.append(b.b(this.f30342a));
        sb2.append(", characteristic=");
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f30345e;
        sb2.append(new Z1.p(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), false));
        sb2.append(", maxBatchSize=");
        sb2.append(this.f30346f.d());
        sb2.append('}');
        return sb2.toString();
    }
}
