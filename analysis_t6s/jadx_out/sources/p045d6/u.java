package p045d6;

import Nb.AbstractC0241a;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.polidea.rxandroidble3.exceptions.BleCannotSetCharacteristicNotificationException;
import io.reactivex.rxjava3.internal.operators.completable.a;
import io.reactivex.rxjava3.internal.operators.completable.c;
import io.reactivex.rxjava3.internal.operators.observable.J;
import java.util.HashMap;
import java.util.UUID;
import p074f6.d;
import p074f6.j;
import p098h6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final UUID f30080g = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f30081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f30082b;
    public final BluetoothGatt c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A f30083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f30084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f30085f = new HashMap();

    public u(byte[] bArr, byte[] bArr2, byte[] bArr3, BluetoothGatt bluetoothGatt, A a2, e eVar) {
        this.f30081a = bArr;
        this.f30082b = bArr3;
        this.c = bluetoothGatt;
        this.f30083d = a2;
        this.f30084e = eVar;
    }

    public static AbstractC0241a a(BluetoothGattCharacteristic bluetoothGattCharacteristic, e eVar, byte[] bArr) {
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(f30080g);
        if (descriptor == null) {
            return new c(new BleCannotSetCharacteristicNotificationException(bluetoothGattCharacteristic, 2, null), 2);
        }
        e eVar2 = eVar.f30044a;
        j jVar = eVar.f30045b;
        return new a(new J(eVar2.b(new d(jVar.f30371a, jVar.f30372b, jVar.f30373d, descriptor, bArr))), new q(bluetoothGattCharacteristic, 0), 2);
    }
}
