package I5;

import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import com.jmesh.blebase.exception.BleException;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends L5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2676a;

    public h(String str) {
        this.f2676a = str;
    }

    @Override // L5.b
    public final void a(N5.b bVar, BleException bleException) {
        HashMap map = i.c;
        Boolean bool = Boolean.FALSE;
        String str = this.f2676a;
        map.put(str, bool);
        i.f2679d.put(str, bool);
        i.f2680e.put(str, bool);
        i.f2681f.put(str, bool);
        i.f2682g.remove(str);
        i.a(0, str);
    }

    @Override // L5.b
    public final void b(int i3, N5.b bVar, BluetoothGatt bluetoothGatt) {
        HashMap map = i.f2680e;
        Boolean bool = Boolean.TRUE;
        String str = this.f2676a;
        map.put(str, bool);
        i.f2681f.put(str, bool);
        i.f2682g.remove(str);
        i.c.put(str, Boolean.FALSE);
        i.a(2, str);
        i.a(4, str);
        i.f2677a.post(new g(str, 0));
    }

    @Override // L5.b
    public final void c(boolean z10, N5.b bVar, BluetoothGatt bluetoothGatt, int i3) {
        HashMap map = i.c;
        Boolean bool = Boolean.FALSE;
        String str = this.f2676a;
        map.put(str, bool);
        i.f2679d.put(str, bool);
        i.f2680e.put(str, bool);
        i.f2681f.put(str, bool);
        i.f2682g.remove(str);
        i.a(0, str);
        Function1 function1 = i.f2683h;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    @Override // L5.b
    public final void d() {
        Handler handler = i.f2677a;
        i.a(1, this.f2676a);
    }
}
