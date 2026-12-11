package p006a7;

import F6.b;
import Y6.c;
import Y6.d;
import Y6.h;
import Y6.i;
import Y6.l;
import Y6.m;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.P;
import com.realsil.sdk.dfu.DfuException;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final /* synthetic */ int f7361D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Y6.a aVar, P p3, int i3) {
        super(aVar, p3);
        this.f7361D = i3;
    }

    @Override // Y6.c
    public void b(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        l lVarS0;
        switch (this.f7361D) {
            case 3:
                if (h.c.equals(bluetoothGattCharacteristic.getUuid()) && (lVarS0 = l.s0(bArr)) != null && lVarS0.f6350b == 16 && lVarS0.c == 13) {
                    g().d(lVarS0.f6352e);
                    l();
                    break;
                }
                break;
        }
    }

    @Override // Y6.c
    public final void c(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        switch (this.f7361D) {
            case 0:
                UUID uuid = bluetoothGattCharacteristic.getUuid();
                boolean z10 = this.f6296b;
                if (i3 != 0) {
                    b.l("Characteristic read error: " + i3, z10);
                    if (!m.f6356e.equals(uuid)) {
                        b.d("ignore exception when read other info");
                    } else {
                        h(2);
                        l();
                    }
                } else {
                    int length = bArr != null ? bArr.length : 0;
                    if (d.f6317b.equals(uuid)) {
                        d(bArr);
                        l();
                    } else if (i.f6345b.equals(uuid)) {
                        b.i("PNP_ID: " + g.d(bArr));
                        g().A(bArr);
                        l();
                    } else if (m.f6356e.equals(uuid)) {
                        b.j("update device info", this.c);
                        g().r(bArr);
                        l();
                    } else if (m.f6355d.equals(uuid)) {
                        g().m(bArr);
                        l();
                    } else if (e.f7363h.equals(uuid)) {
                        if (length > 0) {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                            if (length == 2) {
                                g().f6747F = byteBufferWrap.getShort(0) & 65535;
                            } else if (length >= 4) {
                                g().f6747F = byteBufferWrap.getInt(0) & 65535;
                            }
                        }
                        l();
                    } else if (e.f7364i.equals(uuid)) {
                        if (length > 0) {
                            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
                            byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                            if (length == 2) {
                                g().f6748G = byteBufferWrap2.getShort(0) & 65535;
                            } else if (length >= 4) {
                                g().f6748G = byteBufferWrap2.getInt(0);
                            }
                        }
                        l();
                    } else if (!e.j.equals(uuid)) {
                        int iE = p254u6.b.e(uuid);
                        if (iE >= 65504 && iE <= 65519) {
                            b.j("X0012:appendActiveImageVersionBytes", z10);
                            g().b(0, bArr);
                        }
                        l();
                    } else {
                        if (length > 0) {
                            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr);
                            byteBufferWrap3.order(ByteOrder.LITTLE_ENDIAN);
                            if (length == 1) {
                                g().f6749H = byteBufferWrap3.get(0);
                            } else if (length == 2) {
                                g().f6749H = byteBufferWrap3.getShort(0) & 65535;
                            }
                        }
                        l();
                    }
                }
                break;
            case 1:
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                if (i3 != 0) {
                    b.l("Characteristic read error: " + i3, this.f6295a);
                    if (!m.f6356e.equals(uuid2)) {
                        b.j("ignore exception when read other info", this.c);
                    } else {
                        h(2);
                        l();
                    }
                } else if (d.f6317b.equals(uuid2)) {
                    d(bArr);
                    l();
                } else if (i.f6345b.equals(uuid2)) {
                    b.i("PNP_ID: " + g.d(bArr));
                    g().A(bArr);
                    l();
                } else if (m.f6356e.equals(uuid2)) {
                    g().s(bArr);
                    l();
                } else if (!m.f6355d.equals(uuid2)) {
                    int iE2 = p254u6.b.e(uuid2);
                    if (iE2 >= 65504 && iE2 <= 65519) {
                        g().d(bArr);
                    } else if (iE2 >= 65524 && iE2 <= 65526) {
                        g().c(bArr);
                    }
                    l();
                } else {
                    g().m(bArr);
                    l();
                }
                break;
            case 2:
                UUID uuid3 = bluetoothGattCharacteristic.getUuid();
                if (i3 != 0) {
                    String str = "Characteristic read error: " + i3;
                    boolean z11 = this.f6295a;
                    b.l(str, z11);
                    if (!m.f6356e.equals(uuid3)) {
                        b.e("ignore exception when read other info", z11);
                    } else {
                        h(2);
                        l();
                    }
                } else if (d.f6317b.equals(uuid3)) {
                    d(bArr);
                    l();
                } else if (i.f6345b.equals(uuid3)) {
                    b.i("PNP_ID: " + g.d(bArr));
                    g().A(bArr);
                    l();
                } else if (m.f6356e.equals(uuid3)) {
                    g().t(bArr);
                    l();
                } else if (!m.f6355d.equals(uuid3)) {
                    int iE3 = p254u6.b.e(uuid3);
                    if (iE3 == 65504) {
                        g().d(bArr);
                    } else if (iE3 == 65524) {
                        g().c(bArr);
                    }
                    l();
                } else {
                    g().m(bArr);
                    l();
                }
                break;
            default:
                UUID uuid4 = bluetoothGattCharacteristic.getUuid();
                if (i3 != 0) {
                    b.l("Characteristic read error: " + i3, this.f6295a);
                    if (!m.f6356e.equals(uuid4)) {
                        b.d("ignore exception when read other info");
                    } else {
                        h(2);
                        l();
                    }
                } else if (d.f6317b.equals(uuid4)) {
                    d(bArr);
                    l();
                } else if (i.f6345b.equals(uuid4)) {
                    b.j("PNP_ID: " + g.d(bArr), this.c);
                    g().A(bArr);
                    l();
                } else if (m.f6356e.equals(uuid4)) {
                    g().p(bArr);
                    l();
                } else if (!m.f6355d.equals(uuid4)) {
                    int iE4 = p254u6.b.e(uuid4);
                    if (iE4 >= 65504 && iE4 <= 65519) {
                        g().d(bArr);
                    } else if (iE4 >= 65524 && iE4 <= 65526) {
                        g().c(bArr);
                    }
                    l();
                } else {
                    g().m(bArr);
                    l();
                }
                break;
        }
    }

    @Override // Y6.c
    public void i() {
        switch (this.f7361D) {
            case 0:
                super.i();
                BluetoothGattService bluetoothGattService = this.f6306o;
                ArrayList arrayList = this.f6310s;
                if (bluetoothGattService != null) {
                    D0.c.w(16, arrayList);
                }
                if (this.j != null) {
                    D0.c.w(0, arrayList);
                }
                break;
            default:
                super.i();
                break;
        }
    }

    @Override // Y6.c
    public final boolean j() {
        boolean z10;
        BluetoothGattService bluetoothGattService;
        BluetoothGattService bluetoothGattService2;
        boolean z11;
        switch (this.f7361D) {
            case 0:
                if (!super.j()) {
                    return false;
                }
                for (int i3 = 65504; i3 <= 65519; i3++) {
                    UUID uuidB = p254u6.b.b(i3);
                    BluetoothGattCharacteristic characteristic = this.f6302i.getCharacteristic(uuidB);
                    boolean z12 = this.c;
                    if (characteristic == null) {
                        b.j("not found image version characteristic:" + uuidB.toString(), z12);
                        return true;
                    }
                    b.j("find image version characteristic: " + uuidB.toString(), z12);
                    this.f6304m.add(characteristic);
                }
                return true;
            case 1:
                if (!super.j()) {
                    return false;
                }
                int i10 = 65504;
                while (true) {
                    z10 = this.c;
                    bluetoothGattService = this.f6302i;
                    if (i10 <= 65519) {
                        UUID uuidB2 = p254u6.b.b(i10);
                        BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(uuidB2);
                        if (characteristic2 == null) {
                            b.e("not found image version characteristic:" + uuidB2.toString(), z10);
                        } else {
                            this.f6304m.add(characteristic2);
                            i10++;
                        }
                    }
                }
                for (int i11 = 65524; i11 <= 65526; i11++) {
                    UUID uuidB3 = p254u6.b.b(i11);
                    BluetoothGattCharacteristic characteristic3 = bluetoothGattService.getCharacteristic(uuidB3);
                    if (characteristic3 == null) {
                        b.j("not found image session size characteristic:" + uuidB3.toString(), z10);
                        return true;
                    }
                    this.f6308q.add(characteristic3);
                }
                return true;
            case 2:
                if (!super.j()) {
                    return false;
                }
                UUID uuidB4 = p254u6.b.b(65504);
                BluetoothGattService bluetoothGattService3 = this.f6302i;
                BluetoothGattCharacteristic characteristic4 = bluetoothGattService3.getCharacteristic(uuidB4);
                boolean z13 = this.c;
                if (characteristic4 == null) {
                    b.e("not found image version characteristic:65504", z13);
                } else {
                    b.e("find image version characteristic: " + characteristic4.getUuid(), z13);
                    this.f6304m.add(characteristic4);
                }
                BluetoothGattCharacteristic characteristic5 = bluetoothGattService3.getCharacteristic(p254u6.b.b(65524));
                if (characteristic5 == null) {
                    b.j("not found image session size characteristic:65524", z13);
                } else {
                    b.j("find image session size characteristic: " + characteristic5.getUuid(), z13);
                    this.f6308q.add(characteristic5);
                }
                return true;
            default:
                if (!super.j()) {
                    return false;
                }
                int i12 = 65504;
                while (true) {
                    bluetoothGattService2 = this.f6302i;
                    z11 = this.c;
                    if (i12 <= 65519) {
                        UUID uuidB5 = p254u6.b.b(i12);
                        BluetoothGattCharacteristic characteristic6 = bluetoothGattService2.getCharacteristic(uuidB5);
                        if (characteristic6 == null) {
                            b.j("not found image version characteristic:" + uuidB5.toString(), z11);
                        } else {
                            b.j("find image version characteristic: " + uuidB5.toString(), z11);
                            this.f6304m.add(characteristic6);
                            i12++;
                        }
                    }
                }
                for (int i13 = 65524; i13 <= 65526; i13++) {
                    UUID uuidB6 = p254u6.b.b(i13);
                    BluetoothGattCharacteristic characteristic7 = bluetoothGattService2.getCharacteristic(uuidB6);
                    if (characteristic7 == null) {
                        b.e("not found image session size characteristic:" + uuidB6.toString(), this.f6295a);
                        return true;
                    }
                    b.e("find image session size characteristic: " + uuidB6.toString(), z11);
                    this.f6305n.add(characteristic7);
                }
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0339  */
    /* JADX WARN: Code duplicated, block: B:97:0x0322  */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0339, please report this as an issue */
    @Override // Y6.c
    public final void k() {
        ArrayList arrayList;
        int i3 = this.f7361D;
        int i10 = 65504;
        boolean z10 = this.c;
        ArrayList<BluetoothGattCharacteristic> arrayList2 = this.f6304m;
        ArrayList<BluetoothGattCharacteristic> arrayList3 = this.f6308q;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6301h;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.f6300g;
        switch (i3) {
            case 0:
                h(257);
                boolean z11 = this.f6296b;
                if (bluetoothGattCharacteristic2 != null) {
                    h(258);
                    AbstractC1141j.B("read battery level :", f(bluetoothGattCharacteristic2), z11);
                }
                if (bluetoothGattCharacteristic != null) {
                    h(259);
                    AbstractC1141j.B("read PnP_ID :", f(bluetoothGattCharacteristic), z11);
                }
                if (this.k != null) {
                    h(260);
                    boolean zF = f(this.k);
                    AbstractC1141j.B("read device info :", zF, z11);
                    if (!zF) {
                        arrayList3.clear();
                        arrayList2.clear();
                        h(2);
                    }
                }
                if (this.f6303l != null) {
                    h(261);
                    AbstractC1141j.B("read device mac :", f(this.f6303l), z11);
                }
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic3 : arrayList2) {
                    int iE = p254u6.b.e(bluetoothGattCharacteristic3.getUuid());
                    b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE)), z10);
                    if (iE >= 65504 && iE <= 65519) {
                        h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                        b.e("X0012: read image version :" + f(bluetoothGattCharacteristic3), z11);
                    }
                }
                if (z10) {
                    b.d("readDeviceInfo complete: " + g().toString());
                }
                arrayList3.clear();
                arrayList2.clear();
                h(1);
                break;
            case 1:
                h(257);
                if (bluetoothGattCharacteristic2 != null) {
                    h(258);
                    AbstractC1141j.B("read battery level :", f(bluetoothGattCharacteristic2), z10);
                }
                if (bluetoothGattCharacteristic != null) {
                    h(259);
                    AbstractC1141j.B("read PnP_ID :", f(bluetoothGattCharacteristic), z10);
                }
                if (this.k != null) {
                    h(260);
                    boolean zF2 = f(this.k);
                    AbstractC1141j.B("read device info :", zF2, z10);
                    if (!zF2) {
                        arrayList3.clear();
                        arrayList2.clear();
                        h(2);
                    }
                }
                if (this.f6303l != null) {
                    h(261);
                    AbstractC1141j.B("read device mac :", f(this.f6303l), z10);
                }
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic4 : arrayList3) {
                    int iE2 = p254u6.b.e(bluetoothGattCharacteristic4.getUuid());
                    b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE2)), z10);
                    if (iE2 >= 65524 && iE2 <= 65526) {
                        h(DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES);
                        AbstractC1141j.B("read image section size :", f(bluetoothGattCharacteristic4), z10);
                    }
                }
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic5 : arrayList2) {
                    int iE3 = p254u6.b.e(bluetoothGattCharacteristic5.getUuid());
                    b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE3)), z10);
                    if (iE3 >= 65504 && iE3 <= 65519) {
                        h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                        AbstractC1141j.B("read image version :", f(bluetoothGattCharacteristic5), z10);
                    }
                }
                ArrayList arrayList4 = this.f6310s;
                arrayList4.clear();
                if (this.f6306o != null) {
                    D0.c.w(16, arrayList4);
                }
                if (g().f6784p && this.j != null) {
                    D0.c.w(0, arrayList4);
                }
                if (z10) {
                    b.d("readDeviceInfo complete: " + g().toString());
                }
                arrayList3.clear();
                arrayList2.clear();
                h(1);
                break;
            case 2:
                h(257);
                if (bluetoothGattCharacteristic2 != null) {
                    h(258);
                    AbstractC1141j.B("read battery level :", f(bluetoothGattCharacteristic2), z10);
                }
                if (bluetoothGattCharacteristic != null) {
                    h(259);
                    AbstractC1141j.B("read PnP_ID :", f(bluetoothGattCharacteristic), z10);
                }
                if (this.k != null) {
                    h(260);
                    boolean zF3 = f(this.k);
                    AbstractC1141j.B("read device info :", zF3, z10);
                    if (!zF3) {
                        arrayList3.clear();
                        arrayList2.clear();
                        h(2);
                    }
                }
                if (this.f6303l != null) {
                    h(261);
                    AbstractC1141j.B("read device mac :", f(this.f6303l), z10);
                }
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic6 : arrayList3) {
                    int iE4 = p254u6.b.e(bluetoothGattCharacteristic6.getUuid());
                    b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE4)), z10);
                    if (iE4 == 65524) {
                        h(DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES);
                        AbstractC1141j.B("read image section size :", f(bluetoothGattCharacteristic6), z10);
                    }
                }
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic7 : arrayList2) {
                    int iE5 = p254u6.b.e(bluetoothGattCharacteristic7.getUuid());
                    b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE5)), z10);
                    int i11 = i10;
                    if (iE5 == i11) {
                        h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                        AbstractC1141j.B("read image version :", f(bluetoothGattCharacteristic7), z10);
                        arrayList = this.f6310s;
                        arrayList.clear();
                        if (this.f6306o != null) {
                            D0.c.w(16, arrayList);
                        }
                        if (g().f6784p && this.j != null) {
                            D0.c.w(0, arrayList);
                        }
                        if (z10) {
                            b.d("readDeviceInfo complete: " + g().toString());
                        }
                        arrayList3.clear();
                        arrayList2.clear();
                        h(1);
                    } else {
                        i10 = i11;
                    }
                    break;
                }
                arrayList = this.f6310s;
                arrayList.clear();
                if (this.f6306o != null) {
                    D0.c.w(16, arrayList);
                }
                if (g().f6784p) {
                    D0.c.w(0, arrayList);
                }
                if (z10) {
                    b.d("readDeviceInfo complete: " + g().toString());
                }
                arrayList3.clear();
                arrayList2.clear();
                h(1);
                break;
            default:
                h(257);
                if (bluetoothGattCharacteristic2 != null) {
                    h(258);
                    AbstractC1141j.B("read battery level :", f(bluetoothGattCharacteristic2), z10);
                }
                if (bluetoothGattCharacteristic != null) {
                    h(259);
                    AbstractC1141j.B("read PnP_ID :", f(bluetoothGattCharacteristic), z10);
                }
                if (this.k != null) {
                    h(260);
                    boolean zF4 = f(this.k);
                    AbstractC1141j.B("read device info :", zF4, z10);
                    if (!zF4) {
                        arrayList3.clear();
                        arrayList2.clear();
                        h(2);
                    }
                }
                if (this.f6303l != null) {
                    h(261);
                    AbstractC1141j.B("read device mac :", f(this.f6303l), z10);
                }
                int i12 = g().f6777g;
                b.j("specVersion=" + i12, z10);
                BluetoothGattService bluetoothGattService = this.f6302i;
                if (i12 < 4) {
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic8 : arrayList2) {
                        b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(p254u6.b.e(bluetoothGattCharacteristic8.getUuid()))), z10);
                        h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                        boolean zF5 = f(bluetoothGattCharacteristic8);
                        b.j("read image version from " + bluetoothGattCharacteristic8.getUuid() + ", ret=" + zF5, z10);
                    }
                } else {
                    if (bluetoothGattService != null) {
                        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(p254u6.b.b(65504));
                        h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                        boolean zF6 = f(characteristic);
                        b.j("read image version from " + characteristic.getUuid() + ", ret=" + zF6, z10);
                    }
                    BluetoothGatt bluetoothGatt = this.f6299f;
                    if (bluetoothGatt == null) {
                        b.k("mBtGatt is null maybe disconnected just now");
                    } else {
                        BluetoothGattCharacteristic bluetoothGattCharacteristic9 = this.f6307p;
                        if (bluetoothGattCharacteristic9 != null) {
                            if (e(bluetoothGatt, bluetoothGattCharacteristic9)) {
                                this.f6293B = false;
                                h(DfuException.ERROR_BATTERY_LEVEL_LOW);
                                b.j(String.format("attempt to read inactive device info, backInd=0x%02X", (byte) 1), z10);
                                if (p254u6.a.c(bluetoothGatt, this.f6307p, new byte[]{13, 1})) {
                                    m();
                                } else {
                                    b.k("read inactive device info failed");
                                }
                            } else {
                                b.l("setCharacteristicNotification failed", this.f6296b);
                            }
                        }
                    }
                }
                if (i12 < 4) {
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic10 : this.f6305n) {
                        b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(p254u6.b.e(bluetoothGattCharacteristic10.getUuid()))), z10);
                        h(DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES);
                        boolean zF7 = f(bluetoothGattCharacteristic10);
                        b.j("read section size from " + bluetoothGattCharacteristic10.getUuid() + ", ret=" + zF7, z10);
                    }
                } else if (bluetoothGattService != null) {
                    BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(p254u6.b.b(65524));
                    h(DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES);
                    boolean zF8 = f(characteristic2);
                    b.j("read section size from " + characteristic2.getUuid() + ", ret=" + zF8, z10);
                }
                ArrayList arrayList5 = this.f6310s;
                arrayList5.clear();
                if (this.f6306o != null) {
                    if (g().f6785q) {
                        D0.c.w(21, arrayList5);
                    } else {
                        D0.c.w(16, arrayList5);
                    }
                    if (g().f6742A) {
                        D0.c.w(24, arrayList5);
                    }
                    if (g().f6792z) {
                        D0.c.w(23, arrayList5);
                    }
                }
                if (g().f6784p && this.j != null) {
                    arrayList5.add(new Z6.l(0));
                    if (g().f6792z) {
                        D0.c.w(22, arrayList5);
                    }
                }
                if (z10) {
                    b.d("readDeviceInfo complete: " + g().toString());
                }
                arrayList3.clear();
                arrayList2.clear();
                h(1);
                break;
        }
    }
}
