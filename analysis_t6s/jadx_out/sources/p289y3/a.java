package p289y3;

import C4.w;
import Id.AbstractC0230b;
import Id.E;
import Id.G;
import Id.r;
import Id.t;
import J.c;
import R3.m;
import R3.o;
import T.i;
import Z6.f;
import android.app.AppOpsManager;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.Build;
import android.os.ParcelUuid;
import android.os.Process;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.p011lifecycle.i0;
import com.alibaba.fastjson.asm.Opcodes;
import com.facebook.react.internal.SystraceSection;
import com.jieli.jl_rcsp.constant.Command;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import com.swmansion.rnscreens.C1395n;
import com.swmansion.rnscreens.Screen$StackPresentation;
import com.tencent.mars.xlog.Log;
import com.topstep.fitcloud.sdk.exception.FcFormatException;
import com.topstep.fitcloud.sdk.v2.model.config.FcDeviceInfo$IcType;
import com.ugreen.common.l;
import com.ugreen.rnmodule.ear.controller.e;
import com.yalantis.ucrop.view.CropImageView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlin.time.DurationUnit;
import okhttp3.internal.http.HttpStatusCodesKt;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.bouncycastle.util.d;
import p081g0.k;
import p119ic.g;
import p130jd.AbstractC1928x;
import p130jd.C1922q;
import p130jd.Y;
import se.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f39305a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f39306b = true;
    public static boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f39307d = "assets://headphones.bundle";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f39308e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f39309f = "Headphones";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f39310g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f39311h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f39312i = "";

    /* JADX WARN: Multi-variable type inference failed */
    public static String A(String name, byte[] tempArray) {
        h.g(tempArray, "tempArray");
        h.g(name, "name");
        boolean zEquals = name.equals("UGREEN HiTune Max5");
        boolean z10 = zEquals;
        if (q.z0(name, "Magic", false) && !name.equals("UGREEN HiTune H6 Magic") && !name.equals("UGREEN LightBuds Magic")) {
            z10 = zEquals;
            z10 = zEquals;
            z10 = 2;
        }
        z10 = zEquals;
        z10 = zEquals;
        z10 = zEquals;
        String upperCase = F0.a.j(tempArray).toUpperCase(Locale.ROOT);
        h.f(upperCase, "toUpperCase(...)");
        String strD1 = q.d1(upperCase, "FF");
        if (z10 == 1) {
            strD1 = strD1.substring(0, 12);
            h.f(strD1, "substring(...)");
        }
        byte[] bArrI = F0.a.I(strD1);
        if (z10 == 1) {
            return p.D0(bArrI, ":", new e(14));
        }
        if (z10 != 2) {
            return null;
        }
        boolean z11 = l.f27667a;
        Log.e("getClassicMac", "parse:" + name + "--" + F0.a.j(tempArray));
        byte[] bArrCopyOf = Arrays.copyOf(bArrI, bArrI.length);
        h.f(bArrCopyOf, "copyOf(...)");
        String strI0 = s.I0(new j(bArrCopyOf), "", null, null, new e(15), 30);
        ArrayList arrayList = new ArrayList();
        g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, strI0.length()));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        int i12 = 16;
        if ((i11 > 0 && i3 <= i10) || (i11 < 0 && i10 <= i3)) {
            while (true) {
                String strSubstring = strI0.substring(i3, i3 + 2);
                h.f(strSubstring, "substring(...)");
                F0.a.l(16);
                arrayList.add(Integer.valueOf(Integer.parseInt(strSubstring, 16)));
                if (i3 == i10) {
                    break;
                }
                i3 += i11;
            }
        }
        byte[] bArr = new byte[6];
        for (int i13 = 0; i13 < 6; i13++) {
            bArr[i13] = (byte) (((Number) arrayList.get(i13 + 5)).intValue() ^ 173);
        }
        return s.I0(new j(bArr), ":", null, null, new e(i12), 30);
    }

    public static Drawable B(Context context, Context context2, int i3, Resources.Theme theme) {
        try {
            if (f39306b) {
                return K(context2, i3, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return context2.getDrawable(i3);
        } catch (NoClassDefFoundError unused2) {
            f39306b = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = k.f30444a;
        return resources.getDrawable(i3, theme);
    }

    public static void C(b bVar) {
        boolean z10;
        synchronized (a.class) {
            z10 = f39305a != null;
        }
        if (z10) {
            return;
        }
        synchronized (a.class) {
            try {
                if (f39305a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                f39305a = bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void D(String deviceName) {
        h.g(deviceName, "deviceName");
        c = false;
        if (com.ugreen.common.a.f27546g.contains(deviceName)) {
            g("Speaker", "assets://speaker.bundle");
        } else {
            g("Headphones", "assets://headphones.bundle");
        }
    }

    public static void E() {
        c = false;
        if (com.ugreen.common.a.f27546g.contains("")) {
            g("Speaker", "assets://speaker.bundle");
        } else {
            g("Headphones", "assets://headphones.bundle");
        }
    }

    public static boolean F(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        try {
            Method declaredMethod = BluetoothDevice.class.getDeclaredMethod("isConnected", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(bluetoothDevice, null)).booleanValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static final boolean G(C1395n c1395n) {
        h.g(c1395n, "<this>");
        return c1395n.getStackPresentation() == Screen$StackPresentation.FORM_SHEET && c1395n.getSheetDetents().size() == 1 && ((Number) s.C0(c1395n.getSheetDetents())).doubleValue() == -1.0d;
    }

    public static boolean H(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !H(bArr, bArr);
        }
        int i3 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            i3 |= bArr[i10] ^ bArr2[i10];
        }
        return i3 == 0;
    }

    public static kotlin.sequences.k I(Function2 function2) {
        kotlin.sequences.k kVar = new kotlin.sequences.k();
        kVar.f34992d = c.r(function2, kVar, kVar);
        return kVar;
    }

    public static String J(String str, String str2, AbstractC0230b abstractC0230b) {
        byte[] bArrB;
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = org.bouncycastle.util.h.f36694a;
        if (abstractC0230b instanceof G) {
            bArrB = d.b(((G) abstractC0230b).f2785b);
        } else if (abstractC0230b instanceof t) {
            bArrB = d.b(((t) abstractC0230b).f2821b);
        } else {
            bArrB = abstractC0230b instanceof E ? d.b(((E) abstractC0230b).f2783b) : d.b(((r) abstractC0230b).f2819b);
        }
        stringBuffer.append(str2);
        stringBuffer.append(" ");
        stringBuffer.append(str);
        stringBuffer.append(" [");
        Dd.l lVar = new Dd.l();
        lVar.update(bArrB, 0, bArrB.length);
        byte[] bArr = new byte[20];
        lVar.k(0, 20, bArr);
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i3 = 0; i3 != 20; i3++) {
            if (i3 > 0) {
                stringBuffer2.append(":");
            }
            int i10 = (bArr[i3] >>> 4) & 15;
            char[] cArr = d.f36692a;
            stringBuffer2.append(cArr[i10]);
            stringBuffer2.append(cArr[bArr[i3] & 15]);
        }
        stringBuffer.append(stringBuffer2.toString());
        stringBuffer.append("]");
        stringBuffer.append(str3);
        stringBuffer.append("    public data: ");
        stringBuffer.append(b.e(bArrB, 0, bArrB.length));
        stringBuffer.append(str3);
        return stringBuffer.toString();
    }

    public static Drawable K(Context context, int i3, Resources.Theme theme) {
        if (theme != null) {
            p154m.d dVar = new p154m.d(context);
            dVar.f35778b = theme;
            dVar.a(theme.getResources().getConfiguration());
            context = dVar;
        }
        return kotlin.reflect.full.a.v(i3, context);
    }

    public static boolean L(String str) {
        b bVar;
        synchronized (a.class) {
            bVar = f39305a;
            if (bVar == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return bVar.loadLibrary(str);
    }

    public static int M(int i3, w wVar) {
        switch (i3) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i3 - 2);
            case 6:
                return wVar.q() + 1;
            case 7:
                return wVar.v() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i3 - 8);
            default:
                return -1;
        }
    }

    public static /* synthetic */ void N(com.ugreen.care.repo.device.setup.b bVar) {
        int i3 = kotlin.time.a.c;
        bVar.c(kotlin.time.e.d(30, DurationUnit.SECONDS));
    }

    public static long O(long j) {
        return ve.a.n(16, ve.a.n(8, ve.a.n(4, ve.a.n(2, ve.a.n(1, j, 2459565876494606882L), 868082074056920076L), 67555025218437360L), 280375465148160L), 4294901760L);
    }

    public static final boolean P(C1395n c1395n) {
        h.g(c1395n, "<this>");
        return c1395n.getStackPresentation() == Screen$StackPresentation.FORM_SHEET;
    }

    public static final T.j a(long j, long j2) {
        int i3 = i.c;
        int i10 = (int) (j >> 32);
        int i11 = (int) (j & 4294967295L);
        return new T.j(i10, i11, ((int) (j2 >> 32)) + i10, ((int) (j2 & 4294967295L)) + i11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0238  */
    /* JADX WARN: Code duplicated, block: B:102:0x0251  */
    /* JADX WARN: Code duplicated, block: B:103:0x0255  */
    /* JADX WARN: Code duplicated, block: B:104:0x025b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0261  */
    /* JADX WARN: Code duplicated, block: B:106:0x0269  */
    /* JADX WARN: Code duplicated, block: B:107:0x0271  */
    /* JADX WARN: Code duplicated, block: B:108:0x027b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0281  */
    /* JADX WARN: Code duplicated, block: B:110:0x0287  */
    /* JADX WARN: Code duplicated, block: B:111:0x028d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0295  */
    /* JADX WARN: Code duplicated, block: B:113:0x029d  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02db  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:123:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:126:0x0303  */
    /* JADX WARN: Code duplicated, block: B:127:0x030b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0313  */
    /* JADX WARN: Code duplicated, block: B:129:0x0319  */
    /* JADX WARN: Code duplicated, block: B:130:0x0321  */
    /* JADX WARN: Code duplicated, block: B:131:0x0327  */
    /* JADX WARN: Code duplicated, block: B:132:0x032d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0334  */
    /* JADX WARN: Code duplicated, block: B:134:0x033b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0340  */
    /* JADX WARN: Code duplicated, block: B:136:0x0345  */
    /* JADX WARN: Code duplicated, block: B:137:0x034c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0353  */
    /* JADX WARN: Code duplicated, block: B:139:0x035a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0363  */
    /* JADX WARN: Code duplicated, block: B:141:0x036a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0371  */
    /* JADX WARN: Code duplicated, block: B:143:0x0376  */
    /* JADX WARN: Code duplicated, block: B:144:0x037b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0380  */
    /* JADX WARN: Code duplicated, block: B:146:0x0385  */
    /* JADX WARN: Code duplicated, block: B:147:0x038a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0390  */
    /* JADX WARN: Code duplicated, block: B:155:0x039e  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:159:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147 A[Catch: Exception -> 0x01db, TryCatch #3 {Exception -> 0x01db, blocks: (B:64:0x013f, B:66:0x0147, B:68:0x014f), top: B:170:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014f A[Catch: Exception -> 0x01db, TRY_LEAVE, TryCatch #3 {Exception -> 0x01db, blocks: (B:64:0x013f, B:66:0x0147, B:68:0x014f), top: B:170:0x013f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:76:0x016c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    public static C8.b b(p149l8.a aVar, C8.e eVar, p292y8.a aVar2) {
        int iD;
        int iD2;
        int iD3;
        int i3;
        int i10;
        String str;
        int i11;
        ArrayList arrayList;
        C8.e eVar2;
        C8.e eVarQ;
        boolean z10;
        int iD4;
        int i12;
        int i13;
        byte b10;
        int i14;
        ArrayList arrayList2;
        int i15;
        ArrayList arrayList3;
        int i16;
        int i17;
        int i18;
        byte[] bArr;
        long j;
        int i19;
        int i20;
        byte[] bArr2 = aVar.c;
        if (bArr2 == null || bArr2.length < 11) {
            throw new FcFormatException(aVar);
        }
        boolean zC = aVar2.c(DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
        boolean zC2 = aVar2.c(DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
        boolean zC3 = aVar2.c(DfuException.ERROR_DFU_PUB_KEYS_CONFLICT);
        FcDeviceInfo$IcType fcDeviceInfo$IcTypeB = aVar2.b();
        int iD5 = Q8.l.d(bArr2, 0, 2, true);
        int iD6 = Q8.l.d(bArr2, 2, 2, true);
        if (zC || fcDeviceInfo$IcTypeB == FcDeviceInfo$IcType.IC_6621) {
            iD = ((bArr2[6] & 255) << 16) | ((bArr2[4] & 255) << 8) | (bArr2[5] & 255);
            if (zC2) {
                iD3 = bArr2[7] & 255;
                i3 = iD;
                i10 = 0;
            } else {
                iD2 = bArr2[7] & 255;
                i3 = iD;
                i10 = iD2;
                iD3 = 0;
            }
        } else {
            iD = Q8.l.d(bArr2, 4, 2, true);
            if (zC2) {
                iD3 = Q8.l.d(bArr2, 6, 2, true);
                i3 = iD;
                i10 = 0;
            } else {
                iD2 = Q8.l.d(bArr2, 6, 2, true);
                i3 = iD;
                i10 = iD2;
                iD3 = 0;
            }
        }
        int i21 = bArr2[8] & 255;
        StringBuilder sb2 = new StringBuilder();
        int i22 = 8;
        sb2.append(bArr2[9] & 255);
        sb2.append(".");
        sb2.append(bArr2[10] & 255);
        String string = sb2.toString();
        if (!zC2 || bArr2.length <= 11) {
            str = string;
            i11 = i10;
            arrayList = null;
        } else {
            int i23 = bArr2[11] & 255;
            ArrayList arrayList4 = new ArrayList(i23);
            int i24 = 12;
            int i25 = 0;
            int i26 = 0;
            while (i25 < i23) {
                int i27 = i24 + 1;
                try {
                    byte b11 = bArr2[i24];
                    int i28 = -1;
                    try {
                        if (zC) {
                            z10 = zC;
                        } else {
                            z10 = zC;
                            if (fcDeviceInfo$IcTypeB != FcDeviceInfo$IcType.IC_6621) {
                                int iD7 = Q8.l.d(bArr2, i27, 2, true);
                                if (iD7 != 65535) {
                                    i28 = iD7;
                                }
                                iD4 = Q8.l.d(bArr2, i24 + 3, 2, true);
                            }
                            i12 = i24 + 5;
                            i13 = iD4;
                            int i29 = i28;
                            if (iD3 == i25) {
                                i10 = i13;
                            }
                            if (b11 == 0) {
                                int i30 = i26;
                                i20 = i30 + 1;
                                if (i20 == 1) {
                                    b10 = -95;
                                    i26 = i20;
                                } else if (i20 >= 2 || i20 > i22) {
                                    i26 = i20;
                                } else {
                                    b10 = (byte) (i30 + Command.CMD_NFC_OPERATION);
                                    i26 = i20;
                                }
                                i14 = i12 + 1;
                                int i31 = (bArr2[i12] & 255) * 32;
                                if (zC3) {
                                    i24 = i12 + 2;
                                    i15 = bArr2[i14] & 255;
                                    if (i15 > 0) {
                                        arrayList3 = new ArrayList(i15);
                                        i16 = 0;
                                        while (i16 < i15) {
                                            i17 = i24 + 6;
                                            int i32 = i15;
                                            try {
                                                bArr = bArr2;
                                                i18 = i10;
                                                j = ((long) bArr2[i17]) & 255;
                                                int i33 = i23;
                                                i19 = 1;
                                                while (i19 < 5) {
                                                    try {
                                                        j |= (((long) bArr[i17 - i19]) & 255) << (i19 * 8);
                                                        i19++;
                                                        string = string;
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        str = string;
                                                        i10 = i18;
                                                        e.printStackTrace();
                                                        i11 = i10;
                                                        arrayList = arrayList4;
                                                        if (eVar == null) {
                                                            switch (i21) {
                                                                case 0:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 240);
                                                                    break;
                                                                case 1:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(240);
                                                                    break;
                                                                case 2:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 320);
                                                                    break;
                                                                case 3:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(360);
                                                                    break;
                                                                case 4:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 385);
                                                                    break;
                                                                case 5:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 360);
                                                                    break;
                                                                case 6:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
                                                                    break;
                                                                case 7:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                                                                    break;
                                                                case 8:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(348, 442);
                                                                    break;
                                                                case 9:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_ENTER_OTA_MODE_FAILED, 240);
                                                                    break;
                                                                case 10:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(200, 320);
                                                                    break;
                                                                case 11:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(368, 448);
                                                                    break;
                                                                case 12:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 390);
                                                                    break;
                                                                case 13:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(172, 320);
                                                                    break;
                                                                case 14:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(454);
                                                                    break;
                                                                case 15:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 220);
                                                                    break;
                                                                case 16:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 80);
                                                                    break;
                                                                case 17:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 128);
                                                                    break;
                                                                case 18:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(167, 320);
                                                                    break;
                                                                case 19:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(80, 160);
                                                                    break;
                                                                case 20:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 380);
                                                                    break;
                                                                case 21:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
                                                                    break;
                                                                case 22:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(466);
                                                                    break;
                                                                case 23:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 296);
                                                                    break;
                                                                case 24:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(410, 502);
                                                                    break;
                                                                case 25:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE);
                                                                    break;
                                                                case 26:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
                                                                    break;
                                                                case 27:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(340);
                                                                    break;
                                                                case 28:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(228, 460);
                                                                    break;
                                                                case 29:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(390);
                                                                    break;
                                                                case 30:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(390, 450);
                                                                    break;
                                                                case 31:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_DFU_HAND_SHAKE_FAILED, 240);
                                                                    break;
                                                                case 32:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(192, 490);
                                                                    break;
                                                                case 33:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 172);
                                                                    break;
                                                                case 34:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(385, 320);
                                                                    break;
                                                                case 35:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(480);
                                                                    break;
                                                                case 36:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(194, 368);
                                                                    break;
                                                                case 37:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(360, 360);
                                                                    break;
                                                                case 38:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(296, 240);
                                                                    break;
                                                                case 39:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 320);
                                                                    break;
                                                                case 40:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(Opcodes.INVOKESTATIC, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK);
                                                                    break;
                                                                case 41:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 86);
                                                                    break;
                                                                case 42:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(402, 402);
                                                                    break;
                                                                case 43:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 160);
                                                                    break;
                                                                case 44:
                                                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 128);
                                                                    break;
                                                                default:
                                                                    eVarQ = null;
                                                                    break;
                                                            }
                                                            if (eVarQ != null) {
                                                                if (i21 == 13) {
                                                                    eVarQ.f708d = 18;
                                                                } else {
                                                                    eVarQ.f708d = 48;
                                                                }
                                                            }
                                                            Ne.b bVar = Ne.d.f3853a;
                                                            bVar.o("fc#dial");
                                                            bVar.e("lcd=%d", Integer.valueOf(i21));
                                                            eVar2 = eVarQ;
                                                        } else {
                                                            Ne.b bVar2 = Ne.d.f3853a;
                                                            bVar2.o("fc#dial");
                                                            bVar2.e("fcshape, lcd=%d, width=%d, height=%d, corner=%d", Integer.valueOf(i21), Integer.valueOf(eVar.f707b), Integer.valueOf(eVar.c), Integer.valueOf(eVar.f708d));
                                                            eVar2 = eVar;
                                                        }
                                                        return new C8.b(iD5, iD6, i21, eVar2, str, arrayList, i3, i11, iD3);
                                                    }
                                                }
                                                str = string;
                                                try {
                                                    arrayList3.add(new C8.a(bArr[i24] & 255, bArr[i24 + 1] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, ((int) (j >> 30)) & 1023, ((int) (j >> 20)) & 1023, ((int) (j >> 10)) & 1023, ((int) j) & 1023));
                                                    i24 += 7;
                                                    i16++;
                                                    i23 = i33;
                                                    i15 = i32;
                                                    bArr2 = bArr;
                                                    i10 = i18;
                                                    string = str;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    i10 = i18;
                                                    e.printStackTrace();
                                                    i11 = i10;
                                                    arrayList = arrayList4;
                                                    if (eVar == null) {
                                                        switch (i21) {
                                                            case 0:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 240);
                                                                break;
                                                            case 1:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(240);
                                                                break;
                                                            case 2:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 320);
                                                                break;
                                                            case 3:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(360);
                                                                break;
                                                            case 4:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 385);
                                                                break;
                                                            case 5:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 360);
                                                                break;
                                                            case 6:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
                                                                break;
                                                            case 7:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                                                                break;
                                                            case 8:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(348, 442);
                                                                break;
                                                            case 9:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_ENTER_OTA_MODE_FAILED, 240);
                                                                break;
                                                            case 10:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(200, 320);
                                                                break;
                                                            case 11:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(368, 448);
                                                                break;
                                                            case 12:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 390);
                                                                break;
                                                            case 13:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(172, 320);
                                                                break;
                                                            case 14:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(454);
                                                                break;
                                                            case 15:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 220);
                                                                break;
                                                            case 16:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 80);
                                                                break;
                                                            case 17:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 128);
                                                                break;
                                                            case 18:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(167, 320);
                                                                break;
                                                            case 19:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(80, 160);
                                                                break;
                                                            case 20:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 380);
                                                                break;
                                                            case 21:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
                                                                break;
                                                            case 22:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(466);
                                                                break;
                                                            case 23:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 296);
                                                                break;
                                                            case 24:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(410, 502);
                                                                break;
                                                            case 25:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE);
                                                                break;
                                                            case 26:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
                                                                break;
                                                            case 27:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(340);
                                                                break;
                                                            case 28:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(228, 460);
                                                                break;
                                                            case 29:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(390);
                                                                break;
                                                            case 30:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(390, 450);
                                                                break;
                                                            case 31:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_DFU_HAND_SHAKE_FAILED, 240);
                                                                break;
                                                            case 32:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(192, 490);
                                                                break;
                                                            case 33:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 172);
                                                                break;
                                                            case 34:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(385, 320);
                                                                break;
                                                            case 35:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(480);
                                                                break;
                                                            case 36:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(194, 368);
                                                                break;
                                                            case 37:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(360, 360);
                                                                break;
                                                            case 38:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(296, 240);
                                                                break;
                                                            case 39:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 320);
                                                                break;
                                                            case 40:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(Opcodes.INVOKESTATIC, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK);
                                                                break;
                                                            case 41:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 86);
                                                                break;
                                                            case 42:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(402, 402);
                                                                break;
                                                            case 43:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 160);
                                                                break;
                                                            case 44:
                                                                eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 128);
                                                                break;
                                                            default:
                                                                eVarQ = null;
                                                                break;
                                                        }
                                                        if (eVarQ != null) {
                                                            if (i21 == 13) {
                                                                eVarQ.f708d = 18;
                                                            } else {
                                                                eVarQ.f708d = 48;
                                                            }
                                                        }
                                                        Ne.b bVar3 = Ne.d.f3853a;
                                                        bVar3.o("fc#dial");
                                                        bVar3.e("lcd=%d", Integer.valueOf(i21));
                                                        eVar2 = eVarQ;
                                                    } else {
                                                        Ne.b bVar4 = Ne.d.f3853a;
                                                        bVar4.o("fc#dial");
                                                        bVar4.e("fcshape, lcd=%d, width=%d, height=%d, corner=%d", Integer.valueOf(i21), Integer.valueOf(eVar.f707b), Integer.valueOf(eVar.c), Integer.valueOf(eVar.f708d));
                                                        eVar2 = eVar;
                                                    }
                                                    return new C8.b(iD5, iD6, i21, eVar2, str, arrayList, i3, i11, iD3);
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                i18 = i10;
                                            }
                                        }
                                        bArr2 = bArr2;
                                        i10 = i10;
                                        i23 = i23;
                                        string = string;
                                        arrayList2 = arrayList3;
                                    }
                                    arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i31));
                                    Ne.b bVar5 = Ne.d.f3853a;
                                    bVar5.o("fc#dial");
                                    bVar5.e("dialSpace:%s", arrayList4.get(i25));
                                    i25++;
                                    i23 = i23;
                                    zC = z10;
                                    fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                                    bArr2 = bArr2;
                                    i10 = i10;
                                    string = string;
                                    i22 = 8;
                                } else {
                                    i24 = i14;
                                }
                                arrayList2 = null;
                                arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i31));
                                Ne.b bVar6 = Ne.d.f3853a;
                                bVar6.o("fc#dial");
                                bVar6.e("dialSpace:%s", arrayList4.get(i25));
                                i25++;
                                i23 = i23;
                                zC = z10;
                                fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                                bArr2 = bArr2;
                                i10 = i10;
                                string = string;
                                i22 = 8;
                            }
                            b10 = 0;
                            i14 = i12 + 1;
                            int i34 = (bArr2[i12] & 255) * 32;
                            if (zC3) {
                                i24 = i12 + 2;
                                i15 = bArr2[i14] & 255;
                                if (i15 > 0) {
                                    arrayList3 = new ArrayList(i15);
                                    i16 = 0;
                                    while (i16 < i15) {
                                        i17 = i24 + 6;
                                        int i35 = i15;
                                        bArr = bArr2;
                                        i18 = i10;
                                        j = ((long) bArr2[i17]) & 255;
                                        int i36 = i23;
                                        i19 = 1;
                                        while (i19 < 5) {
                                            j |= (((long) bArr[i17 - i19]) & 255) << (i19 * 8);
                                            i19++;
                                            string = string;
                                        }
                                        str = string;
                                        arrayList3.add(new C8.a(bArr[i24] & 255, bArr[i24 + 1] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, ((int) (j >> 30)) & 1023, ((int) (j >> 20)) & 1023, ((int) (j >> 10)) & 1023, ((int) j) & 1023));
                                        i24 += 7;
                                        i16++;
                                        i23 = i36;
                                        i15 = i35;
                                        bArr2 = bArr;
                                        i10 = i18;
                                        string = str;
                                    }
                                    bArr2 = bArr2;
                                    i10 = i10;
                                    i23 = i23;
                                    string = string;
                                    arrayList2 = arrayList3;
                                }
                                arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i34));
                                Ne.b bVar7 = Ne.d.f3853a;
                                bVar7.o("fc#dial");
                                bVar7.e("dialSpace:%s", arrayList4.get(i25));
                                i25++;
                                i23 = i23;
                                zC = z10;
                                fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                                bArr2 = bArr2;
                                i10 = i10;
                                string = string;
                                i22 = 8;
                            } else {
                                i24 = i14;
                            }
                            arrayList2 = null;
                            arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i34));
                            Ne.b bVar8 = Ne.d.f3853a;
                            bVar8.o("fc#dial");
                            bVar8.e("dialSpace:%s", arrayList4.get(i25));
                            i25++;
                            i23 = i23;
                            zC = z10;
                            fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                            bArr2 = bArr2;
                            i10 = i10;
                            string = string;
                            i22 = 8;
                        }
                        if (b11 == 0) {
                            int i37 = i26;
                            i20 = i37 + 1;
                            if (i20 == 1) {
                                b10 = -95;
                                i26 = i20;
                            } else {
                                if (i20 >= 2) {
                                }
                                i26 = i20;
                            }
                            i14 = i12 + 1;
                            int i38 = (bArr2[i12] & 255) * 32;
                            if (zC3) {
                                i24 = i12 + 2;
                                i15 = bArr2[i14] & 255;
                                if (i15 > 0) {
                                    arrayList3 = new ArrayList(i15);
                                    i16 = 0;
                                    while (i16 < i15) {
                                        i17 = i24 + 6;
                                        int i39 = i15;
                                        bArr = bArr2;
                                        i18 = i10;
                                        j = ((long) bArr2[i17]) & 255;
                                        int i310 = i23;
                                        i19 = 1;
                                        while (i19 < 5) {
                                            j |= (((long) bArr[i17 - i19]) & 255) << (i19 * 8);
                                            i19++;
                                            string = string;
                                        }
                                        str = string;
                                        arrayList3.add(new C8.a(bArr[i24] & 255, bArr[i24 + 1] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, ((int) (j >> 30)) & 1023, ((int) (j >> 20)) & 1023, ((int) (j >> 10)) & 1023, ((int) j) & 1023));
                                        i24 += 7;
                                        i16++;
                                        i23 = i310;
                                        i15 = i39;
                                        bArr2 = bArr;
                                        i10 = i18;
                                        string = str;
                                    }
                                    bArr2 = bArr2;
                                    i10 = i10;
                                    i23 = i23;
                                    string = string;
                                    arrayList2 = arrayList3;
                                }
                                arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i38));
                                Ne.b bVar9 = Ne.d.f3853a;
                                bVar9.o("fc#dial");
                                bVar9.e("dialSpace:%s", arrayList4.get(i25));
                                i25++;
                                i23 = i23;
                                zC = z10;
                                fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                                bArr2 = bArr2;
                                i10 = i10;
                                string = string;
                                i22 = 8;
                            } else {
                                i24 = i14;
                            }
                            arrayList2 = null;
                            arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i38));
                            Ne.b bVar10 = Ne.d.f3853a;
                            bVar10.o("fc#dial");
                            bVar10.e("dialSpace:%s", arrayList4.get(i25));
                            i25++;
                            i23 = i23;
                            zC = z10;
                            fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                            bArr2 = bArr2;
                            i10 = i10;
                            string = string;
                            i22 = 8;
                        }
                        int i311 = (bArr2[i12] & 255) * 32;
                        if (zC3) {
                            i24 = i12 + 2;
                            i15 = bArr2[i14] & 255;
                            if (i15 > 0) {
                                arrayList3 = new ArrayList(i15);
                                i16 = 0;
                                while (i16 < i15) {
                                    i17 = i24 + 6;
                                    int i312 = i15;
                                    bArr = bArr2;
                                    i18 = i10;
                                    j = ((long) bArr2[i17]) & 255;
                                    int i313 = i23;
                                    i19 = 1;
                                    while (i19 < 5) {
                                        j |= (((long) bArr[i17 - i19]) & 255) << (i19 * 8);
                                        i19++;
                                        string = string;
                                    }
                                    str = string;
                                    arrayList3.add(new C8.a(bArr[i24] & 255, bArr[i24 + 1] & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT, ((int) (j >> 30)) & 1023, ((int) (j >> 20)) & 1023, ((int) (j >> 10)) & 1023, ((int) j) & 1023));
                                    i24 += 7;
                                    i16++;
                                    i23 = i313;
                                    i15 = i312;
                                    bArr2 = bArr;
                                    i10 = i18;
                                    string = str;
                                }
                                bArr2 = bArr2;
                                i10 = i10;
                                i23 = i23;
                                string = string;
                                arrayList2 = arrayList3;
                            }
                            arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i311));
                            Ne.b bVar11 = Ne.d.f3853a;
                            bVar11.o("fc#dial");
                            bVar11.e("dialSpace:%s", arrayList4.get(i25));
                            i25++;
                            i23 = i23;
                            zC = z10;
                            fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                            bArr2 = bArr2;
                            i10 = i10;
                            string = string;
                            i22 = 8;
                        } else {
                            i24 = i14;
                        }
                        arrayList2 = null;
                        arrayList4.add(new C8.c(b11, i29, i13, arrayList2, b10, i311));
                        Ne.b bVar12 = Ne.d.f3853a;
                        bVar12.o("fc#dial");
                        bVar12.e("dialSpace:%s", arrayList4.get(i25));
                        i25++;
                        i23 = i23;
                        zC = z10;
                        fcDeviceInfo$IcTypeB = fcDeviceInfo$IcTypeB;
                        bArr2 = bArr2;
                        i10 = i10;
                        string = string;
                        i22 = 8;
                    } catch (Exception e13) {
                        e = e13;
                        str = string;
                        e.printStackTrace();
                        i11 = i10;
                        arrayList = arrayList4;
                        if (eVar == null) {
                            switch (i21) {
                                case 0:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 240);
                                    break;
                                case 1:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(240);
                                    break;
                                case 2:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 320);
                                    break;
                                case 3:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(360);
                                    break;
                                case 4:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 385);
                                    break;
                                case 5:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 360);
                                    break;
                                case 6:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
                                    break;
                                case 7:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                                    break;
                                case 8:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(348, 442);
                                    break;
                                case 9:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_ENTER_OTA_MODE_FAILED, 240);
                                    break;
                                case 10:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(200, 320);
                                    break;
                                case 11:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(368, 448);
                                    break;
                                case 12:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 390);
                                    break;
                                case 13:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(172, 320);
                                    break;
                                case 14:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(454);
                                    break;
                                case 15:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 220);
                                    break;
                                case 16:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 80);
                                    break;
                                case 17:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 128);
                                    break;
                                case 18:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(167, 320);
                                    break;
                                case 19:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(80, 160);
                                    break;
                                case 20:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 380);
                                    break;
                                case 21:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
                                    break;
                                case 22:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(466);
                                    break;
                                case 23:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 296);
                                    break;
                                case 24:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(410, 502);
                                    break;
                                case 25:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE);
                                    break;
                                case 26:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
                                    break;
                                case 27:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(340);
                                    break;
                                case 28:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(228, 460);
                                    break;
                                case 29:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(390);
                                    break;
                                case 30:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(390, 450);
                                    break;
                                case 31:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_DFU_HAND_SHAKE_FAILED, 240);
                                    break;
                                case 32:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(192, 490);
                                    break;
                                case 33:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 172);
                                    break;
                                case 34:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(385, 320);
                                    break;
                                case 35:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(480);
                                    break;
                                case 36:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(194, 368);
                                    break;
                                case 37:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(360, 360);
                                    break;
                                case 38:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(296, 240);
                                    break;
                                case 39:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 320);
                                    break;
                                case 40:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(Opcodes.INVOKESTATIC, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK);
                                    break;
                                case 41:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 86);
                                    break;
                                case 42:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(402, 402);
                                    break;
                                case 43:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 160);
                                    break;
                                case 44:
                                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 128);
                                    break;
                                default:
                                    eVarQ = null;
                                    break;
                            }
                            if (eVarQ != null) {
                                if (i21 == 13) {
                                    eVarQ.f708d = 18;
                                } else {
                                    eVarQ.f708d = 48;
                                }
                            }
                            Ne.b bVar13 = Ne.d.f3853a;
                            bVar13.o("fc#dial");
                            bVar13.e("lcd=%d", Integer.valueOf(i21));
                            eVar2 = eVarQ;
                        } else {
                            Ne.b bVar14 = Ne.d.f3853a;
                            bVar14.o("fc#dial");
                            bVar14.e("fcshape, lcd=%d, width=%d, height=%d, corner=%d", Integer.valueOf(i21), Integer.valueOf(eVar.f707b), Integer.valueOf(eVar.c), Integer.valueOf(eVar.f708d));
                            eVar2 = eVar;
                        }
                        return new C8.b(iD5, iD6, i21, eVar2, str, arrayList, i3, i11, iD3);
                    }
                    int i40 = ((bArr2[i24 + 3] & 255) << 16) | ((bArr2[i27] & 255) << 8) | (bArr2[i24 + 2] & 255);
                    if (i40 != 16777215) {
                        i28 = i40;
                    }
                    iD4 = bArr2[i24 + 4] & 255;
                    i12 = i24 + 5;
                    i13 = iD4;
                    int i210 = i28;
                    if (iD3 == i25) {
                        i10 = i13;
                    }
                    b10 = 0;
                    i14 = i12 + 1;
                } catch (Exception e14) {
                    e = e14;
                }
            }
            str = string;
            i11 = i10;
            arrayList = arrayList4;
        }
        if (eVar == null) {
            switch (i21) {
                case 0:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 240);
                    break;
                case 1:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(240);
                    break;
                case 2:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 320);
                    break;
                case 3:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(360);
                    break;
                case 4:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 385);
                    break;
                case 5:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 360);
                    break;
                case 6:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE);
                    break;
                case 7:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_ENTER_OTA_MODE_FAILED);
                    break;
                case 8:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(348, 442);
                    break;
                case 9:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_ENTER_OTA_MODE_FAILED, 240);
                    break;
                case 10:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(200, 320);
                    break;
                case 11:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(368, 448);
                    break;
                case 12:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 390);
                    break;
                case 13:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(172, 320);
                    break;
                case 14:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(454);
                    break;
                case 15:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 220);
                    break;
                case 16:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 80);
                    break;
                case 17:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 128);
                    break;
                case 18:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(167, 320);
                    break;
                case 19:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(80, 160);
                    break;
                case 20:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 380);
                    break;
                case 21:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_HAND_SHAKE_FAILED);
                    break;
                case 22:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(466);
                    break;
                case 23:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 296);
                    break;
                case 24:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(410, 502);
                    break;
                case 25:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(HttpStatusCodesKt.HTTP_REQUESTED_RANGE_NOT_SATISFIABLE);
                    break;
                case 26:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, DfuException.ERROR_DFU_COPY_IMAGE_FAILED);
                    break;
                case 27:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(340);
                    break;
                case 28:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(228, 460);
                    break;
                case 29:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(390);
                    break;
                case 30:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(390, 450);
                    break;
                case 31:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(DfuException.ERROR_DFU_HAND_SHAKE_FAILED, 240);
                    break;
                case 32:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(192, 490);
                    break;
                case 33:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(320, 172);
                    break;
                case 34:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(385, 320);
                    break;
                case 35:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.o(480);
                    break;
                case 36:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(194, 368);
                    break;
                case 37:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(360, 360);
                    break;
                case 38:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(296, 240);
                    break;
                case 39:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(240, 320);
                    break;
                case 40:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(Opcodes.INVOKESTATIC, DfuException.ERROR_REQUEST_MTU_NO_CALLBACK);
                    break;
                case 41:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 86);
                    break;
                case 42:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(402, 402);
                    break;
                case 43:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(128, 160);
                    break;
                case 44:
                    eVarQ = com.ugreen.unisdk.h6magic.custom.ota.a.q(160, 128);
                    break;
                default:
                    eVarQ = null;
                    break;
            }
            if (eVarQ != null && eVarQ.f706a == 0 && eVarQ.f707b != eVarQ.c) {
                if (i21 == 13) {
                    eVarQ.f708d = 18;
                } else {
                    eVarQ.f708d = 48;
                }
            }
            Ne.b bVar15 = Ne.d.f3853a;
            bVar15.o("fc#dial");
            bVar15.e("lcd=%d", Integer.valueOf(i21));
            eVar2 = eVarQ;
        } else {
            Ne.b bVar16 = Ne.d.f3853a;
            bVar16.o("fc#dial");
            bVar16.e("fcshape, lcd=%d, width=%d, height=%d, corner=%d", Integer.valueOf(i21), Integer.valueOf(eVar.f707b), Integer.valueOf(eVar.c), Integer.valueOf(eVar.f708d));
            eVar2 = eVar;
        }
        return new C8.b(iD5, iD6, i21, eVar2, str, arrayList, i3, i11, iD3);
    }

    public static p149l8.a c(String str, boolean z10) {
        if (z10 && !TextUtils.isEmpty(null)) {
            throw null;
        }
        byte[] bArr = new byte[32];
        byte[] bytes = str.getBytes();
        System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 28));
        return new p149l8.a((byte) 3, z10 ? (byte) 17 : (byte) 19, bArr);
    }

    public static final void d(Z6.g gVar) {
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        O6.a aVar = new O6.a();
        aVar.c = 0;
        aVar.f3893d = ParcelUuid.fromString("0000d0ff-3c17-d293-8e48-14fe2e4da212");
        aVar.f3894e = ParcelUuid.fromString("00006287-3c17-d293-8e48-14fe2e4da212");
        aVar.f3895f = ParcelUuid.fromString("00006387-3c17-d293-8e48-14fe2e4da212");
        ParcelUuid.fromString("00006487-3c17-d293-8e48-14fe2e4da212");
        aVar.f3891a = true;
        aVar.f3892b = false;
        aVar.c = 0;
        aVar.f3893d = parcelUuidFromString;
        aVar.f3894e = parcelUuidFromString2;
        aVar.f3895f = parcelUuidFromString3;
        aVar.f3896g = parcelUuidFromString4;
        aVar.f3897h = true;
        aVar.f3898i = 2;
        gVar.f6685E = aVar;
        if (com.bumptech.glide.d.P()) {
            f fVar = new f();
            fVar.f6679a = 2;
            fVar.f6680b = 20;
            fVar.c = 50L;
            gVar.f6689I = fVar;
        }
    }

    public static float[] e(float[] fArr, int i3) {
        if (fArr.length <= i3) {
            return fArr;
        }
        float[] fArr2 = new float[i3];
        float length = fArr.length / i3;
        int i10 = 0;
        while (i10 < i3) {
            int i11 = i10 + 1;
            int iMin = (int) Math.min(i11 * length, fArr.length);
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            for (int i12 = (int) (i10 * length); i12 < iMin; i12++) {
                float f11 = fArr[i12];
                if (f11 > f10) {
                    f10 = f11;
                }
            }
            fArr2[i10] = f10;
            i10 = i11;
        }
        return fArr2;
    }

    public static void f(String str, String reason) {
        String lowerCase;
        String string;
        h.g(reason, "reason");
        com.ugreen.rnmodule.rn.a aVar = null;
        if (str == null || (string = q.l1(str).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            h.f(lowerCase, "toLowerCase(...)");
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = "Speaker".toLowerCase(locale);
        h.f(lowerCase2, "toLowerCase(...)");
        if (h.b(lowerCase, lowerCase2) || h.b(lowerCase, "speaker")) {
            aVar = new com.ugreen.rnmodule.rn.a();
            aVar.f29627a = "Speaker";
            aVar.f29628b = "assets://speaker.bundle";
        } else {
            String lowerCase3 = "Headphones".toLowerCase(locale);
            h.f(lowerCase3, "toLowerCase(...)");
            if (h.b(lowerCase, lowerCase3) || h.b(lowerCase, "headphones") || h.b(lowerCase, "earbuds")) {
                aVar = new com.ugreen.rnmodule.rn.a();
                aVar.f29627a = "Headphones";
                aVar.f29628b = "assets://headphones.bundle";
            } else {
                String lowerCase4 = "WhiteNoise".toLowerCase(locale);
                h.f(lowerCase4, "toLowerCase(...)");
                if (h.b(lowerCase, lowerCase4) || h.b(lowerCase, "white-noise") || h.b(lowerCase, "whitenoise")) {
                    aVar = new com.ugreen.rnmodule.rn.a();
                    aVar.f29627a = "WhiteNoise";
                    aVar.f29628b = "assets://white-noise.bundle";
                }
            }
        }
        if (aVar != null) {
            boolean z10 = l.f27667a;
            Log.w("ReactHostProvider", "Fallback to existing RN bundle: " + reason + ", config: " + aVar);
            g(aVar.f29627a, aVar.f29628b);
            return;
        }
        String reason2 = reason + ", preferred component: " + str;
        h.g(reason2, "reason");
        boolean z11 = l.f27667a;
        Log.w("ReactHostProvider", "Fallback to default RN bundle: ".concat(reason2));
        g("Headphones", "assets://headphones.bundle");
    }

    public static void g(String str, String str2) {
        if (str.equals(f39309f) && str2.equals(f39307d)) {
            boolean z10 = c;
        }
        f39309f = str;
        f39307d = str2;
        c = false;
    }

    public static long h(byte[] bArr, int i3, GregorianCalendar gregorianCalendar) {
        int i10 = bArr[i3];
        int i11 = (i10 & 252) >> 2;
        int i12 = bArr[i3 + 1];
        int i13 = ((i10 & 3) << 2) | ((i12 & 192) >> 6);
        int i14 = (i12 & 62) >> 1;
        int i15 = bArr[i3 + 2];
        int i16 = bArr[i3 + 3];
        gregorianCalendar.set(1, i11 + 2000);
        gregorianCalendar.set(2, i13 - 1);
        gregorianCalendar.set(5, i14);
        gregorianCalendar.set(11, ((i12 & 1) << 4) | ((i15 & 240) >> 4));
        gregorianCalendar.set(12, ((i16 & 192) >> 6) | ((i15 & 15) << 2));
        gregorianCalendar.set(13, i16 & 63);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static boolean i(w wVar, o oVar, int i3, m mVar) {
        long jR = wVar.r();
        long j = jR >>> 16;
        if (j != i3) {
            return false;
        }
        boolean z10 = (j & 1) == 1;
        int i10 = (int) ((jR >> 12) & 15);
        int i11 = (int) ((jR >> 8) & 15);
        int i12 = (int) ((jR >> 4) & 15);
        int i13 = (int) ((jR >> 1) & 7);
        boolean z11 = (jR & 1) == 1;
        if (i12 <= 7) {
            if (i12 != oVar.f4477g - 1) {
                return false;
            }
        } else if (i12 > 10 || oVar.f4477g != 2) {
            return false;
        }
        if (!(i13 == 0 || i13 == oVar.f4479i) || z11) {
            return false;
        }
        try {
            long jW = wVar.w();
            if (!z10) {
                jW *= (long) oVar.f4473b;
            }
            mVar.f4469a = jW;
            int iM = M(i10, wVar);
            if (iM == -1 || iM > oVar.f4473b) {
                return false;
            }
            int i14 = oVar.f4475e;
            if (i11 != 0) {
                if (i11 <= 11) {
                    if (i11 != oVar.f4476f) {
                        return false;
                    }
                } else if (i11 != 12) {
                    if (i11 > 14) {
                        return false;
                    }
                    int iV = wVar.v();
                    if (i11 == 14) {
                        iV *= 10;
                    }
                    if (iV != i14) {
                        return false;
                    }
                } else if (wVar.q() * 1000 != i14) {
                    return false;
                }
            }
            int iQ = wVar.q();
            int i15 = wVar.c;
            byte[] bArr = wVar.f646b;
            int i16 = i15 - 1;
            int i17 = 0;
            for (int i18 = wVar.c; i18 < i16; i18++) {
                i17 = C4.G.k[i17 ^ (bArr[i18] & 255)];
            }
            int i19 = C4.G.f575a;
            return iQ == i17;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void j(Class cls, Object obj) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static void k(int i3, int i10, String str, boolean z10) {
        if (!z10) {
            throw new ArithmeticException(androidx.compose.foundation.text.o.p(D0.c.q("overflow: ", i3, str, "(", ", "), i10, ")"));
        }
    }

    public static void l(boolean z10, String str, long j, long j2) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j + ", " + j2 + ")");
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void n(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void o(boolean z10) {
        if (!z10) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static int p(Context context, String str) {
        int iNoteProxyOpNoThrow;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid && Objects.equals(packageName2, packageName) && Build.VERSION.SDK_INT >= 29) {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, p055e0.f.a(context)) : 1;
                    }
                } else {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                }
                if (iNoteProxyOpNoThrow != 0) {
                    return -2;
                }
            }
            return 0;
        }
        return -1;
    }

    public static final void q(int i3, int i10) {
        if (i3 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException((i3 != i10 ? d1.l(i3, i10, "Both size ", " and step ", " must be greater than zero.") : d1.m(i3, "size ", " must be greater than zero.")).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(SystraceSection systraceSection, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (th != null) {
            try {
                D0.c.z(systraceSection);
                return;
            } catch (Throwable th2) {
                kotlin.d.a(th, th2);
                return;
            }
        }
        if (systraceSection instanceof AutoCloseable) {
            systraceSection.close();
            return;
        }
        if (!(systraceSection instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) systraceSection;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z10 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z10) {
                    executorService.shutdownNow();
                    z10 = true;
                }
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public static String s(int i3, int i10, long j) {
        if (i3 <= 0) {
            return String.valueOf(j);
        }
        if (i10 == 1) {
            Locale locale = Locale.US;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j & 255);
            sb2.append(".");
            sb2.append((j >> 8) & 255);
            d1.C(sb2, ".", (j >> 16) & 255, ".");
            sb2.append((j >> 24) & 255);
            return sb2.toString();
        }
        if (i10 == 2) {
            Locale locale2 = Locale.US;
            StringBuilder sb3 = new StringBuilder();
            sb3.append((j >> 24) & 255);
            sb3.append(".");
            sb3.append((j >> 16) & 255);
            d1.C(sb3, ".", (j >> 8) & 255, ".");
            sb3.append(j & 255);
            return sb3.toString();
        }
        if (i10 == 3) {
            Locale locale3 = Locale.US;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(j & 15);
            sb4.append(".");
            sb4.append((j >> 4) & 255);
            d1.C(sb4, ".", (j >> 12) & 32767, ".");
            sb4.append((j >> 27) & 31);
            return sb4.toString();
        }
        if (i10 == 5) {
            Locale locale4 = Locale.US;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(j & 15);
            sb5.append(".");
            sb5.append((j >> 4) & 255);
            d1.C(sb5, ".", (j >> 12) & 511, ".");
            sb5.append((j >> 21) & 2047);
            return sb5.toString();
        }
        if (i10 == 515) {
            Locale locale5 = Locale.US;
            StringBuilder sb6 = new StringBuilder();
            sb6.append((j >> 24) & 255);
            sb6.append(".");
            sb6.append((j >> 16) & 255);
            d1.C(sb6, ".", (j >> 8) & 255, ".");
            sb6.append(j & 255);
            return sb6.toString();
        }
        if (i10 == 4) {
            return String.valueOf(j);
        }
        if (i10 == 7) {
            return String.valueOf(j);
        }
        if (i10 != 514) {
            return String.valueOf(j);
        }
        Locale locale6 = Locale.US;
        StringBuilder sb7 = new StringBuilder();
        sb7.append((j >> 8) & 255);
        sb7.append(".");
        sb7.append(j & 255);
        d1.C(sb7, ".", (j >> 24) & 255, ".");
        sb7.append((j >> 16) & 255);
        return sb7.toString();
    }

    public static boolean t(int i3, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            F6.b.i("createBond failed, device is null");
            return false;
        }
        try {
            Locale locale = Locale.US;
            F6.b.i("create bond for " + p058e3.a.j(bluetoothDevice.getAddress()) + ", transport=" + i3);
            Method method = bluetoothDevice.getClass().getMethod("createBond", Integer.TYPE);
            if (method != null) {
                return ((Boolean) method.invoke(bluetoothDevice, Integer.valueOf(i3))).booleanValue();
            }
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    public static ud.c u(AbstractC0230b abstractC0230b, AbstractC1928x abstractC1928x) throws IOException {
        org.bouncycastle.pqc.crypto.lms.i iVarF;
        if (abstractC0230b instanceof p053de.a) {
            p053de.a aVar = (p053de.a) abstractC0230b;
            return new ud.c(p106he.c.d(aVar.f30140b), new Y(d.b(aVar.c)), abstractC1928x, null);
        }
        if (abstractC0230b instanceof p091ge.a) {
            p091ge.a aVar2 = (p091ge.a) abstractC0230b;
            return new ud.c(new Bd.a(Zd.e.f6854d, new Zd.h(p106he.c.e(aVar2.f13929b))), new Y(d.b(aVar2.c)), null, null);
        }
        if (abstractC0230b instanceof p038ce.a) {
            Bd.a aVar3 = new Bd.a(Zd.e.f6855e);
            short[] sArrC = d.c(((p038ce.a) abstractC0230b).f14198b);
            byte[] bArr = new byte[sArrC.length * 2];
            for (int i3 = 0; i3 != sArrC.length; i3++) {
                short s10 = sArrC[i3];
                int i10 = i3 * 2;
                bArr[i10] = (byte) s10;
                bArr[i10 + 1] = (byte) (s10 >>> 8);
            }
            return new ud.c(aVar3, new Y(bArr), null, null);
        }
        if (abstractC0230b instanceof org.bouncycastle.pqc.crypto.lms.h) {
            org.bouncycastle.pqc.crypto.lms.h hVar = (org.bouncycastle.pqc.crypto.lms.h) abstractC0230b;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte b10 = (byte) 0;
            byteArrayOutputStream.write(b10);
            byte b11 = (byte) 0;
            byteArrayOutputStream.write(b11);
            byte b12 = (byte) 0;
            byteArrayOutputStream.write(b12);
            byte b13 = (byte) 1;
            byteArrayOutputStream.write(b13);
            try {
                byteArrayOutputStream.write(hVar.getEncoded());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(b10);
                byteArrayOutputStream2.write(b11);
                byteArrayOutputStream2.write(b12);
                byteArrayOutputStream2.write(b13);
                try {
                    byteArrayOutputStream2.write(hVar.f().b());
                    return new ud.c(new Bd.a(ud.b.f37865F1), new Y(byteArray), abstractC1928x, byteArrayOutputStream2.toByteArray());
                } catch (Exception e10) {
                    throw new RuntimeException(e10.getMessage(), e10);
                }
            } catch (Exception e11) {
                throw new RuntimeException(e11.getMessage(), e11);
            }
        }
        if (abstractC0230b instanceof org.bouncycastle.pqc.crypto.lms.b) {
            org.bouncycastle.pqc.crypto.lms.b bVar = (org.bouncycastle.pqc.crypto.lms.b) abstractC0230b;
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = bVar.f36580b;
            byteArrayOutputStream3.write((byte) (i11 >>> 24));
            byteArrayOutputStream3.write((byte) (i11 >>> 16));
            byteArrayOutputStream3.write((byte) (i11 >>> 8));
            byteArrayOutputStream3.write((byte) i11);
            try {
                byteArrayOutputStream3.write(bVar.getEncoded());
                byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                int i12 = bVar.f36580b;
                byteArrayOutputStream4.write((byte) (i12 >>> 24));
                byteArrayOutputStream4.write((byte) (i12 >>> 16));
                byteArrayOutputStream4.write((byte) (i12 >>> 8));
                byteArrayOutputStream4.write((byte) i12);
                synchronized (bVar) {
                    iVarF = ((org.bouncycastle.pqc.crypto.lms.h) bVar.f36581d.get(0)).f();
                }
                try {
                    byteArrayOutputStream4.write(iVarF.b());
                    return new ud.c(new Bd.a(ud.b.f37865F1), new Y(byteArray2), abstractC1928x, byteArrayOutputStream4.toByteArray());
                } catch (Exception e12) {
                    throw new RuntimeException(e12.getMessage(), e12);
                }
            } catch (Exception e13) {
                throw new RuntimeException(e13.getMessage(), e13);
            }
        }
        if (abstractC0230b instanceof org.bouncycastle.pqc.crypto.xmss.q) {
            org.bouncycastle.pqc.crypto.xmss.q qVar = (org.bouncycastle.pqc.crypto.xmss.q) abstractC0230b;
            Bd.a aVar4 = new Bd.a(Zd.e.f6856f, new Zd.i(qVar.c.f36669b, p106he.c.g(qVar.f13929b)));
            byte[] encoded = qVar.getEncoded();
            org.bouncycastle.pqc.crypto.xmss.p pVar = qVar.c;
            int i13 = pVar.f36673g;
            int i14 = pVar.f36669b;
            int i15 = (int) com.bumptech.glide.d.i(4, encoded);
            if (!com.bumptech.glide.d.Q(i14, i15)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            byte[] bArrY = com.bumptech.glide.d.y(4, i13, encoded);
            int i16 = 4 + i13;
            byte[] bArrY2 = com.bumptech.glide.d.y(i16, i13, encoded);
            int i17 = i16 + i13;
            byte[] bArrY3 = com.bumptech.glide.d.y(i17, i13, encoded);
            int i18 = i17 + i13;
            byte[] bArrY4 = com.bumptech.glide.d.y(i18, i13, encoded);
            int i19 = i18 + i13;
            byte[] bArrY5 = com.bumptech.glide.d.y(i19, encoded.length - i19, encoded);
            try {
                BDS bds = (BDS) com.bumptech.glide.d.w(bArrY5, BDS.class);
                return new ud.c(aVar4, bds.getMaxIndex() != (1 << i14) - 1 ? new Zd.m(i15, bArrY, bArrY2, bArrY3, bArrY4, bArrY5, bds.getMaxIndex()) : new Zd.m(i15, bArrY, bArrY2, bArrY3, bArrY4, bArrY5), abstractC1928x, null);
            } catch (ClassNotFoundException e14) {
                throw new IOException("cannot parse BDS: " + e14.getMessage());
            }
        }
        if (!(abstractC0230b instanceof n)) {
            if (!(abstractC0230b instanceof p025be.b)) {
                throw new IOException("key parameters not recognized");
            }
            p025be.b bVar2 = (p025be.b) abstractC0230b;
            return new ud.c(new Bd.a(Zd.e.c), new Zd.a(bVar2.c, bVar2.f13930d, bVar2.f13931e, bVar2.f13932f, bVar2.f13933g, p106he.c.a(bVar2.f13929b)), null, null);
        }
        n nVar = (n) abstractC0230b;
        C1922q c1922q = Zd.e.f6857g;
        org.bouncycastle.pqc.crypto.xmss.l lVar = nVar.c;
        Bd.a aVar5 = new Bd.a(c1922q, new Zd.j(lVar.c, lVar.f36650d, p106he.c.g(nVar.f13929b)));
        byte[] encoded2 = nVar.getEncoded();
        org.bouncycastle.pqc.crypto.xmss.l lVar2 = nVar.c;
        int i20 = lVar2.f36649b.f36673g;
        int i21 = lVar2.c;
        int i22 = (i21 + 7) / 8;
        long jI = (int) com.bumptech.glide.d.i(i22, encoded2);
        if (!com.bumptech.glide.d.Q(i21, jI)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] bArrY6 = com.bumptech.glide.d.y(i22, i20, encoded2);
        int i23 = i22 + i20;
        byte[] bArrY7 = com.bumptech.glide.d.y(i23, i20, encoded2);
        int i24 = i23 + i20;
        byte[] bArrY8 = com.bumptech.glide.d.y(i24, i20, encoded2);
        int i25 = i24 + i20;
        byte[] bArrY9 = com.bumptech.glide.d.y(i25, i20, encoded2);
        int i26 = i25 + i20;
        byte[] bArrY10 = com.bumptech.glide.d.y(i26, encoded2.length - i26, encoded2);
        try {
            BDSStateMap bDSStateMap = (BDSStateMap) com.bumptech.glide.d.w(bArrY10, BDSStateMap.class);
            return new ud.c(aVar5, bDSStateMap.getMaxIndex() != (1 << i21) - 1 ? new Zd.k(jI, bArrY6, bArrY7, bArrY8, bArrY9, bArrY10, bDSStateMap.getMaxIndex()) : new Zd.k(jI, bArrY6, bArrY7, bArrY8, bArrY9, bArrY10), abstractC1928x, null);
        } catch (ClassNotFoundException e15) {
            throw new IOException("cannot parse BDSStateMap: " + e15.getMessage());
        }
    }

    public static i0 v(Class cls) throws InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            h.f(objNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return (i0) objNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(androidx.compose.foundation.text.o.k(cls, "Cannot create an instance of "), e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(androidx.compose.foundation.text.o.k(cls, "Cannot create an instance of "), e11);
        } catch (NoSuchMethodException e12) {
            throw new RuntimeException(androidx.compose.foundation.text.o.k(cls, "Cannot create an instance of "), e12);
        }
    }

    public static void w(BluetoothDevice bluetoothDevice) {
        ParcelUuid[] uuids = bluetoothDevice.getUuids();
        if (uuids == null || uuids.length <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("supported features (UUIDs)");
        for (ParcelUuid parcelUuid : uuids) {
            sb2.append("\n\t" + parcelUuid.toString());
        }
        F6.b.i(sb2.toString());
    }

    public static long x(int i3) {
        int iM = ve.a.m(ve.a.m(ve.a.m(ve.a.m(i3, 65280, 8), 15728880, 4), 202116108, 2), 572662306, 1);
        return ((((long) (iM >>> 1)) & 1431655765) << 32) | (1431655765 & ((long) iM));
    }

    public static void y(int i3, long[] jArr, long[] jArr2) {
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            long jN = ve.a.n(1, ve.a.n(2, ve.a.n(4, ve.a.n(8, ve.a.n(16, jArr[i11], 4294901760L), 280375465148160L), 67555025218437360L), 868082074056920076L), 2459565876494606882L);
            jArr2[i10] = jN & 6148914691236517205L;
            jArr2[i10 + 1] = (jN >>> 1) & 6148914691236517205L;
            i10 += 2;
        }
    }

    public static final int z(androidx.compose.ui.text.font.s sVar, int i3) {
        boolean z10 = sVar.compareTo(androidx.compose.ui.text.font.s.f12265b) >= 0;
        boolean z11 = i3 == 1;
        if (z11 && z10) {
            return 3;
        }
        if (z10) {
            return 1;
        }
        return z11 ? 2 : 0;
    }
}
