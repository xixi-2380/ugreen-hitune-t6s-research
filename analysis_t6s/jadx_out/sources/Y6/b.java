package Y6;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Handler;
import com.alibaba.fastjson.asm.Opcodes;
import com.realsil.sdk.dfu.exception.ConnectionException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.realsil.sdk.core.bluetooth.connection.le.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6291b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f6290a = i3;
        this.f6291b = obj;
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        switch (this.f6290a) {
            case 0:
                ((c) this.f6291b).b(bluetoothGattCharacteristic, bArr);
                break;
            case 1:
                g gVar = (g) this.f6291b;
                l lVarS0 = l.s0(bArr);
                if (lVarS0 == null) {
                    F6.b.k("notification data invalid");
                } else if (lVarS0.f6350b == 16) {
                    gVar.B0(lVarS0);
                }
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        switch (this.f6290a) {
            case 0:
                ((c) this.f6291b).c(bluetoothGattCharacteristic, bArr, i3);
                break;
            case 1:
                if (i3 == 0) {
                    ((g) this.f6291b).f5340p = bArr;
                } else {
                    ((g) this.f6291b).f5307D = i3 | 1024;
                    F6.b.k(String.format(Locale.US, "read Characteristic error:0x%04X", Integer.valueOf(((g) this.f6291b).f5307D)));
                }
                ((g) this.f6291b).H();
                break;
            default:
                p127j7.b bVar = (p127j7.b) this.f6291b;
                boolean z10 = bVar.f33480b;
                UUID uuid = bluetoothGattCharacteristic.getUuid();
                if (i3 != 0) {
                    F6.b.e(String.format("Characteristic read error:0x%04X ", Integer.valueOf(i3)), z10);
                    if (!m.f6357f.equals(uuid)) {
                        F6.b.j("ignore exception when read other info", z10);
                    } else if (bVar.f()) {
                        ConnectionException connectionException = new ConnectionException(5);
                        bVar.d();
                        int errType = connectionException.getErrType();
                        int errCode = connectionException.getErrCode();
                        F6.b.i(String.format("onError: 0x%04X", Integer.valueOf(errCode)));
                        p127j7.a aVar = new p127j7.a();
                        aVar.f33466a = errType;
                        aVar.f33467b = errCode;
                        Ba.b bVar2 = bVar.f33490o;
                        bVar2.sendMessage(bVar2.obtainMessage(2, aVar));
                    }
                } else if (m.f6357f.equals(uuid)) {
                    if (bVar.f33486i != 540) {
                        F6.b.j("ignore duplicate data", bVar.f33479a);
                    } else {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        bVar.c(byteBufferWrap.getShort(0) & 65535);
                    }
                }
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        switch (this.f6290a) {
            case 1:
                if (i3 == 0) {
                    ((g) this.f6291b).f5344t = false;
                    UUID uuid = ((g) this.f6291b).f6331b1;
                    if (uuid != null && uuid.equals(bluetoothGattCharacteristic.getUuid()) && ((g) this.f6291b).f6327n0) {
                        g gVar = (g) this.f6291b;
                        byte[] value = bluetoothGattCharacteristic.getValue();
                        if (value == null) {
                            F6.b.l("value is null, exception", gVar.f5328a);
                        } else {
                            gVar.u().a(value.length);
                            gVar.G();
                        }
                    }
                } else if (i3 == 257 || i3 == 143) {
                    UUID uuid2 = ((g) this.f6291b).f6331b1;
                    if (uuid2 != null && uuid2.equals(bluetoothGattCharacteristic.getUuid())) {
                        if (i3 == 143) {
                            ((g) this.f6291b).f5344t = false;
                            if (((g) this.f6291b).f6327n0) {
                                g gVar2 = (g) this.f6291b;
                                byte[] value2 = bluetoothGattCharacteristic.getValue();
                                if (value2 == null) {
                                    F6.b.l("value is null, exception", gVar2.f5328a);
                                } else {
                                    gVar2.u().a(value2.length);
                                    gVar2.G();
                                }
                            }
                        } else {
                            ((g) this.f6291b).f5344t = true;
                            if (((g) this.f6291b).f5328a) {
                                F6.b.d("write image packet error, status=" + i3 + ", please retry.");
                            }
                        }
                    }
                } else {
                    ((g) this.f6291b).f5307D = i3 | 1024;
                    F6.b.k(String.format("Characteristic write error: 0x%04X", Integer.valueOf(((g) this.f6291b).f5307D)));
                }
                ((g) this.f6291b).x();
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public final void d(BluetoothGatt bluetoothGatt, int i3, int i10) {
        switch (this.f6290a) {
            case 0:
                c cVar = (c) this.f6291b;
                if (i3 == 0 && i10 == 0 && (cVar.f6292A & 256) == 256) {
                    cVar.h(2);
                    cVar.l();
                    break;
                }
                break;
            case 1:
                if (i3 != 0) {
                    if (i10 == 0) {
                        ((g) this.f6291b).K(0);
                    }
                    ((g) this.f6291b).f5307D = i3 | 2048;
                } else if (i10 == 2) {
                    g gVar = (g) this.f6291b;
                    if (gVar.f5334h) {
                        F6.b.k("task already aborted, ignore");
                    } else if (gVar.f5337m == 256) {
                        O6.a aVar = gVar.t().f6685E;
                        if (aVar != null ? aVar.f3891a : false) {
                            p254u6.a.b(bluetoothGatt);
                        }
                        g gVar2 = (g) this.f6291b;
                        gVar2.f6341y1 = true;
                        gVar2.K(513);
                        Handler handler = gVar2.f6328o0;
                        if (handler == null) {
                            gVar2.g0();
                        } else {
                            Locale locale = Locale.US;
                            F6.b.i("delay to discover service for :1600 ms ");
                            handler.postDelayed(gVar2.f6329p0, 1600L);
                        }
                    }
                } else if (i10 == 0) {
                    if (((g) this.f6291b).f5346v == 521) {
                        ((g) this.f6291b).f5307D = i3 | 2048;
                        g gVar3 = (g) this.f6291b;
                        if (gVar3.f5328a) {
                            F6.b.d(String.format("disconnect in OTA process, mErrorState: 0x%04X", Integer.valueOf(gVar3.f5307D)));
                        }
                        ((g) this.f6291b).x();
                    }
                    ((g) this.f6291b).K(0);
                }
                ((g) this.f6291b).D();
                break;
            default:
                p127j7.b bVar = (p127j7.b) this.f6291b;
                if (i3 != 0) {
                    j();
                } else if (i10 == 2) {
                    bVar.f33469A = bVar.f33499z.f(bVar.f33496u);
                    bVar.f33474F = false;
                    if (bluetoothGatt == null) {
                        j();
                    } else {
                        bVar.g();
                    }
                } else if (i10 == 0) {
                    bVar.d();
                    j();
                }
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void e(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        switch (this.f6290a) {
            case 0:
                try {
                    F6.b.j("onDescriptorWrite: " + i3, ((c) this.f6291b).c);
                    synchronized (((c) this.f6291b).f6314y) {
                        c cVar = (c) this.f6291b;
                        cVar.f6315z = true;
                        cVar.f6314y.notifyAll();
                        break;
                    }
                    return;
                } catch (Exception e10) {
                    F6.b.k(e10.toString());
                    return;
                }
            case 1:
                if (i3 != 0) {
                    ((g) this.f6291b).f5307D = i3 | 1024;
                } else if (m.f6354b.equals(bluetoothGattDescriptor.getUuid())) {
                    ((g) this.f6291b).k0 = true;
                }
                ((g) this.f6291b).s();
                return;
            default:
                return;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void f(int i3, int i10) {
        switch (this.f6290a) {
            case 1:
                if (i10 == 0) {
                    if (((g) this.f6291b).t().f6714q) {
                        ((g) this.f6291b).f5314K = i3 + (-3) > 16 ? 16 * (i3 / 16) : 16;
                    }
                    ((g) this.f6291b).e0(i3);
                }
                ((g) this.f6291b).f6326m0 = true;
                ((g) this.f6291b).s();
                break;
            case 2:
                ((p127j7.b) this.f6291b).f33475G = true;
                p127j7.b bVar = (p127j7.b) this.f6291b;
                if (bVar.f33486i == (bVar.f33485h | Opcodes.ARETURN)) {
                    bVar.g();
                }
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void h(int i3, int i10, int i11) {
        switch (this.f6290a) {
            case 1:
                g gVar = (g) this.f6291b;
                F6.b.j(String.format("onPhyUpdate: mConnectionState=0x%04X", Integer.valueOf(gVar.f5337m)), gVar.f5329b);
                break;
        }
    }

    @Override // com.realsil.sdk.core.bluetooth.connection.le.a
    public void i(BluetoothGatt bluetoothGatt, int i3) {
        BluetoothGattService service;
        BluetoothGattService service2;
        switch (this.f6290a) {
            case 1:
                g gVar = (g) this.f6291b;
                if (!gVar.f5334h) {
                    if (i3 == 0) {
                        if (bluetoothGatt.getServices().isEmpty()) {
                            g gVar2 = (g) this.f6291b;
                            if (gVar2.f6341y1) {
                                F6.b.j("service list is empty, auto retry", gVar2.f5328a);
                                g gVar3 = (g) this.f6291b;
                                gVar3.f6341y1 = false;
                                gVar3.K(513);
                                Handler handler = gVar3.f6328o0;
                                if (handler == null) {
                                    gVar3.g0();
                                } else {
                                    Locale locale = Locale.US;
                                    F6.b.i("delay to discover service for :1600 ms ");
                                    handler.postDelayed(gVar3.f6329p0, 1600L);
                                }
                            }
                        }
                        if (((g) this.f6291b).f5329b) {
                            F6.b.i(p058e3.a.i(bluetoothGatt));
                        }
                        ((g) this.f6291b).n0();
                        ((g) this.f6291b).G0(bluetoothGatt);
                        g gVar4 = (g) this.f6291b;
                        BluetoothGattService service3 = bluetoothGatt.getService(gVar4.f6340v0);
                        gVar4.f6333k1 = service3;
                        if (service3 == null) {
                            F6.b.k("DFU_SERVICE not found:" + gVar4.f6340v0);
                        } else {
                            BluetoothGattCharacteristic characteristic = service3.getCharacteristic(gVar4.f6332i1);
                            gVar4.f6334p1 = characteristic;
                            if (characteristic == null) {
                                F6.b.e("not found DFU_CONTROL_POINT_UUID: " + gVar4.f6332i1.toString(), gVar4.f5328a);
                            } else {
                                characteristic.setWriteType(2);
                                BluetoothGattCharacteristic characteristic2 = gVar4.f6333k1.getCharacteristic(gVar4.f6331b1);
                                gVar4.v1 = characteristic2;
                                if (characteristic2 == null) {
                                    F6.b.k("not found DFU_DATA_UUID: " + gVar4.f6331b1.toString());
                                } else {
                                    characteristic2.setWriteType(1);
                                }
                            }
                        }
                        g gVar5 = (g) this.f6291b;
                        UUID uuid = i.f6344a;
                        BluetoothGattService service4 = bluetoothGatt.getService(uuid);
                        if (service4 != null) {
                            UUID uuid2 = i.f6345b;
                            if (service4.getCharacteristic(uuid2) == null) {
                                F6.b.e("DIS_PNP_ID_CHARACTERISTIC not found:" + uuid2, gVar5.f5329b);
                            }
                        } else if (gVar5.f5328a) {
                            F6.b.d("DEVICE_INFORMATION_SERVICE not found:" + uuid);
                        }
                        g gVar6 = (g) this.f6291b;
                        try {
                            synchronized (gVar6.f5336l) {
                                try {
                                    gVar6.K(515);
                                    gVar6.k = true;
                                    if (gVar6.f5329b) {
                                        F6.b.i("isConnectedCallbackCome=" + gVar6.k);
                                    }
                                    gVar6.f5336l.notifyAll();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (Exception e10) {
                            F6.b.k(e10.toString());
                        }
                    } else {
                        gVar.f5307D = i3 | 2048;
                        ((g) this.f6291b).D();
                    }
                    ((g) this.f6291b).f6341y1 = false;
                } else {
                    F6.b.k("task already aborted, ignore");
                }
                break;
            case 2:
                p127j7.b bVar = (p127j7.b) this.f6291b;
                if (bVar.f33486i != 1025) {
                    if (i3 == 0) {
                        BluetoothGatt bluetoothGatt2 = bVar.f33469A;
                        if (bVar.f33480b) {
                            F6.b.i(p058e3.a.i(bluetoothGatt2));
                        }
                        p095h3.c cVar = bVar.f33481d;
                        if (cVar != null) {
                            service = bluetoothGatt2.getService(cVar.i().f3893d.getUuid());
                            service2 = bluetoothGatt2.getService(bVar.f33481d.i().f3894e.getUuid());
                        } else {
                            service = bluetoothGatt2.getService(m.f6353a);
                            service2 = bluetoothGatt2.getService(h.f6342a);
                        }
                        bVar.f33471C = service;
                        bVar.f33472D = service2;
                        if (service != null) {
                            bVar.f33473E = service.getCharacteristic(m.f6357f);
                        }
                        if (bVar.f33471C == null && bVar.f33472D == null) {
                            bVar.f33474F = false;
                            F6.b.e("not support OTA feature", bVar.f33479a);
                        } else {
                            bVar.f33474F = true;
                        }
                    }
                    if (bVar.f33486i == (bVar.f33485h | 25)) {
                        bVar.g();
                    }
                } else {
                    F6.b.d("ignore, when it is ota processing");
                }
                break;
        }
    }

    public void j() {
        p127j7.b bVar = (p127j7.b) this.f6291b;
        bVar.f33474F = false;
        if (bVar.f()) {
            bVar.g();
        } else {
            bVar.h(4097);
        }
    }
}
