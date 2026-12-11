package com.jmesh.blebase.bluetooth;

import I5.e;
import I5.f;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jmesh.blebase.exception.GattException;
import com.jmesh.blebase.exception.TimeoutException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I2.b f23603b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(I2.b bVar, Looper looper, c cVar) {
        super(looper);
        this.f23603b = bVar;
        this.f23602a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        I2.b bVar = this.f23603b;
        d dVar = (d) bVar.f2616e;
        super.handleMessage(message);
        int i3 = message.what;
        if (i3 == 49) {
            e eVar = (e) message.obj;
            if (eVar != null) {
                eVar.c(new TimeoutException());
                return;
            }
            return;
        }
        if (i3 == 50) {
            dVar.removeMessages(49);
            e eVar2 = (e) message.obj;
            Bundle data = message.getData();
            int i10 = data.getInt("write_status");
            byte[] byteArray = data.getByteArray("write_value");
            if (eVar2 != null) {
                if (i10 == 0) {
                    eVar2.d(1, 1, byteArray);
                    return;
                } else {
                    eVar2.c(new GattException(i10));
                    return;
                }
            }
            return;
        }
        if (i3 == 65) {
            if (message.obj != null) {
                throw new ClassCastException();
            }
            return;
        }
        if (i3 == 66) {
            dVar.removeMessages(65);
            if (message.obj != null) {
                throw new ClassCastException();
            }
            Bundle data2 = message.getData();
            data2.getInt("read_status");
            data2.getByteArray("read_value");
            return;
        }
        if (i3 == 81) {
            if (message.obj != null) {
                throw new ClassCastException();
            }
            return;
        }
        if (i3 == 82) {
            dVar.removeMessages(81);
            if (message.obj != null) {
                throw new ClassCastException();
            }
            Bundle data3 = message.getData();
            data3.getInt("rssi_status");
            data3.getInt("rssi_value");
            return;
        }
        if (i3 == 97) {
            I5.d dVar2 = (I5.d) message.obj;
            if (dVar2 != null) {
                dVar2.c(new TimeoutException());
                return;
            }
            return;
        }
        if (i3 == 98) {
            dVar.removeMessages(97);
            I5.d dVar3 = (I5.d) message.obj;
            Bundle data4 = message.getData();
            int i11 = data4.getInt("mtu_status");
            int i12 = data4.getInt("mtu_value");
            if (dVar3 != null) {
                if (i11 != 0) {
                    dVar3.c(new GattException(i11));
                    return;
                }
                HashMap map = f.f2672a;
                f.g("mtu 设置成功: " + i12);
                dVar3.f2669e.invoke();
                return;
            }
            return;
        }
        switch (i3) {
            case 17:
                I5.c cVar = (I5.c) message.obj;
                if (cVar != null) {
                    cVar.c(new TimeoutException());
                    return;
                }
                return;
            case 18:
                bVar.b();
                I5.c cVar2 = (I5.c) message.obj;
                int i13 = message.getData().getInt("notify_status");
                if (cVar2 != null) {
                    if (i13 != 0) {
                        cVar2.c(new GattException(i13));
                        return;
                    } else {
                        this.f23602a.f();
                        cVar2.f2665e.invoke(Boolean.TRUE);
                        return;
                    }
                }
                return;
            case 19:
                I5.c cVar3 = (I5.c) message.obj;
                byte[] byteArray2 = message.getData().getByteArray("notify_value");
                if (cVar3 != null) {
                    String str = (String) cVar3.c;
                    if (byteArray2 == null || byteArray2.length == 0) {
                        return;
                    }
                    cVar3.f2666f.invoke(cVar3.f2667g, cVar3.f2668h, byteArray2, str);
                    return;
                }
                return;
            default:
                switch (i3) {
                    case 33:
                        if (message.obj != null) {
                            throw new ClassCastException();
                        }
                        return;
                    case 34:
                        dVar.removeMessages(33);
                        if (message.obj != null) {
                            throw new ClassCastException();
                        }
                        message.getData().getInt("indicate_status");
                        return;
                    case 35:
                        if (message.obj != null) {
                            throw new ClassCastException();
                        }
                        message.getData().getByteArray("indicate_value");
                        return;
                    default:
                        return;
                }
        }
    }
}
