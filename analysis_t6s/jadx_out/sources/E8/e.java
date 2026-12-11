package E8;

import F8.o;
import F8.q;
import Nb.y;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import com.google.common.reflect.x;
import com.polidea.rxandroidble3.exceptions.BleDisconnectedException;
import com.realsil.sdk.bbpro.params.Mmi;
import com.topstep.fitcloud.sdk.exception.FcAuthException;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.exception.FcFormatException;
import com.topstep.fitcloud.sdk.exception.FcUnSupportFeatureException;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.wearkit.base.connector.ConnectorState;
import io.reactivex.rxjava3.internal.schedulers.n;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.h;
import p149l8.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1330b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(int i3, Object obj, Object obj2) {
        this.f1329a = i3;
        this.f1330b = obj;
        this.c = obj2;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        Object cVar;
        io.reactivex.rxjava3.internal.operators.single.b bVarC;
        switch (this.f1329a) {
            case 0:
                p149l8.a it = (p149l8.a) obj;
                kotlin.jvm.internal.h.g(it, "it");
                byte[] bArr = it.c;
                if (bArr == null || bArr.length < 1) {
                    throw new FcFormatException(it);
                }
                byte b10 = bArr[0];
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#AuthOperation");
                bVar.e("doBindAuth result:%s", Byte.valueOf(b10));
                if (b10 == 0) {
                    ((i) this.f1330b).f1340e = true;
                    i iVar = (i) this.f1330b;
                    iVar.f1341f = iVar.f(((p161m8.d) this.c).f35899a);
                    bVar.o("Fc#AuthOperation");
                    bVar.e("Auth bind:%s", ((i) this.f1330b).f1341f);
                    return kotlin.m.f33901a;
                }
                byte b11 = 2;
                if (b10 != 2) {
                    b11 = 3;
                    if (b10 != 3) {
                        b11 = 5;
                        if (b10 != 5) {
                            b11 = -1;
                        }
                    }
                }
                throw new FcAuthException(b11);
            case 1:
                kotlin.jvm.internal.h.g((kotlin.m) obj, "it");
                o oVar = ((q) this.f1330b).f1773b;
                if (oVar == null) {
                    return new io.reactivex.rxjava3.internal.operators.completable.c(new BleDisconnectedException(), 2);
                }
                F8.c cVar2 = (F8.c) this.c;
                if (oVar.f1763n) {
                    return io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                }
                oVar.f1763n = true;
                byte[] bArr2 = cVar2.f1725b;
                kotlin.jvm.internal.h.d(bArr2);
                byte[] bArr3 = new byte[1024];
                byte b12 = 0;
                System.arraycopy(bArr2, 0, bArr3, 0, 1024);
                oVar.f1757f = bArr3;
                byte[] bArr4 = new byte[4];
                System.arraycopy(bArr2, 12, bArr4, 0, 4);
                oVar.f1755d = (bArr4[0] & 255) | ((bArr4[1] & 255) << 8) | ((bArr4[2] & 255) << 16) | ((bArr4[3] & 255) << 24);
                byte[] bArr5 = new byte[2];
                System.arraycopy(bArr2, 16, bArr5, 0, 2);
                oVar.f1756e = (short) ((bArr5[1] << 8) | (bArr5[0] & 255));
                int length = bArr2.length - 1024;
                byte[] bArr6 = new byte[length];
                System.arraycopy(bArr2, 1024, bArr6, 0, length);
                oVar.f1758g = bArr6;
                byte[] bArr7 = new byte[1024];
                System.arraycopy(bArr2, 0, bArr7, 0, 1024);
                byte b13 = bArr7[19];
                int i3 = 32;
                byte b14 = 0;
                for (int i10 = 0; i10 < b13 && i3 < 1024; i10++) {
                    byte b15 = bArr7[i3];
                    byte b16 = bArr7[i3 + 1];
                    if (i10 == 0) {
                        b14 = b16;
                    } else if (b14 != b16) {
                        io.reactivex.rxjava3.internal.operators.completable.c cVar3 = new io.reactivex.rxjava3.internal.operators.completable.c(new F8.i(oVar, b12), 0);
                        n nVar = io.reactivex.rxjava3.schedulers.e.c;
                        Objects.requireNonNull(nVar, "scheduler is null");
                        return new io.reactivex.rxjava3.internal.operators.completable.f(cVar3, nVar, 1);
                    }
                    i3 += b15;
                }
                b12 = b14;
                io.reactivex.rxjava3.internal.operators.completable.c cVar4 = new io.reactivex.rxjava3.internal.operators.completable.c(new F8.i(oVar, b12), 0);
                n nVar2 = io.reactivex.rxjava3.schedulers.e.c;
                Objects.requireNonNull(nVar2, "scheduler is null");
                return new io.reactivex.rxjava3.internal.operators.completable.f(cVar4, nVar2, 1);
            case 2:
                ((Number) obj).longValue();
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f1330b;
                if (bluetoothDevice.getBondState() == 12) {
                    return Integer.valueOf(((BluetoothProfile) this.c).getConnectionState(bluetoothDevice));
                }
                throw new IllegalStateException("Bond lost during profile connection for " + bluetoothDevice.getAddress());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) this.c;
                return iIntValue == 2 ? io.reactivex.rxjava3.internal.operators.completable.d.f32758a : new io.reactivex.rxjava3.internal.operators.completable.c(new Q8.g(2, bluetoothDevice2), 3).b(((x) this.f1330b).i(bluetoothDevice2));
            case 4:
                BluetoothDevice device = (BluetoothDevice) obj;
                kotlin.jvm.internal.h.g(device, "device");
                ((p210q8.i) this.f1330b).c.c(true);
                return new p210q8.d((File) this.c, device);
            case 5:
                File file = (File) obj;
                kotlin.jvm.internal.h.g(file, "file");
                p210q8.i iVar2 = (p210q8.i) this.f1330b;
                iVar2.f37451f.onNext(new p210q8.b(FcDfuManager$DfuState.PREPARE_DFU, -1));
                p034c8.e connector = iVar2.c;
                kotlin.jvm.internal.h.g(connector, "connector");
                FcDfuManager$DfuType dfuType = (FcDfuManager$DfuType) this.c;
                kotlin.jvm.internal.h.g(dfuType, "dfuType");
                M8.j jVar = connector.f14163f;
                if (jVar.h() == ConnectorState.CONNECTED) {
                    io.reactivex.rxjava3.internal.operators.single.d dVarD = R5.a.a(connector.k.f37680a, new p149l8.a((byte) 1, (byte) 1, null), new p149l8.a((byte) 1, (byte) 2, null)).d(p235s8.e.f37648e);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    io.reactivex.rxjava3.internal.schedulers.d dVar = io.reactivex.rxjava3.schedulers.e.f33111b;
                    Objects.requireNonNull(timeUnit, "unit is null");
                    Objects.requireNonNull(dVar, "scheduler is null");
                    cVar = new io.reactivex.rxjava3.internal.operators.completable.c(new O8.e(new io.reactivex.rxjava3.internal.operators.single.c(dVarD, dVar).d(p210q8.e.f37437d), 0), 5);
                } else {
                    cVar = io.reactivex.rxjava3.internal.operators.completable.d.f32758a;
                }
                BluetoothDevice bluetoothDeviceG = jVar.g();
                if (bluetoothDeviceG == null) {
                    FcDfuException.Companion.getClass();
                    bVarC = y.b(new FcDfuException(4, 2, null, null, null));
                } else {
                    bVarC = y.c(bluetoothDeviceG);
                }
                return new io.reactivex.rxjava3.internal.operators.single.c(bVarC, cVar, 0).d(new e(4, iVar2, file));
            case 6:
                C8.d it2 = (C8.d) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return p289y3.a.b((p149l8.a) this.f1330b, it2.f705b, (p292y8.a) this.c);
            default:
                final p149l8.a packet = (p149l8.a) obj;
                final p292y8.a aVar = (p292y8.a) this.c;
                kotlin.jvm.internal.h.g(packet, "packet");
                p235s8.q qVar = (p235s8.q) this.f1330b;
                return new p074f6.g(1, (p078fc.b.J(qVar.f37681b.f37667d, 290) ? y.b(new FcUnSupportFeatureException()) : R5.a.a(qVar.f37680a, new p149l8.a((byte) 2, Mmi.AU_MMI_RWS_SYNC_LK_PRI, null), new p149l8.a((byte) 2, Mmi.AU_MMI_RWS_SYNC_LK_SEC, null)).d(p235s8.e.f37649f)).d(new e(6, packet, aVar)), new Ob.h() { // from class: s8.p
                    @Override // Ob.h
                    public final Object apply(Object obj2) {
                        Throwable it3 = (Throwable) obj2;
                        a packet2 = packet;
                        h.g(packet2, "$packet");
                        p292y8.a deviceInfo = aVar;
                        h.g(deviceInfo, "$deviceInfo");
                        h.g(it3, "it");
                        return p289y3.a.b(packet2, null, deviceInfo);
                    }
                }, null);
        }
    }

    public e(p210q8.i iVar, FcDfuManager$DfuMode fcDfuManager$DfuMode, FcDfuManager$DfuType fcDfuManager$DfuType) {
        this.f1329a = 5;
        this.f1330b = iVar;
        this.c = fcDfuManager$DfuType;
    }
}
