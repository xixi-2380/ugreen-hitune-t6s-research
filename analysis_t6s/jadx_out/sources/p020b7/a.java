package p020b7;

import F6.b;
import Y6.c;
import Y6.d;
import Y6.h;
import Y6.i;
import Y6.l;
import Y6.m;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.google.android.exoplayer2.AbstractC1141j;
import com.realsil.sdk.dfu.DfuException;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.UUID;
import p061e7.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public BluetoothGattCharacteristic f13898D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public BluetoothGattCharacteristic f13899E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public BluetoothGattCharacteristic f13900F;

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
        if (!e.j.equals(uuid)) {
            int iE = p254u6.b.e(uuid);
            if (iE >= 65504 && iE <= 65519) {
                g().b(0, bArr);
            }
            l();
            return;
        }
        ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr);
        byteBufferWrap3.order(ByteOrder.LITTLE_ENDIAN);
        if (length == 1) {
            g().f6749H = byteBufferWrap3.get(0);
        } else if (length == 2) {
            g().f6749H = byteBufferWrap3.getShort(0) & 65535;
        }
        l();
    }

    @Override // Y6.c
    public final void i() {
        super.i();
        BluetoothGattService bluetoothGattService = this.f6306o;
        ArrayList arrayList = this.f6310s;
        if (bluetoothGattService != null) {
            D0.c.w(16, arrayList);
        }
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
        this.f13899E = characteristic;
        boolean z10 = this.f6296b;
        boolean z11 = this.c;
        if (characteristic == null) {
            if (z10) {
                b.d("OTA_READ_PATCH_CHARACTERISTIC_UUID not found");
            }
        } else if (z11) {
            b.i("find OTA_READ_PATCH_CHARACTERISTIC_UUID = " + uuid);
        }
        UUID uuid2 = e.f30257i;
        BluetoothGattCharacteristic characteristic2 = bluetoothGattService.getCharacteristic(uuid2);
        this.f13898D = characteristic2;
        if (characteristic2 == null) {
            if (z10) {
                b.d("OTA_APP_VERSION_CHARACTERISTIC_UUID not found");
            }
        } else if (z11) {
            b.i("find OTA_APP_VERSION_CHARACTERISTIC_UUID = " + uuid2);
        }
        UUID uuid3 = e.j;
        BluetoothGattCharacteristic characteristic3 = bluetoothGattService.getCharacteristic(uuid3);
        this.f13900F = characteristic3;
        if (characteristic3 == null) {
            b.e("OTA_READ_PATCH_EXTENSION_CHARACTERISTIC_UUID not found", z10);
        } else if (z11) {
            b.i("find OTA_READ_PATCH_EXTENSION_CHARACTERISTIC_UUID = " + uuid3);
        }
        for (int i3 = 65504; i3 <= 65519; i3++) {
            UUID uuidB = p254u6.b.b(i3);
            BluetoothGattCharacteristic characteristic4 = bluetoothGattService.getCharacteristic(uuidB);
            if (characteristic4 == null) {
                b.e("not found image version characteristic:" + uuidB.toString(), z11);
                return true;
            }
            b.e("find image version characteristic: " + uuidB.toString(), z11);
            this.f6304m.add(characteristic4);
        }
        return true;
    }

    @Override // Y6.c
    public final void k() {
        h(257);
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6300g;
        boolean z10 = this.c;
        if (bluetoothGattCharacteristic != null) {
            h(258);
            AbstractC1141j.B("read battery level :", f(this.f6300g), z10);
        }
        if (this.f6301h != null) {
            h(259);
            AbstractC1141j.B("read PnP_ID :", f(this.f6301h), z10);
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.k;
        ArrayList arrayList = this.f6308q;
        ArrayList<BluetoothGattCharacteristic> arrayList2 = this.f6304m;
        if (bluetoothGattCharacteristic2 != null) {
            h(260);
            boolean zF = f(this.k);
            AbstractC1141j.B("read device info :", zF, z10);
            if (!zF) {
                arrayList.clear();
                arrayList2.clear();
                h(2);
                return;
            }
        }
        if (this.f6303l != null) {
            h(261);
            AbstractC1141j.B("read device mac :", f(this.f6303l), z10);
        }
        if (g().f6777g == 0) {
            if (this.f13898D != null) {
                h(262);
                AbstractC1141j.B("read app version :", f(this.f13898D), z10);
            }
            if (this.f13899E != null) {
                h(263);
                AbstractC1141j.B("attempt to read patch version :", f(this.f13899E), z10);
            }
            if (this.f13900F != null) {
                h(264);
                AbstractC1141j.B("attempt to read patch extension version :", f(this.f13900F), z10);
            }
        }
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic3 : arrayList2) {
            int iE = p254u6.b.e(bluetoothGattCharacteristic3.getUuid());
            b.j(String.format("uuidShortValue=0x%4x", Integer.valueOf(iE)), this.f6295a);
            if (iE >= 65504 && iE <= 65519 && g().f6777g != 0) {
                h(DfuException.ERROR_WRITE_CHARAC_ERROR);
                AbstractC1141j.B("read image version :", f(bluetoothGattCharacteristic3), z10);
            }
        }
        if (z10) {
            b.i("readDeviceInfo complete: " + g().toString());
        }
        arrayList.clear();
        arrayList2.clear();
        h(1);
    }
}
