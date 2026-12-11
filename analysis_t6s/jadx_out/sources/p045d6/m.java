package p045d6;

import Ob.h;
import Z5.r;
import Z5.s;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import io.reactivex.rxjava3.internal.operators.single.b;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f30059b;

    public /* synthetic */ m(int i3, UUID uuid) {
        this.f30058a = i3;
        this.f30059b = uuid;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30058a) {
            case 0:
                s sVar = (s) obj;
                sVar.getClass();
                return new b(new r(0, sVar, this.f30059b), 4);
            case 1:
                s sVar2 = (s) obj;
                sVar2.getClass();
                return new b(new r(0, sVar2, this.f30059b), 4);
            case 2:
                s it = (s) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return it.a(this.f30059b);
            default:
                BluetoothGattService service = (BluetoothGattService) obj;
                kotlin.jvm.internal.h.g(service, "service");
                UUID uuid = this.f30059b;
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid);
                if (characteristic != null) {
                    return characteristic;
                }
                throw new IllegalStateException("characteristic not found: " + uuid);
        }
    }
}
