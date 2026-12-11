package Z5;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f6572b;

    public /* synthetic */ d(p123j1.a aVar, int i3) {
        this.f6571a = i3;
        this.f6572b = aVar;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f6571a) {
            case 0:
                BluetoothManager bluetoothManager = (BluetoothManager) ((Context) this.f6572b.get()).getSystemService("bluetooth");
                p289y3.a.n(bluetoothManager);
                return bluetoothManager;
            case 1:
                return Math.min(Integer.valueOf(Build.VERSION.SDK_INT).intValue(), ((Integer) this.f6572b.get()).intValue()) < 31 ? new String[0][] : new String[][]{new String[]{"android.permission.BLUETOOTH_CONNECT"}};
            case 2:
                return new O8.d((Context) this.f6572b.get());
            default:
                return new p019b6.a((com.jakewharton.rxrelay3.b) this.f6572b.get());
        }
    }
}
