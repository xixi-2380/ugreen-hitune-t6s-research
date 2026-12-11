package com.ugreen.unisdk.h6magic.utlis;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import androidx.p011lifecycle.C0963v;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.jl_rcsp.util.JL_Log;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p199pa.a {
    @Override // p199pa.a
    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 2) {
            boolean z10 = l.f27667a;
            Log.e("FatFileHelper", "未连接");
            com.ugreen.common.dbmigr.e eVar = a.f29936g;
            if (eVar != null) {
                eVar.invoke(0);
            }
            k kVar = a.f29933d;
            if (kVar != null) {
                kVar.invoke(0);
                return;
            }
            return;
        }
        int i10 = 1;
        if (com.bumptech.glide.d.f19270i != null && a.f29935f) {
            boolean z11 = l.f27667a;
            Log.e("FatFileHelper", "SDK 已经初始化过了...");
            boolean z12 = l.f27667a;
            Log.e("FatFileHelper", "SDK 初始化成功！");
            p212qa.b.f37472a = new a(3);
            com.ugreen.common.dbmigr.e eVar2 = new com.ugreen.common.dbmigr.e(14);
            Log.e("FatFileHelper", "开启数据上报监听...");
            byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put((byte) 15).put((byte) 1).put((byte) 0).array();
            kotlin.jvm.internal.h.f(bArrArray, "array(...)");
            p212qa.b.a(new Y(eVar2, 5), false, bArrArray);
            com.ugreen.common.dbmigr.e eVar3 = a.f29936g;
            if (eVar3 != null) {
                eVar3.invoke(2);
            }
            k kVar2 = a.f29933d;
            if (kVar2 != null) {
                kVar2.invoke(2);
            }
            a.b();
            C0963v c0963v = a.j;
            if (c0963v != null) {
                D.A(c0963v, null, null, new MagicUtils$requestPairMagic$1(null), 3);
                return;
            }
            BluetoothManager bluetoothManager = p199pa.d.e().f37156b;
            if (bluetoothManager.isPaired(bluetoothManager.getConnectedDevice())) {
                return;
            }
            Log.e("FatFileHelper", "connectMagic isPaired..............");
            p199pa.d.e().f37156b.tryToPair(p199pa.d.e().f37156b.getConnectedDevice());
            return;
        }
        boolean z13 = l.f27667a;
        Log.e("FatFileHelper", "正在初始化杰理SDK...");
        p185oa.b bVar = com.bumptech.glide.d.f19270i;
        if (bVar != null) {
            a aVar = new a(0);
            p185oa.b.b("initSDK() funType: 1");
            if (bVar.f36302b != null) {
                p222ra.c cVar = bVar.f36302b;
                if (cVar != null) {
                    p265va.c.e().getClass();
                    p265va.c.e().unregisterOnWatchCallback((p222ra.b) cVar.f37530e);
                    p265va.c.e().release();
                }
                bVar.f36302b = null;
                p185oa.b.b("removeBluetoothConnectListener...");
                p199pa.d dVarE = p199pa.d.e();
                dVarE.f37157d.c(bVar.f36307h);
                p185oa.b.b("JLSDKPlugin initSDK() !isHelperInitialized 未初始化成功，重新初始化 。。。。。。");
            }
            if (bVar.f36302b != null) {
                return;
            }
            Context context = bVar.f36301a;
            z zVar = new z(9, bVar, aVar);
            kotlin.jvm.internal.h.g(context, "context");
            p222ra.c cVar2 = new p222ra.c();
            cVar2.c = p222ra.c.class.getSimpleName();
            kotlin.jvm.internal.h.f(p199pa.d.e(), "getInstance(...)");
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
            cVar2.f37529d = zVar;
            new p237sa.a(applicationContext);
            new p150la.b(cVar2, i10);
            p222ra.b bVar2 = new p222ra.b(cVar2, zVar);
            cVar2.f37530e = bVar2;
            cVar2.g(p265va.c.e().isWatchSystemOk());
            p265va.c.e().registerOnWatchCallback(bVar2);
            new p237sa.a(applicationContext);
            bVar.f36302b = cVar2;
            p185oa.b.b("开启杰理 sdk log打印");
            JL_Log.configureLog(bVar.f36301a, true, false);
        }
    }
}
