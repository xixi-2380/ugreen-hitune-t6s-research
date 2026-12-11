package p045d6;

import Ac.c;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.internal.BleIllegalOperationException;
import com.ugreen.unisdk.h6magic.utlis.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends c {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(g gVar, int i3) {
        super(gVar, 11);
        this.c = i3;
    }

    @Override // Ac.c
    public final BleIllegalOperationException o1(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        switch (this.c) {
            case 0:
                p019b6.g.g(((g) this.f158b).b(bluetoothGattCharacteristic, i3), new Object[0]);
                return null;
            default:
                return new BleIllegalOperationException(((g) this.f158b).b(bluetoothGattCharacteristic, i3), bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getProperties(), i3);
        }
    }
}
