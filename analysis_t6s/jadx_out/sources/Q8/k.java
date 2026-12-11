package Q8;

import Nb.p;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.exoplayer2.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f4313b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(Object obj, p pVar, int i3) {
        this.f4312a = i3;
        this.c = obj;
        this.f4313b = pVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f4312a) {
            case 0:
                BluetoothDevice bluetoothDevice = intent != null ? (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE") : null;
                if (kotlin.jvm.internal.h.b(bluetoothDevice != null ? bluetoothDevice.getAddress() : null, ((BluetoothDevice) this.c).getAddress())) {
                    int intExtra = intent != null ? intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0) : 0;
                    Integer numValueOf = Integer.valueOf(intExtra);
                    p pVar = this.f4313b;
                    pVar.onNext(numValueOf);
                    if (intExtra == 2) {
                        pVar.onComplete();
                    }
                }
                break;
            default:
                this.f4313b.onNext(Boolean.valueOf(((p113i6.l) ((p095h3.c) ((P) this.c).f20693b).c).a()));
                break;
        }
    }
}
