package p115i8;

import Nb.o;
import Y6.a;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.topstep.fitcloud.sdk.exception.FcDeviceBusyException;
import io.reactivex.rxjava3.internal.schedulers.i;
import io.reactivex.rxjava3.subjects.f;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.h;
import p045d6.x;
import p100h8.e;
import p137k8.c;
import p161m8.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f31127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31128b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BluetoothGattCharacteristic f31129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f31130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f31131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f31132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f31133h;

    public b(He.d dVar, f fVar, L8.d dVar2) {
        this.f31127a = dVar2.f3212a;
        this.f31128b = dVar2.f3213b;
        this.c = dVar2.c;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = dVar2.f3214d;
        if (bluetoothGattCharacteristic == null) {
            h.n("mainWriteCharacteristic");
            throw null;
        }
        this.f31129d = bluetoothGattCharacteristic;
        o oVar = dVar2.f3215e;
        if (oVar == null) {
            h.n("mainNotifyObservable");
            throw null;
        }
        this.f31130e = oVar;
        this.f31131f = new c(this.f31128b, (ExecutorService) dVar.f2552a, (i) dVar.c);
        String str = this.f31128b;
        x rxBleConnection = this.f31127a;
        int i3 = this.c;
        i3 = 188 <= i3 ? 188 : i3;
        BluetoothGattCharacteristic protocolWriteCharacteristic = this.f31129d;
        o protocolNotifyObservable = this.f31130e;
        h.g(rxBleConnection, "rxBleConnection");
        h.g(protocolWriteCharacteristic, "protocolWriteCharacteristic");
        h.g(protocolNotifyObservable, "protocolNotifyObservable");
        a aVar = new a();
        aVar.f6287b = this;
        aVar.c = rxBleConnection;
        aVar.f6286a = i3;
        aVar.f6288d = protocolWriteCharacteristic;
        aVar.f6289e = protocolNotifyObservable;
        ExecutorService executorService = (ExecutorService) dVar.f2554d;
        i iVar = (i) dVar.f2556f;
        int i10 = this.c;
        this.f31132g = new d(str, aVar, executorService, iVar, fVar, 188 > i10 ? i10 : 188);
    }

    public final o a(j8.a operation) {
        h.g(operation, "operation");
        if (this.f31133h) {
            return o.f(new FcDeviceBusyException(1));
        }
        return operation instanceof p100h8.b ? this.f31131f.a(new e(this.f31132g, (p100h8.b) operation)) : this.f31131f.a(operation);
    }

    public final void b(BleDisconnectedException bleDisconnectedException) throws InterruptedException {
        c cVar = this.f31131f;
        synchronized (cVar) {
            if (cVar.f33780e == null) {
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#OperationQueue");
                bVar.b("Connection operations queue to be terminated (%s)", cVar.f33777a);
                cVar.f33779d = false;
                cVar.f33780e = bleDisconnectedException;
                cVar.f33781f.cancel(true);
            }
        }
        d dVar = this.f31132g;
        dVar.getClass();
        if (dVar.f35903f) {
            Ne.b bVar2 = Ne.d.f3853a;
            bVar2.o("Fc#ProtocolQueue");
            bVar2.b("ProtocolQueue to be terminated (%s)", dVar.f35899a);
            while (!dVar.f35912q.isDisposed()) {
                Ne.b bVar3 = Ne.d.f3853a;
                bVar3.o("Fc#ProtocolQueue");
                bVar3.b("wait receiveDisposable disposed", new Object[0]);
                Thread.sleep(100L);
            }
            while (!dVar.f35909n.isEmpty()) {
                Ne.b bVar4 = Ne.d.f3853a;
                bVar4.o("Fc#ProtocolQueue");
                bVar4.b("wait receiveQueue empty", new Object[0]);
                Thread.sleep(100L);
            }
            dVar.f35903f = false;
            dVar.f35904g.onNext(bleDisconnectedException);
            if (dVar.j.tryLock()) {
                try {
                    dVar.k.signalAll();
                    dVar.j.unlock();
                } catch (Throwable th) {
                    dVar.j.unlock();
                    throw th;
                }
            }
            dVar.f35911p.cancel(true);
        }
    }
}
