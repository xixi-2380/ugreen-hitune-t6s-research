package p271w8;

import Nb.o;
import Ne.d;
import Ob.h;
import Z5.s;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.polidea.rxandroidble3.exceptions.BleCharacteristicNotFoundException;
import com.topstep.wearkit.base.connector.ConnectorState;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f38195b = new b(0);
    public static final b c = new b(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f38196d = new b(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f38197e = new b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38198a;

    public /* synthetic */ b(int i3) {
        this.f38198a = i3;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f38198a) {
            case 0:
                ConnectorState it = (ConnectorState) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(it == ConnectorState.CONNECTED);
            case 1:
                s it2 = (s) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return it2.a(d.f38202a);
            case 2:
                BluetoothGattService it3 = (BluetoothGattService) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                UUID uuid = d.f38203b;
                BluetoothGattCharacteristic characteristic = it3.getCharacteristic(uuid);
                if (characteristic == null) {
                    throw new BleCharacteristicNotFoundException(uuid);
                }
                UUID uuid2 = d.c;
                if (it3.getCharacteristic(uuid2) != null) {
                    return characteristic;
                }
                throw new BleCharacteristicNotFoundException(uuid2);
            default:
                o it4 = (o) obj;
                kotlin.jvm.internal.h.g(it4, "it");
                Ne.b bVar = d.f3853a;
                bVar.o("Fc#PreviewImpl feat");
                bVar.e("sendHeader", new Object[0]);
                return it4;
        }
    }
}
