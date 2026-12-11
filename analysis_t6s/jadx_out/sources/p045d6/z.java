package p045d6;

import Z1.p;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import b3.s;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jakewharton.rxrelay3.c;
import com.jakewharton.rxrelay3.e;
import com.polidea.rxandroidble3.RxBleConnection$RxBleConnectionState;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.polidea.rxandroidble3.exceptions.BleGattCharacteristicException;
import com.polidea.rxandroidble3.exceptions.BleGattDescriptorException;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import e6.b;
import java.util.concurrent.atomic.AtomicReference;
import p005a6.a;
import p019b6.g;
import p113i6.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends BluetoothGattCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f30102a;

    public z(A a2) {
        this.f30102a = a2;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        A a2 = this.f30102a;
        e eVar = a2.f30026i;
        char[] cArr = b.f30248a;
        if (g.d(4)) {
            g.c(b.b(bluetoothGatt).concat(" %24s(), value=%s"), "onCharacteristicChanged", new p(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), true));
        }
        a2.f30021d.getClass();
        super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        if (eVar.f22628a.w()) {
            eVar.accept(new d(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getValue()));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        b.f("onCharacteristicRead", bluetoothGatt, i3, bluetoothGattCharacteristic, true);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
        y yVar = a2.f30024g;
        if (yVar.w()) {
            if (i3 == 0) {
                ((c) yVar.f19568b).accept(new p113i6.c(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
            } else {
                ((c) yVar.c).accept(new BleGattCharacteristicException(bluetoothGatt, bluetoothGattCharacteristic, i3, a.f7354d));
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        b.f("onCharacteristicWrite", bluetoothGatt, i3, bluetoothGattCharacteristic, false);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
        y yVar = a2.f30025h;
        if (yVar.w()) {
            if (i3 == 0) {
                ((c) yVar.f19568b).accept(new p113i6.c(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
            } else {
                ((c) yVar.c).accept(new BleGattCharacteristicException(bluetoothGatt, bluetoothGattCharacteristic, i3, a.f7355e));
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i10) {
        RxBleConnection$RxBleConnectionState rxBleConnection$RxBleConnectionState;
        b.e("onConnectionStateChange", bluetoothGatt, i3, i10);
        A a2 = this.f30102a;
        i iVar = a2.c;
        a2.f30021d.getClass();
        super.onConnectionStateChange(bluetoothGatt, i3, i10);
        AtomicReference atomicReference = a2.f30020b.f30039a;
        while (!atomicReference.compareAndSet(null, bluetoothGatt) && atomicReference.get() == null) {
        }
        if (i10 == 0 || i10 == 3) {
            iVar.f30051a.accept(new BleDisconnectedException(bluetoothGatt.getDevice().getAddress(), i3));
        } else if (i3 != 0) {
            iVar.f30051a.accept(new BleGattException(bluetoothGatt, i3, a.f7353b));
        }
        c cVar = a2.f30022e;
        if (i10 == 1) {
            rxBleConnection$RxBleConnectionState = RxBleConnection$RxBleConnectionState.CONNECTING;
        } else if (i10 != 2) {
            rxBleConnection$RxBleConnectionState = i10 != 3 ? RxBleConnection$RxBleConnectionState.DISCONNECTED : RxBleConnection$RxBleConnectionState.DISCONNECTING;
        } else {
            rxBleConnection$RxBleConnectionState = RxBleConnection$RxBleConnectionState.CONNECTED;
        }
        cVar.accept(rxBleConnection$RxBleConnectionState);
    }

    public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12) {
        A a2 = this.f30102a;
        y yVar = a2.f30029n;
        char[] cArr = b.f30248a;
        if (g.d(4)) {
            g.c(b.b(bluetoothGatt).concat(" %24s(), status=%d, interval=%d (%.2f ms), latency=%d, timeout=%d (%.0f ms)"), "onConnectionUpdated", Integer.valueOf(i12), Integer.valueOf(i3), Float.valueOf(i3 * 1.25f), Integer.valueOf(i10), Integer.valueOf(i11), Float.valueOf(i11 * 10.0f));
        }
        a2.f30021d.getClass();
        if (!yVar.w() || A.a(yVar, bluetoothGatt, i12, a.k)) {
            return;
        }
        ((c) yVar.f19568b).accept(new s(18));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        b.g("onDescriptorRead", bluetoothGatt, i3, bluetoothGattDescriptor, true);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i3);
        y yVar = a2.j;
        if (yVar.w()) {
            if (i3 == 0) {
                ((c) yVar.f19568b).accept(new p113i6.c(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
            } else {
                ((c) yVar.c).accept(new BleGattDescriptorException(bluetoothGatt, bluetoothGattDescriptor, i3, a.f7357g));
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        b.g("onDescriptorWrite", bluetoothGatt, i3, bluetoothGattDescriptor, false);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
        y yVar = a2.k;
        if (yVar.w()) {
            if (i3 == 0) {
                ((c) yVar.f19568b).accept(new p113i6.c(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
            } else {
                ((c) yVar.c).accept(new BleGattDescriptorException(bluetoothGatt, bluetoothGattDescriptor, i3, a.f7358h));
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
        b.e("onMtuChanged", bluetoothGatt, i10, i3);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onMtuChanged(bluetoothGatt, i3, i10);
        if (!a2.f30028m.w() || A.a(a2.f30028m, bluetoothGatt, i10, a.j)) {
            return;
        }
        ((c) a2.f30028m.f19568b).accept(Integer.valueOf(i3));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i3, int i10) {
        b.e("onReadRemoteRssi", bluetoothGatt, i10, i3);
        A a2 = this.f30102a;
        a2.f30021d.getClass();
        super.onReadRemoteRssi(bluetoothGatt, i3, i10);
        if (!a2.f30027l.w() || A.a(a2.f30027l, bluetoothGatt, i10, a.f7359i)) {
            return;
        }
        ((c) a2.f30027l.f19568b).accept(Integer.valueOf(i3));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
        char[] cArr = b.f30248a;
        if (g.d(4)) {
            g.c(b.b(bluetoothGatt).concat(" %24s(), status=%d"), "onReliableWriteCompleted", Integer.valueOf(i3));
        }
        this.f30102a.f30021d.getClass();
        super.onReliableWriteCompleted(bluetoothGatt, i3);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
        char[] cArr = b.f30248a;
        if (g.d(4)) {
            g.c(b.b(bluetoothGatt).concat(" %24s(), status=%d"), "onServicesDiscovered", Integer.valueOf(i3));
        }
        A a2 = this.f30102a;
        y yVar = a2.f30023f;
        a2.f30021d.getClass();
        super.onServicesDiscovered(bluetoothGatt, i3);
        if (!yVar.w() || A.a(yVar, bluetoothGatt, i3, a.c)) {
            return;
        }
        ((c) yVar.f19568b).accept(new Z5.s(bluetoothGatt.getServices()));
    }
}
