package p033c7;

import A.n;
import F6.b;
import F8.c;
import Y6.g;
import Y6.j;
import Y6.l;
import Z6.k;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import androidx.media3.common.d;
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

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends g {

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public final /* synthetic */ int f14145G1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public Object f14146H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public Object f14147I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, Z6.g gVar, Y y6, int i3) {
        super(context, gVar, y6);
        this.f14145G1 = i3;
    }

    @Override // Y6.g
    public final synchronized void B0(l lVar) {
        int i3 = this.f14145G1;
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
                            try {
                                byte b10 = this.x1;
                                if (b10 == -1) {
                                    this.f6324j0 = lVar;
                                    this.f6325l0 = true;
                                    this.f5315L.notifyAll();
                                } else if (b10 == lVar.c) {
                                    this.f6324j0 = lVar;
                                    this.x1 = (byte) -1;
                                    this.f6325l0 = true;
                                    this.f5315L.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                case 1:
                    try {
                        int i11 = lVar.c;
                        if (i11 == 7) {
                            y0(lVar);
                            return;
                        }
                        if (i11 == 8) {
                            byte[] bArr = lVar.f6352e;
                            M(bArr.length >= 1 ? bArr[0] : (byte) 0);
                            return;
                        }
                        synchronized (this.f5315L) {
                            this.f6324j0 = lVar;
                            this.f6325l0 = true;
                            this.f5315L.notifyAll();
                            break;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                default:
                    try {
                        int i12 = lVar.c;
                        if (i12 == 7) {
                            y0(lVar);
                            return;
                        }
                        if (i12 == 8) {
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
                    } catch (Throwable th4) {
                        throw th4;
                    }
            }
        }
    }

    @Override // V6.a
    public final void F(int i3, boolean z10) {
        switch (this.f14145G1) {
            case 0:
                if (this.f5334h) {
                    i3 = 4128;
                }
                if (i3 != 4128) {
                    I(260);
                }
                b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
                if (z10) {
                    t0();
                }
                this.f6319e0.l();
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
            case 1:
                if (this.f5334h) {
                    i3 = 4128;
                }
                if (i3 != 4128) {
                    I(260);
                }
                b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
                if (z10) {
                    t0();
                }
                this.f6319e0.l();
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
            default:
                if (this.f5334h) {
                    i3 = 4128;
                }
                if (i3 != 4128) {
                    I(260);
                }
                b.i(String.format("error = 0x%04X, needReset=%b", Integer.valueOf(i3), Boolean.valueOf(z10)));
                if (z10) {
                    t0();
                }
                this.f6319e0.l();
                n(this.x);
                if (t().b(1)) {
                    f0(i3);
                }
                Y y11 = this.f5332f;
                if (y11 != null) {
                    y11.onError(i3);
                }
                this.f5334h = true;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab A[LOOP:3: B:70:0x017e->B:78:0x01ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x00d8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0194, please report this as an issue */
    @Override // Y6.g
    public final boolean G0(BluetoothGatt bluetoothGatt) {
        int i3;
        UUID uuidB;
        BluetoothGattCharacteristic characteristic;
        int i10;
        UUID uuidB2;
        BluetoothGattCharacteristic characteristic2;
        switch (this.f14145G1) {
            case 0:
                if (!super.G0(bluetoothGatt)) {
                    return false;
                }
                this.f14146H1 = new ArrayList();
                for (int i11 = 65504; i11 < 65519; i11++) {
                    UUID uuidB3 = p254u6.b.b(i11);
                    BluetoothGattCharacteristic characteristic3 = this.f6336r0.getCharacteristic(uuidB3);
                    if (characteristic3 == null) {
                        if (this.f5329b) {
                            b.i("not found image version characteristic:" + uuidB3.toString());
                        }
                        this.f14147I1 = new ArrayList();
                        for (i3 = 65524; i3 < 65526; i3++) {
                            uuidB = p254u6.b.b(i3);
                            characteristic = this.f6336r0.getCharacteristic(uuidB);
                            if (characteristic == null) {
                                if (this.f5328a) {
                                    b.d("not found image session size characteristic:" + uuidB.toString());
                                }
                                return true;
                            }
                            ((ArrayList) this.f14147I1).add(characteristic);
                        }
                        return true;
                    }
                    if (this.f5329b) {
                        b.i("find image version characteristic: " + uuidB3.toString());
                    }
                    ((ArrayList) this.f14146H1).add(characteristic3);
                }
                this.f14147I1 = new ArrayList();
                while (i3 < 65526) {
                    uuidB = p254u6.b.b(i3);
                    characteristic = this.f6336r0.getCharacteristic(uuidB);
                    if (characteristic == null) {
                        if (this.f5328a) {
                            b.d("not found image session size characteristic:" + uuidB.toString());
                        }
                        return true;
                    }
                    ((ArrayList) this.f14147I1).add(characteristic);
                }
                return true;
            case 1:
                if (!super.G0(bluetoothGatt)) {
                    return false;
                }
                this.f14146H1 = new ArrayList();
                for (int i12 = 65504; i12 < 65519; i12++) {
                    UUID uuidB4 = p254u6.b.b(i12);
                    BluetoothGattCharacteristic characteristic4 = this.f6336r0.getCharacteristic(uuidB4);
                    if (characteristic4 == null) {
                        if (this.f5329b) {
                            b.i("not found image version characteristic:" + uuidB4.toString());
                        }
                        this.f14147I1 = new ArrayList();
                        for (i10 = 65524; i10 < 65526; i10++) {
                            uuidB2 = p254u6.b.b(i10);
                            characteristic2 = this.f6336r0.getCharacteristic(uuidB2);
                            if (characteristic2 == null) {
                                if (this.f5329b) {
                                    b.i("not found image session size characteristic:" + uuidB2.toString());
                                }
                                return true;
                            }
                            if (this.f5329b) {
                                b.i("find image session size characteristic: " + uuidB2.toString());
                            }
                            ((ArrayList) this.f14147I1).add(characteristic2);
                        }
                        return true;
                    }
                    if (this.f5329b) {
                        b.i("find image version characteristic: " + uuidB4.toString());
                    }
                    ((ArrayList) this.f14146H1).add(characteristic4);
                }
                this.f14147I1 = new ArrayList();
                while (i10 < 65526) {
                    uuidB2 = p254u6.b.b(i10);
                    characteristic2 = this.f6336r0.getCharacteristic(uuidB2);
                    if (characteristic2 == null) {
                        if (this.f5329b) {
                            b.i("not found image session size characteristic:" + uuidB2.toString());
                        }
                        return true;
                    }
                    if (this.f5329b) {
                        b.i("find image session size characteristic: " + uuidB2.toString());
                    }
                    ((ArrayList) this.f14147I1).add(characteristic2);
                }
                return true;
            default:
                if (!super.G0(bluetoothGatt)) {
                    return false;
                }
                BluetoothGattCharacteristic characteristic5 = this.f6336r0.getCharacteristic(p254u6.b.b(65504));
                this.f14146H1 = characteristic5;
                if (characteristic5 == null) {
                    if (this.f5329b) {
                        b.i("not found image version characteristic:65504");
                    }
                } else if (this.f5329b) {
                    b.i("find image version characteristic: 65504");
                }
                BluetoothGattCharacteristic characteristic6 = this.f6336r0.getCharacteristic(p254u6.b.b(65524));
                this.f14147I1 = characteristic6;
                if (characteristic6 == null) {
                    if (this.f5328a) {
                        b.d("not found image session size characteristic:65524");
                    }
                } else if (this.f5328a) {
                    b.d("find image session size characteristic: 65524");
                }
                return true;
        }
    }

    @Override // Y6.g
    public void H0(int i3) throws OtaException {
        switch (this.f14145G1) {
            case 1:
                if (this.f5334h) {
                    throw new OtaException("user aborted", 4128);
                }
                b.j("<< OPCODE_DFU_REPORT_TARGET_IMAGE_INFO(0x06)", this.f5329b);
                int i10 = 0;
                Z(this.f6334p1, new byte[]{6, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)}, false);
                b.j("... Reading OPCODE_DFU_REPORT_TARGET_IMAGE_INFO(0x06) notification", this.f5329b);
                l lVarI0 = i0();
                int i11 = lVarI0 != null ? lVarI0.f6351d : 0;
                if ((i11 > 0 ? lVarI0.f6352e[0] : (byte) -2) != 1) {
                    b.k(String.format("0x%04X, Get target image info failed", Integer.valueOf(DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED)));
                    throw new OtaException("Get target image info failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(lVarI0.f6352e);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                if (i11 >= 11) {
                    i10 = byteBufferWrap.getInt(1);
                    this.f5319P = byteBufferWrap.getInt(5);
                    this.f5320Q = byteBufferWrap.getShort(9) & 65535;
                } else if (i11 >= 9) {
                    int i12 = byteBufferWrap.getShort(1) & 65535;
                    this.f5319P = byteBufferWrap.getInt(5);
                    this.f5320Q = 0;
                    i10 = i12;
                } else {
                    this.f5319P = 0;
                    this.f5320Q = 0;
                }
                b.j(String.format(Locale.US, "mOriginalFwVersion=%d, mImageUpdateOffset=0x%08X(%d), mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(i10), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5320Q), Integer.valueOf(this.f5320Q)), this.f5329b);
                return;
            default:
                super.H0(i3);
                return;
        }
    }

    @Override // Y6.g
    public void J0() {
        switch (this.f14145G1) {
            case 0:
                C0(new byte[]{4, 0});
                break;
            case 1:
            default:
                super.J0();
                break;
            case 2:
                C0(new byte[]{4, 0});
                break;
        }
    }

    public void L0() throws OtaException {
        byte[] bArr;
        int i3;
        if (v().f6777g < 6) {
            return;
        }
        ArrayList arrayList = this.w;
        if (arrayList == null || arrayList.size() <= 0) {
            bArr = null;
            i3 = 0;
        } else {
            bArr = new byte[this.w.size() * 6];
            i3 = 0;
            for (P6.a aVar : this.w) {
                byte[] bArr2 = aVar.f4075E;
                if (bArr2 != null && bArr2.length == 4) {
                    int i10 = i3 * 6;
                    int i11 = aVar.k;
                    bArr[i10] = (byte) (i11 & 255);
                    bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
                    System.arraycopy(bArr2, 0, bArr, i10 + 2, 4);
                    i3++;
                }
            }
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6334p1;
        int length = bArr.length;
        byte[] bArr3 = new byte[length + 2];
        bArr3[0] = (byte) 18;
        bArr3[1] = (byte) (i3 & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr3, 2, length);
        }
        Z(bluetoothGattCharacteristic, bArr3, false);
        if (this.f5328a) {
            b.d("... waiting OPCODE_DFU_CHECK_PUB_KEYS response");
        }
        l lVarI0 = i0();
        if (lVarI0 == null || lVarI0.f6351d <= 0 || lVarI0.f6352e[0] != 1) {
            b.k("check pub key failed");
            throw new OtaException("ERROR_DFU_PUB_KEYS_CONFLICT", DfuException.ERROR_DFU_PUB_KEYS_CONFLICT);
        }
    }

    public abstract boolean M0();

    public void N0() throws OtaException {
        if (((BluetoothGattCharacteristic) this.f14146H1) == null) {
            b.e("no ImageVersionCharacteristics to read", this.f5328a);
            v().x(null);
            return;
        }
        v().x(null);
        if (this.f5329b) {
            b.i("read image version : " + ((BluetoothGattCharacteristic) this.f14146H1).getUuid().toString());
        }
        byte[] bArrA0 = a0((BluetoothGattCharacteristic) this.f14146H1);
        if (bArrA0 != null) {
            v().d(bArrA0);
        }
    }

    public abstract boolean O0();

    public boolean P0() throws OtaException {
        this.f5316M = new k(this.f5330d);
        if (this.f6338t0 == null) {
            return false;
        }
        if (this.f5329b) {
            b.i("start to read remote device info");
        }
        byte[] bArrA0 = a0(this.f6338t0);
        if (bArrA0 == null) {
            if (this.f5328a) {
                b.i("read device info failed");
            }
            throw new OtaException("read remote device info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
        }
        v().t(bArrA0);
        a(v().f6744C);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0119  */
    /* JADX WARN: Code duplicated, block: B:53:0x0125  */
    public int Q0() {
        byte b10;
        int i3;
        int i10 = 0;
        if (v().f6756O && v().f6777g >= 4) {
            b.d(String.format(Locale.US, "binId=0x%04X, activeCompareVersionFlag=%d, inactiveCompareVersionFlag=%d", Integer.valueOf(this.x.f4093o), Integer.valueOf(this.x.x), Integer.valueOf(this.x.f4101y)));
            P6.a aVar = this.x;
            byte b11 = aVar.j;
            if (((b11 == 11 || b11 == 17 || b11 == 19) && aVar.f4093o == 520) || aVar.x == 0 || aVar.f4101y == 0) {
                int i11 = u().f6729i;
                byte[] bArr = this.x.f4099u;
                if (bArr == null || bArr.length != 32) {
                    b.i("invalid sha256:" + com.th3rdwave.safeareacontext.g.d(bArr));
                } else {
                    ArrayList<p099h7.b> arrayList = new ArrayList();
                    arrayList.add(new p099h7.b(i11, bArr));
                    new ArrayList();
                    int size = arrayList.size();
                    byte[] bArr2 = new byte[size * 34];
                    int i12 = 0;
                    for (p099h7.b bVar : arrayList) {
                        b.i(bVar.toString());
                        byte[] bArr3 = bVar.c;
                        if (bArr3.length >= 34) {
                            System.arraycopy(bArr3, 0, bArr2, i12, 34);
                        }
                        i12 += 34;
                    }
                    com.google.zxing.datamatrix.decoder.a aVar2 = new com.google.zxing.datamatrix.decoder.a();
                    aVar2.f22138b = size;
                    aVar2.c = bArr2;
                    p075f7.a aVar3 = new p075f7.a(8);
                    aVar3.f30387d = aVar2;
                    if (this.f5328a) {
                        b.i(aVar3.toString());
                    }
                    Z(this.f6334p1, aVar3.a(), false);
                    if (this.f5329b) {
                        b.d("... waiting OPCODE_DFU_CHECK_IMAGE response");
                    }
                    Y6.k kVarS0 = Y6.k.s0(i0());
                    if (kVarS0 != null && (b10 = kVarS0.f6349b) == 1) {
                        n nVarP = n.p(kVarS0.c);
                        if (this.f5328a) {
                            b.i(nVarP.toString());
                        }
                    }
                    if ((b10 & 1) == 1) {
                        b.e("current image's sha256 is same as the inactive bank image, need to skip", this.f5328a);
                        i10 = 1;
                    }
                    if ((b10 & 2) == 2) {
                        i3 = u().f6728h;
                        if (i3 != 1024 || i3 == 1040 || i3 == 1280 || i3 == 1538 || i3 == 2304) {
                            b.e("current image's sha256 is same as the active bank image, need to copy", this.f5328a);
                            return 2 | i10;
                        }
                        b.j(String.format("0x%04X not support copy image", Integer.valueOf(u().f6728h)), this.f5328a);
                        return i10;
                    }
                }
                b10 = 0;
                if ((b10 & 1) == 1) {
                    b.e("current image's sha256 is same as the inactive bank image, need to skip", this.f5328a);
                    i10 = 1;
                }
                if ((b10 & 2) == 2) {
                    i3 = u().f6728h;
                    if (i3 != 1024) {
                    }
                    b.e("current image's sha256 is same as the active bank image, need to copy", this.f5328a);
                    return 2 | i10;
                }
            }
        }
        return i10;
    }

    public void R0() throws OtaException {
        if (((BluetoothGattCharacteristic) this.f14147I1) == null) {
            b.e("no ImageSectionCharacteristics to read", this.f5328a);
            v().w(null);
            return;
        }
        if (this.f5329b) {
            b.i("read image section size : " + ((BluetoothGattCharacteristic) this.f14147I1).getUuid().toString());
        }
        byte[] bArrA0 = a0((BluetoothGattCharacteristic) this.f14147I1);
        if (bArrA0 != null) {
            v().w(bArrA0);
        }
    }

    public void S0() throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        b.e("isBufferCheckEnabled=" + v().k, this.f5328a);
        if (v().k) {
            if (this.f6334p1 == null) {
                b.l("no mControlPointCharacteristic found", this.f5328a);
            } else {
                b.e("<< OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE(0x09)", this.f5328a);
                Z(this.f6334p1, new byte[]{9}, false);
                try {
                    b.j("... Reading OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE notification", this.f5329b);
                    j jVarA = j.a(v().f6769b, v().f6777g, b0(1600L));
                    if (jVarA != null) {
                        if (jVarA.f6346a == 1) {
                            a(jVarA.f6347b);
                            if (jVarA.c) {
                                e0(jVarA.f6348d);
                            }
                        }
                    }
                    this.f5318O = 1;
                } catch (DfuException unused) {
                    b.k("enableBufferCheck failed, just think remote is normal function.");
                    this.f5307D = 0;
                    this.f5318O = 0;
                }
            }
            this.f5318O = 0;
        } else {
            this.f5318O = 0;
        }
        b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
    }

    public boolean T0() {
        int iA;
        int iA2;
        switch (this.f14145G1) {
            case 0:
                boolean z10 = false;
                while (!this.f5334h) {
                    try {
                        if (!M0() || (iA = A()) == 0) {
                            return false;
                        }
                        if (iA == 3) {
                            z10 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                        }
                        if (z10) {
                            return z10;
                        }
                    } catch (DfuException e10) {
                        b.k(R5.a.N(this.f5346v) + ", " + e10.toString());
                        g1(e10);
                    }
                }
                F(4128, true);
                return false;
            default:
                boolean z11 = false;
                while (!this.f5334h) {
                    try {
                        if (!O0()) {
                            return false;
                        }
                        p0();
                        L0();
                        int iQ0 = Q0();
                        if (iQ0 == 2) {
                            iA2 = U0();
                            if (iA2 == 1) {
                                b.d("validate failed during copy, switch to push flow");
                                iA2 = A();
                            }
                        } else if (iQ0 == 1) {
                            iA2 = Y0();
                            if (iA2 == 1) {
                                b.d("validate failed during skip, switch to push flow");
                                iA2 = A();
                            }
                        } else if (iQ0 == 3) {
                            iA2 = Y0();
                            if (iA2 == 1) {
                                b.d("validate failed during skip, switch to copy flow");
                                iA2 = U0();
                                if (iA2 == 1) {
                                    b.d("validate failed during copy, switch to push flow");
                                    iA2 = A();
                                }
                            }
                        } else {
                            iA2 = A();
                        }
                        if (iA2 == 0) {
                            return false;
                        }
                        if (iA2 == 3) {
                            if (v().f6756O && v().f6777g >= 5 && R()) {
                                W0();
                            }
                            z11 = true;
                        }
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused2) {
                        }
                        if (z11) {
                            return z11;
                        }
                    } catch (DfuException e11) {
                        b.k(R5.a.N(this.f5346v) + ", " + e11.toString());
                        int errCode = e11.getErrCode();
                        if (errCode == 4128) {
                            F(errCode, true);
                        } else {
                            if (errCode != 4097 && errCode != 265 && t0() && this.f5312I == 0) {
                                N();
                            }
                            F(errCode, false);
                        }
                    }
                }
                F(4128, true);
                return false;
        }
    }

    public int U0() throws OtaException {
        P6.a aVar;
        I(521);
        u().o();
        if (this.f5328a) {
            b.i("processCopyProcedure ...");
            b.i(u().toString());
        }
        try {
            k1(u().f6729i);
            u().l();
            G();
            B();
            if (u().k()) {
                b.j("no pendding image file to upload", this.f5329b);
                u().f6730l = this.f5304A;
                return 3;
            }
            b.e("has pending image file to upload", this.f5328a);
            if (v().f6755N == 1) {
                this.f5309F = this.f5310G;
                this.j = false;
                m();
                J0();
                C();
            } else if (v().f6755N == 3 && (aVar = this.f5347y) != null && z0(aVar, this.f5304A, v().f6745D * 4096)) {
                b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
                this.f5309F = null;
                this.j = true;
                m();
                A0();
                C();
            }
            return 2;
        } catch (DfuException unused) {
            return 1;
        }
    }

    public void V0() {
        switch (this.f14145G1) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f14146H1;
                if (arrayList == null || arrayList.size() <= 0) {
                    b.e("no ImageVersionCharacteristics to read", this.f5328a);
                    v().x(null);
                    return;
                }
                v().x(null);
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : (ArrayList) this.f14146H1) {
                    if (this.f5329b) {
                        b.i("read image version : " + bluetoothGattCharacteristic.getUuid().toString());
                    }
                    byte[] bArrA0 = a0(bluetoothGattCharacteristic);
                    if (bArrA0 != null) {
                        v().d(bArrA0);
                    }
                }
                return;
            default:
                byte[] bArrF = new byte[16];
                System.arraycopy(this.x.f4098t, 0, bArrF, 0, 12);
                int i3 = v().f6777g;
                if (v().f6780l) {
                    bArrF = f(bArrF, 0, 16);
                }
                c cVar = new c(1);
                cVar.f1725b = bArrF;
                if (this.f5328a) {
                    b.d(cVar.toString());
                }
                Z(this.f6334p1, cVar.a(), false);
                if (this.f5328a) {
                    b.i("... Reading OPCODE_DFU_START_DFU(0x01) notification");
                }
                byte b10 = i0().f6352e[0];
                if (b10 != 1) {
                    throw new OtaException("start dfu failed", b10 | 512);
                }
                return;
        }
    }

    public void W0() throws OtaException {
        if (S(ErrorCode.MSP_ERROR_INVALID_OPERATION)) {
            l1(ErrorCode.MSP_ERROR_INVALID_OPERATION);
        }
        if (S(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE)) {
            l1(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE);
        }
        if (S(10134)) {
            l1(10134);
        }
        if (S(10135)) {
            l1(10135);
        }
        if (S(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT)) {
            l1(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT);
        }
        if (S(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING)) {
            l1(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING);
        }
        if (S(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING)) {
            l1(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING);
        }
        if (S(10139)) {
            l1(10139);
        }
    }

    public boolean X0() {
        this.f5316M = new k(this.f5330d);
        if (this.f6338t0 == null) {
            return false;
        }
        if (this.f5329b) {
            b.i("start to read remote device info");
        }
        byte[] bArrA0 = a0(this.f6338t0);
        if (bArrA0 == null) {
            if (this.f5328a) {
                b.i("read device info failed");
            }
            throw new OtaException("read remote device info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
        }
        v().s(bArrA0);
        a(v().f6744C);
        return true;
    }

    public int Y0() throws OtaException, LoadFileException {
        if (this.f5334h) {
            E(4128);
            return 0;
        }
        I(521);
        b.e(String.format("otaWorkMode=0x%04X, ICType=%02X", Integer.valueOf(this.f5312I), Integer.valueOf(v().f6776f)), this.f5328a);
        b.i(u().toString());
        u().o();
        H0(u().f6729i);
        o0();
        b.j(String.format(Locale.US, "mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)), this.f5328a);
        if (this.f5319P == 0) {
            if (this.x.f4079I) {
                i1((byte) 3);
            } else {
                i1((byte) 0);
            }
        }
        if (this.f5319P >= u().f6722a) {
            b.j("Last send reach the bottom", this.f5329b);
        } else {
            m1(u().f6729i);
        }
        u().l();
        G();
        B();
        if (u().k()) {
            b.d("no pending image file to upload.");
            e1(u().f6729i, (byte) 1);
            u().f6730l = this.f5304A;
            return 3;
        }
        b.e("has pending image file to upload", this.f5328a);
        if (v().f6755N == 1) {
            e1(u().f6729i, (byte) 1);
            this.f5309F = this.f5310G;
            this.j = false;
            m();
            J0();
            C();
            return 2;
        }
        if (v().f6755N != 3) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        P6.a aVar = this.f5347y;
        if (aVar == null) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        if (!z0(aVar, this.f5304A, v().f6745D * 4096)) {
            e1(u().f6729i, (byte) 0);
            return 2;
        }
        b.e("make device to enter the ota advertiser mode, and let the app continue update image", this.f5328a);
        e1(u().f6729i, (byte) 1);
        this.f5309F = null;
        this.j = true;
        m();
        A0();
        C();
        return 2;
    }

    public void Z0() {
        switch (this.f14145G1) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f14147I1;
                byte[] bArr = null;
                if (arrayList == null || arrayList.size() <= 0) {
                    b.e("no ImageSectionCharacteristics to read", this.f5328a);
                    v().w(null);
                } else {
                    for (BluetoothGattCharacteristic bluetoothGattCharacteristic : (ArrayList) this.f14147I1) {
                        if (this.f5329b) {
                            b.i("read image section size : " + bluetoothGattCharacteristic.getUuid().toString());
                        }
                        byte[] bArrA0 = a0(bluetoothGattCharacteristic);
                        if (bArrA0 != null) {
                            if (bArr == null) {
                                bArr = bArrA0;
                            } else {
                                byte[] bArr2 = new byte[bArr.length + bArrA0.length];
                                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                                System.arraycopy(bArrA0, 0, bArr2, bArr.length, bArrA0.length);
                                bArr = bArr2;
                            }
                        }
                    }
                    v().w(bArr);
                }
                break;
            default:
                byte[] bArr3 = null;
                if (v().f6777g < 4) {
                    ArrayList arrayList2 = (ArrayList) this.f14146H1;
                    if (arrayList2 == null || arrayList2.size() <= 0) {
                        b.e("no ImageVersionCharacteristics to read", this.f5328a);
                    } else {
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic2 : (ArrayList) this.f14146H1) {
                            if (this.f5329b) {
                                b.i("read active image version : " + bluetoothGattCharacteristic2.getUuid().toString());
                            }
                            byte[] bArrA1 = a0(bluetoothGattCharacteristic2);
                            if (bArrA1 != null) {
                                if (bArr3 == null) {
                                    bArr3 = bArrA1;
                                } else {
                                    byte[] bArr4 = new byte[bArr3.length + bArrA1.length];
                                    System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                                    System.arraycopy(bArrA1, 0, bArr4, bArr3.length, bArrA1.length);
                                    bArr3 = bArr4;
                                }
                            }
                        }
                    }
                } else {
                    BluetoothGattService bluetoothGattService = this.f6336r0;
                    if (bluetoothGattService != null) {
                        BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(p254u6.b.b(65504));
                        if (characteristic != null) {
                            if (this.f5329b) {
                                b.i("read active image version : " + characteristic.getUuid().toString());
                            }
                            byte[] bArrA2 = a0(characteristic);
                            if (bArrA2 != null) {
                                bArr3 = bArrA2;
                            }
                        } else {
                            b.e(String.format("not found active image characteristic：0x%04X", 65504), this.f5328a);
                        }
                    } else {
                        b.l("ota gatt service is null", this.f5328a);
                    }
                }
                v().x(bArr3);
                break;
        }
    }

    public boolean a1() throws OtaException {
        this.f5316M = new k(this.f5330d);
        if (this.f6338t0 == null) {
            return false;
        }
        if (this.f5329b) {
            b.i("start to read remote device info");
        }
        byte[] bArrA0 = a0(this.f6338t0);
        if (bArrA0 == null) {
            if (this.f5328a) {
                b.i("read device info failed");
            }
            throw new OtaException("read remote device info failed", DfuException.ERROR_READ_DEVICE_INFO_ERROR);
        }
        v().p(bArrA0);
        a(v().f6744C);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01b5 A[Catch: IOException -> 0x037d, TryCatch #0 {IOException -> 0x037d, blocks: (B:69:0x01af, B:72:0x01b8, B:74:0x01bc, B:76:0x01d3, B:78:0x01da, B:83:0x0203, B:81:0x01e8, B:82:0x01f1, B:71:0x01b5), top: B:164:0x01af }] */
    public boolean b1() throws OtaException, LoadFileException {
        int iC;
        int i3;
        int i10;
        int iC2;
        boolean z10;
        int i11 = 0;
        if (!r0()) {
            return false;
        }
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        b.e("isBufferCheckEnabled=" + v().k, this.f5328a);
        int i12 = 1;
        if (v().k) {
            if (this.f6334p1 == null) {
                b.l("no mControlPointCharacteristic found", this.f5328a);
            } else {
                try {
                    j jVarA = j.a(v().f6769b, v().f6777g, w0(new byte[]{9}, 1600L, (byte) 9));
                    if (jVarA != null) {
                        if (jVarA.f6346a == 1) {
                            a(jVarA.f6347b);
                            if (jVarA.c) {
                                e0(jVarA.f6348d);
                            }
                        }
                    }
                    this.f5318O = 1;
                } catch (DfuException unused) {
                    b.k("enableBufferCheck failed, just think remote is normal function.");
                    this.f5307D = 0;
                    this.f5318O = 0;
                }
            }
            this.f5318O = 0;
        } else {
            this.f5318O = 0;
        }
        b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
        if (this instanceof b) {
            u0();
        }
        u().o();
        H0(u().f6729i);
        o0();
        if (v().f6777g >= 1) {
            s0();
        }
        int i13 = 3;
        if (this.f5319P == 0) {
            int i14 = this.x.r() + 1 > 16 ? 32 : 16;
            byte[] bArr = new byte[i14];
            P6.a aVar = this.x;
            System.arraycopy(aVar.f4098t, 0, bArr, 0, aVar.r());
            int iR = this.x.r();
            if (v().f6777g >= 4 && this.x.f4079I) {
                bArr[iR] = 3;
            }
            if (v().f6780l) {
                d(bArr, i14);
            }
            int i15 = v().f6777g;
            c cVar = new c(1);
            cVar.f1725b = bArr;
            if (this.f5329b) {
                b.i(cVar.toString());
            }
            byte b10 = v0((byte) 1, cVar.a()).f6352e[0];
            if (b10 != 1) {
                b.k(String.format("start dfu failed (0x%02X)", Byte.valueOf(b10)));
                throw new OtaException("start dfu failed", b10 | 512);
            }
        }
        int i16 = 12;
        if (this.f5319P - 12 >= u().f6722a) {
            b.j("Last send reach the bottom", this.f5328a);
        } else {
            x0(u().f6729i, this.f5319P);
            if (!m0()) {
                U();
                j(this.f5319P, false);
            }
            int i17 = 257;
            if (this.f5318O == 1) {
                BluetoothGatt bluetoothGatt = this.f6323i0;
                BluetoothGattCharacteristic bluetoothGattCharacteristic = this.v1;
                b.j(String.format("uploadFirmwareWithBufferCheck,MaxBufferSize=%d,MtuSize=%d", Integer.valueOf(this.f5321R), Integer.valueOf(this.f5322S)), this.f5328a);
                this.f5307D = 0;
                this.f5345u = false;
                int i18 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    int i19 = this.f5321R;
                    byte[] bArr2 = new byte[i19];
                    while (true) {
                        if (i18 <= 0) {
                            try {
                                if (!m0()) {
                                    V();
                                }
                            } catch (IOException unused2) {
                                throw new OtaException("Error while reading file", 257);
                            }
                        } else {
                            V();
                        }
                        int i20 = this.f5319P;
                        if (i20 == 0) {
                            System.arraycopy(this.x.f4088h, i11, bArr2, i11, i16);
                            int i21 = i19 - 12;
                            i10 = i13;
                            byte[] bArr3 = new byte[i21];
                            i3 = i12;
                            int iC3 = this.x.C(bArr3, i21);
                            if (iC3 > 0) {
                                System.arraycopy(bArr3, i11, bArr2, i16, iC3);
                                iC2 = iC3 + 12;
                            } else {
                                iC2 = i16;
                            }
                            u().m(i11);
                        } else {
                            i3 = i12;
                            i10 = i13;
                            iC2 = i20 == i16 ? this.x.C(bArr2, i19 - 12) : this.x.C(bArr2, Math.min(this.f5321R, this.x.F()));
                        }
                        int iB = u().b(iC2);
                        if (this.f5329b) {
                            b.i(u().toString());
                        }
                        if (iB <= 0) {
                            if (u().j()) {
                                b.e("image file has already been send over", this.f5328a);
                                i13 = i10;
                                i12 = i3;
                                break;
                            }
                            b.k("Error while reading file with size: " + iB);
                            throw new OtaException("Error while reading file", i17);
                        }
                        if (v().f6780l) {
                            d(bArr2, iB);
                        }
                        int i22 = this.f5322S;
                        byte[] bArr4 = new byte[i22];
                        int i23 = i11;
                        while (i23 < iB) {
                            int i24 = i18;
                            b.j("pos: " + i23 + ", checkImageBufferSize=" + iB, this.f5328a);
                            int iMin = Math.min(i22, iB - i23);
                            b.j("bufferSize: " + iMin, this.f5328a);
                            System.arraycopy(bArr2, i23, bArr4, 0, iMin);
                            X(bluetoothGatt, bluetoothGattCharacteristic, bArr4, iMin);
                            i23 += iMin;
                            h();
                            i18 = i24;
                            i22 = i22;
                        }
                        int i25 = i18;
                        short sE = p000a.b.e(bArr2, iB);
                        if (this.f5328a) {
                            b.d("<< OPCODE_DFU_REPORT_BUFFER_CRC(0x0A)");
                        }
                        byte b11 = (byte) (sE & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                        byte[] bArr5 = new byte[5];
                        bArr5[0] = 10;
                        bArr5[i3] = (byte) (iB & 255);
                        bArr5[2] = (byte) (iB >> 8);
                        bArr5[i10] = b11;
                        bArr5[4] = (byte) ((sE >> 8) & 255);
                        byte[] bArr6 = v0((byte) 10, bArr5).f6352e;
                        byte b12 = bArr6[0];
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr6);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        this.f5319P = byteBufferWrap.getInt(i3);
                        if (this.f5329b) {
                            b.d(String.format(Locale.US, "status:0x%02X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b12), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                        }
                        if (b12 == 1) {
                            z10 = true;
                        } else {
                            if (b12 != 5 && b12 != 6) {
                                throw new OtaException("DFU_STATUS_FLASH_ERASE_ERROR", b12 | 512);
                            }
                            z10 = false;
                        }
                        if (z10) {
                            i18 = 0;
                        } else {
                            u().a(0 - iB);
                            i18 = i25 + 1;
                            b.k("check failed, retransTimes: " + i18);
                        }
                        int i26 = i10;
                        if (i18 >= i26) {
                            b.k("Error while buffer check, reach max try times: " + i18 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        i13 = i26;
                        if (z10) {
                            i11 = 0;
                            i12 = 1;
                            i16 = 12;
                            i17 = 257;
                            break;
                        }
                        i11 = 0;
                        i12 = 1;
                        i16 = 12;
                        i17 = 257;
                    }
                }
            } else {
                BluetoothGatt bluetoothGatt2 = this.f6323i0;
                BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.v1;
                P6.a aVar2 = this.x;
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i27 = this.f5314K;
                byte[] bArr7 = new byte[i27];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    L();
                    if (this.f5328a) {
                        b.i(u().toString());
                    }
                    try {
                        if (u().f6723b == 0) {
                            int i28 = this.f5314K;
                            byte[] bArr8 = new byte[i28];
                            aVar2.C(bArr8, i28 - 12);
                            System.arraycopy(aVar2.f4088h, 0, bArr7, 0, 12);
                            System.arraycopy(bArr8, 0, bArr7, 12, this.f5314K - 12);
                            iC = this.f5314K;
                        } else {
                            iC = aVar2.C(bArr7, i27);
                        }
                        if (u().f() < this.f5314K) {
                            b.i("reach the end of the file, only read some");
                            iC = u().f();
                        }
                        if (iC <= 0) {
                            if (u().j()) {
                                b.d("image file has already been send over");
                                break;
                            }
                            b.k("Error while reading file with size: " + iC);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            k(bArr7, iC);
                        }
                        X(bluetoothGatt2, bluetoothGattCharacteristic2, bArr7, iC);
                        h();
                        l();
                    } catch (IOException unused3) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
            }
        }
        u().l();
        return true;
    }

    public void c1() throws OtaException {
        byte[] bArr = null;
        if (v().f6777g < 4) {
            ArrayList arrayList = (ArrayList) this.f14147I1;
            if (arrayList == null || arrayList.size() <= 0) {
                b.e("no ImageSectionCharacteristics to read", this.f5328a);
            } else {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : (ArrayList) this.f14147I1) {
                    if (this.f5329b) {
                        b.i("read image section size : " + bluetoothGattCharacteristic.getUuid().toString());
                    }
                    byte[] bArrA0 = a0(bluetoothGattCharacteristic);
                    if (bArrA0 != null) {
                        if (bArr == null) {
                            bArr = bArrA0;
                        } else {
                            byte[] bArr2 = new byte[bArr.length + bArrA0.length];
                            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                            System.arraycopy(bArrA0, 0, bArr2, bArr.length, bArrA0.length);
                            bArr = bArr2;
                        }
                    }
                }
            }
        } else {
            BluetoothGattService bluetoothGattService = this.f6336r0;
            if (bluetoothGattService != null) {
                BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(p254u6.b.b(65524));
                if (characteristic != null) {
                    if (this.f5329b) {
                        b.i("read image section size : " + characteristic.getUuid().toString());
                    }
                    byte[] bArrA1 = a0(characteristic);
                    if (bArrA1 != null) {
                        bArr = bArrA1;
                    }
                } else {
                    b.e(String.format("not found image section size characteristic：0x%04X", 65524), this.f5328a);
                }
            } else {
                b.l("ota gatt service is null", this.f5328a);
            }
        }
        v().w(bArr);
    }

    public void d1() throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        b.e("isBufferCheckEnabled=" + v().k, this.f5328a);
        if (v().k) {
            if (this.f6334p1 == null) {
                b.l("no mControlPointCharacteristic found", this.f5328a);
            } else {
                b.j("<< OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE(0x09)", this.f5329b);
                try {
                    j jVarA = j.a(v().f6769b, v().f6777g, w0(new byte[]{9}, 1600L, (byte) 9));
                    if (jVarA != null) {
                        if (jVarA.f6346a == 1) {
                            a(jVarA.f6347b);
                            if (jVarA.c) {
                                e0(jVarA.f6348d);
                            }
                        }
                    }
                    this.f5318O = 1;
                } catch (DfuException unused) {
                    b.k("enableBufferCheck failed, just think remote is normal function.");
                    this.f5307D = 0;
                    this.f5318O = 0;
                }
            }
            this.f5318O = 0;
        } else {
            this.f5318O = 0;
        }
        b.j("mRemoteOtaFunctionInfo=" + this.f5318O, this.f5329b);
    }

    public final void e1(int i3, byte b10) {
        switch (this.f14145G1) {
            case 0:
                int i10 = v().f6769b;
                int i11 = v().f6777g;
                Y6.n nVar = new Y6.n(0);
                nVar.c = i10;
                nVar.f6361d = i11;
                nVar.f6362e = i3;
                nVar.f6360b = b10;
                if (this.f5329b) {
                    b.d(nVar.toString());
                }
                byte b11 = v0((byte) 3, nVar.b()).f6352e[0];
                if (b11 != 1) {
                    b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b11)));
                    throw new OtaException("Validate FW failed", b11 | 512);
                }
                if (this.f5329b) {
                    b.d("Validate FW success");
                    return;
                }
                return;
            case 1:
                int i12 = v().f6769b;
                int i13 = v().f6777g;
                Y6.n nVar2 = new Y6.n(0);
                nVar2.c = i12;
                nVar2.f6361d = i13;
                nVar2.f6362e = i3;
                nVar2.f6360b = b10;
                if (this.f5328a) {
                    b.d(nVar2.toString());
                }
                Z(this.f6334p1, nVar2.b(), false);
                byte b12 = b0(p000a.b.l(u().f6722a)).f6352e[0];
                if (b12 != 1) {
                    b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b12)));
                    throw new OtaException("Validate FW failed", b12 | 512);
                }
                if (this.f5329b) {
                    b.d("Validate FW success");
                    return;
                }
                return;
            default:
                int i14 = v().f6769b;
                int i15 = v().f6777g;
                Y6.n nVar3 = new Y6.n(0);
                nVar3.c = i14;
                nVar3.f6361d = i15;
                nVar3.f6362e = i3;
                nVar3.f6360b = b10;
                if (this.f5328a) {
                    b.d(nVar3.toString());
                }
                Z(this.f6334p1, nVar3.b(), false);
                byte b13 = i0().f6352e[0];
                if (b13 != 1) {
                    b.k(String.format("0x%02X, Validate FW failed", Byte.valueOf(b13)));
                    throw new OtaException("Validate FW failed", b13 | 512);
                }
                if (this.f5329b) {
                    b.d("Validate FW success");
                    return;
                }
                return;
        }
    }

    public void f1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, P6.a aVar) throws OtaException {
        int iC;
        int iC2;
        switch (this.f14145G1) {
            case 1:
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
                    if (this.f5329b) {
                        b.i(u().toString());
                    }
                    try {
                        if (u().f6723b == 0) {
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
                            b.i("reach the end of the file, only read some");
                            iC = u().f();
                        }
                        if (iC <= 0) {
                            if (u().j()) {
                                b.d("image file has already been send over");
                                return;
                            }
                            b.k("Error while reading file with size: " + iC);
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
                return;
            default:
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i11 = this.f5314K;
                byte[] bArr3 = new byte[i11];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    L();
                    if (this.f5328a) {
                        b.i(u().toString());
                    }
                    try {
                        if (u().f6723b == 0) {
                            int i12 = this.f5314K;
                            byte[] bArr4 = new byte[i12];
                            aVar.C(bArr4, i12 - 12);
                            System.arraycopy(aVar.f4088h, 0, bArr3, 0, 12);
                            System.arraycopy(bArr4, 0, bArr3, 12, this.f5314K - 12);
                            iC2 = this.f5314K;
                        } else {
                            iC2 = aVar.C(bArr3, i11);
                        }
                        if (u().f() < this.f5314K) {
                            b.i("reach the end of the file, only read some");
                            iC2 = u().f();
                        }
                        if (iC2 <= 0) {
                            if (u().j()) {
                                b.d("image file has already been send over");
                                return;
                            }
                            b.k("Error while reading file with size: " + iC2);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            k(bArr3, iC2);
                        }
                        X(bluetoothGatt, bluetoothGattCharacteristic, bArr3, iC2);
                        h();
                        l();
                    } catch (IOException unused2) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
                return;
        }
    }

    public abstract void g1(DfuException dfuException);

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x007f A[RETURN] */
    public boolean h1(P6.a aVar, P6.a aVar2, int i3, int i10, int i11) {
        ArrayList arrayList;
        int iF;
        int i12;
        int i13 = aVar2.f4072B;
        if (i13 == 0) {
            if (aVar == null || aVar.f4072B == i13) {
                return false;
            }
            return true;
        }
        if (i13 != 1 && (arrayList = this.w) != null) {
            Iterator it = arrayList.iterator();
            if (!it.hasNext() || ((i12 = ((P6.a) it.next()).f4093o) != 517 && i12 != 519)) {
                iF = aVar2.F();
            } else if (i3 >= 0 && i3 < this.w.size()) {
                iF = 0;
                while (i3 < this.w.size()) {
                    P6.a aVar3 = (P6.a) this.w.get(i3);
                    if (aVar3.f4072B != aVar2.f4072B) {
                        break;
                    }
                    iF += aVar3.F();
                    i3++;
                }
            } else {
                iF = 0;
            }
        } else {
            iF = aVar2.F();
        }
        boolean z10 = this.f5328a;
        Locale locale = Locale.US;
        StringBuilder sbL = d.l(iF, i10, "totalRemainSize=", ", mBytesSentBuffer=", ", bufferSize=");
        sbL.append(i11);
        b.j(sbL.toString(), z10);
        if (iF + i10 > i11) {
            return true;
        }
        return false;
    }

    public void i1(byte b10) throws OtaException {
        int i3 = this.x.r() + 1 > 16 ? 32 : 16;
        byte[] bArr = new byte[i3];
        P6.a aVar = this.x;
        System.arraycopy(aVar.f4098t, 0, bArr, 0, aVar.r());
        bArr[this.x.r()] = b10;
        if (v().f6780l) {
            d(bArr, i3);
        }
        int i10 = v().f6777g;
        c cVar = new c(1);
        cVar.f1725b = bArr;
        if (this.f5329b) {
            b.d(cVar.toString());
        }
        Z(this.f6334p1, cVar.a(), false);
        if (this.f5329b) {
            b.i("... Reading OPCODE_DFU_START_DFU(0x01) notification");
        }
        byte b11 = i0().f6352e[0];
        if (b11 != 1) {
            throw new OtaException("start dfu failed", b11 | 512);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[Catch: IOException -> 0x01fc, TryCatch #1 {IOException -> 0x01fc, blocks: (B:12:0x0057, B:15:0x0060, B:17:0x0064, B:19:0x007a, B:21:0x0084, B:26:0x00ab, B:24:0x0090, B:25:0x0099, B:14:0x005d), top: B:150:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0253 A[Catch: IOException -> 0x03e5, TryCatch #0 {IOException -> 0x03e5, blocks: (B:85:0x024d, B:88:0x0256, B:90:0x025a, B:92:0x0277, B:94:0x027f, B:100:0x02ad, B:97:0x028d, B:98:0x0296, B:87:0x0253), top: B:148:0x024d }] */
    public void j1(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, P6.a aVar) throws OtaException, LoadFileException {
        byte[] bArr;
        int i3;
        boolean z10;
        int i10;
        int iC;
        boolean z11;
        int i11;
        BluetoothGatt bluetoothGatt2 = bluetoothGatt;
        String str = "<< OPCODE_DFU_REPORT_BUFFER_CRC(0x0A)";
        int i12 = 3;
        switch (this.f14145G1) {
            case 1:
                b.j("uploadFirmwareWithBufferCheck", this.f5328a);
                this.f5307D = 0;
                this.f5345u = false;
                int i13 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    byte[] bArr2 = new byte[this.f5321R];
                    while (true) {
                        b.j(String.format(Locale.US, "mCurrentMaxBufferSize=%d, mImageUpdateOffset=0x%08X(%d)", Integer.valueOf(this.f5321R), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)), this.f5328a);
                        if (i13 <= 0) {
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
                        int i14 = this.f5319P;
                        if (i14 == 0) {
                            int i15 = this.f5321R - this.f5320Q;
                            bArr = new byte[i15];
                            System.arraycopy(this.x.f4088h, 0, bArr, 0, 12);
                            int i16 = i15 - 12;
                            byte[] bArr3 = new byte[i16];
                            int iC2 = this.x.C(bArr3, i16);
                            if (iC2 > 0) {
                                System.arraycopy(bArr3, 0, bArr, 12, iC2);
                                i3 = iC2 + 12;
                            } else {
                                i3 = 12;
                            }
                            u().m(0);
                        } else {
                            int iC3 = i14 == 12 ? this.x.C(bArr2, bArr2.length - 12) : this.x.C(bArr2, Math.min(this.f5321R, this.x.F()));
                            bArr = bArr2;
                            i3 = iC3;
                        }
                        int iB = u().b(i3);
                        if (this.f5328a) {
                            b.d(u().toString());
                        }
                        if (iB <= 0) {
                            if (u().j()) {
                                b.h("image file has already been send over");
                                break;
                            }
                            b.k("Error while reading file with size: " + iB);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            d(bArr, iB);
                        }
                        int i17 = this.f5322S;
                        byte[] bArr4 = new byte[i17];
                        int i18 = 0;
                        while (i18 < iB) {
                            int iMin = Math.min(i17, iB - i18);
                            System.arraycopy(bArr, i18, bArr4, 0, iMin);
                            X(bluetoothGatt2, bluetoothGattCharacteristic, bArr4, iMin);
                            i18 += iMin;
                            h();
                            i13 = i13;
                        }
                        int i19 = i13;
                        short sE = p000a.b.e(bArr, iB);
                        if (this.f5329b) {
                            b.d("<< OPCODE_DFU_REPORT_BUFFER_CRC(0x0A)");
                        }
                        Z(this.f6334p1, new byte[]{10, (byte) (iB & 255), (byte) (iB >> 8), (byte) (sE & Http2CodecUtil.MAX_UNSIGNED_BYTE), (byte) ((sE >> 8) & 255)}, false);
                        byte[] bArr5 = i0().f6352e;
                        byte b10 = bArr5[0];
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr5);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        this.f5319P = byteBufferWrap.getInt(1);
                        if (this.f5329b) {
                            b.d(String.format(Locale.US, "status:0x%04X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b10), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                        }
                        if (b10 == 1) {
                            z10 = true;
                        } else {
                            if (b10 != 5 && b10 != 6) {
                                throw new OtaException("buffer check failed", b10 | 512);
                            }
                            z10 = false;
                        }
                        if (z10) {
                            i10 = 0;
                        } else {
                            u().a(0 - iB);
                            i10 = i19 + 1;
                            b.d("check failed, re-transTimes: " + i10);
                        }
                        if (i10 >= 3) {
                            b.k("Error while buffer check, reach max try times: " + i10 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        bluetoothGatt2 = bluetoothGatt;
                        if (z10) {
                            i13 = i10;
                        } else {
                            i13 = i10;
                            bArr2 = bArr;
                        }
                        break;
                    }
                }
                return;
            default:
                b.j("uploadFirmwareWithBufferCheck", this.f5328a);
                this.f5307D = 0;
                this.f5345u = false;
                int i20 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    int i21 = this.f5321R;
                    int i22 = 1;
                    byte[] bArr6 = new byte[i21];
                    while (true) {
                        boolean z12 = this.f5328a;
                        Locale locale = Locale.US;
                        int i23 = i20;
                        b.j("mCurrentMaxBufferSize=" + this.f5321R, z12);
                        if (i23 <= 0) {
                            try {
                                if (!m0()) {
                                    V();
                                }
                            } catch (IOException unused2) {
                                throw new OtaException("Error while reading file", 257);
                            }
                        } else {
                            V();
                        }
                        int i24 = this.f5319P;
                        if (i24 == 0) {
                            System.arraycopy(this.x.f4088h, 0, bArr6, 0, 12);
                            int i25 = i21 - 12;
                            byte[] bArr7 = new byte[i25];
                            int iC4 = this.x.C(bArr7, i25);
                            if (iC4 > 0) {
                                System.arraycopy(bArr7, 0, bArr6, 12, iC4);
                                iC = iC4 + 12;
                            } else {
                                iC = 12;
                            }
                            u().m(0);
                        } else {
                            iC = i24 == 12 ? this.x.C(bArr6, i21 - 12) : this.x.C(bArr6, Math.min(this.f5321R, this.x.F()));
                        }
                        int iB2 = u().b(iC);
                        if (this.f5328a) {
                            b.d(u().toString());
                        }
                        if (iB2 <= 0) {
                            if (!u().j()) {
                                b.k("Error while reading file with size: " + iB2);
                                throw new OtaException("Error while reading file", 257);
                            }
                            b.h("image file has already been send over");
                            i20 = i23;
                        }
                        if (v().f6780l) {
                            d(bArr6, iB2);
                        }
                        int i26 = this.f5322S;
                        byte[] bArr8 = new byte[i26];
                        int i27 = 0;
                        while (i27 < iB2) {
                            String str2 = str;
                            int iMin2 = Math.min(i26, iB2 - i27);
                            System.arraycopy(bArr6, i27, bArr8, 0, iMin2);
                            X(bluetoothGatt2, bluetoothGattCharacteristic, bArr8, iMin2);
                            i27 += iMin2;
                            h();
                            str = str2;
                            i26 = i26;
                        }
                        String str3 = str;
                        short sE2 = p000a.b.e(bArr6, iB2);
                        if (this.f5328a) {
                            b.d(str3);
                        }
                        byte b11 = (byte) (sE2 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                        byte[] bArr9 = bArr6;
                        byte[] bArr10 = new byte[5];
                        bArr10[0] = 10;
                        bArr10[i22] = (byte) (iB2 & 255);
                        bArr10[2] = (byte) (iB2 >> 8);
                        bArr10[i12] = b11;
                        bArr10[4] = (byte) ((sE2 >> 8) & 255);
                        Z(this.f6334p1, bArr10, false);
                        if (this.f5328a) {
                            b.d("... waiting OPCODE_DFU_REPORT_BUFFER_CRC(0x0A) response");
                        }
                        byte[] bArr11 = i0().f6352e;
                        byte b12 = bArr11[0];
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr11);
                        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                        this.f5319P = byteBufferWrap2.getInt(i22);
                        if (this.f5328a) {
                            b.d(String.format(Locale.US, "status:0x%02X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b12), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                        }
                        if (b12 == 1) {
                            z11 = true;
                        } else {
                            if (b12 != 5 && b12 != 6) {
                                throw new OtaException("DFU_STATUS_FLASH_ERASE_ERROR", b12 | 512);
                            }
                            z11 = false;
                        }
                        if (z11) {
                            i11 = 0;
                        } else {
                            u().a(0 - iB2);
                            i11 = i23 + 1;
                            b.k("check failed, retransTimes: " + i11);
                        }
                        if (i11 >= i12) {
                            b.k("Error while buffer check, reach max try times: " + i11 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        if (z11) {
                            i20 = i11;
                            str = str3;
                            i12 = 3;
                        } else {
                            i20 = i11;
                            str = str3;
                            bArr6 = bArr9;
                            i12 = 3;
                            i22 = 1;
                        }
                        break;
                    }
                }
                return;
        }
    }

    public void k1(int i3) throws OtaException {
        if (this.f5328a) {
            b.d(String.format("CopyImageReq(0x%02X) {", (byte) 12) + String.format(Locale.US, "\n\timageId=0x%04X", Integer.valueOf(i3)) + "\n}");
        }
        Z(this.f6334p1, new byte[]{12, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255)}, false);
        if (this.f5329b) {
            b.i("... Reading copy image notification");
        }
        byte b10 = i0().f6352e[0];
        if (b10 == 1) {
            return;
        }
        b.k(String.format("copyImage failed, status=0x%02X", Byte.valueOf(b10)));
        throw new OtaException("copyImage failed", DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
    }

    public void l1(int i3) throws OtaException {
        I(521);
        u().o();
        if (this.f5329b) {
            b.i(String.format("forceCopyProcedure, imageId=0x%04X", Integer.valueOf(i3)));
            b.i(u().toString());
        }
        k1(i3);
        u().l();
        G();
    }

    public void m1(int i3) throws LoadFileException {
        if (this.f5319P == 0 && r()) {
            this.f5319P = 12;
            Locale locale = Locale.US;
            b.i("skip image header (12)");
        }
        x0(i3, this.f5319P);
        if (m0()) {
            return;
        }
        U();
        j(this.f5319P, false);
    }

    @Override // V6.a
    public boolean r() {
        switch (this.f14145G1) {
            case 1:
                return v().f6777g < 2;
            case 2:
                return false;
            default:
                return super.r();
        }
    }
}
