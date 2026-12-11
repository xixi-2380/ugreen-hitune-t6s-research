package M8;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.location.LocationManager;
import io.reactivex.rxjava3.internal.operators.observable.C1875i;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements K8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothAdapter f3457b;
    public final C1875i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set f3459e;

    public k(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        String strConcat = "Fc#".concat("BluetoothHelper");
        this.f3456a = strConcat;
        Object systemService = context.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        this.f3457b = adapter;
        Object systemService2 = context.getSystemService("location");
        LocationManager locationManager = systemService2 instanceof LocationManager ? (LocationManager) systemService2 : null;
        Ne.b bVar = Ne.d.f3853a;
        bVar.o(strConcat);
        bVar.e("bluetoothManager:%s", bluetoothManager);
        bVar.o(strConcat);
        bVar.e("bluetoothAdapter:%s", adapter);
        bVar.o(strConcat);
        bVar.e("locationManager:%s", locationManager);
        C1875i c1875i = new C1875i(new O8.d(context).k(i.c), 1);
        this.c = c1875i;
        this.f3458d = Collections.synchronizedSet(new HashSet(5));
        this.f3459e = Collections.synchronizedSet(new HashSet(5));
        c1875i.n(new Ac.e(this, 9), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
    }

    public final boolean a() {
        BluetoothAdapter bluetoothAdapter = this.f3457b;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }
}
