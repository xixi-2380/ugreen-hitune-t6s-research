package F8;

import Z5.s;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.polidea.rxandroidble3.exceptions.BleCharacteristicNotFoundException;
import com.polidea.rxandroidble3.exceptions.BleGattException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Ob.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f1750b = new n(0);
    public static final n c = new n(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f1751d = new n(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1752a;

    public /* synthetic */ n(int i3) {
        this.f1752a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f1752a) {
            case 0:
                Z5.p longWriteFailure = (Z5.p) obj;
                kotlin.jvm.internal.h.g(longWriteFailure, "longWriteFailure");
                int i3 = longWriteFailure.f6644a;
                BleGattException bleGattException = longWriteFailure.f6645b;
                if (i3 >= 3) {
                    return Nb.o.f(bleGattException);
                }
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#OtaManager===");
                bVar.n(bleGattException, "upstream retry times: " + i3, new Object[0]);
                return Nb.o.s(100L, TimeUnit.MILLISECONDS, io.reactivex.rxjava3.schedulers.e.f33111b).g(new m(longWriteFailure, 0), Integer.MAX_VALUE);
            case 1:
                s it = (s) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return it.a(q.f1768e);
            default:
                BluetoothGattService it2 = (BluetoothGattService) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                UUID uuid = q.f1769f;
                BluetoothGattCharacteristic characteristic = it2.getCharacteristic(uuid);
                if (characteristic == null) {
                    throw new BleCharacteristicNotFoundException(uuid);
                }
                characteristic.setWriteType(1);
                UUID uuid2 = q.f1770g;
                BluetoothGattCharacteristic characteristic2 = it2.getCharacteristic(uuid2);
                if (characteristic2 != null) {
                    return characteristic2;
                }
                throw new BleCharacteristicNotFoundException(uuid2);
        }
    }
}
