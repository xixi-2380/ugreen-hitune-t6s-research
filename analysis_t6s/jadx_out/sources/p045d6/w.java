package p045d6;

import Ob.h;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f30087b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ w(x xVar, byte[] bArr, int i3) {
        this.f30086a = i3;
        this.f30087b = xVar;
        this.c = bArr;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30086a) {
            case 0:
                return this.f30087b.c((BluetoothGattCharacteristic) obj, this.c);
            default:
                BluetoothGattCharacteristic it = (BluetoothGattCharacteristic) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return this.f30087b.c(it, this.c);
        }
    }
}
