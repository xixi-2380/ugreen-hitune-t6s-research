package p006a7;

import P6.a;
import Y6.g;
import Y6.l;
import Z6.k;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.util.CHexConver;
import com.realsil.sdk.dfu.DfuException;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import p167n.B;
import p270w6.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends g {

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public ArrayList f7362G1;

    @Override // Y6.g
    public final synchronized void B0(l lVar) {
        try {
            int i3 = lVar.c;
            if (i3 == 7) {
                y0(lVar);
                return;
            }
            if (i3 == 8) {
                M(lVar.f6351d >= 1 ? lVar.f6352e[0] : (byte) 0);
                return;
            }
            synchronized (this.f5315L) {
                this.f6324j0 = lVar;
                this.f6325l0 = true;
                this.f5315L.notifyAll();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // V6.a
    public final void F(int i3, boolean z10) {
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
    }

    @Override // Y6.g
    public final boolean G0(BluetoothGatt bluetoothGatt) {
        if (!super.G0(bluetoothGatt)) {
            return false;
        }
        this.f7362G1 = new ArrayList();
        for (int i3 = 65504; i3 < 65519; i3++) {
            UUID uuidB = p254u6.b.b(i3);
            BluetoothGattCharacteristic characteristic = this.f6336r0.getCharacteristic(uuidB);
            if (characteristic == null) {
                if (!this.f5329b) {
                    break;
                }
                F6.b.i("not found image version characteristic:" + uuidB.toString());
                return true;
            }
            if (this.f5329b) {
                F6.b.i("find image version characteristic: " + uuidB.toString());
            }
            this.f7362G1.add(characteristic);
        }
        return true;
    }

    public abstract boolean L0();

    public final void M0() {
        this.f5335i = false;
        I(517);
        try {
            Thread.sleep(1500L);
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
            v().r(bArrA0);
            a(v().f6744C);
        }
        if (this.f6339u0 != null) {
            if (this.f5328a) {
                F6.b.i("start to read remote dev Mac Addr info");
            }
            v().m(a0(this.f6339u0));
        }
        ArrayList arrayList = this.f7362G1;
        byte[] bArr = null;
        if (arrayList == null || arrayList.isEmpty()) {
            v().x(null);
            F6.b.j("no ImageVersionCharacteristics to read", this.f5329b);
        } else {
            for (BluetoothGattCharacteristic bluetoothGattCharacteristic : this.f7362G1) {
                if (this.f5328a) {
                    F6.b.i("read image version : " + bluetoothGattCharacteristic.getUuid().toString());
                } else {
                    F6.b.i("read image version");
                }
                byte[] bArrA1 = a0(bluetoothGattCharacteristic);
                if (bArrA1 != null) {
                    if (bArr == null) {
                        bArr = bArrA1;
                    } else {
                        byte[] bArr2 = new byte[bArr.length + bArrA1.length];
                        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                        System.arraycopy(bArrA1, 0, bArr2, bArr.length, bArrA1.length);
                        bArr = bArr2;
                    }
                }
            }
            v().x(bArr);
        }
        if (this.f5328a) {
            F6.b.d(v().toString());
        }
        U();
        this.f5335i = true;
        F6.b.d("Ota Environment prepared.");
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0332 A[Catch: IOException -> 0x0556, TryCatch #1 {IOException -> 0x0556, blocks: (B:130:0x032c, B:133:0x0335, B:135:0x0339, B:137:0x034c, B:142:0x0371, B:140:0x0356, B:141:0x035f, B:132:0x0332), top: B:236:0x032c }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:188:0x0513  */
    /* JADX WARN: Code duplicated, block: B:190:0x0517  */
    /* JADX WARN: Code duplicated, block: B:193:0x0527 A[LOOP:3: B:125:0x0304->B:193:0x0527, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x0536 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x051b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Failed to calculate best type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:582)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:582)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:820)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r11v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 ??, new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r11v14 byte[]
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v14 byte[], new type: byte[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Instruction removed from duplicated block: B:186:0x04f5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean N0() throws OtaException, LoadFileException {
        int i3;
        a aVar;
        char c;
        byte b10;
        int iC;
        int iC2;
        byte b11;
        char c10;
        boolean z10;
        int i10;
        byte[] bArr;
        int i11 = 0;
        if (!r0()) {
            return false;
        }
        int i12 = 7;
        byte b12 = 1;
        if (v().f6771c0) {
            Random random = new Random();
            StringBuilder sb2 = new StringBuilder();
            for (int i13 = 0; i13 < 32; i13++) {
                sb2.append(CHexConver.f23459b.charAt(random.nextInt(16)));
            }
            byte[] bArrD = com.th3rdwave.safeareacontext.g.D(sb2.toString());
            byte[] bArrF = f(bArrD, 0, bArrD.length);
            if (bArrD.length <= 0) {
                bArr = bArrD;
            } else {
                bArr = new byte[bArrD.length];
                for (int i14 = 0; i14 < bArrD.length; i14++) {
                    bArr[i14] = (byte) (bArrD[i14] + 1);
                }
            }
            byte[] bArrF2 = f(bArr, 0, bArr.length);
            D1.e eVar = new D1.e(i12, (boolean) (null == true ? 1 : 0));
            eVar.f801b = bArrD;
            eVar.c = bArrF;
            eVar.f802d = bArr;
            eVar.f803e = bArrF2;
            if (this.f5329b) {
                F6.b.i(eVar.toString());
            }
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f6334p1;
            byte[] bArr2 = new byte[17];
            bArr2[0] = 14;
            if (bArrF != null && bArrF.length >= 16) {
                System.arraycopy(bArrF, 0, bArr2, 1, 16);
            }
            Z(bluetoothGattCharacteristic, bArr2, false);
            Y6.k kVarS0 = Y6.k.s0(i0());
            if (kVarS0 == null || kVarS0.f6349b != 1) {
                F6.b.k("hand shake failed");
                throw new OtaException("hand shake failed", DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
            }
            byte[] bArr3 = kVarS0.c;
            if (bArr3 == null || bArr3.length <= 0) {
                F6.b.k("hand shake failed, invalid response");
                throw new OtaException("hand shake failed", DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
            }
            if (!Arrays.equals(bArr3, bArrF2)) {
                F6.b.k("hand shake failed, conflict data");
                throw new OtaException("hand shake failed", DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
            }
            F6.b.e("hand shake OK", this.f5328a);
        }
        if (this.f5328a) {
            F6.b.d("isBufferCheckEnabled=" + v().k);
        }
        int i15 = 3;
        if (v().k) {
            if (this.f6334p1 == null) {
                F6.b.k("no mControlPointCharacteristic found");
            } else {
                F6.b.j("<< OPCODE_DFU_ENABLE_BUFFER_CHECK_MODE(0x09)", this.f5329b);
                try {
                    byte[] bArr4 = w0(new byte[]{9}, 1600L, (byte) 9).f6352e;
                    if (bArr4[0] == 1) {
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr4);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        int i16 = (((short) (byteBufferWrap.get(2) & 255)) << 8) | ((short) (byteBufferWrap.get(1) & 255));
                        int i17 = ((short) (byteBufferWrap.get(3) & 255)) | (((short) (byteBufferWrap.get(4) & 255)) << 8);
                        if (this.f5328a) {
                            F6.b.i("maxBufferSize=" + i16 + ", bufferCheckMtuSize=" + i17);
                        }
                        a(i16);
                        e0(i17);
                        i3 = 1;
                    }
                } catch (DfuException unused) {
                    F6.b.k("Read DFU_REPORT_OTA_FUNCTION_VERSION failed, just think remote is normal function.");
                    this.f5307D = 0;
                }
                this.f5318O = i3;
            }
            i3 = 0;
            this.f5318O = i3;
        } else {
            this.f5318O = 0;
        }
        if (this.f5328a) {
            B.k(new StringBuilder("mRemoteOtaFunctionInfo="), this.f5318O);
        }
        if (this instanceof c) {
            u0();
        }
        u().o();
        if (v().f6777g == 2 || v().f6777g == 4) {
            int i18 = u().f6729i;
            ArrayList arrayList = this.w;
            if (arrayList == null) {
                c = 2;
                b10 = 6;
            } else {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        aVar = null;
                        break;
                    }
                    aVar = (a) it.next();
                } while (aVar.k != i18);
                if (aVar == null) {
                    c = 2;
                    b10 = 6;
                } else {
                    int i19 = aVar.k;
                    long j = aVar.f4090l;
                    F6.b.i(String.format("<< OPCODE_DFU_CHECK_IMAGE(0x%02X)", (byte) 13));
                    c = 2;
                    b10 = 6;
                    Z(this.f6334p1, new byte[]{13, (byte) (i19 & 255), (byte) ((i19 >> 8) & 255), (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)}, false);
                    if (this.f5328a) {
                        F6.b.i("... Reading OPCODE_DFU_CHECK_IMAGE notification");
                    }
                    byte b13 = i0().f6352e[0];
                    if (b13 != 1) {
                        F6.b.k(String.format("0x%02X: check image failed", Byte.valueOf(b13)));
                        throw new OtaException("check image failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
                    }
                }
            }
        } else {
            c = 2;
            b10 = 6;
        }
        H0(u().f6729i);
        o0();
        if (this.f5319P == 0) {
            F6.b.j(String.format("specVersion=0x%04X, compressed=%b", Integer.valueOf(v().f6777g), Boolean.valueOf(this.x.f4079I)), this.f5328a);
            if (v().f6777g < 5 || !this.x.f4079I) {
                P0((byte) 0);
            } else {
                P0((byte) 4);
            }
        }
        int i20 = 12;
        if (this.f5319P - 12 >= u().f6722a) {
            F6.b.e("Last send reach the bottom", this.f5328a);
        } else {
            int i21 = u().f6729i;
            if (this.f5319P == 0 && r()) {
                this.f5319P = 12;
                if (this.f5329b) {
                    Locale locale = Locale.US;
                    F6.b.i("skip image header (12)");
                }
            }
            x0(i21, this.f5319P);
            if (!m0()) {
                U();
                j(this.f5319P, false);
            }
            if (this.f5329b) {
                F6.b.i(u().toString());
            }
            int i22 = 257;
            if (this.f5318O == 1) {
                BluetoothGatt bluetoothGatt = this.f6323i0;
                BluetoothGattCharacteristic bluetoothGattCharacteristic2 = this.v1;
                this.f5307D = 0;
                this.f5345u = false;
                int i23 = 0;
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    int i24 = this.f5321R;
                    byte[] bArr5 = new byte[i24];
                    int i25 = i15;
                    while (true) {
                        if (this.f5328a) {
                            Locale locale2 = Locale.US;
                            F6.b.i("uploadFirmwareWithBufferCheck.<" + i23 + "> mCurrentMaxBufferSize=" + this.f5321R);
                        }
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
                        int i26 = this.f5319P;
                        if (i26 == 0) {
                            System.arraycopy(this.x.f4088h, i11, bArr5, i11, i20);
                            int i27 = i24 - 12;
                            byte[] bArr6 = new byte[i27];
                            int iC3 = this.x.C(bArr6, i27);
                            if (iC3 > 0) {
                                System.arraycopy(bArr6, i11, bArr5, i20, iC3);
                                iC2 = iC3 + 12;
                            } else {
                                iC2 = i20;
                            }
                        } else {
                            iC2 = i26 == i20 ? this.x.C(bArr5, i24 - 12) : this.x.C(bArr5, Math.min(this.f5321R, this.x.F()));
                        }
                        int iB = u().b(iC2);
                        if (this.f5328a) {
                            F6.b.d(u().toString());
                        }
                        if (iB <= 0) {
                            if (u().j()) {
                                F6.b.h("image file has already been send over");
                                i15 = i25;
                                b12 = b12;
                                break;
                            }
                            F6.b.k("Error while reading file with size: " + iB);
                            throw new OtaException("Error while reading file", i22);
                        }
                        if (v().f6780l) {
                            d(bArr5, iB);
                        }
                        int i28 = this.f5322S;
                        byte[] bArr7 = new byte[i28];
                        int i29 = i11;
                        while (i29 < iB) {
                            int iMin = Math.min(i28, iB - i29);
                            System.arraycopy(bArr5, i29, bArr7, i11, iMin);
                            X(bluetoothGatt, bluetoothGattCharacteristic2, bArr7, iMin);
                            int i30 = i29 + iMin;
                            h();
                            int i31 = i11;
                            if (t().f6689I.c > 0) {
                                try {
                                    Thread.sleep(t().f6689I.c);
                                } catch (InterruptedException unused3) {
                                }
                            }
                            i11 = i31;
                            i29 = i30;
                        }
                        int i32 = i11;
                        int i33 = iB / 2;
                        int i34 = i32;
                        int i35 = i34;
                        while (i34 < i33) {
                            int i36 = i34 * 2;
                            i35 = (short) (i35 ^ ((short) ((bArr5[i36] & Http2CodecUtil.MAX_UNSIGNED_BYTE) | (bArr5[i36 + 1] << 8))));
                            i34++;
                        }
                        short s10 = (short) (((i35 & 255) << 8) | ((65280 & i35) >> 8));
                        if (this.f5329b) {
                            StringBuilder sb3 = new StringBuilder("<< ");
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(String.format("ReportBufferCheckResultCmd(0x%04X) {", (byte) 10));
                            sb3.append(AbstractC1141j.r(Locale.US, "\n\tbufferSize=%d, crc16=0x%02X", new Object[]{Integer.valueOf(iB), Integer.valueOf(s10)}, sb4, "\n}"));
                            F6.b.d(sb3.toString());
                        }
                        byte b14 = (byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                        byte[] bArr8 = new byte[5];
                        bArr8[i32] = r6;
                        bArr8[b12] = (byte) (iB & 255);
                        bArr8[c] = (byte) (iB >> 8);
                        bArr8[i25] = b14;
                        bArr8[4] = (byte) ((s10 >> 8) & 255);
                        Y6.k kVarS1 = Y6.k.s0(v0((byte) 10, bArr8));
                        if (kVarS1 != null) {
                            byte b15 = kVarS1.f6349b;
                            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(kVarS1.c);
                            byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                            this.f5319P = byteBufferWrap2.getInt(i32);
                            if (this.f5328a) {
                                F6.b.d(String.format(Locale.US, "status:0x%02X, mImageUpdateOffset=0x%08X(%d)", Byte.valueOf(b15), Integer.valueOf(this.f5319P), Integer.valueOf(this.f5319P)));
                            }
                            if (b15 != b12) {
                                c10 = 5;
                                b11 = b10;
                                if (b15 != 5 && b15 != b11) {
                                    throw new OtaException("DFU_STATUS_FLASH_ERASE_ERROR", b15 | 512);
                                }
                            } else {
                                b11 = b10;
                                c10 = 5;
                                z10 = true;
                            }
                            if (z10) {
                                i23 = 0;
                            } else {
                                u().a(-iB);
                                i23++;
                                F6.b.k("check failed, retransTimes: " + i23);
                            }
                            i10 = i25;
                            if (i23 < i10) {
                                F6.b.k("Error while buffer check, reach max try times: " + i23 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                                throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                            }
                            b10 = b11;
                            if (z10) {
                                bluetoothGatt = bluetoothGatt;
                                i11 = 0;
                                b12 = 1;
                                i22 = 257;
                                i15 = i10;
                                i20 = 12;
                                break;
                            }
                            i25 = i10;
                            bluetoothGatt = bluetoothGatt;
                            bArr5 = bArr5;
                            i11 = 0;
                            i20 = 12;
                            b12 = 1;
                            i22 = 257;
                        } else {
                            b11 = b10;
                            c10 = 5;
                        }
                        z10 = false;
                        if (z10) {
                            u().a(-iB);
                            i23++;
                            F6.b.k("check failed, retransTimes: " + i23);
                        } else {
                            i23 = 0;
                        }
                        i10 = i25;
                        if (i23 < i10) {
                            F6.b.k("Error while buffer check, reach max try times: " + i23 + ", MAX_BUFFER_CHECK_RETRANS_TIME: 3");
                            throw new OtaException("Error while buffer check", DfuException.ERROR_BUFFER_CHECK_REACH_MAX_RETRY_TIMES);
                        }
                        b10 = b11;
                        if (z10) {
                            bluetoothGatt = bluetoothGatt;
                            i11 = 0;
                            b12 = 1;
                            i22 = 257;
                            i15 = i10;
                            i20 = 12;
                            break;
                            break;
                        }
                        i25 = i10;
                        bluetoothGatt = bluetoothGatt;
                        bArr5 = bArr5;
                        i11 = 0;
                        i20 = 12;
                        b12 = 1;
                        i22 = 257;
                    }
                }
            } else {
                BluetoothGatt bluetoothGatt2 = this.f6323i0;
                BluetoothGattCharacteristic bluetoothGattCharacteristic3 = this.v1;
                a aVar2 = this.x;
                F6.b.j("uploadFirmwareImageForBeeUpdate", this.f5328a);
                o();
                this.f5307D = 0;
                this.f5345u = false;
                int i37 = this.f5314K;
                byte[] bArr9 = new byte[i37];
                while (!this.f5345u) {
                    if (this.f5334h) {
                        throw new OtaException("user aborted", 4128);
                    }
                    L();
                    if (this.f5328a) {
                        F6.b.i(u().toString());
                    }
                    try {
                        if (u().f6723b == 0) {
                            int i38 = this.f5314K;
                            byte[] bArr10 = new byte[i38];
                            aVar2.C(bArr10, i38 - 12);
                            System.arraycopy(aVar2.f4088h, 0, bArr9, 0, 12);
                            System.arraycopy(bArr10, 0, bArr9, 12, this.f5314K - 12);
                            iC = this.f5314K;
                        } else {
                            iC = aVar2.C(bArr9, i37);
                        }
                        if (u().f() < this.f5314K) {
                            F6.b.i("reach the end of the file, only read some");
                            iC = u().f();
                        }
                        if (iC <= 0) {
                            if (u().j()) {
                                F6.b.h("image file has already been send over");
                                break;
                            }
                            F6.b.f("Error while reading file with size: " + iC);
                            throw new OtaException("Error while reading file", 257);
                        }
                        if (v().f6780l) {
                            k(bArr9, iC);
                        }
                        X(bluetoothGatt2, bluetoothGattCharacteristic3, bArr9, iC);
                        h();
                        l();
                    } catch (IOException unused4) {
                        throw new OtaException("Error while reading file", 257);
                    }
                }
            }
        }
        u().l();
        G();
        I0(u().f6729i);
        return true;
    }

    public final void O0(DfuException dfuException) {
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

    public final void P0(byte b10) throws OtaException {
        F6.b.j(String.format("<< OPCODE_DFU_START_DFU(%d)", Byte.valueOf(b10)), this.f5328a);
        byte[] bArr = new byte[16];
        System.arraycopy(this.x.f4098t, 0, bArr, 0, 12);
        bArr[12] = b10;
        byte[] bArr2 = new byte[17];
        bArr2[0] = 1;
        if (v().f6780l) {
            System.arraycopy(f(bArr, 0, 16), 0, bArr2, 1, 16);
        } else {
            System.arraycopy(bArr, 0, bArr2, 1, 16);
        }
        Z(this.f6334p1, bArr2, false);
        if (this.f5329b) {
            F6.b.i("... Reading OPCODE_DFU_START_DFU(0x01) notification");
        }
        byte b11 = i0().f6352e[0];
        if (b11 != 1) {
            if (b11 == 2) {
                throw new OtaException("start dfu failed", b11 | 512);
            }
            F6.b.k(String.format("0x%02X(not supported), start dfu failed", Byte.valueOf(b11)));
            throw new OtaException("start dfu failed", DfuException.ERROR_OPCODE_RESPONSE_NOT_SUPPORTED);
        }
    }

    @Override // Y6.f, V6.a
    public final void q() {
        super.q();
        try {
            int iZ = z();
            if (iZ != 0) {
                E(iZ);
                return;
            }
            L0();
            n(this.x);
            if (this.f5328a) {
                F6.b.d("GattDfuTaskX0000 stopped");
            }
            if (this.f5346v == 525) {
                I(259);
            }
        } catch (Exception e10) {
            F6.b.k(e10.toString());
            E(0);
        }
    }

    @Override // V6.a
    public final boolean r() {
        return v().f6777g < 4;
    }
}
