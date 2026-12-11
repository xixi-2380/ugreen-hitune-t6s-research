package p074f6;

import Nb.p;
import Nb.x;
import Nb.y;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.os.DeadObjectException;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleException;
import com.ugreen.aiaudio.vendor.joygem.s;
import e6.b;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p019b6.a;
import p019b6.c;
import p019b6.g;
import p045d6.A;
import p045d6.C1745a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f30364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1745a f30365b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BluetoothManager f30366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f30367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f30368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f30369g;

    public h(A a2, C1745a c1745a, String str, BluetoothManager bluetoothManager, x xVar, o oVar, a aVar) {
        this.f30364a = a2;
        this.f30365b = c1745a;
        this.c = str;
        this.f30366d = bluetoothManager;
        this.f30367e = xVar;
        this.f30368f = oVar;
        this.f30369g = aVar;
    }

    @Override // p019b6.c
    public final void a(p pVar, s sVar) {
        y yVarH;
        RxBleConnection$RxBleConnectionState rxBleConnection$RxBleConnectionState = RxBleConnection$RxBleConnectionState.DISCONNECTING;
        a aVar = this.f30369g;
        aVar.f13882a.accept(rxBleConnection$RxBleConnectionState);
        BluetoothGatt bluetoothGatt = (BluetoothGatt) this.f30365b.f30039a.get();
        if (bluetoothGatt == null) {
            g.g("Disconnect operation has been executed but GATT instance was null - considering disconnected.", new Object[0]);
            aVar.f13882a.accept(RxBleConnection$RxBleConnectionState.DISCONNECTED);
            sVar.b();
            pVar.onComplete();
            return;
        }
        int connectionState = this.f30366d.getConnectionState(bluetoothGatt.getDevice(), 7);
        x xVar = this.f30367e;
        if (connectionState == 0) {
            yVarH = y.c(bluetoothGatt);
        } else {
            g gVar = new g(0, bluetoothGatt, this.f30364a, xVar);
            o oVar = this.f30368f;
            yVarH = gVar.h(oVar.f30385a, TimeUnit.SECONDS, oVar.f30386b, y.c(bluetoothGatt));
        }
        Objects.requireNonNull(xVar, "scheduler is null");
        new io.reactivex.rxjava3.internal.operators.single.g(yVarH, xVar, 0).e(new com.ugreen.unisdk.h6magic.jl.operate.c(this, pVar, sVar, 29, false));
    }

    @Override // p019b6.c
    public final BleException b(DeadObjectException deadObjectException) {
        return new BleDisconnectedException(deadObjectException, this.c, -1);
    }

    public final String toString() {
        return "DisconnectOperation{" + b.c(this.c) + '}';
    }
}
