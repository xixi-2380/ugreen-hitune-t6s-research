package p045d6;

import Nb.y;
import Q8.d;
import android.bluetooth.BluetoothGattCharacteristic;
import com.polidea.rxandroidble3.NotificationSetupMode;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.C1876j;
import io.reactivex.rxjava3.internal.operators.single.c;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p074f6.j;
import p098h6.e;
import p123j1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f30088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f30089b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f30090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f30091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f30092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.custom.ota.e f30093g;

    public x(e eVar, C c, u uVar, p pVar, j jVar, a aVar, com.ugreen.unisdk.h6magic.custom.ota.e eVar2) {
        this.f30088a = eVar;
        this.f30090d = c;
        this.f30091e = uVar;
        this.f30092f = pVar;
        this.f30089b = jVar;
        this.c = aVar;
        this.f30093g = eVar2;
    }

    public final y a() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C c = this.f30090d;
        if (c.f30038f) {
            return c.f30036d;
        }
        io.reactivex.rxjava3.internal.operators.single.a aVar = c.f30036d;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = new com.ugreen.unisdk.h6magic.custom.ota.e(c);
        aVar.getClass();
        return new c(aVar, eVar, 5);
    }

    public final io.reactivex.rxjava3.internal.operators.mixed.a b(BluetoothGattCharacteristic bluetoothGattCharacteristic, NotificationSetupMode notificationSetupMode) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f30093g;
        eVar.getClass();
        io.reactivex.rxjava3.internal.operators.completable.c cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new k(eVar, bluetoothGattCharacteristic, 16), 3);
        u uVar = this.f30091e;
        uVar.getClass();
        return new io.reactivex.rxjava3.internal.operators.mixed.a(0, cVar, new C1869c(new d(uVar, bluetoothGattCharacteristic, notificationSetupMode, 2), 2));
    }

    public final C1876j c(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f30093g;
        eVar.getClass();
        io.reactivex.rxjava3.internal.operators.completable.c cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new k(eVar, bluetoothGattCharacteristic, 76), 3);
        j jVar = this.f30089b;
        p074f6.d dVar = new p074f6.d(jVar.f30371a, jVar.f30372b, jVar.f30373d, bluetoothGattCharacteristic, bArr);
        return new C1876j(new io.reactivex.rxjava3.internal.operators.mixed.a(0, cVar, this.f30088a.b(dVar)), 1);
    }

    public final io.reactivex.rxjava3.internal.operators.single.d d(byte[] bArr, UUID uuid) {
        y yVarA = a();
        m mVar = new m(1, uuid);
        yVarA.getClass();
        return new io.reactivex.rxjava3.internal.operators.single.d(new io.reactivex.rxjava3.internal.operators.single.d(yVarA, mVar, 0), new w(this, bArr, 0), 0);
    }
}
