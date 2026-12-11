package com.facebook.react.runtime;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import androidx.fragment.app.AbstractC0924k0;
import androidx.media3.common.PlaybackException;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.runtime.internal.bolts.Task;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData$DeviceColor;
import com.jmesh.blebase.bluetooth.broadcast.UgBroadcastData$DeviceStatus;
import com.jmesh.blebase.bluetooth.broadcast.UgProductModel;
import com.swmansion.rnscreens.D;
import com.swmansion.rnscreens.InterfaceC1405y;
import com.swmansion.rnscreens.Screen$ActivityState;
import com.swmansion.rnscreens.ScreenFragment;
import com.tencent.mars.xlog.Log;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.EnvData;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.dev.ManualScanDeviceActivity;
import com.ugreen.iot.ui.dev.ScanDeviceActivity;
import com.ugreen.iot.ui.dev.ScanPairingModeActivity;
import com.ugreen.iot.ui.dialog.u;
import com.ugreen.iot.viewModel.C1638w;
import com.ugreen.iot.viewModel.C1640y;
import com.ugreen.iot.viewModel.x0;
import com.ugreen.uikit.dialog.A;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20364b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(int i3, Object obj, Object obj2) {
        this.f20363a = i3;
        this.f20364b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0305  */
    /* JADX WARN: Code duplicated, block: B:103:0x0308 A[Catch: Exception -> 0x0341, TryCatch #3 {Exception -> 0x0341, blocks: (B:91:0x02ed, B:95:0x02f6, B:99:0x02ff, B:103:0x0308, B:107:0x0314, B:111:0x031d, B:113:0x0324, B:115:0x0329, B:118:0x0344, B:120:0x034c, B:126:0x0370, B:122:0x0354, B:124:0x035a, B:105:0x030d, B:106:0x0310, B:90:0x02dc), top: B:190:0x02ed }] */
    /* JADX WARN: Code duplicated, block: B:105:0x030d A[Catch: Exception -> 0x0341, TryCatch #3 {Exception -> 0x0341, blocks: (B:91:0x02ed, B:95:0x02f6, B:99:0x02ff, B:103:0x0308, B:107:0x0314, B:111:0x031d, B:113:0x0324, B:115:0x0329, B:118:0x0344, B:120:0x034c, B:126:0x0370, B:122:0x0354, B:124:0x035a, B:105:0x030d, B:106:0x0310, B:90:0x02dc), top: B:190:0x02ed }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0310 A[Catch: Exception -> 0x0341, TryCatch #3 {Exception -> 0x0341, blocks: (B:91:0x02ed, B:95:0x02f6, B:99:0x02ff, B:103:0x0308, B:107:0x0314, B:111:0x031d, B:113:0x0324, B:115:0x0329, B:118:0x0344, B:120:0x034c, B:126:0x0370, B:122:0x0354, B:124:0x035a, B:105:0x030d, B:106:0x0310, B:90:0x02dc), top: B:190:0x02ed }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0318  */
    /* JADX WARN: Code duplicated, block: B:110:0x031b  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:143:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0400  */
    /* JADX WARN: Code duplicated, block: B:146:0x040c  */
    /* JADX WARN: Code duplicated, block: B:147:0x040f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0417  */
    /* JADX WARN: Code duplicated, block: B:153:0x0421  */
    /* JADX WARN: Code duplicated, block: B:160:0x046c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0477  */
    /* JADX WARN: Code duplicated, block: B:163:0x0489 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x048d  */
    /* JADX WARN: Code duplicated, block: B:168:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fd  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kotlin.m mVar;
        String str;
        p022b9.g gVar;
        K5.b bVar;
        p008a9.a aVar;
        UgProductModel ugProductModel;
        String modelName;
        String str2;
        p022b9.g gVarF;
        UgBroadcastData$DeviceColor ugBroadcastData$DeviceColor;
        Integer numValueOf;
        int i3;
        byte[] bArr;
        int i10;
        int i11;
        int i12;
        String strI0;
        boolean z10;
        boolean z11;
        int i13;
        boolean z12;
        UgBroadcastData$DeviceStatus ugBroadcastData$DeviceStatus;
        boolean z13;
        boolean z14;
        K5.b bVar2;
        EnvData envData;
        int i14 = this.f20363a;
        int i15 = 8;
        int i16 = 7;
        kotlin.m mVar2 = kotlin.m.f33901a;
        int i17 = 1;
        Object obj2 = this.c;
        Object obj3 = this.f20364b;
        switch (i14) {
            case 0:
                return ReactHostImpl.loadBundle$lambda$17((ReactHostImpl) obj3, "loadBundle()", (JSBundleLoader) obj2, (ReactInstance) obj);
            case 1:
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$40((ReactHostImpl) obj3, (String) obj2, (Task) obj);
            case 2:
                D d10 = (D) obj2;
                InterfaceC1405y it = (InterfaceC1405y) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return Boolean.valueOf(!(it == ((Ref$ObjectRef) obj3).element || kotlin.collections.s.x0(it, d10.f26064i)) || ((ScreenFragment) it).n().getActivityState() == Screen$ActivityState.INACTIVE);
            case 3:
                Function1 function1 = (Function1) obj2;
                N5.b bleDevice = (N5.b) obj;
                kotlin.jvm.internal.h.g(bleDevice, "bleDevice");
                com.ugreen.care.domain.repo.k kVar = ((com.ugreen.care.repo.device.setup.b) obj3).f27507a;
                BluetoothDevice bluetoothDevice = bleDevice.f3748a;
                String name = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                String str3 = name == null ? "" : name;
                p022b9.g gVarF2 = kVar.f(str3);
                byte[] bArr2 = bleDevice.f3749b;
                kotlin.jvm.internal.h.f(bArr2, "getScanRecord(...)");
                int i18 = 0;
                while (true) {
                    int i19 = i15;
                    if (i18 < bArr2.length && (i3 = bArr2[i18] & 255) != 0) {
                        int i20 = i17;
                        if (i18 + i3 + i17 > bArr2.length) {
                            boolean z15 = com.ugreen.common.l.f27667a;
                            Log.w("UgBroadcastParser", "AD Structure越界: index=" + i18 + ", length=" + i3);
                        } else {
                            int i21 = i18 + 1;
                            int i22 = bArr2[i21] & 255;
                            int i23 = 0;
                            byte[] bArrL0 = kotlin.collections.p.L0(bArr2, p000a.a.D0(i18 + 2, i21 + i3));
                            if (i22 != 255 || bArrL0.length < 14) {
                                bArr = bArr2;
                                mVar = mVar2;
                                str = str3;
                                i10 = i18;
                                gVar = gVarF2;
                                i18 = 7;
                            } else {
                                if (bArrL0.length < 14) {
                                    boolean z16 = com.ugreen.common.l.f27667a;
                                    Log.w("UgBroadcastParser", "数据包长度不足: " + bArrL0.length + " < 14");
                                    bArr = bArr2;
                                } else {
                                    ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;
                                    kotlin.jvm.internal.h.f(BIG_ENDIAN, "BIG_ENDIAN");
                                    if (BIG_ENDIAN.equals(ByteOrder.LITTLE_ENDIAN)) {
                                        i11 = bArrL0[0] & 255;
                                        i12 = (bArrL0[i20] & 255) << 8;
                                    } else {
                                        i11 = (bArrL0[0] & 255) << 8;
                                        i12 = bArrL0[i20] & 255;
                                    }
                                    int i24 = i11 | i12;
                                    bArr = bArr2;
                                    if (i24 != 4006) {
                                        boolean z17 = com.ugreen.common.l.f27667a;
                                        F0.a.l(16);
                                        String string = Integer.toString(i24, 16);
                                        kotlin.jvm.internal.h.f(string, "toString(...)");
                                        F0.a.l(16);
                                        String string2 = Integer.toString(PlaybackException.ERROR_CODE_DECODING_RESOURCES_RECLAIMED, 16);
                                        kotlin.jvm.internal.h.f(string2, "toString(...)");
                                        Log.w("UgBroadcastParser", "CID不匹配: 0x" + string + " != 0x" + string2);
                                    } else {
                                        try {
                                            int i25 = bArrL0[2] & 255;
                                            int i26 = bArrL0[3] & 255;
                                            int i27 = ((bArrL0[4] & 255) << 16) | ((bArrL0[5] & 255) << 8) | (255 & bArrL0[6]);
                                            char c = bArrL0[13];
                                            mVar = mVar2;
                                            int i28 = c & 255;
                                            if (i25 != 2) {
                                                str = str3;
                                                try {
                                                    strI0 = kotlin.collections.s.I0(p000a.a.D0(0, 6), ":", null, null, new K5.d(bArrL0, i23), 30);
                                                    i10 = i18;
                                                    gVar = gVarF2;
                                                    i18 = 7;
                                                    gVarF2 = null;
                                                    try {
                                                        if ((c & 1) != 0) {
                                                            z10 = 1;
                                                        } else {
                                                            z10 = gVarF2;
                                                        }
                                                        if ((c & 2) != 0) {
                                                            z11 = 1;
                                                        } else {
                                                            z11 = gVarF2;
                                                        }
                                                        i13 = (i28 >> 2) & 3;
                                                        if (i13 != 0) {
                                                            z12 = true;
                                                            if (i13 != 1) {
                                                                ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.RESERVED;
                                                            } else {
                                                                ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.CLASSIC_BT_CONNECTED;
                                                            }
                                                        } else {
                                                            z12 = true;
                                                            ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.CLASSIC_BT_DISCONNECTED;
                                                        }
                                                        UgBroadcastData$DeviceStatus ugBroadcastData$DeviceStatus2 = ugBroadcastData$DeviceStatus;
                                                        if ((c & 16) != 0) {
                                                            z13 = z12;
                                                        } else {
                                                            z13 = gVarF2;
                                                        }
                                                        UgBroadcastData$DeviceColor ugBroadcastData$DeviceColorM = R5.a.M(i25, bArrL0);
                                                        if (i25 == 2 && bArrL0.length <= 14) {
                                                            boolean z18 = com.ugreen.common.l.f27667a;
                                                            Log.w("UgBroadcastParser", "广播协议版本为 0x02，但数据包缺少 Byte14 产品颜色字段(size=" + bArrL0.length + ")");
                                                        }
                                                        if ((i27 != UgProductModel.WS20003.getProductId() || i27 == UgProductModel.WS20019.getProductId()) && !R5.a.F(bArrL0)) {
                                                            boolean z19 = com.ugreen.common.l.f27667a;
                                                            Log.i("UgBroadcastParser", "WS20003/WS20019 角色非空闲 macAddress:" + strI0);
                                                            z14 = 1;
                                                        } else {
                                                            z14 = gVarF2;
                                                        }
                                                        byte[] bArrCopyOf = Arrays.copyOf(bArrL0, bArrL0.length);
                                                        kotlin.jvm.internal.h.f(bArrCopyOf, "copyOf(...)");
                                                        K5.b bVar3 = new K5.b(i24, i25, i26, strI0, i27, z10, z11, ugBroadcastData$DeviceStatus2, z13, bArrCopyOf, z14, ugBroadcastData$DeviceColorM);
                                                        boolean z20 = com.ugreen.common.l.f27667a;
                                                        Log.i("UgBroadcastParser", "解析成功 UgBroadcastData: " + bVar3);
                                                        bVar2 = bVar3;
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        boolean z21 = com.ugreen.common.l.f27667a;
                                                        AbstractC1141j.z("解析数据异常: ", e.getMessage(), "UgBroadcastParser");
                                                        bVar2 = null;
                                                    }
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    i10 = i18;
                                                    gVar = gVarF2;
                                                    i18 = 7;
                                                    boolean z22 = com.ugreen.common.l.f27667a;
                                                    AbstractC1141j.z("解析数据异常: ", e.getMessage(), "UgBroadcastParser");
                                                    bVar2 = null;
                                                    if (bVar2 != null) {
                                                        bVar = bVar2;
                                                        if (bVar != null) {
                                                            ugProductModel = bVar.f3071m;
                                                            if (bVar.k) {
                                                                aVar = null;
                                                            } else {
                                                                modelName = ugProductModel.getModelName();
                                                                if ("未知型号".equals(modelName)) {
                                                                    str2 = str;
                                                                } else {
                                                                    str2 = modelName;
                                                                }
                                                                gVarF = kVar.f(str2);
                                                                if (gVarF == null) {
                                                                    if (gVarF.getSerialNo().length() > 0) {
                                                                    }
                                                                    String str4 = bVar.f3064d;
                                                                    byte[] bArr3 = bleDevice.f3749b;
                                                                    kotlin.jvm.internal.h.f(bArr3, "getScanRecord(...)");
                                                                    boolean z23 = bVar.f3066f;
                                                                    ugBroadcastData$DeviceColor = bVar.f3070l;
                                                                    if (ugBroadcastData$DeviceColor != null) {
                                                                        numValueOf = Integer.valueOf(ugBroadcastData$DeviceColor.getValue());
                                                                    } else {
                                                                        numValueOf = null;
                                                                    }
                                                                    aVar = new p008a9.a(str2, str4, gVarF, null, bArr3, z23, numValueOf);
                                                                } else {
                                                                    aVar = null;
                                                                }
                                                            }
                                                        } else if (gVar == null) {
                                                            aVar = null;
                                                        } else {
                                                            String strA = bleDevice.a();
                                                            kotlin.jvm.internal.h.f(strA, "getMac(...)");
                                                            byte[] bArr4 = bleDevice.f3749b;
                                                            kotlin.jvm.internal.h.f(bArr4, "getScanRecord(...)");
                                                            aVar = new p008a9.a(str, strA, gVar, null, bArr4, false, null);
                                                        }
                                                        if (aVar != null) {
                                                            function1.invoke(aVar);
                                                        }
                                                        return mVar;
                                                    }
                                                    i15 = i19;
                                                    gVarF2 = gVar;
                                                    bArr2 = bArr;
                                                    mVar2 = mVar;
                                                    str3 = str;
                                                    i17 = 1;
                                                    i18 = i3 + 1 + i10;
                                                }
                                            } else {
                                                str = str3;
                                                i10 = i18;
                                                gVar = gVarF2;
                                                i18 = 7;
                                                try {
                                                    gVarF2 = null;
                                                    strI0 = kotlin.collections.s.I0(new p119ic.i(7, 12, i20), ":", null, null, new K5.c(bArrL0, i28, 0), 30);
                                                    if ((c & 1) != 0) {
                                                        z10 = 1;
                                                    } else {
                                                        z10 = gVarF2;
                                                    }
                                                    if ((c & 2) != 0) {
                                                        z11 = 1;
                                                    } else {
                                                        z11 = gVarF2;
                                                    }
                                                    i13 = (i28 >> 2) & 3;
                                                    if (i13 != 0) {
                                                        z12 = true;
                                                        if (i13 != 1) {
                                                            ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.RESERVED;
                                                        } else {
                                                            ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.CLASSIC_BT_CONNECTED;
                                                        }
                                                    } else {
                                                        z12 = true;
                                                        ugBroadcastData$DeviceStatus = UgBroadcastData$DeviceStatus.CLASSIC_BT_DISCONNECTED;
                                                    }
                                                    UgBroadcastData$DeviceStatus ugBroadcastData$DeviceStatus3 = ugBroadcastData$DeviceStatus;
                                                    if ((c & 16) != 0) {
                                                        z13 = z12;
                                                    } else {
                                                        z13 = gVarF2;
                                                    }
                                                    UgBroadcastData$DeviceColor ugBroadcastData$DeviceColorM2 = R5.a.M(i25, bArrL0);
                                                    if (i25 == 2) {
                                                        boolean z110 = com.ugreen.common.l.f27667a;
                                                        Log.w("UgBroadcastParser", "广播协议版本为 0x02，但数据包缺少 Byte14 产品颜色字段(size=" + bArrL0.length + ")");
                                                    }
                                                    if (i27 != UgProductModel.WS20003.getProductId()) {
                                                        boolean z111 = com.ugreen.common.l.f27667a;
                                                        Log.i("UgBroadcastParser", "WS20003/WS20019 角色非空闲 macAddress:" + strI0);
                                                        z14 = 1;
                                                    } else {
                                                        boolean z112 = com.ugreen.common.l.f27667a;
                                                        Log.i("UgBroadcastParser", "WS20003/WS20019 角色非空闲 macAddress:" + strI0);
                                                        z14 = 1;
                                                    }
                                                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrL0, bArrL0.length);
                                                    kotlin.jvm.internal.h.f(bArrCopyOf2, "copyOf(...)");
                                                    K5.b bVar4 = new K5.b(i24, i25, i26, strI0, i27, z10, z11, ugBroadcastData$DeviceStatus3, z13, bArrCopyOf2, z14, ugBroadcastData$DeviceColorM2);
                                                    boolean z24 = com.ugreen.common.l.f27667a;
                                                    Log.i("UgBroadcastParser", "解析成功 UgBroadcastData: " + bVar4);
                                                    bVar2 = bVar4;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    boolean z25 = com.ugreen.common.l.f27667a;
                                                    AbstractC1141j.z("解析数据异常: ", e.getMessage(), "UgBroadcastParser");
                                                    bVar2 = null;
                                                    if (bVar2 != null) {
                                                        bVar = bVar2;
                                                        if (bVar != null) {
                                                            ugProductModel = bVar.f3071m;
                                                            if (bVar.k) {
                                                                aVar = null;
                                                            } else {
                                                                modelName = ugProductModel.getModelName();
                                                                if ("未知型号".equals(modelName)) {
                                                                    str2 = str;
                                                                } else {
                                                                    str2 = modelName;
                                                                }
                                                                gVarF = kVar.f(str2);
                                                                if (gVarF == null) {
                                                                    if (gVarF.getSerialNo().length() > 0) {
                                                                    }
                                                                    String str5 = bVar.f3064d;
                                                                    byte[] bArr5 = bleDevice.f3749b;
                                                                    kotlin.jvm.internal.h.f(bArr5, "getScanRecord(...)");
                                                                    boolean z26 = bVar.f3066f;
                                                                    ugBroadcastData$DeviceColor = bVar.f3070l;
                                                                    if (ugBroadcastData$DeviceColor != null) {
                                                                        numValueOf = Integer.valueOf(ugBroadcastData$DeviceColor.getValue());
                                                                    } else {
                                                                        numValueOf = null;
                                                                    }
                                                                    aVar = new p008a9.a(str2, str5, gVarF, null, bArr5, z26, numValueOf);
                                                                } else {
                                                                    aVar = null;
                                                                }
                                                            }
                                                        } else if (gVar == null) {
                                                            aVar = null;
                                                        } else {
                                                            String strA2 = bleDevice.a();
                                                            kotlin.jvm.internal.h.f(strA2, "getMac(...)");
                                                            byte[] bArr6 = bleDevice.f3749b;
                                                            kotlin.jvm.internal.h.f(bArr6, "getScanRecord(...)");
                                                            aVar = new p008a9.a(str, strA2, gVar, null, bArr6, false, null);
                                                        }
                                                        if (aVar != null) {
                                                            function1.invoke(aVar);
                                                        }
                                                        return mVar;
                                                    }
                                                    i15 = i19;
                                                    gVarF2 = gVar;
                                                    bArr2 = bArr;
                                                    mVar2 = mVar;
                                                    str3 = str;
                                                    i17 = 1;
                                                    i18 = i3 + 1 + i10;
                                                }
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            mVar = mVar2;
                                            str = str3;
                                            i10 = i18;
                                            gVar = gVarF2;
                                            i18 = 7;
                                        }
                                    }
                                    if (bVar2 != null) {
                                        bVar = bVar2;
                                    }
                                }
                                mVar = mVar2;
                                str = str3;
                                i10 = i18;
                                gVar = gVarF2;
                                i18 = 7;
                                bVar2 = null;
                                if (bVar2 != null) {
                                    bVar = bVar2;
                                }
                            }
                            i15 = i19;
                            gVarF2 = gVar;
                            bArr2 = bArr;
                            mVar2 = mVar;
                            str3 = str;
                            i17 = 1;
                            i18 = i3 + 1 + i10;
                        }
                        if (bVar != null) {
                            ugProductModel = bVar.f3071m;
                            if (bVar.k) {
                                aVar = null;
                            } else {
                                modelName = ugProductModel.getModelName();
                                if ("未知型号".equals(modelName)) {
                                    str2 = str;
                                } else {
                                    str2 = modelName;
                                }
                                gVarF = kVar.f(str2);
                                if (gVarF == null) {
                                    aVar = null;
                                } else if (gVarF.getSerialNo().length() > 0 || ugProductModel.getSeries().length() <= 0 || kotlin.jvm.internal.h.b(gVarF.getSerialNo(), ugProductModel.getSeries())) {
                                    String str6 = bVar.f3064d;
                                    byte[] bArr7 = bleDevice.f3749b;
                                    kotlin.jvm.internal.h.f(bArr7, "getScanRecord(...)");
                                    boolean z27 = bVar.f3066f;
                                    ugBroadcastData$DeviceColor = bVar.f3070l;
                                    if (ugBroadcastData$DeviceColor != null) {
                                        numValueOf = Integer.valueOf(ugBroadcastData$DeviceColor.getValue());
                                    } else {
                                        numValueOf = null;
                                    }
                                    aVar = new p008a9.a(str2, str6, gVarF, null, bArr7, z27, numValueOf);
                                } else {
                                    Log.i("BleDeviceScannerImpl", "parserDevice serialNo error serialNo: " + gVarF.getSerialNo() + ", series:" + ugProductModel.getSeries());
                                    aVar = null;
                                }
                            }
                        } else if (gVar == null) {
                            aVar = null;
                        } else {
                            String strA3 = bleDevice.a();
                            kotlin.jvm.internal.h.f(strA3, "getMac(...)");
                            byte[] bArr8 = bleDevice.f3749b;
                            kotlin.jvm.internal.h.f(bArr8, "getScanRecord(...)");
                            aVar = new p008a9.a(str, strA3, gVar, null, bArr8, false, null);
                        }
                        if (aVar != null) {
                            function1.invoke(aVar);
                        }
                        return mVar;
                    }
                    mVar = mVar2;
                    str = str3;
                    gVar = gVarF2;
                    boolean z28 = com.ugreen.common.l.f27667a;
                    Log.d("UgBroadcastParser", "未找到有效的绿联广播数据");
                    bVar = null;
                    if (bVar != null) {
                        ugProductModel = bVar.f3071m;
                        if (bVar.k) {
                            aVar = null;
                        } else {
                            modelName = ugProductModel.getModelName();
                            if ("未知型号".equals(modelName)) {
                                str2 = str;
                            } else {
                                str2 = modelName;
                            }
                            gVarF = kVar.f(str2);
                            if (gVarF == null) {
                                if (gVarF.getSerialNo().length() > 0) {
                                }
                                String str7 = bVar.f3064d;
                                byte[] bArr9 = bleDevice.f3749b;
                                kotlin.jvm.internal.h.f(bArr9, "getScanRecord(...)");
                                boolean z29 = bVar.f3066f;
                                ugBroadcastData$DeviceColor = bVar.f3070l;
                                if (ugBroadcastData$DeviceColor != null) {
                                    numValueOf = Integer.valueOf(ugBroadcastData$DeviceColor.getValue());
                                } else {
                                    numValueOf = null;
                                }
                                aVar = new p008a9.a(str2, str7, gVarF, null, bArr9, z29, numValueOf);
                            } else {
                                aVar = null;
                            }
                        }
                    } else if (gVar == null) {
                        aVar = null;
                    } else {
                        String strA4 = bleDevice.a();
                        kotlin.jvm.internal.h.f(strA4, "getMac(...)");
                        byte[] bArr10 = bleDevice.f3749b;
                        kotlin.jvm.internal.h.f(bArr10, "getScanRecord(...)");
                        aVar = new p008a9.a(str, strA4, gVar, null, bArr10, false, null);
                    }
                    if (aVar != null) {
                        function1.invoke(aVar);
                    }
                    return mVar;
                }
            case 4:
                com.ugreen.db.room.base.dao.datamanager.r rVar = (com.ugreen.db.room.base.dao.datamanager.r) obj3;
                rVar.getClass();
                return com.ugreen.db.room.base.a.a(rVar, (FilesEntity) obj2, (Continuation) obj);
            case 5:
                com.ugreen.db.room.base.dao.devicemanager.e eVar = (com.ugreen.db.room.base.dao.devicemanager.e) obj3;
                eVar.getClass();
                return com.ugreen.db.room.base.a.a(eVar, (p264v9.a) obj2, (Continuation) obj);
            case 6:
                ScanDeviceActivity scanDeviceActivity = (ScanDeviceActivity) obj3;
                p022b9.g gVar2 = (p022b9.g) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i29 = ScanDeviceActivity.w;
                if (zBooleanValue) {
                    scanDeviceActivity.H().s();
                    if (kotlin.jvm.internal.h.b(gVar2.getEnablePairModeGuide(), "1")) {
                        Intent intentPutExtra = new Intent(scanDeviceActivity, (Class<?>) ScanPairingModeActivity.class).putExtra("product", gVar2);
                        kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                        scanDeviceActivity.startActivity(intentPutExtra);
                    } else {
                        Intent intentPutExtra2 = new Intent(scanDeviceActivity, (Class<?>) ManualScanDeviceActivity.class).putExtra("product", gVar2);
                        kotlin.jvm.internal.h.f(intentPutExtra2, "putExtra(...)");
                        scanDeviceActivity.startActivity(intentPutExtra2);
                    }
                }
                return mVar2;
            case 7:
                u uVar = (u) obj3;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                List selectedItems = (List) obj;
                kotlin.jvm.internal.h.g(selectedItems, "selectedItems");
                A a2 = (A) kotlin.collections.s.E0(selectedItems);
                if (a2 != null && (envData = (EnvData) ((Map) ref$ObjectRef.element).get(a2.f29651a)) != null) {
                    String country = envData.getCountry();
                    C1640y c1640yA = uVar.a();
                    com.ugreen.iot.base.f fVar = uVar.f28648a;
                    EnvData envData2 = ((C1638w) c1640yA.l()).f29272b;
                    if (!kotlin.jvm.internal.h.b(country, envData2 != null ? envData2.getCountry() : null) && !fVar.isFinishing() && !fVar.isDestroyed() && !uVar.f28651e) {
                        uVar.f28651e = true;
                        P pA = e0.a(null, R.string.country_or_region_switch, false, 0, 0, null, R.string.country_or_region_switch_tips, null, R.string.agree_and_continue, null, null, 4189049);
                        AbstractC0924k0 supportFragmentManager = fVar.getSupportFragmentManager();
                        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
                        P.H(pA, supportFragmentManager, null, fVar, new o(i15, uVar, envData), 10);
                    }
                }
                return mVar2;
            case 8:
                u uVar2 = (u) obj3;
                C1713l show = (C1713l) obj;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new Y5.f(i16, uVar2, (EnvData) obj2);
                show.f29765d = new com.ugreen.iot.ui.dialog.s(uVar2, i17);
                return mVar2;
            default:
                String str8 = (String) obj2;
                p008a9.a it2 = (p008a9.a) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                ((x0) obj3).getClass();
                DeviceBean deviceBeanV = p095h3.d.V(it2);
                String imageSrc = deviceBeanV.getImageSrc();
                if (imageSrc == null || imageSrc.length() == 0) {
                    deviceBeanV.setImageSrc(str8 != null ? str8 : "");
                }
                return deviceBeanV;
        }
    }
}
