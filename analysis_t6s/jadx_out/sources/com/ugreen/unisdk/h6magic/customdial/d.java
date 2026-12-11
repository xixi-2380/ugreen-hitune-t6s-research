package com.ugreen.unisdk.h6magic.customdial;

import A4.f;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.p011lifecycle.N;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends OnWatchCallback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f29902f;

    public /* synthetic */ d(Object obj, int i3) {
        this.f29901e = i3;
        this.f29902f = obj;
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
        switch (this.f29901e) {
            case 1:
                p265va.c.d((p265va.c) this.f29902f, bluetoothDevice);
                break;
            default:
                super.onMandatoryUpgrade(bluetoothDevice);
                break;
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchCallback
    public final void onWatchSystemInit(int i3) {
        switch (this.f29901e) {
            case 0:
                e eVar = (e) this.f29902f;
                super.onWatchSystemInit(i3);
                if (i3 == 0) {
                    N n6 = eVar.f29904a;
                    Long l3 = (Long) eVar.f29906d.get("uid_jing_jiamac_" + p265va.c.e().f37967i.getAddress().replaceAll(":", ""));
                    n6.i(Long.valueOf(l3 == null ? -1L : l3.longValue()));
                    N n8 = eVar.f29905b;
                    String strReplaceAll = p265va.c.e().f37967i.getAddress().replaceAll(":", "");
                    ArrayList arrayList = new ArrayList();
                    for (a aVar : eVar.c) {
                        if (TextUtils.equals(aVar.f29896a, "jing_jia") && TextUtils.equals(aVar.f29897b, strReplaceAll)) {
                            arrayList.add(aVar);
                        }
                    }
                    Collections.sort(arrayList, new f(13));
                    n8.i(arrayList);
                }
                break;
            default:
                if (i3 == 0) {
                    p265va.c cVar = (p265va.c) this.f29902f;
                    p265va.c.d(cVar, cVar.f37967i);
                }
                break;
        }
    }
}
