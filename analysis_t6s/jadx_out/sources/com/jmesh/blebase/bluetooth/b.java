package com.jmesh.blebase.bluetooth;

import J5.e;
import android.bluetooth.BluetoothGatt;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jmesh.blebase.exception.ConnectException;
import com.jmesh.blebase.exception.OtherException;
import com.jmesh.blebase.exception.TimeoutException;
import com.jmesh.blebase.utils.BleLruHashMap;
import com.quick.qt.analytics.pro.az;
import com.startburst.sdk.common.okhttp.OkHttpUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23590b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Looper looper, int i3) {
        super(looper);
        this.f23589a = i3;
        this.f23590b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f23589a) {
            case 0:
                switch (message.what) {
                    case 1:
                        ((c) this.f23590b).e();
                        ((c) this.f23590b).h();
                        ((c) this.f23590b).b();
                        int i3 = ((c) this.f23590b).f23600l;
                        e eVar = J5.d.f2913a;
                        eVar.getClass();
                        if (i3 < 0) {
                            Log.e(az.aF, "Connect fail, try reconnect 5000 Millisecond later");
                            c cVar = (c) this.f23590b;
                            cVar.f23600l++;
                            Message messageObtainMessage = cVar.k.obtainMessage();
                            messageObtainMessage.what = 3;
                            ((c) this.f23590b).k.sendMessageDelayed(messageObtainMessage, 5000L);
                            return;
                        }
                        c cVar2 = (c) this.f23590b;
                        cVar2.f23600l = 0;
                        cVar2.f23597g = BleBluetooth$LastState.CONNECT_FAILURE;
                        ((y) eVar.f2918e).D(cVar2);
                        int i10 = ((N5.a) message.obj).f3745a;
                        c cVar3 = (c) this.f23590b;
                        L5.b bVar = cVar3.f23592a;
                        if (bVar != null) {
                            bVar.a(cVar3.f23599i, new ConnectException(cVar3.j, i10));
                            return;
                        }
                        return;
                    case 2:
                        c cVar4 = (c) this.f23590b;
                        cVar4.f23597g = BleBluetooth$LastState.CONNECT_DISCONNECT;
                        ((y) J5.d.f2913a.f2918e).C(cVar4);
                        ((c) this.f23590b).h();
                        ((c) this.f23590b).b();
                        synchronized (((c) this.f23590b)) {
                        }
                        c cVar5 = (c) this.f23590b;
                        synchronized (cVar5) {
                            cVar5.f23593b = null;
                        }
                        ((c) this.f23590b).a();
                        ((c) this.f23590b).k.removeCallbacksAndMessages(null);
                        N5.a aVar = (N5.a) message.obj;
                        boolean z10 = aVar.f3746b;
                        int i11 = aVar.f3745a;
                        c cVar6 = (c) this.f23590b;
                        L5.b bVar2 = cVar6.f23592a;
                        if (bVar2 != null) {
                            bVar2.c(z10, cVar6.f23599i, cVar6.j, i11);
                            return;
                        }
                        return;
                    case 3:
                        c cVar7 = (c) this.f23590b;
                        N5.b bVar3 = cVar7.f23599i;
                        L5.b bVar4 = cVar7.f23592a;
                        synchronized (cVar7) {
                            J5.d.f2913a.getClass();
                            cVar7.c(bVar3, bVar4, OkHttpUtils.DEFAULT_MILLISECONDS);
                        }
                        return;
                    case 4:
                        c cVar8 = (c) this.f23590b;
                        cVar8.f23600l = 0;
                        BluetoothGatt bluetoothGatt = cVar8.j;
                        if (bluetoothGatt == null) {
                            Message messageObtainMessage2 = cVar8.k.obtainMessage();
                            messageObtainMessage2.what = 5;
                            ((c) this.f23590b).k.sendMessage(messageObtainMessage2);
                            return;
                        } else {
                            if (bluetoothGatt.discoverServices()) {
                                return;
                            }
                            Message messageObtainMessage3 = ((c) this.f23590b).k.obtainMessage();
                            messageObtainMessage3.what = 5;
                            ((c) this.f23590b).k.sendMessage(messageObtainMessage3);
                            return;
                        }
                    case 5:
                        ((c) this.f23590b).e();
                        ((c) this.f23590b).h();
                        ((c) this.f23590b).b();
                        c cVar9 = (c) this.f23590b;
                        cVar9.f23597g = BleBluetooth$LastState.CONNECT_FAILURE;
                        ((y) J5.d.f2913a.f2918e).D(cVar9);
                        c cVar10 = (c) this.f23590b;
                        L5.b bVar5 = cVar10.f23592a;
                        if (bVar5 != null) {
                            bVar5.a(cVar10.f23599i, new OtherException("GATT discover services exception occurred!"));
                            return;
                        }
                        return;
                    case 6:
                        c cVar11 = (c) this.f23590b;
                        cVar11.f23597g = BleBluetooth$LastState.CONNECT_CONNECTED;
                        cVar11.f23598h = false;
                        e eVar2 = J5.d.f2913a;
                        ((y) eVar2.f2918e).D(cVar11);
                        y yVar = (y) eVar2.f2918e;
                        c cVar12 = (c) this.f23590b;
                        synchronized (yVar) {
                            if (!((BleLruHashMap) yVar.f19568b).containsKey(cVar12.f())) {
                                ((BleLruHashMap) yVar.f19568b).put(cVar12.f(), cVar12);
                            }
                            break;
                        }
                        int i12 = ((N5.a) message.obj).f3745a;
                        c cVar13 = (c) this.f23590b;
                        L5.b bVar6 = cVar13.f23592a;
                        if (bVar6 != null) {
                            bVar6.b(i12, cVar13.f23599i, cVar13.j);
                            return;
                        }
                        return;
                    case 7:
                        ((c) this.f23590b).e();
                        ((c) this.f23590b).h();
                        ((c) this.f23590b).b();
                        c cVar14 = (c) this.f23590b;
                        cVar14.f23597g = BleBluetooth$LastState.CONNECT_FAILURE;
                        ((y) J5.d.f2913a.f2918e).D(cVar14);
                        c cVar15 = (c) this.f23590b;
                        L5.b bVar7 = cVar15.f23592a;
                        if (bVar7 != null) {
                            bVar7.a(cVar15.f23599i, new TimeoutException());
                            return;
                        }
                        return;
                    default:
                        super.handleMessage(message);
                        return;
                }
            default:
                super.handleMessage(message);
                if (message.what == 51) {
                    ((e) this.f23590b).e();
                    return;
                }
                return;
        }
    }
}
