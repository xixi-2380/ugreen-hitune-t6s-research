package com.jieli.bluetooth_connect.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements BaseCbManager.CallbackImpl, Nb.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f22679b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22681e;

    public /* synthetic */ k(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10, int i3) {
        this.f22678a = i3;
        this.f22679b = bluetoothDevice;
        this.c = uuid;
        this.f22680d = uuid2;
        this.f22681e = z10;
    }

    @Override // Nb.q
    public void o(Nb.p pVar) {
        p210q8.q qVar = (p210q8.q) this.c;
        File file = (File) this.f22680d;
        kotlin.jvm.internal.h.g(file, "$file");
        BluetoothDevice device = this.f22679b;
        kotlin.jvm.internal.h.g(device, "$device");
        Ne.b bVar = Ne.d.f3853a;
        bVar.o("Fc#DfuProcess8762C");
        bVar.e("execute2 thread:%s", Thread.currentThread());
        Oe.b bVar2 = new Oe.b(qVar, file, device, this.f22681e, pVar, new Ref$IntRef());
        pVar.setCancellable(new Q8.c(4, qVar, bVar2));
        p127j7.b bVar3 = qVar.f37464a;
        bVar3.f33483f = bVar2;
        bVar3.h(258);
        bVar.o("Fc#DfuProcess8762C");
        bVar.l("dfuAdapter initialize success", new Object[0]);
    }

    @Override // com.jieli.bluetooth_connect.tool.BaseCbManager.CallbackImpl
    public void onCallback(Object obj) {
        switch (this.f22678a) {
            case 0:
                ((OnBtBleListener) obj).onBleNotificationStatus(this.f22679b, (UUID) this.c, (UUID) this.f22680d, this.f22681e);
                break;
            default:
                ((IBluetoothEventCallback) obj).onBleNotificationStatus(this.f22679b, (UUID) this.c, (UUID) this.f22680d, this.f22681e);
                break;
        }
    }

    public /* synthetic */ k(p210q8.q qVar, File file, BluetoothDevice bluetoothDevice, boolean z10) {
        this.f22678a = 2;
        this.c = qVar;
        this.f22680d = file;
        this.f22679b = bluetoothDevice;
        this.f22681e = z10;
    }
}
