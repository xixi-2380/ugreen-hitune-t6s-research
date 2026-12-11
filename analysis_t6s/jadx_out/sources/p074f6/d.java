package p074f6;

import D4.k;
import Nb.x;
import Nb.y;
import Q8.f;
import Z1.p;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.ugreen.unisdk.h6magic.custom.ota.e;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import io.reactivex.rxjava3.internal.operators.single.b;
import io.reactivex.rxjava3.internal.operators.single.c;
import java.util.concurrent.TimeUnit;
import p005a6.a;
import p019b6.h;
import p045d6.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30350e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f30351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f30352g;

    public d(A a2, BluetoothGatt bluetoothGatt, o oVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        super(bluetoothGatt, a2, a.f7355e, oVar);
        this.f30352g = bluetoothGattCharacteristic;
        this.f30351f = bArr;
    }

    @Override // p019b6.h
    public final y c(A a2) {
        switch (this.f30350e) {
            case 0:
                return new C1876j(new C1891z(a2.b(a2.f30025h).c(0L, TimeUnit.SECONDS, a2.f30019a), new p082g1.a(((BluetoothGattCharacteristic) this.f30352g).getUuid(), 3), 0), 1).d(new p045d6.h(9));
            case 1:
                return new C1876j(new C1891z(a2.b(a2.k).c(0L, TimeUnit.SECONDS, a2.f30019a), new e((BluetoothGattDescriptor) this.f30352g, 9), 0), 1).d(new p045d6.h(9));
            default:
                return new c(new C1876j(a2.b(a2.f30023f).c(0L, TimeUnit.SECONDS, a2.f30019a), 1), new k(this, 29), 6);
        }
    }

    @Override // p019b6.h
    public final boolean d(BluetoothGatt bluetoothGatt) {
        switch (this.f30350e) {
            case 0:
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) this.f30352g;
                bluetoothGattCharacteristic.setValue((byte[]) this.f30351f);
                return bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
            case 1:
                BluetoothGattDescriptor bluetoothGattDescriptor = (BluetoothGattDescriptor) this.f30352g;
                bluetoothGattDescriptor.setValue((byte[]) this.f30351f);
                BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
                int writeType = characteristic.getWriteType();
                characteristic.setWriteType(2);
                boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                characteristic.setWriteType(writeType);
                return zWriteDescriptor;
            default:
                return bluetoothGatt.discoverServices();
        }
    }

    @Override // p019b6.h
    public y e(BluetoothGatt bluetoothGatt, x xVar) {
        switch (this.f30350e) {
            case 2:
                return new b(new f(5, bluetoothGatt, xVar), 2);
            default:
                return super.e(bluetoothGatt, xVar);
        }
    }

    public final String toString() {
        switch (this.f30350e) {
            case 0:
                return "CharacteristicWriteOperation{" + e6.b.b(this.f13895a) + ", characteristic=" + new p(((BluetoothGattCharacteristic) this.f30352g).getUuid(), (byte[]) this.f30351f, true) + '}';
            case 1:
                return "DescriptorWriteOperation{" + e6.b.b(this.f13895a) + ", descriptor=" + new p(((BluetoothGattDescriptor) this.f30352g).getUuid(), (byte[]) this.f30351f, true) + '}';
            default:
                return "ServiceDiscoveryOperation{" + e6.b.b(this.f13895a) + '}';
        }
    }

    public d(A a2, BluetoothGatt bluetoothGatt, e6.c cVar, o oVar) {
        super(bluetoothGatt, a2, a.c, oVar);
        this.f30352g = bluetoothGatt;
        this.f30351f = cVar;
    }

    public d(A a2, BluetoothGatt bluetoothGatt, o oVar, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        super(bluetoothGatt, a2, a.f7358h, oVar);
        this.f30352g = bluetoothGattDescriptor;
        this.f30351f = bArr;
    }
}
