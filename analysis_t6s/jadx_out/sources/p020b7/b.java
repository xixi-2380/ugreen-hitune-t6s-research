package p020b7;

import P6.a;
import Y6.g;
import Y6.l;
import Z6.k;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import p061e7.c;
import p167n.B;
import p270w6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends g {

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public final /* synthetic */ int f13901G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public BluetoothGattCharacteristic f13902H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public BluetoothGattCharacteristic f13903I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public BluetoothGattCharacteristic f13904J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public ArrayList f13905K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Context context, Z6.g gVar, Y y6, int i3) {
        super(context, gVar, y6);
        this.f13901G1 = i3;
    }

    @Override // Y6.g
    public final synchronized void B0(l lVar) {
        int i3 = this.f13901G1;
        synchronized (this) {
            switch (i3) {
                case 0:
                    try {
                        int i10 = lVar.c;
                        if (i10 == 7) {
                            y0(lVar);
                            return;
                        }
                        if (i10 == 8) {
                            M(lVar.f6351d >= 1 ? lVar.f6352e[0] : (byte) 0);
                            return;
                        }
                        synchronized (this.f5315L) {
                            this.f6324j0 = lVar;
                            this.f6325l0 = true;
                            this.f5315L.notifyAll();
                            break;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                default:
                    try {
                        int i11 = lVar.c;
                        if (i11 == 7) {
                            y0(lVar);
                            return;
                        }
                        if (i11 == 8) {
                            M(lVar.f6351d >= 1 ? lVar.f6352e[0] : (byte) 0);
                            return;
                        }
                        synchronized (this.f5315L) {
                            this.f6324j0 = lVar;
                            this.f6325l0 = true;
                            this.f5315L.notifyAll();
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
            }
        }
    }

    @Override // V6.a
    public final void F(int i3, boolean z10) {
        switch (this.f13901G1) {
            case 0:
                if (this.f5334h) {
                    i3 = 4128;
                }
                if (i3 != 4128) {
                    I(260);
                }
                F6.b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
                if (z10) {
                    t0();
                }
                e eVar = this.f6319e0;
                if (eVar != null) {
                    eVar.l();
                }
                n(this.x);
                if (t().b(1)) {
                    f0(i3);
                }
                Y y6 = this.f5332f;
                if (y6 != null) {
                    y6.onError(i3);
                }
                this.f5334h = true;
                break;
            default:
                if (this.f5334h) {
                    i3 = 4128;
                }
                if (i3 != 4128) {
                    I(260);
                }
                F6.b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
                if (z10) {
                    t0();
                }
                e eVar2 = this.f6319e0;
                if (eVar2 != null) {
                    eVar2.l();
                }
                n(this.x);
                if (t().b(1)) {
                    f0(i3);
                }
                Y y10 = this.f5332f;
                if (y10 != null) {
                    y10.onError(i3);
                }
                this.f5334h = true;
                break;
        }
    }

    @Override // Y6.g
    public final boolean G0(BluetoothGatt bluetoothGatt) {
        switch (this.f13901G1) {
            case 0:
                if (!super.G0(bluetoothGatt)) {
                    return false;
                }
                BluetoothGattService bluetoothGattService = this.f6336r0;
                UUID uuid = d.f13907h;
                BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(uuid);
                this.f13903I1 = characteristic;
                if (characteristic == null) {
                    F6.b.e("OTA_READ_PATCH_CHARACTERISTIC_UUID not found:" + uuid, this.f5328a);
                } else if (this.f5329b) {
                    F6.b.d("find OTA_PATCH_VERSION_CHARACTERISTIC_UUID: " + uuid.toString());
                }
                BluetoothGattService bluetoothGattService2 = this.f6336r0;
                UUID uuid2 = d.f13908i;
                BluetoothGattCharacteristic characteristic2 = bluetoothGattService2.getCharacteristic(uuid2);
                this.f13902H1 = characteristic2;
                if (characteristic2 == null) {
                    F6.b.e("OTA_READ_APP_CHARACTERISTIC_UUID not found: " + uuid2, this.f5328a);
                } else if (this.f5329b) {
                    F6.b.d("find OTA_APP_VERSION_CHARACTERISTIC_UUID: " + uuid2.toString());
                }
                BluetoothGattService bluetoothGattService3 = this.f6336r0;
                UUID uuid3 = d.j;
                BluetoothGattCharacteristic characteristic3 = bluetoothGattService3.getCharacteristic(uuid3);
                this.f13904J1 = characteristic3;
                if (characteristic3 == null) {
                    F6.b.e("OTA_PATCH_EXTENSION_VERSION_CHARACTERISTIC_UUID not found:" + uuid3, this.f5328a);
                } else if (this.f5329b) {
                    F6.b.d("find OTA_PATCH_EXTENSION_VERSION_CHARACTERISTIC_UUID: " + uuid3.toString());
                }
                this.f13905K1 = new ArrayList();
                for (int i3 = 65504; i3 < 65519; i3++) {
                    UUID uuidB = p254u6.b.b(i3);
                    BluetoothGattCharacteristic characteristic4 = this.f6336r0.getCharacteristic(uuidB);
                    if (characteristic4 == null) {
                        if (this.f5329b) {
                            F6.b.i("not found image version characteristic:" + uuidB.toString());
                        }
                        return true;
                    }
                    if (this.f5329b) {
                        F6.b.i("find image version characteristic: " + uuidB.toString());
                    }
                    this.f13905K1.add(characteristic4);
                }
                return true;
            default:
                if (!super.G0(bluetoothGatt)) {
                    return false;
                }
                BluetoothGattService bluetoothGattService4 = this.f6336r0;
                UUID uuid4 = p061e7.e.f30256h;
                BluetoothGattCharacteristic characteristic5 = bluetoothGattService4.getCharacteristic(uuid4);
                this.f13903I1 = characteristic5;
                if (characteristic5 == null) {
                    F6.b.e("OTA_READ_PATCH_CHARACTERISTIC_UUID not found:" + uuid4, this.f5328a);
                } else if (this.f5329b) {
                    F6.b.i("find OTA_PATCH_VERSION_CHARACTERISTIC_UUID: " + uuid4.toString());
                }
                BluetoothGattService bluetoothGattService5 = this.f6336r0;
                UUID uuid5 = p061e7.e.f30257i;
                BluetoothGattCharacteristic characteristic6 = bluetoothGattService5.getCharacteristic(uuid5);
                this.f13902H1 = characteristic6;
                if (characteristic6 == null) {
                    F6.b.e("OTA_READ_APP_CHARACTERISTIC_UUID not found: " + uuid5, this.f5329b);
                } else if (this.f5329b) {
                    F6.b.i("find OTA_APP_VERSION_CHARACTERISTIC_UUID: " + uuid5.toString());
                }
                BluetoothGattService bluetoothGattService6 = this.f6336r0;
                UUID uuid6 = p061e7.e.j;
                BluetoothGattCharacteristic characteristic7 = bluetoothGattService6.getCharacteristic(uuid6);
                this.f13904J1 = characteristic7;
                if (characteristic7 == null) {
                    F6.b.e("OTA_PATCH_EXTENSION_VERSION_CHARACTERISTIC_UUID not found:" + uuid6, this.f5329b);
                } else if (this.f5329b) {
                    F6.b.i("find OTA_PATCH_EXTENSION_VERSION_CHARACTERISTIC_UUID: " + uuid6.toString());
                }
                this.f13905K1 = new ArrayList();
                for (int i10 = 65504; i10 < 65519; i10++) {
                    UUID uuidB2 = p254u6.b.b(i10);
                    BluetoothGattCharacteristic characteristic8 = this.f6336r0.getCharacteristic(uuidB2);
                    if (characteristic8 == null) {
                        if (this.f5329b) {
                            F6.b.i("not found image version characteristic:" + uuidB2.toString());
                        }
                        return true;
                    }
                    if (this.f5329b) {
                        F6.b.i("find image version characteristic: " + uuidB2.toString());
                    }
                    this.f13905K1.add(characteristic8);
                }
                return true;
        }
    }

    public void L0() {
        if (t().f6709l.longValue() > 0) {
            try {
                Thread.sleep(t().f6709l.longValue());
            } catch (InterruptedException unused) {
            }
        }
    }

    public final int M0() {
        switch (this.f13901G1) {
            case 0:
                if (this.f6334p1 == null) {
                    F6.b.k("no mControlPointCharacteristic found");
                    return 0;
                }
                F6.b.j("<< OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE(0x09)", this.f5329b);
                try {
                    byte[] bArr = w0(new byte[]{9}, 1600L, (byte) 9).f6352e;
                    if (bArr[0] != 1) {
                        return 0;
                    }
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                    int i3 = (((short) (byteBufferWrap.get(2) & 255)) << 8) | ((short) (byteBufferWrap.get(1) & 255));
                    int i10 = ((short) (byteBufferWrap.get(3) & 255)) | (((short) (byteBufferWrap.get(4) & 255)) << 8);
                    if (this.f5328a) {
                        F6.b.i("maxBufferSize=" + i3 + ", bufferCheckMtuSize=" + i10);
                    }
                    a(i3);
                    e0(i10);
                    return 1;
                } catch (DfuException unused) {
                    F6.b.k("Read DFU_REPORT_OTA_FUNCTION_VERSION failed, just think remote is normal function.");
                    this.f5307D = 0;
                    return 0;
                }
            default:
                if (this.f6334p1 == null) {
                    F6.b.k("no mControlPointCharacteristic found");
                    return 0;
                }
                try {
                    F6.b.j("<< OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE(0x09)", this.f5329b);
                    byte[] bArr2 = w0(new byte[]{9}, 1600L, (byte) 9).f6352e;
                    if (bArr2[0] != 1) {
                        F6.b.e("Read OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE failed, just think remote is normal function.", this.f5328a);
                        return 0;
                    }
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
                    byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                    int i11 = (((short) (byteBufferWrap2.get(2) & 255)) << 8) | ((short) (byteBufferWrap2.get(1) & 255));
                    int i12 = ((short) (byteBufferWrap2.get(3) & 255)) | (((short) (byteBufferWrap2.get(4) & 255)) << 8);
                    if (this.f5328a) {
                        F6.b.i("maxBufferSize=" + i11 + ", bufferCheckMtuSize=" + i12);
                    }
                    a(i11);
                    e0(i12);
                    return 1;
                } catch (DfuException unused2) {
                    F6.b.k("Read OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE exception, just think remote is normal function.");
                    this.f5307D = 0;
                    return 0;
                }
        }
    }

    public abstract boolean N0();

    public final void O0() throws OtaException, LoadFileException {
        int i3;
        short s10;
        int i10;
        short s11;
        switch (this.f13901G1) {
            case 0:
                this.f5335i = false;
                I(517);
                try {
                    Thread.sleep(1500L);
                    break;
                } catch (InterruptedException unused) {
                }
                this.f5316M = new k(this.f5330d);
                if (this.f6338t0 != null) {
                    if (this.f5329b) {
                        F6.b.i("start to read remote dev info");
                    }
                    byte[] bArrA0 = a0(this.f6338t0);
                    if (bArrA0 == null) {
                        F6.b.k("Get dev info failed");
                        throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
                    }
                    v().o(0, bArrA0);
                    a(v().f6744C);
                }
                if (this.f6339u0 != null) {
                    if (this.f5329b) {
                        F6.b.i("start to read remote dev Mac Addr info");
                    }
                    v().m(a0(this.f6339u0));
                }
                if (v().f6777g == 0) {
                    if (this.f13903I1 != null) {
                        F6.b.i("read patch version");
                        byte[] bArrA1 = a0(this.f13903I1);
                        if (bArrA1 != null) {
                            try {
                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA1);
                                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                                v().f6747F = byteBufferWrap.getInt(0);
                            } catch (Exception e10) {
                                F6.b.f(e10.toString());
                            }
                        }
                    }
                    if (this.f13902H1 != null) {
                        F6.b.i("read app version");
                        byte[] bArrA2 = a0(this.f13902H1);
                        if (bArrA2 != null) {
                            try {
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrA2);
                                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                                v().f6748G = byteBufferWrap2.getInt(0);
                            } catch (Exception e11) {
                                F6.b.f(e11.toString());
                            }
                        }
                    }
                    if (this.f13904J1 != null) {
                        F6.b.i("read patch extension version");
                        byte[] bArrA3 = a0(this.f13904J1);
                        if (bArrA3 != null) {
                            ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArrA3);
                            byteBufferWrap3.order(ByteOrder.LITTLE_ENDIAN);
                            v().f6749H = byteBufferWrap3.getShort(0) & 65535;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList = this.f13905K1;
                    byte[] bArr = null;
                    if (arrayList == null || arrayList.isEmpty()) {
                        v().x(null);
                        F6.b.e("no ImageVersionCharacteristics to read", this.f5328a);
                    } else {
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : this.f13905K1) {
                            if (this.f5329b) {
                                F6.b.i("read image version : " + bluetoothGattCharacteristic.getUuid().toString());
                            } else {
                                F6.b.i("read image version");
                            }
                            byte[] bArrA4 = a0(bluetoothGattCharacteristic);
                            if (bArrA4 != null) {
                                if (bArr == null) {
                                    bArr = bArrA4;
                                } else {
                                    byte[] bArr2 = new byte[bArr.length + bArrA4.length];
                                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                                    System.arraycopy(bArrA4, 0, bArr2, bArr.length, bArrA4.length);
                                    bArr = bArr2;
                                }
                            }
                        }
                        v().x(bArr);
                    }
                }
                if (this.f5328a) {
                    F6.b.d(v().toString());
                }
                U();
                this.f5335i = true;
                F6.b.d("Ota Environment prepared.");
                return;
            default:
                if (v().f6777g != 0) {
                    ArrayList arrayList2 = this.f13905K1;
                    byte[] bArr3 = null;
                    if (arrayList2 == null || arrayList2.size() <= 0) {
                        v().x(null);
                        F6.b.j("no ImageVersionCharacteristics to read", this.f5328a);
                        return;
                    }
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic2 : this.f13905K1) {
                        if (this.f5329b) {
                            F6.b.i("read image version : " + bluetoothGattCharacteristic2.getUuid().toString());
                        } else {
                            F6.b.i("read image version");
                        }
                        byte[] bArrA5 = a0(bluetoothGattCharacteristic2);
                        if (bArrA5 != null) {
                            if (bArr3 == null) {
                                bArr3 = bArrA5;
                            } else {
                                byte[] bArr4 = new byte[bArr3.length + bArrA5.length];
                                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                                System.arraycopy(bArrA5, 0, bArr4, bArr3.length, bArrA5.length);
                                bArr3 = bArr4;
                            }
                        }
                    }
                    v().x(bArr3);
                    return;
                }
                if (this.f13903I1 != null) {
                    F6.b.i("read patch version");
                    byte[] bArrA6 = a0(this.f13903I1);
                    if (bArrA6 != null) {
                        try {
                            ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(bArrA6);
                            byteBufferWrap4.order(ByteOrder.LITTLE_ENDIAN);
                            if (v().f6776f > 3) {
                                if (v().f6776f == 5 || v().f6776f == 9 || v().f6776f == 12) {
                                    i10 = byteBufferWrap4.getInt(0);
                                } else {
                                    s11 = byteBufferWrap4.getShort(0);
                                }
                                v().f6747F = i10;
                            } else {
                                s11 = byteBufferWrap4.getShort(0);
                            }
                            i10 = s11 & 65535;
                            v().f6747F = i10;
                        } catch (Exception e12) {
                            F6.b.k(e12.toString());
                        }
                    }
                    break;
                }
                if (this.f13902H1 != null) {
                    F6.b.i("read app version");
                    byte[] bArrA7 = a0(this.f13902H1);
                    if (bArrA7 != null) {
                        try {
                            ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(bArrA7);
                            byteBufferWrap5.order(ByteOrder.LITTLE_ENDIAN);
                            if (v().f6776f > 3) {
                                if (v().f6776f == 5 || v().f6776f == 9 || v().f6776f == 12) {
                                    i3 = byteBufferWrap5.getInt(0);
                                } else {
                                    s10 = byteBufferWrap5.getShort(0);
                                }
                                v().f6748G = i3;
                            } else {
                                s10 = byteBufferWrap5.getShort(0);
                            }
                            i3 = s10 & 65535;
                            v().f6748G = i3;
                        } catch (Exception e13) {
                            F6.b.f(e13.toString());
                        }
                    }
                    break;
                }
                if (this.f13904J1 != null) {
                    F6.b.i("read patch extension version");
                    byte[] bArrA8 = a0(this.f13904J1);
                    if (bArrA8 != null) {
                        ByteBuffer byteBufferWrap6 = ByteBuffer.wrap(bArrA8);
                        byteBufferWrap6.order(ByteOrder.LITTLE_ENDIAN);
                        v().f6749H = byteBufferWrap6.getShort(0) & 65535;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public boolean P0() throws OtaException {
        this.f5316M = new k(this.f5330d);
        if (this.f6338t0 == null) {
            return false;
        }
        if (this.f5329b) {
            F6.b.i("start to read remote dev info");
        }
        byte[] bArrA0 = a0(this.f6338t0);
        if (bArrA0 == null) {
            F6.b.k("Get dev info failed");
            throw new OtaException("get remote dev info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
        }
        v().o(0, bArrA0);
        a(v().f6744C);
        return true;
    }

    public void Q0() throws OtaException {
        F6.b.e("<<  OPCODE_DFU_REPORT_CURRENT_BUFFER_SIZE(0x0A)", this.f5328a);
        Z(this.f6334p1, new byte[]{10}, false);
        byte[] bArr = i0().f6352e;
        byte b10 = bArr[0];
        if (b10 != 1) {
            F6.b.k("Get remote buffer size info failed, status: " + ((int) b10));
            throw new OtaException("Get remote buffer size info failed", b10 | 512);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferWrap.getInt(1);
        F6.b.j(String.format(Locale.US, "maxBufferCheckSize=(0x%04X, %d)", Integer.valueOf(i3), Integer.valueOf(i3)), this.f5328a);
        a(i3);
    }

    public int R0() {
        if (this.f6334p1 == null) {
            F6.b.k("no mControlPointCharacteristic found");
            return 0;
        }
        F6.b.i("<< OPCODE_DFU_REPORT_OTA_FUNCTION_VERSION(0x09)");
        Z(this.f6334p1, new byte[]{9}, false);
        try {
            byte b10 = b0(1600L).f6352e[0];
            if (b10 == 1) {
                return 1;
            }
            F6.b.k("reportOtaFunctionVersion failed, status: " + ((int) b10));
            return 0;
        } catch (DfuException unused) {
            F6.b.k("Reading OPCODE_DFU_REPORT_OTA_FUNCTION_VERSION notification failed, just think remote is normal function.");
            this.f5307D = 0;
            return 0;
        }
    }

    public void S0() throws OtaException {
        F6.b.j("<< OPCODE_DFU_START_DFU(0x01)", this.f5328a);
        byte[] bArr = new byte[16];
        System.arraycopy(this.x.f4088h, 0, bArr, 0, 12);
        byte[] bArr2 = new byte[17];
        bArr2[0] = 1;
        if (v().f6780l) {
            System.arraycopy(f(bArr, 0, 16), 0, bArr2, 1, 16);
        } else {
            System.arraycopy(bArr, 0, bArr2, 1, 16);
        }
        Z(this.f6334p1, bArr2, false);
        if (this.f5328a) {
            F6.b.i("... Reading OPCODE_DFU_START_DFU(0x01) notification");
        }
        byte b10 = i0().f6352e[0];
        if (b10 == 1) {
            return;
        }
        F6.b.k(String.format("start dfu failed (0x%02X)", Byte.valueOf(b10)));
        throw new OtaException("start dfu failed", b10 | 512);
    }

    public void T0() throws OtaException {
        F6.b.i("<< OPCODE_DFU_START_DFU(0x01)");
        byte[] bArr = new byte[16];
        System.arraycopy(this.x.f4088h, 0, bArr, 0, 12);
        byte[] bArr2 = new byte[17];
        bArr2[0] = 1;
        if (v().f6780l) {
            System.arraycopy(f(bArr, 0, 16), 0, bArr2, 1, 16);
        } else {
            System.arraycopy(bArr, 0, bArr2, 1, 16);
        }
        Z(this.f6334p1, bArr2, false);
        if (this.f5328a) {
            F6.b.i("... Reading OPCODE_DFU_START_DFU(0x01) notification");
        }
        byte b10 = i0().f6352e[0];
        if (b10 == 1) {
            return;
        }
        F6.b.k(String.format("start dfu failed(0x%02X)", Byte.valueOf(b10)));
        throw new OtaException("start dfu failed", b10 | 512);
    }

    public boolean U0() throws OtaException, LoadFileException {
        if (!r0()) {
            return false;
        }
        if (v().k) {
            this.f5318O = M0();
        } else {
            this.f5318O = 0;
        }
        if (this.f5329b) {
            B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
        }
        u0();
        u().o();
        a1(ErrorCode.MSP_ERROR_USER_CANCELLED);
        H0(u().f6729i);
        o0();
        if (this.f5319P == 0) {
            S0();
        }
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.j("Last send reach the bottom", this.f5329b);
        } else {
            b1(u().f6729i);
            if (this.f5318O == 1) {
                X0(this.f6323i0, this.v1, this.x);
            } else {
                V0(this.f6323i0, this.v1, this.x);
            }
        }
        u().l();
        I0(u().f6729i);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x017c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0199  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b3 A[DONT_INVERT, EDGE_INSN: B:54:0x01b3->B:101:0x01b5 BREAK  A[LOOP:1: B:20:0x0074->B:56:0x01ba]] */
    /* JADX WARN: Code duplicated, block: B:56:0x01ba A[LOOP:1: B:20:0x0074->B:56:0x01ba, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x017c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r22v0, types: [V6.a, Y6.f, Y6.g, b7.b] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    public final void V0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, a aVar) throws OtaException {
        int i3;
        int iC;
        int i10;
        ?? r20;
        ?? r5;
        int i11;
        boolean z10 = false;
        switch (this.f13901G1) {
            case 0:
                int i12 = 12;
                F6.b.i("uploadFirmwareImage");
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i13 = this.f5314K;
                byte[] bArr = new byte[i13];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    L();
                    if (this.f5328a) {
                        F6.b.i(u().toString());
                    }
                    try {
                        if (this.f5319P == 0) {
                            int i14 = this.f5314K;
                            byte[] bArr2 = new byte[i14];
                            aVar.C(bArr2, i14 - 12);
                            i3 = i12;
                            System.arraycopy(aVar.f4088h, 0, bArr, 0, i3);
                            System.arraycopy(bArr2, 0, bArr, i3, this.f5314K - i3);
                            iC = this.f5314K;
                        } else {
                            i3 = i12;
                            iC = aVar.C(bArr, i13);
                        }
                        if (u().f() < this.f5314K) {
                            F6.b.i("reach the end of the file, only read some");
                            iC = u().f();
                        }
                        if (iC <= 0) {
                            if (u().j()) {
                                F6.b.h("image file has already been send over");
                                return;
                            }
                            F6.b.k("Error while reading file with size: " + iC);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            k(bArr, iC);
                        }
                        X(bluetoothGatt, bluetoothGattCharacteristic, bArr, iC);
                        this.f5319P += iC;
                        h();
                        l();
                        i12 = i3;
                    } catch (IOException unused) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
                return;
            default:
                if (this.f5328a) {
                    Locale locale = Locale.US;
                    F6.b.d("updateImageWithCheckBufferForBee1, packetSize=" + this.f5314K + ", mCurrentMaxBufferSize=" + this.f5321R);
                }
                this.f5307D = 0;
                this.f5345u = false;
                int i15 = this.f5314K;
                byte[] bArr3 = new byte[i15];
                int i16 = this.f5321R;
                byte[] bArr4 = new byte[i16];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    if (!(this instanceof c)) {
                        c(aVar);
                    }
                    if (this.f5328a) {
                        F6.b.i(u().toString());
                    }
                    try {
                        aVar.getClass();
                        int iB = u().b(aVar.C(bArr4, i16));
                        byte[] bArr5 = new byte[this.f5321R];
                        int i17 = z10 ? 1 : 0;
                        boolean z11 = z10;
                        while (true) {
                            int i18 = z11 ? 1 : 0;
                            while (i18 < iB) {
                                int iMin = Math.min(i15, iB - i18);
                                System.arraycopy(bArr4, i18, bArr3, z11 ? 1 : 0, iMin);
                                if (v().f6780l && iMin >= 16) {
                                    System.arraycopy(f(bArr3, z11 ? 1 : 0, 16), z11 ? 1 : 0, bArr3, z11 ? 1 : 0, 16);
                                } else if (iMin <= 0) {
                                    F6.b.f("Error while reading file with bufferSize= " + iMin);
                                    throw new OtaException("Error while reading file", 257);
                                }
                                System.arraycopy(bArr3, z11 ? 1 : 0, bArr5, i18, iMin);
                                i18 += iMin;
                                X(bluetoothGatt, bluetoothGattCharacteristic, bArr3, iMin);
                                h();
                                i15 = i15;
                            }
                            i10 = i15;
                            if (this.f5329b) {
                                F6.b.i("pos: " + i18 + ", checkImageBufferSize: " + iB);
                            }
                            byte b10 = 255;
                            int i19 = 255;
                            int i20 = z11 ? 1 : 0;
                            while (i20 < iB) {
                                int i21 = (i19 ^ bArr4[i20]) & 255;
                                int i22 = b10 ^ H6.a.f2457a[i21];
                                byte b11 = H6.a.f2458b[i21];
                                i20++;
                                i19 = i22;
                                b10 = b11;
                            }
                            int i23 = ((b10 & 255) << 8) | (i19 & 255);
                            F6.b.d(String.format("<< OPCODE_DFU_CHECK_CURRENT_BUFFER(0x0B) , crc=0x%04X", Integer.valueOf(i23)));
                            BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.f6334p1;
                            char c = 1;
                            byte[] bArr6 = new byte[1];
                            bArr6[z11 ? 1 : 0] = 11;
                            Z(bluetoothGattCharacteristic2, bArr6, z11);
                            if (this.f5328a) {
                                F6.b.d("... waiting CHECK_CURRENT_BUFFER response");
                            }
                            byte[] bArr7 = i0().f6352e;
                            byte b12 = bArr7[z11 ? 1 : 0];
                            if (b12 == 1) {
                                short sN0 = com.facebook.imagepipeline.nativecode.b.n0(1, bArr7);
                                if (sN0 != i23) {
                                    F6.b.l("CRC check error, local: " + i23 + ", remote : " + ((int) sN0), this.f5328a);
                                } else {
                                    c = 1;
                                    r20 = z11 ? 1 : 0;
                                    r5 = 1;
                                }
                                if (r5 == 0) {
                                    u().a(0 - iB);
                                    i11 = i17 + 1;
                                    F6.b.k("check failed, retransBufferCheckTimes: " + i11);
                                } else {
                                    i11 = i17;
                                }
                                F6.b.d("<< OPCODE_DFU_ENSURE_CURRENT_BUFFER(0x0C)");
                                byte[] bArr8 = new byte[2];
                                bArr8[r20] = 12;
                                bArr8[c] = r5 ^ 1;
                                Z(this.f6334p1, bArr8, r20);
                                if (i11 < 3) {
                                    F6.b.k("Error while buffer check, reach max try times: " + i11 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                                    throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                                }
                                if (r5 != 0) {
                                }
                                i17 = i11;
                                i15 = i10;
                                z11 = false;
                            } else {
                                F6.b.k("check current buffer failed, status: " + ((int) b12));
                            }
                            r5 = z11;
                            r20 = z11;
                            if (r5 == 0) {
                                u().a(0 - iB);
                                i11 = i17 + 1;
                                F6.b.k("check failed, retransBufferCheckTimes: " + i11);
                            } else {
                                i11 = i17;
                            }
                            F6.b.d("<< OPCODE_DFU_ENSURE_CURRENT_BUFFER(0x0C)");
                            byte[] bArr9 = new byte[2];
                            bArr9[r20] = 12;
                            bArr9[c] = r5 ^ 1;
                            Z(this.f6334p1, bArr9, r20);
                            if (i11 < 3) {
                                F6.b.k("Error while buffer check, reach max try times: " + i11 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                                throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                            }
                            if (r5 != 0) {
                            }
                            i17 = i11;
                            i15 = i10;
                            z11 = false;
                            break;
                        }
                        i15 = i10;
                        z10 = false;
                    } catch (IOException unused2) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
                return;
        }
    }

    public void W0(DfuException dfuException) {
        F6.b.k(R5.a.N(this.f5346v) + ", " + dfuException.toString());
        int errCode = dfuException.getErrCode();
        if (errCode == 4128) {
            F(errCode, true);
            return;
        }
        if (errCode == 4097 || errCode == 265) {
            F(errCode, false);
            return;
        }
        t0();
        if (this.f5312I == 0) {
            N();
        }
        F(errCode, false);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e9 A[Catch: IOException -> 0x026e, TryCatch #1 {IOException -> 0x026e, blocks: (B:44:0x00e3, B:47:0x00ec, B:49:0x00f0, B:51:0x0105, B:52:0x010a, B:54:0x0124, B:53:0x0112, B:46:0x00e9), top: B:105:0x00e3 }] */
    public void X0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, a aVar) throws OtaException, LoadFileException {
        int iC;
        BluetoothGatt bluetoothGatt2 = bluetoothGatt;
        int i3 = 257;
        int i10 = 0;
        switch (this.f13901G1) {
            case 0:
                F6.b.j("uploadFirmwareWithBufferCheck ...", this.f5328a);
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i11 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    int i12 = this.f5321R;
                    byte[] bArr = new byte[i12];
                    while (true) {
                        if (this.f5328a) {
                            Locale locale = Locale.US;
                            F6.b.i("mCurrentMaxBufferSize=" + this.f5321R);
                        }
                        if (i11 <= 0) {
                            try {
                                if (!m0()) {
                                    V();
                                }
                            } catch (IOException unused) {
                                throw new OtaException("Error while reading file", 257);
                            }
                        } else {
                            V();
                        }
                        if (this.f5319P == 0) {
                            iC = 12;
                            System.arraycopy(this.x.f4088h, i10, bArr, i10, 12);
                            int i13 = i12 - 12;
                            byte[] bArr2 = new byte[i13];
                            int iC2 = this.x.C(bArr2, i13);
                            if (iC2 > 0) {
                                System.arraycopy(bArr2, i10, bArr, 12, iC2);
                                iC = iC2 + 12;
                            }
                            u().m(i10);
                        } else {
                            iC = this.x.C(bArr, Math.min(this.f5321R, this.x.F()));
                        }
                        int iB = u().b(iC);
                        if (this.f5328a) {
                            F6.b.d(u().toString());
                        }
                        if (iB <= 0) {
                            if (u().j()) {
                                F6.b.d("image file has already been send over");
                                break;
                            }
                            F6.b.k("Error while reading file with size: " + iB);
                            throw new OtaException("Error while reading file", i3);
                        }
                        if (v().f6780l) {
                            d(bArr, iB);
                        }
                        int i14 = this.f5322S;
                        byte[] bArr3 = new byte[i14];
                        int i15 = i10;
                        while (i15 < iB) {
                            int iMin = Math.min(i14, iB - i15);
                            System.arraycopy(bArr, i15, bArr3, i10, iMin);
                            L();
                            X(bluetoothGatt2, bluetoothGattCharacteristic, bArr3, iMin);
                            i15 += iMin;
                            h();
                            l();
                        }
                        short sE = p000a.b.e(bArr, iB);
                        if (this.f5328a) {
                            F6.b.d("<< OPCODE_DFU_REPORT_BUFFER_CRC(0x0A)");
                        }
                        byte b10 = (byte) (sE & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                        boolean z10 = i10;
                        byte[] bArr4 = new byte[5];
                        bArr4[z10 ? 1 : 0] = 10;
                        boolean z11 = true;
                        bArr4[1] = (byte) (iB & 255);
                        bArr4[2] = (byte) (iB >> 8);
                        bArr4[3] = b10;
                        bArr4[4] = (byte) ((sE >> 8) & 255);
                        Z(this.f6334p1, bArr4, z10);
                        if (this.f5329b) {
                            F6.b.i("... waiting OPCODE_DFU_REPORT_BUFFER_CRC(0x0A) response");
                        }
                        byte[] bArr5 = i0().f6352e;
                        byte b11 = bArr5[z10 ? 1 : 0];
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr5);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        this.f5319P = byteBufferWrap.getInt(1);
                        if (this.f5328a) {
                            F6.b.d(String.format(Locale.US, "status:0x%02X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b11), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                        }
                        if (b11 != 1) {
                            if (b11 != 5 && b11 != 6) {
                                throw new OtaException("buffer check failed", b11 | 512);
                            }
                            z11 = false;
                        }
                        if (z11) {
                            i11 = 0;
                        } else {
                            u().a(0 - iB);
                            i11++;
                            F6.b.k("check failed, retransTimes: " + i11);
                        }
                        if (i11 >= 3) {
                            F6.b.k("Error while buffer check, reach max try times: " + i11 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        bluetoothGatt2 = bluetoothGatt;
                        i3 = 257;
                        if (z11) {
                            i10 = 0;
                        }
                        i10 = 0;
                        break;
                    }
                }
                return;
            default:
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i16 = this.f5314K;
                byte[] bArr6 = new byte[i16];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    c(aVar);
                    if (this.f5328a) {
                        F6.b.i(u().toString());
                    }
                    L();
                    try {
                        int iC3 = aVar.C(bArr6, i16);
                        if (u().f() < this.f5314K) {
                            if (this.f5328a) {
                                F6.b.i("reach the end of the file, only read some");
                            }
                            iC3 = u().f();
                        }
                        if (iC3 <= 0) {
                            if (u().j()) {
                                F6.b.d("image file has already been send over");
                                return;
                            }
                            F6.b.f("Error while reading file with size: " + iC3);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            k(bArr6, iC3);
                        }
                        X(bluetoothGatt2, bluetoothGattCharacteristic, bArr6, iC3);
                        h();
                        l();
                    } catch (IOException unused2) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
                return;
        }
    }

    public void Y0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, a aVar) throws OtaException {
        int iC;
        F6.b.i("uploadFirmwareImageForBeeUpdate");
        o();
        this.f5307D = 0;
        this.f5345u = false;
        int i3 = this.f5314K;
        byte[] bArr = new byte[i3];
        while (!this.f5345u) {
            if (this.f5334h) {
                throw new OtaException("user aborted", 4128);
            }
            L();
            if (this.f5328a) {
                F6.b.i(u().toString());
            }
            try {
                if (this.f5319P == 0) {
                    int i10 = this.f5314K;
                    byte[] bArr2 = new byte[i10];
                    aVar.C(bArr2, i10 - 12);
                    System.arraycopy(aVar.f4088h, 0, bArr, 0, 12);
                    System.arraycopy(bArr2, 0, bArr, 12, this.f5314K - 12);
                    iC = this.f5314K;
                } else {
                    iC = aVar.C(bArr, i3);
                }
                if (u().f() < this.f5314K) {
                    F6.b.i("reach the end of the file, only read some");
                    iC = u().f();
                }
                if (iC <= 0) {
                    if (u().j()) {
                        F6.b.h("image file has already been send over");
                        return;
                    }
                    F6.b.f("Error while reading file with size: " + iC);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    k(bArr, iC);
                }
                X(bluetoothGatt, bluetoothGattCharacteristic, bArr, iC);
                h();
                l();
            } catch (IOException unused) {
                throw new OtaException("Error while reading file", 257);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d A[Catch: IOException -> 0x01af, TryCatch #0 {IOException -> 0x01af, blocks: (B:13:0x0047, B:16:0x0050, B:18:0x0054, B:20:0x0069, B:21:0x006e, B:23:0x0088, B:22:0x0076, B:15:0x004d), top: B:63:0x0047 }] */
    public void Z0(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) throws OtaException, LoadFileException {
        int iC;
        boolean z10;
        F6.b.j("uploadFirmwareWithBufferCheck ...", this.f5328a);
        o();
        this.f5307D = 0;
        this.f5345u = false;
        int i3 = 0;
        while (!this.f5345u) {
            if (this.f5334h) {
                throw new OtaException("user aborted", 4128);
            }
            int i10 = this.f5321R;
            byte[] bArr = new byte[i10];
            do {
                if (this.f5328a) {
                    F6.b.i(String.format(Locale.US, "mCurrentMaxBufferSize=%d, mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5321R), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                }
                if (i3 <= 0) {
                    try {
                        if (!m0()) {
                            V();
                        }
                    } catch (IOException unused) {
                        throw new OtaException("Error while reading file", 257);
                    }
                } else {
                    V();
                }
                if (this.f5319P == 0) {
                    iC = 12;
                    System.arraycopy(this.x.f4088h, 0, bArr, 0, 12);
                    int i11 = i10 - 12;
                    byte[] bArr2 = new byte[i11];
                    int iC2 = this.x.C(bArr2, i11);
                    if (iC2 > 0) {
                        System.arraycopy(bArr2, 0, bArr, 12, iC2);
                        iC = iC2 + 12;
                    }
                    u().m(0);
                } else {
                    iC = this.x.C(bArr, Math.min(this.f5321R, this.x.F()));
                }
                int iB = u().b(iC);
                if (this.f5328a) {
                    F6.b.d(u().toString());
                }
                if (iB <= 0) {
                    if (u().j()) {
                        F6.b.d("image file has already been send over");
                        break;
                    }
                    F6.b.k("Error while reading file with size: " + iB);
                    throw new OtaException("Error while reading file", 257);
                }
                if (v().f6780l) {
                    d(bArr, iB);
                }
                int i12 = this.f5322S;
                byte[] bArr3 = new byte[i12];
                int i13 = 0;
                while (i13 < iB) {
                    int iMin = Math.min(i12, iB - i13);
                    System.arraycopy(bArr, i13, bArr3, 0, iMin);
                    L();
                    X(bluetoothGatt, bluetoothGattCharacteristic, bArr3, iMin);
                    i13 += iMin;
                    h();
                    l();
                }
                short sE = p000a.b.e(bArr, iB);
                z10 = true;
                Z(this.f6334p1, new byte[]{10, (byte) (iB & 255), (byte) (iB >> 8), (byte) (sE & Http2CodecUtil.MAX_UNSIGNED_BYTE), (byte) ((sE >> 8) & 255)}, false);
                byte[] bArr4 = i0().f6352e;
                byte b10 = bArr4[0];
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                this.f5319P = byteBufferWrap.getInt(1);
                if (this.f5329b) {
                    F6.b.i(String.format(Locale.US, "status:0x%02X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b10), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                }
                if (b10 != 1) {
                    if (b10 != 5 && b10 != 6) {
                        throw new OtaException("buffer check failed", b10 | 512);
                    }
                    z10 = false;
                }
                if (z10) {
                    i3 = 0;
                } else {
                    u().a(0 - iB);
                    i3++;
                    F6.b.k("check failed, retransTimes: " + i3);
                }
                if (i3 >= 3) {
                    F6.b.k("Error while buffer check, reach max try times: " + i3 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                    throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                }
            } while (!z10);
        }
    }

    public void a1(int i3) throws OtaException {
        a aVar;
        ArrayList arrayList = this.w;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                aVar = null;
                break;
            }
            aVar = (a) it.next();
        } while (aVar.k != 10131);
        if (aVar == null) {
            return;
        }
        int i10 = aVar.k;
        long j = aVar.f4090l;
        F6.b.i(String.format("<< OPCODE_DFU_CHECK_IMAGE(0x%02X)", (byte) 13));
        Z(this.f6334p1, new byte[]{13, (byte) (i10 & 255), (byte) ((i10 >> 8) & 255), (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)}, false);
        if (this.f5328a) {
            F6.b.i("... Reading OPCODE_DFU_CHECK_IMAGE(0x01) notification");
        }
        byte b10 = i0().f6352e[0];
        if (b10 == 1) {
            return;
        }
        F6.b.k(String.format("0x%02X: check image failed", Byte.valueOf(b10)));
        throw new OtaException("check image failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
    }

    public final void b1(int i3) throws LoadFileException {
        switch (this.f13901G1) {
            case 0:
                int i10 = this.f5319P;
                if (i10 == 0) {
                    this.f5319P = 12;
                    if (this.f5328a) {
                        F6.b.i(String.format(Locale.US, "First Packet, mImageUpdateOffset=0x%08X(%d)", 12, Integer.valueOf(this.f5319P)));
                    }
                } else if (this.f5328a) {
                    F6.b.i(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(i10), Integer.valueOf(this.f5319P)));
                }
                x0(i3, this.f5319P);
                if (!m0()) {
                    U();
                    j(this.f5319P, false);
                }
                break;
            default:
                if (this.f5319P == 0) {
                    this.f5319P = 12;
                    if (this.f5329b) {
                        Locale locale = Locale.US;
                        F6.b.i("skip image header (12)");
                    }
                }
                x0(i3, this.f5319P);
                if (!m0()) {
                    U();
                    if (v().f6777g >= 1) {
                        j(this.f5319P, false);
                    } else {
                        j(this.f5319P, false);
                    }
                }
                if (this.f5329b) {
                    F6.b.i(u().toString());
                }
                break;
        }
    }

    public void c1(int i3) throws LoadFileException {
        int i10 = this.f5319P;
        if (i10 == 0) {
            x0(i3, 12);
        } else {
            x0(i3, i10);
        }
        if (u().f6723b != this.f5319P) {
            F6.b.j("mBytesSent != mImageUpdateOffset, reload image bin file", this.f5329b);
            U();
            j(this.f5319P, false);
        }
        if (this.f5328a) {
            F6.b.i(u().toString());
        }
    }

    @Override // Y6.f, V6.a
    public final void q() {
        switch (this.f13901G1) {
            case 0:
                super.q();
                try {
                    int iZ = z();
                    if (iZ == 0) {
                        N0();
                        n(this.x);
                        if (this.f5328a) {
                            F6.b.d("ProcessorX0013N stopped");
                        }
                        if (this.f5346v == 525) {
                            I(259);
                        }
                    } else {
                        E(iZ);
                    }
                } catch (Exception e10) {
                    F6.b.k(e10.toString());
                    E(0);
                }
                break;
            default:
                super.q();
                try {
                    int iZ2 = z();
                    if (iZ2 == 0) {
                        N0();
                        n(this.x);
                        if (this.f5328a) {
                            F6.b.d(String.format("GattDfuTaskX%04X stopped", Integer.valueOf(this.f5330d)));
                        }
                        if (this.f5346v == 525) {
                            I(259);
                        }
                    } else {
                        E(iZ2);
                    }
                } catch (Exception e11) {
                    F6.b.k(e11.toString());
                    E(0);
                }
                break;
        }
    }
}
