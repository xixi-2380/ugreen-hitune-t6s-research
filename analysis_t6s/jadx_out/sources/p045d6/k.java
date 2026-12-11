package p045d6;

import Ac.c;
import Ob.a;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.internal.BleIllegalOperationException;
import com.ugreen.unisdk.h6magic.custom.ota.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BluetoothGattCharacteristic f30056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30057b;
    public final /* synthetic */ e c;

    public k(e eVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        this.c = eVar;
        this.f30056a = bluetoothGattCharacteristic;
        this.f30057b = i3;
    }

    @Override // Ob.a
    public final void run() {
        BleIllegalOperationException bleIllegalOperationExceptionO1;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f30056a;
        int properties = bluetoothGattCharacteristic.getProperties();
        int i3 = this.f30057b;
        if ((properties & i3) == 0 && (bleIllegalOperationExceptionO1 = ((c) this.c.f29885b).o1(bluetoothGattCharacteristic, i3)) != null) {
            throw bleIllegalOperationExceptionO1;
        }
    }
}
