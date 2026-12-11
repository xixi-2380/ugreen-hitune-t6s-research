package X6;

import Z6.c;
import Z6.g;
import Z6.j;
import Z6.k;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.realsil.sdk.dfu.exception.LoadFileException;
import com.realsil.sdk.dfu.exception.OtaException;
import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p270w6.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends V6.a {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public BluetoothManager f5745Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public BluetoothAdapter f5746a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Object f5747b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public volatile boolean f5748c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int[] f5749d0;

    public b(Context context, g gVar, Y y6) {
        super(context, gVar, y6);
        this.f5747b0 = new Object();
        this.f5748c0 = false;
        y();
    }

    public final void O(f fVar) throws OtaException {
        if (this.f5334h) {
            throw new OtaException("user aborted", 4128);
        }
        I(515);
        this.f5307D = 0;
        this.f5748c0 = false;
        Q(fVar);
        try {
            synchronized (this.f5747b0) {
                try {
                    if (this.f5307D == 0 && !this.f5748c0) {
                        this.f5747b0.wait(31000L);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e10) {
            F6.b.k("findRemoteDevice interrupted, e = " + e10.toString());
            this.f5307D = 259;
        }
        if (this.f5307D == 0 && !this.f5748c0) {
            F6.b.k("didn't find the remote device");
            this.f5307D = 265;
        }
        if (this.f5307D != 0) {
            throw new OtaException("Error while scan remote device", this.f5307D);
        }
    }

    public final BluetoothDevice P(String str) {
        try {
            return this.f5746a0.getRemoteDevice(str);
        } catch (Exception e10) {
            if (!this.f5328a) {
                return null;
            }
            F6.b.k(e10.toString());
            return null;
        }
    }

    public abstract boolean Q(f fVar);

    public final boolean R() {
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((P6.a) it.next()).k == 10128) {
                    F6.b.j(String.format("image 0x%04X has been packed, no need to force copy", Integer.valueOf(ErrorCode.MSP_ERROR_CONFIG_INITIALIZE)), false);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean S(int i3) {
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((P6.a) it.next()).k == i3) {
                    F6.b.j(String.format("image 0x%04X has been packed, no need to force copy", Integer.valueOf(i3)), false);
                    return false;
                }
            }
            k kVarV = v();
            U6.b bVarA = null;
            jVarH = null;
            j jVarH = null;
            jVarH = null;
            j jVarH2 = null;
            jVarH = null;
            j jVarH3 = null;
            jVarH = null;
            j jVarH4 = null;
            jVarH = null;
            j jVarH5 = null;
            jVarH = null;
            j jVarH6 = null;
            jVarH = null;
            j jVarH7 = null;
            jVarH = null;
            j jVarH8 = null;
            switch (i3) {
                case ErrorCode.MSP_ERROR_INVALID_OPERATION /* 10132 */:
                    U6.a aVar = new U6.a();
                    aVar.f5220h = kVarV;
                    aVar.f5218f = ErrorCode.MSP_ERROR_INVALID_OPERATION;
                    int i10 = kVarV.f6769b;
                    if (i10 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH8 = kVarV.i(ErrorCode.MSP_ERROR_INVALID_OPERATION);
                        } else {
                            jVarH8 = kVarV.h(6);
                            aVar.f5217e = 6;
                        }
                    } else if (i10 != 17) {
                        int i11 = kVarV.f6777g;
                        if (i11 != 0 && i11 == 1) {
                            jVarH8 = kVarV.h(6);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH8 = kVarV.i(ErrorCode.MSP_ERROR_INVALID_OPERATION);
                    } else {
                        jVarH8 = kVarV.h(6);
                        aVar.f5217e = 6;
                    }
                    if (jVarH8 != null) {
                        aVar.f5216d = jVarH8.f6740d;
                    }
                    bVarA = aVar.a();
                    break;
                case ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE /* 10133 */:
                    U6.a aVar2 = new U6.a();
                    aVar2.f5220h = kVarV;
                    aVar2.f5218f = ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE;
                    int i12 = kVarV.f6769b;
                    if (i12 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH7 = kVarV.i(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE);
                        } else {
                            jVarH7 = kVarV.h(7);
                            aVar2.f5217e = 7;
                        }
                    } else if (i12 != 17) {
                        int i13 = kVarV.f6777g;
                        if (i13 != 0 && i13 == 1) {
                            jVarH7 = kVarV.h(7);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH7 = kVarV.i(ErrorCode.MSP_ERROR_MESSAGE_NOT_COMPLETE);
                    } else {
                        jVarH7 = kVarV.h(7);
                        aVar2.f5217e = 7;
                    }
                    if (jVarH7 != null) {
                        aVar2.f5216d = jVarH7.f6740d;
                    }
                    bVarA = aVar2.a();
                    break;
                case 10134:
                    U6.a aVar3 = new U6.a();
                    aVar3.f5220h = kVarV;
                    aVar3.f5218f = 10134;
                    int i14 = kVarV.f6769b;
                    if (i14 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH6 = kVarV.i(10134);
                        } else {
                            jVarH6 = kVarV.h(9);
                            aVar3.f5217e = 9;
                        }
                    } else if (i14 != 17) {
                        int i15 = kVarV.f6777g;
                        if (i15 != 0 && i15 == 1) {
                            jVarH6 = kVarV.h(9);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH6 = kVarV.i(10134);
                    } else {
                        jVarH6 = kVarV.h(9);
                        aVar3.f5217e = 9;
                    }
                    if (jVarH6 != null) {
                        aVar3.f5216d = jVarH6.f6740d;
                    }
                    bVarA = aVar3.a();
                    break;
                case 10135:
                    U6.a aVar4 = new U6.a();
                    aVar4.f5220h = kVarV;
                    aVar4.f5218f = 10135;
                    int i16 = kVarV.f6769b;
                    if (i16 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH5 = kVarV.i(10135);
                        } else {
                            jVarH5 = kVarV.h(8);
                            aVar4.f5217e = 8;
                        }
                    } else if (i16 != 17) {
                        int i17 = kVarV.f6777g;
                        if (i17 != 0 && i17 == 1) {
                            jVarH5 = kVarV.h(8);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH5 = kVarV.i(10135);
                    } else {
                        jVarH5 = kVarV.h(8);
                        aVar4.f5217e = 8;
                    }
                    if (jVarH5 != null) {
                        aVar4.f5216d = jVarH5.f6740d;
                    }
                    bVarA = aVar4.a();
                    break;
                case ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT /* 10136 */:
                    U6.a aVar5 = new U6.a();
                    aVar5.f5220h = kVarV;
                    aVar5.f5218f = ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT;
                    int i18 = kVarV.f6769b;
                    if (i18 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH4 = kVarV.i(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT);
                        } else {
                            jVarH4 = kVarV.h(10);
                            aVar5.f5217e = 10;
                        }
                    } else if (i18 != 17) {
                        int i19 = kVarV.f6777g;
                        if (i19 != 0 && i19 == 1) {
                            jVarH4 = kVarV.h(10);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH4 = kVarV.i(ErrorCode.MSP_ERROR_USER_ACTIVE_ABORT);
                    } else {
                        jVarH4 = kVarV.h(10);
                        aVar5.f5217e = 10;
                    }
                    if (jVarH4 != null) {
                        aVar5.f5216d = jVarH4.f6740d;
                    }
                    bVarA = aVar5.a();
                    break;
                case ErrorCode.MSP_ERROR_BUSY_GRMBUILDING /* 10137 */:
                    U6.a aVar6 = new U6.a();
                    aVar6.f5220h = kVarV;
                    aVar6.f5218f = ErrorCode.MSP_ERROR_BUSY_GRMBUILDING;
                    int i20 = kVarV.f6769b;
                    if (i20 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH3 = kVarV.i(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING);
                        } else {
                            jVarH3 = kVarV.h(11);
                            aVar6.f5217e = 11;
                        }
                    } else if (i20 != 17) {
                        int i21 = kVarV.f6777g;
                        if (i21 != 0 && i21 == 1) {
                            jVarH3 = kVarV.h(11);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH3 = kVarV.i(ErrorCode.MSP_ERROR_BUSY_GRMBUILDING);
                    } else {
                        jVarH3 = kVarV.h(11);
                        aVar6.f5217e = 11;
                    }
                    if (jVarH3 != null) {
                        aVar6.f5216d = jVarH3.f6740d;
                    }
                    bVarA = aVar6.a();
                    break;
                case ErrorCode.MSP_ERROR_BUSY_LEXUPDATING /* 10138 */:
                    U6.a aVar7 = new U6.a();
                    aVar7.f5220h = kVarV;
                    aVar7.f5218f = ErrorCode.MSP_ERROR_BUSY_LEXUPDATING;
                    int i22 = kVarV.f6769b;
                    if (i22 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH2 = kVarV.i(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING);
                        } else {
                            jVarH2 = kVarV.h(12);
                            aVar7.f5217e = 12;
                        }
                    } else if (i22 != 17) {
                        int i23 = kVarV.f6777g;
                        if (i23 != 0 && i23 == 1) {
                            jVarH2 = kVarV.h(12);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH2 = kVarV.i(ErrorCode.MSP_ERROR_BUSY_LEXUPDATING);
                    } else {
                        jVarH2 = kVarV.h(12);
                        aVar7.f5217e = 12;
                    }
                    if (jVarH2 != null) {
                        aVar7.f5216d = jVarH2.f6740d;
                    }
                    bVarA = aVar7.a();
                    break;
                case 10139:
                    U6.a aVar8 = new U6.a();
                    aVar8.f5220h = kVarV;
                    aVar8.f5218f = 10139;
                    int i24 = kVarV.f6769b;
                    if (i24 == 16) {
                        if (kVarV.f6777g >= 4) {
                            jVarH = kVarV.i(10139);
                        } else {
                            jVarH = kVarV.h(13);
                            aVar8.f5217e = 13;
                        }
                    } else if (i24 != 17) {
                        int i25 = kVarV.f6777g;
                        if (i25 != 0 && i25 == 1) {
                            jVarH = kVarV.h(13);
                        }
                    } else if (kVarV.f6777g >= 6) {
                        jVarH = kVarV.i(10139);
                    } else {
                        jVarH = kVarV.h(13);
                        aVar8.f5217e = 13;
                    }
                    if (jVarH != null) {
                        aVar8.f5216d = jVarH.f6740d;
                    }
                    bVarA = aVar8.a();
                    break;
            }
            if (bVarA != null) {
                long j = bVarA.f5223b;
                if (j != 4294967295L && j != -1) {
                    F6.b.j(String.format(Locale.US, "image 0x%04X has not been packed, and active SOC image version is: 0x%08X, need to force copy", Integer.valueOf(i3), Long.valueOf(bVarA.f5223b)), this.f5329b);
                    return true;
                }
                F6.b.j(String.format(Locale.US, "image 0x%04X has not been packed, but active SOC image version is: 0x%16X, no need to force copy", Integer.valueOf(i3), Long.valueOf(bVarA.f5223b)), this.f5329b);
            }
        }
        return false;
    }

    public void T() {
        int i3 = u().f6724d;
        int iC = u().c();
        P6.a aVar = (P6.a) this.w.get(iC);
        this.x = aVar;
        if (aVar != null) {
            u().i(this.x, t().f6708i);
            r();
        }
        int i10 = iC + 1;
        if (i10 < i3) {
            this.f5347y = (P6.a) this.w.get(i10);
            this.f5348z = i10;
        } else {
            this.f5347y = null;
            this.f5348z = -1;
        }
        if (this.f5328a) {
            F6.b.i(u().toString());
        }
    }

    public void U() throws LoadFileException {
        n(this.x);
        c cVar = t().f6688H;
        R6.c cVar2 = new R6.c();
        cVar2.f4510f = t().f6703d;
        cVar2.a(cVar);
        cVar2.f4506a = this.c;
        cVar2.f4509e = t().f6700T;
        cVar2.f4503A = t().f6698R;
        cVar2.f4522t = t().c;
        cVar2.f4517o = v();
        cVar2.f4520r = t().c();
        cVar2.f4521s = t().f();
        boolean zG = t().g();
        int i3 = t().f6706g;
        cVar2.f4518p = zG;
        cVar2.f4519q = i3;
        ArrayList arrayListB = R6.b.B(cVar2.b());
        this.w = arrayListB;
        if (arrayListB == null || arrayListB.size() <= 0) {
            F6.b.e("pendingImageInputStreams is null or empty", this.f5328a);
            throw new LoadFileException("no available file to update", LoadFileException.ERROR_NO_AVAILABLE_FILE_TO_UPDATE);
        }
        if (u().f6727g == 0) {
            this.f5749d0 = new int[this.w.size()];
        }
        u().n(this.w);
        T();
    }

    public final void V() throws LoadFileException {
        F6.b.e(String.format("local stream not alignment to remote, reload to %d", Integer.valueOf(this.f5319P)), this.f5328a);
        U();
        i(this.f5319P, true);
    }

    @Override // V6.a
    public void y() {
        super.y();
        this.f5316M = new k(this.f5330d);
        if (this.f5745Z == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) this.c.getSystemService("bluetooth");
            this.f5745Z = bluetoothManager;
            if (bluetoothManager == null) {
                F6.b.k("Unable to initialize BluetoothManager.");
                return;
            }
        }
        BluetoothAdapter adapter = this.f5745Z.getAdapter();
        this.f5746a0 = adapter;
        if (adapter == null) {
            F6.b.k("Unable to obtain a BluetoothAdapter.");
        }
    }

    @Override // V6.a
    public final int z() {
        int iZ = super.z();
        if (iZ != 0) {
            return iZ;
        }
        if (BluetoothAdapter.checkBluetoothAddress(this.f5310G)) {
            return 0;
        }
        if (!this.f5328a) {
            F6.b.d("invalid address: ");
            return 4112;
        }
        F6.b.k("invalid address: " + this.f5310G);
        return 4112;
    }
}
