package p019b6;

import Nb.p;
import Nb.x;
import Nb.y;
import android.bluetooth.BluetoothGatt;
import android.os.DeadObjectException;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.polidea.rxandroidble3.exceptions.BleGattCallbackTimeoutException;
import com.polidea.rxandroidble3.exceptions.BleGattCannotStartException;
import com.ugreen.aiaudio.vendor.joygem.s;
import java.util.concurrent.TimeUnit;
import p005a6.a;
import p045d6.A;
import p074f6.o;
import p113i6.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothGatt f13895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f13896b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f13897d;

    public h(BluetoothGatt bluetoothGatt, A a2, a aVar, o oVar) {
        this.f13895a = bluetoothGatt;
        this.f13896b = a2;
        this.c = aVar;
        this.f13897d = oVar;
    }

    @Override // p019b6.c
    public final void a(p pVar, s sVar) {
        r rVar = new r(pVar, sVar);
        y yVarC = c(this.f13896b);
        o oVar = this.f13897d;
        long j = oVar.f30385a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        x xVar = oVar.f30386b;
        BluetoothGatt bluetoothGatt = this.f13895a;
        yVarC.h(j, timeUnit, xVar, e(bluetoothGatt, xVar)).i().subscribe(rVar);
        if (d(bluetoothGatt)) {
            return;
        }
        rVar.cancel();
        rVar.onError(new BleGattCannotStartException(bluetoothGatt, this.c));
    }

    @Override // p019b6.c
    public final BleException b(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.f13895a.getDevice().getAddress(), -1);
    }

    public abstract y c(A a2);

    public abstract boolean d(BluetoothGatt bluetoothGatt);

    public y e(BluetoothGatt bluetoothGatt, x xVar) {
        return y.b(new BleGattCallbackTimeoutException(this.f13895a, this.c));
    }
}
