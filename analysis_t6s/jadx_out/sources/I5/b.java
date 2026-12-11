package I5;

import android.bluetooth.BluetoothGatt;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jmesh.blebase.exception.BleException;
import com.jmesh.blebase.exception.OtherException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends L5.b {
    @Override // L5.b
    public final void a(N5.b bVar, BleException bleException) {
        String strA;
        String strA2;
        HashMap map = f.f2672a;
        if (bVar == null || (strA = bVar.a()) == null) {
            strA = "";
        }
        map.put(strA, Boolean.FALSE);
        HashMap map2 = f.f2672a;
        f.d((bVar == null || (strA2 = bVar.a()) == null) ? "" : strA2, 3, bVar, 0, null, bleException, 88);
        f.g("连接失败 exception: " + (bleException != null ? bleException.getDescription() : null) + ", string:" + bleException);
    }

    @Override // L5.b
    public final void b(int i3, N5.b bVar, BluetoothGatt bluetoothGatt) {
        HashMap map = f.f2672a;
        a aVar = new a(i3, bVar, bluetoothGatt);
        f.g("设置 mtu...");
        J5.e eVar = J5.d.f2913a;
        d dVar = new d(aVar);
        eVar.getClass();
        eVar.f2915a = 517;
        com.jmesh.blebase.bluetooth.c cVarS = ((y) eVar.f2918e).s(bVar);
        if (cVarS == null) {
            dVar.c(new OtherException("This device is not connected!"));
            return;
        }
        I2.b bVarG = cVarS.g();
        ((com.jmesh.blebase.bluetooth.d) bVarG.f2616e).removeMessages(97);
        dVar.f3201d = (com.jmesh.blebase.bluetooth.d) bVarG.f2616e;
        com.jmesh.blebase.bluetooth.c cVar = (com.jmesh.blebase.bluetooth.c) bVarG.f2615d;
        synchronized (cVar) {
            cVar.f23593b = dVar;
        }
        com.jmesh.blebase.bluetooth.d dVar2 = (com.jmesh.blebase.bluetooth.d) bVarG.f2616e;
        dVar2.sendMessageDelayed(dVar2.obtainMessage(97, dVar), 5000);
        if (((BluetoothGatt) bVarG.f2613a).requestMtu(517)) {
            return;
        }
        ((com.jmesh.blebase.bluetooth.d) bVarG.f2616e).removeMessages(97);
        dVar.c(new OtherException("gatt requestMtu fail"));
    }

    @Override // L5.b
    public final void c(boolean z10, N5.b bVar, BluetoothGatt bluetoothGatt, int i3) {
        String strA;
        String strA2;
        HashMap map = f.f2672a;
        if (bVar == null || (strA = bVar.a()) == null) {
            strA = "";
        }
        map.put(strA, Boolean.FALSE);
        HashMap map2 = f.f2672a;
        f.c((bVar == null || (strA2 = bVar.a()) == null) ? "" : strA2, 2, bVar, i3, bluetoothGatt, null, z10);
        f.g("断开连接 status: " + i3);
    }

    @Override // L5.b
    public final void d() {
        HashMap map = f.f2672a;
        f.g("开始连接...");
    }
}
