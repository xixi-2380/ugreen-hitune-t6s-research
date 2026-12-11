package p061e7;

import F6.b;
import Y6.c;
import Y6.d;
import Y6.h;
import Y6.i;
import Y6.l;
import Y6.m;
import Z6.k;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.dfu.DfuException;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public BluetoothGattCharacteristic f30250D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public BluetoothGattCharacteristic f30251E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public BluetoothGattCharacteristic f30252F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f30253G;

    @Override // Y6.c
    public final void b(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        bluetoothGattCharacteristic.getUuid();
        if (h.c.equals(bluetoothGattCharacteristic.getUuid())) {
            l lVarS0 = l.s0(bArr);
            if (lVarS0 == null) {
                b.k("notification data invalid");
                return;
            }
            if (this.c) {
                b.i(lVarS0.toString());
            }
            if (lVarS0.f6350b == 16 && lVarS0.c == 13) {
                if (lVarS0.f6352e[0] == 1) {
                    g().o(3, bArr);
                } else {
                    b.k("Get temp dev info failed");
                }
                l();
            }
        }
    }

    @Override // Y6.c
    public final void c(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        UUID uuid = bluetoothGattCharacteristic.getUuid();
        if (i3 != 0) {
            b.l("Characteristic read error: " + i3, this.f6295a);
            if (!m.f6356e.equals(uuid)) {
                b.d("ignore exception when read other info");
                return;
            } else {
                h(2);
                l();
                return;
            }
        }
        int length = bArr != null ? bArr.length : 0;
        if (d.f6317b.equals(uuid)) {
            d(bArr);
            l();
            return;
        }
        if (i.f6345b.equals(uuid)) {
            b.i("PNP_ID: " + g.d(bArr));
            g().A(bArr);
            l();
            return;
        }
        if (m.f6356e.equals(uuid)) {
            g().o(0, bArr);
            l();
            return;
        }
        if (m.f6355d.equals(uuid)) {
            g().m(bArr);
            l();
            return;
        }
        if (e.f30256h.equals(uuid)) {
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
            return;
        }
        if (e.f30257i.equals(uuid)) {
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
            return;
        }
        if (e.j.equals(uuid)) {
            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr);
            byteBufferWrap3.order(ByteOrder.LITTLE_ENDIAN);
            if (length == 1) {
                g().f6749H = byteBufferWrap3.get(0);
            } else if (length == 2) {
                g().f6749H = byteBufferWrap3.getShort(0) & 65535;
            }
            l();
            return;
        }
        int iE = p254u6.b.e(uuid);
        if (iE >= 65504 && iE <= 65519) {
            g().b(0, bArr);
        } else if (iE >= 65472 && iE <= 65487) {
            k kVarG = g();
            if (kVarG.f6764X == null) {
                kVarG.f6764X = new ArrayList();
            }
            ArrayList arrayList = kVarG.f6764X;
            Z6.d dVar = new Z6.d();
            dVar.f6674a = iE;
            dVar.f6675b = bArr;
            arrayList.add(dVar);
        }
        l();
    }

    @Override // Y6.c
    public final void i() {
        super.i();
        ArrayList arrayList = this.f6310s;
        BluetoothGattService bluetoothGattService = this.f6306o;
        if (bluetoothGattService == null) {
            if (this.j != null) {
                D0.c.w(0, arrayList);
                return;
            }
            return;
        }
        if (this.f30253G) {
            D0.c.w(18, arrayList);
            return;
        }
        UUID uuid = d.f30255d;
        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(uuid);
        boolean z10 = this.c;
        if (characteristic != null) {
            b.e("find DFU_EXTEND_FLASH_CHARACTERISTIC = " + uuid, z10);
            arrayList.add(new Z6.l(17));
            return;
        }
        b.e("DFU_EXTEND_FLASH_CHARACTERISTIC not found", z10);
        arrayList.add(new Z6.l(16));
        if (this.j != null) {
            D0.c.w(0, arrayList);
        }
    }

    @Override // Y6.c
    public final boolean j() {
        if (!super.j()) {
            return false;
        }
        UUID uuid = e.f30256h;
        BluetoothGattService bluetoothGattService = this.f6302i;
        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(uuid);
        this.f30251E = characteristic;
        boolean z10 = this.c;
        boolean z11 = this.f6296b;
        if (characteristic == null) {
            if (z11) {
                b.d("OTA_READ_PATCH_CHARACTERISTIC_UUID not found");
            }
        } else if (z10) {
            b.i("find OTA_READ_PATCH_CHARACTERISTIC_UUID = " + uuid);
        }
        UUID uuid2 = e.f30257i;
        BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(uuid2);
        this.f30250D = characteristic2;
        if (characteristic2 == null) {
            if (z11) {
                b.d("OTA_APP_VERSION_CHARACTERISTIC_UUID not found");
            }
        } else if (z10) {
            b.i("find OTA_APP_VERSION_CHARACTERISTIC_UUID = " + uuid2);
        }
        UUID uuid3 = e.j;
        BluetoothGattCharacteristic characteristic3 = bluetoothGattService.getCharacteristic(uuid3);
        this.f30252F = characteristic3;
        if (characteristic3 == null) {
            if (z11) {
                b.d("OTA_READ_PATCH_EXTENSION_CHARACTERISTIC_UUID not found");
            }
        } else if (z10) {
            b.i("find OTA_READ_PATCH_EXTENSION_CHARACTERISTIC_UUID = " + uuid3);
        }
        for (int i3 = 65472; i3 <= 65487; i3++) {
            UUID uuidB = p254u6.b.b(i3);
            BluetoothGattCharacteristic characteristic4 = bluetoothGattService.getCharacteristic(uuidB);
            if (characteristic4 == null) {
                b.j("not found debug characteristic:" + uuidB.toString(), z10);
                break;
            }
            b.e("find debug characteristic: " + uuidB.toString(), z11);
            this.f6308q.add(characteristic4);
        }
        for (int i10 = 65504; i10 <= 65519; i10++) {
            UUID uuidB2 = p254u6.b.b(i10);
            BluetoothGattCharacteristic characteristic5 = bluetoothGattService.getCharacteristic(uuidB2);
            if (characteristic5 == null) {
                b.e("not found image version characteristic:" + uuidB2.toString(), z11);
                return true;
            }
            b.e("find image version characteristic: " + uuidB2.toString(), z10);
            this.f6304m.add(characteristic5);
        }
        return true;
    }

    @Override // Y6.c
    public final void k() {
        boolean z10;
        h(257);
        boolean z11 = this.c;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6300g;
        if (bluetoothGattCharacteristic != null) {
            h(258);
            AbstractC1141j.B("read battery level :", f(bluetoothGattCharacteristic), z11);
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.f6301h;
        if (bluetoothGattCharacteristic2 != null) {
            h(259);
            AbstractC1141j.B("read PnP_ID :", f(bluetoothGattCharacteristic2), z11);
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic3 = this.k;
        ArrayList<BluetoothGattCharacteristic> arrayList = this.f6304m;
        ArrayList arrayList2 = this.f6308q;
        if (bluetoothGattCharacteristic3 != null) {
            h(260);
            boolean zF = f(this.k);
            AbstractC1141j.B("read device info :", zF, z11);
            if (!zF) {
                arrayList2.clear();
                arrayList.clear();
                h(2);
                return;
            }
        }
        if (this.f6303l != null) {
            h(261);
            AbstractC1141j.B("read device mac :", f(this.f6303l), z11);
        }
        if (g().f6777g == 0) {
            if (this.f30250D != null) {
                h(262);
                AbstractC1141j.B("read app version :", f(this.f30250D), z11);
            }
            if (this.f30251E != null) {
                h(263);
                AbstractC1141j.B("attempt to read patch version :", f(this.f30251E), z11);
            }
            if (this.f30252F != null) {
                h(264);
                AbstractC1141j.B("attempt to read patch extension version :", f(this.f30252F), z11);
            }
        }
        if (this.f30253G) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic4 = this.f6307p;
            if (bluetoothGattCharacteristic4 == null) {
                b.e("mDfuControlPointCharacteristic is null", z11);
            } else {
                BluetoothGatt bluetoothGatt = this.f6299f;
                if (bluetoothGatt == null) {
                    b.k("mBtGatt is null maybe disconnected just now");
                } else if (e(bluetoothGatt, bluetoothGattCharacteristic4)) {
                    this.f6293B = false;
                    h(265);
                    b.i("attempt to read temp device info ....: ");
                    if (p254u6.a.c(bluetoothGatt, this.f6307p, new byte[]{13})) {
                        m();
                    }
                } else {
                    b.e("readTempDeviceInfo failed", z11);
                }
            }
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z10 = this.f6295a;
            if (!zHasNext) {
                break;
            }
            BluetoothGattCharacteristic bluetoothGattCharacteristic5 = (BluetoothGattCharacteristic) it.next();
            int iE = p254u6.b.e(bluetoothGattCharacteristic5.getUuid());
            b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE)), z10);
            if (iE >= 65472 && iE <= 65487) {
                h(DfuException.ERROR_WRITE_CHARAC_NOTIFY_ERROR);
                b.e("read debug info :" + f(bluetoothGattCharacteristic5), z11);
            }
        }
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic6 : arrayList) {
            int iE2 = p254u6.b.e(bluetoothGattCharacteristic6.getUuid());
            b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE2)), z10);
            if (iE2 >= 65504 && iE2 <= 65519 && g().f6777g != 0) {
                h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                AbstractC1141j.B("read image version :", f(bluetoothGattCharacteristic6), z11);
            }
        }
        if (z11) {
            b.d("readDeviceInfo complete: " + g().toString());
        }
        arrayList2.clear();
        arrayList.clear();
        h(1);
    }
}
