package Q3;

import H1.C0228f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.H;
import androidx.appcompat.widget.d1;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0896t;
import androidx.core.view.W;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.bluetooth_connect.constant.GattError;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.testflow.activity.TestType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.math.BigInteger;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.load.java.n;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader$Kind;
import kotlin.text.q;
import kotlin.text.x;
import p281x9.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static androidx.compose.ui.graphics.vector.e f4205a;

    public static String A() {
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").j(com.ugreen.common.g.f27622B, "zh-Hans");
        if (strJ != null && q.z0(strJ, "in", false)) {
            strJ = "id";
        }
        if (!p.c0(strJ, new String[]{"zh", "zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id", "de", "fr", "ko", "pt", "pt-BR", "ar"})) {
            strJ = "en";
        }
        if ("zh".equals(strJ)) {
            strJ = "zh-Hans";
        }
        if ("pt".equals(strJ)) {
            strJ = "pt-BR";
        }
        return strJ == null ? "zh-Hans" : strJ;
    }

    public static String B() {
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").j("userId", "");
        return strJ == null ? "" : strJ;
    }

    public static boolean C(int[] iArr, int[] iArr2) {
        for (int i3 = 5; i3 >= 0; i3--) {
            int i10 = iArr[i3] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i3];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }

    public static final byte[] D(String str) {
        kotlin.jvm.internal.h.g(str, "<this>");
        String strS0 = x.s0(str, " ", "");
        byte[] bArr = new byte[strS0.length() / 2];
        int length = strS0.length() / 2;
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = i3 * 2;
            String strSubstring = strS0.substring(i10, i10 + 2);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            F0.a.l(16);
            bArr[i3] = (byte) Integer.parseInt(strSubstring, 16);
        }
        return bArr;
    }

    public static void E(String str, Object obj) {
        Log.i(str.toString(), obj.toString());
    }

    public static final boolean F(Oa.e eVar) {
        kotlin.jvm.internal.h.g(eVar, "<this>");
        return eVar.equals(Oa.b.f3918a) || (eVar instanceof Oa.c);
    }

    public static void G(int i3) {
        w2.c cVar = com.ugreen.common.h.f27662b;
        MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), "cur_info");
        if (i3 == 0) {
            List list = com.ugreen.common.g.f27641a;
            mmkvB.n("privacy_consent_granted", false);
        }
        mmkvB.m("token", "");
        mmkvB.m("userId", "");
        mmkvB.m("account", "");
        mmkvB.m("nickName", "");
        mmkvB.m("realName", "");
        mmkvB.m(TmpConstant.KEY_SIGN_VALUE, "");
        mmkvB.m("refreshToken", "");
        mmkvB.m("pic", "");
        AbstractC1141j.i(mmkvB.i(ak.f23976a), "-info", cVar.q()).m(com.ugreen.common.g.f27661z, "");
    }

    public static boolean H() {
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (x.n0(strJ, "", false) || x.n0(strJ2, "", false) || x.n0(strJ3, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            com.tencent.mars.xlog.Log.i("isLoginApp", "isLoginApp false");
            return false;
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        com.tencent.mars.xlog.Log.i("isLoginApp", "isLoginApp true");
        return true;
    }

    public static boolean I(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 6; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean J(int[] iArr) {
        for (int i3 = 0; i3 < 6; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean K(long[] jArr) {
        for (int i3 = 0; i3 < 3; i3++) {
            if (jArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static Class L(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new p121ie.b(str, 2));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void M(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        int i3 = 1;
        long j12 = ((long) iArr[0]) & 4294967295L;
        long j13 = j12 * j;
        iArr3[0] = (int) j13;
        long j14 = (j12 * j2) + (j13 >>> 32);
        iArr3[1] = (int) j14;
        long j15 = (j12 * j3) + (j14 >>> 32);
        iArr3[2] = (int) j15;
        long j16 = (j12 * j9) + (j15 >>> 32);
        iArr3[3] = (int) j16;
        long j17 = (j12 * j10) + (j16 >>> 32);
        iArr3[4] = (int) j17;
        long j18 = (j12 * j11) + (j17 >>> 32);
        iArr3[5] = (int) j18;
        int i10 = 6;
        iArr3[6] = (int) (j18 >>> 32);
        while (true) {
            int i11 = i3;
            if (i11 >= i10) {
                return;
            }
            long j19 = ((long) iArr[i11]) & 4294967295L;
            long j20 = (j19 * j) + (((long) iArr3[i11]) & 4294967295L);
            iArr3[i11] = (int) j20;
            i3 = i11 + 1;
            long j21 = j10;
            long j22 = (j19 * j2) + (((long) iArr3[i3]) & 4294967295L) + (j20 >>> 32);
            iArr3[i3] = (int) j22;
            int i12 = i11 + 2;
            long j23 = (j19 * j3) + (((long) iArr3[i12]) & 4294967295L) + (j22 >>> 32);
            iArr3[i12] = (int) j23;
            int i13 = i11 + 3;
            long j24 = (j19 * j9) + (((long) iArr3[i13]) & 4294967295L) + (j23 >>> 32);
            iArr3[i13] = (int) j24;
            int i14 = i11 + 4;
            long j25 = (j19 * j21) + (((long) iArr3[i14]) & 4294967295L) + (j24 >>> 32);
            iArr3[i14] = (int) j25;
            int i15 = i11 + 5;
            long j26 = (j19 * j11) + (((long) iArr3[i15]) & 4294967295L) + (j25 >>> 32);
            iArr3[i15] = (int) j26;
            iArr3[i11 + 6] = (int) (j26 >>> 32);
            j10 = j21;
            i10 = 6;
        }
    }

    public static int N(int[] iArr, int[] iArr2, int[] iArr3) {
        int i3 = 0;
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        long j12 = 0;
        while (i3 < 6) {
            long j13 = j;
            int i10 = i3;
            long j14 = ((long) iArr[i3]) & 4294967295L;
            long j15 = (((long) iArr3[i10]) & 4294967295L) + (j14 * j13);
            iArr3[i10] = (int) j15;
            int i11 = i10 + 1;
            long j16 = (j14 * j2) + (((long) iArr3[i11]) & 4294967295L) + (j15 >>> 32);
            iArr3[i11] = (int) j16;
            int i12 = i10 + 2;
            long j17 = (j14 * j3) + (((long) iArr3[i12]) & 4294967295L) + (j16 >>> 32);
            iArr3[i12] = (int) j17;
            int i13 = i10 + 3;
            long j18 = (j14 * j9) + (((long) iArr3[i13]) & 4294967295L) + (j17 >>> 32);
            iArr3[i13] = (int) j18;
            int i14 = i10 + 4;
            long j19 = (j14 * j10) + (((long) iArr3[i14]) & 4294967295L) + (j18 >>> 32);
            iArr3[i14] = (int) j19;
            int i15 = i10 + 5;
            long j20 = (j14 * j11) + (((long) iArr3[i15]) & 4294967295L) + (j19 >>> 32);
            iArr3[i15] = (int) j20;
            int i16 = i10 + 6;
            long j21 = (j20 >>> 32) + (((long) iArr3[i16]) & 4294967295L) + j12;
            iArr3[i16] = (int) j21;
            j12 = j21 >>> 32;
            i3 = i11;
            j = j13;
        }
        return (int) j12;
    }

    public static String O(int i3) {
        if (i3 == 147) {
            return "0x0093-GATT_CONNECTION_TIMEOUT";
        }
        if (i3 == 257) {
            return "0x0101-TOO MANY OPEN CONNECTIONS";
        }
        switch (i3) {
            case 0:
                return "0x0000-SUCCESS";
            case 1:
                return "0x0001-GATT_INVALID_HANDLE";
            case 2:
                return "0x0002-GATT_READ_NOT_PERMIT";
            case 3:
                return "0x0003-GATT_WRITE_NOT_PERMIT";
            case 4:
                return "0x0004-GATT_INVALID_PDU";
            case 5:
                return "0x0005-GATT_INSUF_AUTHENTICATION";
            case 6:
                return "0x0006-GATT_REQ_NOT_SUPPORTED";
            case 7:
                return "0x0007-GATT_INVALID_OFFSET";
            case 8:
                return "0x0008-GATT_INSUF_AUTHORIZATION";
            case 9:
                return "0x0009-GATT_PREPARE_Q_FULL";
            case 10:
                return "0x000a-GATT_NOT_FOUND";
            case 11:
                return "0x000b-GATT_NOT_LONG";
            case 12:
                return "0x000c-GATT_INSUF_KEY_SIZE";
            case 13:
                return "0x000d-GATT_INVALID_ATTR_LEN";
            case 14:
                return "0x000e-GATT_ERR_UNLIKELY";
            case 15:
                return "0x000f-GATT_INSUF_ENCRYPTION";
            case 16:
                return "0x0010-GATT_UNSUPPORT_GRP_TYPE";
            case 17:
                return "0x0011-GATT_INSUF_RESOURCE";
            default:
                switch (i3) {
                    case 128:
                        return "0x0080-GATT_NO_RESOURCES";
                    case 129:
                        return "0x0081-GATT_INTERNAL_ERROR";
                    case 130:
                        return "0x0082-GATT_WRONG_STATE";
                    case 131:
                        return "0x0083-GATT_DB_FULL";
                    case OptionNumberRegistry.RESERVED_2 /* 132 */:
                        return "0x0084-GATT_BUSY";
                    case GattError.GATT_ERROR /* 133 */:
                        return "0x0085-GATT_ERROR";
                    case 134:
                        return "0x0086-GATT_CMD_STARTED";
                    case 135:
                        return "0x0087-GATT_ILLEGAL_PARAMETER";
                    case OptionNumberRegistry.RESERVED_3 /* 136 */:
                        return "0x0088-GATT_PENDING";
                    case 137:
                        return "0x0089-GATT_AUTH_FAIL";
                    case 138:
                        return "0x008a-GATT_MORE";
                    case 139:
                        return "0x008b-GATT_INVALID_CFG";
                    case OptionNumberRegistry.RESERVED_4 /* 140 */:
                        return "0x008c-GATT_SERVICE_STARTED";
                    case 141:
                        return "0x008d-GATT_ENCRYPED_NO_MITM";
                    case 142:
                        return "0x008e-GATT_NOT_ENCRYPTED";
                    case 143:
                        return "0x008f-GATT_CONGESTED";
                    default:
                        switch (i3) {
                            case 253:
                                return "0x00FD-GATT_CCC_CFG_ERR";
                            case 254:
                                return "0x00FE-GATT_PRC_IN_PROGRESS";
                            case 255:
                                return "0x00FF-GATT_OUT_OF_RANGE";
                            default:
                                return d1.m(i3, "UNKNOWN (", ")");
                        }
                }
        }
    }

    public static D1.a P(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        return new D1.a(H1.q.a(cVar, jVar, 1.0f, C0228f.f2370b, false), 0);
    }

    public static D1.b Q(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar, boolean z10) {
        return new D1.b(H1.q.a(bVar, jVar, z10 ? I1.l.c() : 1.0f, C0228f.c, false), 1);
    }

    public static D1.a R(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar, int i3) {
        A3.e eVar = new A3.e(1);
        eVar.f55b = i3;
        ArrayList arrayListA = H1.q.a(cVar, jVar, 1.0f, eVar, false);
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            J1.a aVar = (J1.a) arrayListA.get(i10);
            E1.c cVar2 = (E1.c) aVar.f2847b;
            E1.c cVar3 = (E1.c) aVar.c;
            if (cVar2 != null && cVar3 != null) {
                float[] fArr = cVar2.f1174a;
                int length = fArr.length;
                float[] fArr2 = cVar3.f1174a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f10 = Float.NaN;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        float f11 = fArr3[i12];
                        if (f11 != f10) {
                            fArr3[i11] = f11;
                            i11++;
                            f10 = fArr3[i12];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i11);
                    aVar = new J1.a(cVar2.b(fArrCopyOfRange), cVar3.b(fArrCopyOfRange));
                }
            }
            arrayListA.set(i10, aVar);
        }
        return new D1.a(arrayListA, 1);
    }

    public static D1.a S(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) {
        return new D1.a(H1.q.a(bVar, jVar, 1.0f, C0228f.f2371d, false), 2);
    }

    public static D1.a T(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.j jVar) {
        return new D1.a(H1.q.a(cVar, jVar, I1.l.c(), C0228f.f2373f, true), 3);
    }

    public static final byte[] U(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        o(inputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.h.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final void V(View view, H h10) {
        kotlin.jvm.internal.h.g(view, "<this>");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, h10);
    }

    public static void W(ViewGroup viewGroup, float f10) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof p031c5.g) {
            ((p031c5.g) background).j(f10);
        }
    }

    public static void X(View view, p031c5.g gVar) {
        U4.a aVar = gVar.f14079a.f14067b;
        if (aVar == null || !aVar.f5208a) {
            return;
        }
        float fE = CropImageView.DEFAULT_ASPECT_RATIO;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            fE += W.e((View) parent);
        }
        p031c5.f fVar = gVar.f14079a;
        if (fVar.f14074l != fE) {
            fVar.f14074l = fE;
            gVar.n();
        }
    }

    public static void Y(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof p031c5.g) {
            X(viewGroup, (p031c5.g) background);
        }
    }

    public static void Z(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & 4294967295L;
        int i3 = 12;
        int i10 = 0;
        int i11 = 5;
        while (true) {
            int i12 = i11 - 1;
            long j2 = ((long) iArr[i11]) & 4294967295L;
            long j3 = j2 * j2;
            iArr2[i3 - 1] = (i10 << 31) | ((int) (j3 >>> 33));
            i3 -= 2;
            iArr2[i3] = (int) (j3 >>> 1);
            i10 = (int) j3;
            if (i12 <= 0) {
                long j9 = j * j;
                long j10 = (j9 >>> 33) | (((long) (i10 << 31)) & 4294967295L);
                iArr2[0] = (int) j9;
                int i13 = ((int) (j9 >>> 32)) & 1;
                long j11 = ((long) iArr[1]) & 4294967295L;
                long j12 = ((long) iArr2[2]) & 4294967295L;
                long j13 = (j11 * j) + j10;
                int i14 = (int) j13;
                iArr2[1] = i13 | (i14 << 1);
                long j14 = ((long) iArr[2]) & 4294967295L;
                long j15 = ((long) iArr2[3]) & 4294967295L;
                long j16 = ((long) iArr2[4]) & 4294967295L;
                long j17 = (j14 * j) + j12 + (j13 >>> 32);
                int i15 = (int) j17;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long jC = D0.c.c(j14, j11, j17 >>> 32, j15);
                long j18 = j16 + (jC >>> 32);
                long j19 = ((long) iArr[3]) & 4294967295L;
                long j20 = (((long) iArr2[5]) & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (((long) iArr2[6]) & 4294967295L) + (j20 >>> 32);
                long j23 = j20 & 4294967295L;
                long j24 = (j19 * j) + (jC & 4294967295L);
                int i16 = (int) j24;
                iArr2[3] = (i15 >>> 31) | (i16 << 1);
                int i17 = i16 >>> 31;
                long jC2 = D0.c.c(j19, j11, j24 >>> 32, j21);
                long jC3 = D0.c.c(j19, j14, jC2 >>> 32, j23);
                long j25 = j22 + (jC3 >>> 32);
                long j26 = ((long) iArr[4]) & 4294967295L;
                long j27 = (((long) iArr2[7]) & 4294967295L) + (j25 >>> 32);
                long j28 = j25 & 4294967295L;
                long j29 = (((long) iArr2[8]) & 4294967295L) + (j27 >>> 32);
                long j30 = j27 & 4294967295L;
                long j31 = (j26 * j) + (jC2 & 4294967295L);
                int i18 = (int) j31;
                iArr2[4] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                long jC4 = D0.c.c(j26, j11, j31 >>> 32, jC3 & 4294967295L);
                long jC5 = D0.c.c(j26, j14, jC4 >>> 32, j28);
                long jC6 = D0.c.c(j26, j19, jC5 >>> 32, j30);
                long j32 = j29 + (jC6 >>> 32);
                long j33 = ((long) iArr[5]) & 4294967295L;
                long j34 = (((long) iArr2[9]) & 4294967295L) + (j32 >>> 32);
                long j35 = j32 & 4294967295L;
                long j36 = (((long) iArr2[10]) & 4294967295L) + (j34 >>> 32);
                long j37 = j34 & 4294967295L;
                long j38 = (j33 * j) + (jC4 & 4294967295L);
                int i20 = (int) j38;
                iArr2[5] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                long jC7 = D0.c.c(j33, j11, j38 >>> 32, jC5 & 4294967295L);
                long jC8 = D0.c.c(j33, j14, jC7 >>> 32, jC6 & 4294967295L);
                long jC9 = D0.c.c(j33, j19, jC8 >>> 32, j35);
                long jC10 = D0.c.c(j33, j26, jC9 >>> 32, j37);
                long j39 = j36 + (jC10 >>> 32);
                int i22 = (int) jC7;
                iArr2[6] = (i22 << 1) | i21;
                int i23 = (int) jC8;
                iArr2[7] = (i22 >>> 31) | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) jC9;
                iArr2[8] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) jC10;
                iArr2[9] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j39;
                iArr2[10] = i28 | (i29 << 1);
                iArr2[11] = ((iArr2[11] + ((int) (j39 >>> 32))) << 1) | (i29 >>> 31);
                return;
            }
            i11 = i12;
        }
    }

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = F.a.f1545b;
        return jFloatToRawIntBits;
    }

    public static int a0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j9 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j9;
        long j10 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j9 >> 32);
        iArr3[4] = (int) j10;
        long j11 = ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L)) + (j10 >> 32);
        iArr3[5] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static int b(Z6.j jVar, P6.a aVar, int i3) {
        if (jVar == null) {
            return 1;
        }
        long j = jVar.f6740d;
        if (j == 4294967295L || j == -1) {
            F6.b.i(String.format("invalid version:0x%04X, no need to check", Long.valueOf(j)));
            return 1;
        }
        int iA = I6.d.b(i3, aVar.f4090l).a(I6.d.b(i3, j));
        F6.b.i(String.format(Locale.US, "compare image, imageId=0x%04X, compare=%d ", Integer.valueOf(jVar.f6739b), Integer.valueOf(iA)));
        return iA;
    }

    public static void b0(int i3, int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[i3]) & 4294967295L) - (((long) iArr2[i10]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[i3 + 1]) & 4294967295L) - (((long) iArr2[i10 + 1]) & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[i3 + 2]) & 4294967295L) - (((long) iArr2[i10 + 2]) & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j9 = ((((long) iArr[i3 + 3]) & 4294967295L) - (((long) iArr2[i10 + 3]) & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j9;
        long j10 = ((((long) iArr[i3 + 4]) & 4294967295L) - (((long) iArr2[i10 + 4]) & 4294967295L)) + (j9 >> 32);
        iArr3[4] = (int) j10;
        iArr3[5] = (int) (((((long) iArr[i3 + 5]) & 4294967295L) - (((long) iArr2[i10 + 5]) & 4294967295L)) + (j10 >> 32));
    }

    public static final io.mimi.sdk.testflow.steps.setup.testtype.b c(TestType testType) {
        int i3 = io.mimi.sdk.testflow.steps.setup.testtype.c.f32454a[testType.ordinal()];
        if (i3 == 1) {
            return new io.mimi.sdk.testflow.steps.setup.testtype.b(new int[]{R.id.mtGirlIv, R.id.mtAnnotationAboveTv, R.id.mtAnnotationBelowTv, R.id.mtTopIv, R.id.mtBottomIv, R.id.mtSmallGuyIv, R.id.mtSmallGirlIv}, R.string.mimi_flow_test_selection_item_mt_title, R.string.mimi_flow_test_selection_item_mt_subtitle, R.string.mimi_flow_test_selection_item_mt_explainer);
        }
        if (i3 == 2) {
            return new io.mimi.sdk.testflow.steps.setup.testtype.b(new int[]{R.id.pttGirlIv, R.id.pttAnnotationAboveTv, R.id.pttAnnotationBelowTv, R.id.pttTopIv, R.id.pttBottomIv}, R.string.mimi_flow_test_selection_item_ptt_title, R.string.mimi_flow_test_selection_item_ptt_subtitle, R.string.mimi_flow_test_selection_item_ptt_explainer);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void c0(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j9 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j3 >> 32);
        iArr2[3] = (int) j9;
        long j10 = ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j9 >> 32);
        iArr2[4] = (int) j10;
        iArr2[5] = (int) (((((long) iArr2[5]) & 4294967295L) - (4294967295L & ((long) iArr[5]))) + (j10 >> 32));
    }

    public static int d(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        long j11 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (j10 >>> 32);
        iArr3[5] = (int) j11;
        return (int) (j11 >>> 32);
    }

    public static BigInteger d0(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i3 = 0; i3 < 6; i3++) {
            int i10 = iArr[i3];
            if (i10 != 0) {
                org.bouncycastle.util.d.n(i10, (5 - i3) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int e(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j9 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j9;
        long j10 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j9 >>> 32);
        iArr3[4] = (int) j10;
        long j11 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L) + (j10 >>> 32);
        iArr3[5] = (int) j11;
        return (int) (j11 >>> 32);
    }

    public static BigInteger e0(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i3 = 0; i3 < 3; i3++) {
            long j = jArr[i3];
            if (j != 0) {
                org.bouncycastle.util.d.s((2 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int f(int i3, int i10, int[] iArr, int[] iArr2, int i11) {
        long j = (((long) iArr[i3]) & 4294967295L) + (((long) iArr2[i10]) & 4294967295L) + (((long) i11) & 4294967295L);
        iArr2[i10] = (int) j;
        int i12 = i10 + 1;
        long j2 = (((long) iArr[i3 + 1]) & 4294967295L) + (((long) iArr2[i12]) & 4294967295L) + (j >>> 32);
        iArr2[i12] = (int) j2;
        int i13 = i10 + 2;
        long j3 = (((long) iArr[i3 + 2]) & 4294967295L) + (((long) iArr2[i13]) & 4294967295L) + (j2 >>> 32);
        iArr2[i13] = (int) j3;
        int i14 = i10 + 3;
        long j9 = (((long) iArr[i3 + 3]) & 4294967295L) + (((long) iArr2[i14]) & 4294967295L) + (j3 >>> 32);
        iArr2[i14] = (int) j9;
        int i15 = i10 + 4;
        long j10 = (((long) iArr[i3 + 4]) & 4294967295L) + (((long) iArr2[i15]) & 4294967295L) + (j9 >>> 32);
        iArr2[i15] = (int) j10;
        int i16 = i10 + 5;
        long j11 = (((long) iArr[i3 + 5]) & 4294967295L) + (4294967295L & ((long) iArr2[i16])) + (j10 >>> 32);
        iArr2[i16] = (int) j11;
        return (int) (j11 >>> 32);
    }

    public static Bitmap f0(Drawable drawable, int i3, int i10) {
        int intrinsicWidth = (i10 & 1) != 0 ? drawable.getIntrinsicWidth() : 1;
        if ((i10 & 2) != 0) {
            i3 = drawable.getIntrinsicHeight();
        }
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && i3 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, i3, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i3, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, intrinsicWidth, i3);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }

    public static int g(int[] iArr, int[] iArr2) {
        long j = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[12]) & 4294967295L);
        int i3 = (int) j;
        iArr[6] = i3;
        iArr2[12] = i3;
        long j2 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[13]) & 4294967295L) + (j >>> 32);
        int i10 = (int) j2;
        iArr[7] = i10;
        iArr2[13] = i10;
        long j3 = (((long) iArr[8]) & 4294967295L) + (((long) iArr2[14]) & 4294967295L) + (j2 >>> 32);
        int i11 = (int) j3;
        iArr[8] = i11;
        iArr2[14] = i11;
        long j9 = (((long) iArr[9]) & 4294967295L) + (((long) iArr2[15]) & 4294967295L) + (j3 >>> 32);
        int i12 = (int) j9;
        iArr[9] = i12;
        iArr2[15] = i12;
        long j10 = (((long) iArr[10]) & 4294967295L) + (((long) iArr2[16]) & 4294967295L) + (j9 >>> 32);
        int i13 = (int) j10;
        iArr[10] = i13;
        iArr2[16] = i13;
        long j11 = (((long) iArr[11]) & 4294967295L) + (4294967295L & ((long) iArr2[17])) + (j10 >>> 32);
        int i14 = (int) j11;
        iArr[11] = i14;
        iArr2[17] = i14;
        return (int) (j11 >>> 32);
    }

    public static final C1972m g0(g0 g0Var) {
        kotlin.jvm.internal.h.g(g0Var, "<this>");
        C1972m c1972m = (C1972m) n.f34282d.get(g0Var);
        return c1972m == null ? AbstractC1973n.f(g0Var) : c1972m;
    }

    public static void h(T0.c cVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i3 = 0;
        while (i3 < length) {
            Object obj = objArr[i3];
            i3++;
            if (obj == null) {
                cVar.W(i3);
            } else if (obj instanceof byte[]) {
                cVar.O(i3, (byte[]) obj);
            } else if (obj instanceof Float) {
                cVar.V(((Number) obj).floatValue(), i3);
            } else if (obj instanceof Double) {
                cVar.V(((Number) obj).doubleValue(), i3);
            } else if (obj instanceof Long) {
                cVar.L(i3, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                cVar.L(i3, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                cVar.L(i3, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                cVar.L(i3, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                cVar.H(i3, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i3 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                cVar.L(i3, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    public static p281x9.l h0(Integer num) {
        p281x9.l lVar = null;
        Object obj = null;
        if (num != null) {
            int iIntValue = num.intValue();
            p281x9.k kVar = p281x9.k.f38443e;
            for (Object obj2 : t.b0(kVar, p281x9.k.c, p281x9.k.f38444f, p281x9.k.f38441b, p281x9.k.f38442d)) {
                if (((p281x9.l) obj2).f38445a == iIntValue) {
                    obj = obj2;
                    break;
                }
            }
            lVar = (p281x9.l) obj;
            if (lVar == null) {
                return kVar;
            }
        }
        return lVar;
    }

    public static int i(Z6.k kVar, Z6.j jVar, boolean z10, int i3, P6.a aVar, int i10) {
        if (jVar == null) {
            return 1;
        }
        long j = jVar.f6740d;
        if (j == 4294967295L || j == -1) {
            F6.b.i(String.format("invalid inactive version:0x%04X, no need to check", Long.valueOf(j)));
            return 1;
        }
        int iL = l(i3, aVar.f4093o, aVar.k, aVar.f4090l, aVar.f4089i, kVar.f6769b, j, kVar.f6777g, i10, z10);
        F6.b.d(String.format(Locale.US, "compare inactive image, imageId=0x%04X, compare=%d ", Integer.valueOf(jVar.f6739b), Integer.valueOf(iL)));
        return iL;
    }

    public static final ArrayList i0(List list, Map map) {
        Map softwareMap = map;
        String str = "<this>";
        kotlin.jvm.internal.h.g(list, "<this>");
        kotlin.jvm.internal.h.g(softwareMap, "softwareMap");
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w9.c cVar = (w9.c) it.next();
            Iterable<w9.b> softwareEntities = (List) softwareMap.get(cVar.f38222b);
            if (softwareEntities == null) {
                softwareEntities = EmptyList.INSTANCE;
            }
            kotlin.jvm.internal.h.g(softwareEntities, "softwareEntities");
            String str2 = cVar.c;
            String str3 = cVar.f38222b;
            ArrayList arrayList2 = new ArrayList(u.h0(softwareEntities));
            for (w9.b bVar : softwareEntities) {
                kotlin.jvm.internal.h.g(bVar, str);
                String str4 = bVar.f38209b;
                long j = bVar.f38213g;
                String str5 = bVar.f38215i;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = bVar.f38214h;
                arrayList2.add(new p048d9.b(str4, j, str5, str6 == null ? "" : str6, bVar.c, bVar.f38210d.f38461a, bVar.j, bVar.f38216l, bVar.f38217m.f38445a));
                str = str;
            }
            arrayList.add(new p048d9.a(str2, str3, arrayList2, cVar.f38224e.f38445a, cVar.f38225f, cVar.f38226g));
            softwareMap = map;
        }
        return arrayList;
    }

    public static void j(P6.a aVar, int i3, Z6.k kVar) {
        Z6.j jVarI = kVar.i(aVar.k);
        Z6.j jVarK = kVar.k(aVar.k);
        aVar.x = b(jVarI, aVar, i3);
        aVar.f4101y = b(jVarK, aVar, i3);
    }

    public static y j0(String str) {
        if (str != null) {
            return com.bumptech.glide.e.u(str);
        }
        return null;
    }

    public static int k(long j, long j2, int i3, int i10, int i11) {
        F6.b.i(String.format(Locale.US, "checkVersion: bin=%08X(%d) %s, soc=%08X(%d) %s", Long.valueOf(j), Long.valueOf(j), p289y3.a.s(i3, i11, j), Long.valueOf(j2), Long.valueOf(j2), p289y3.a.s(i10, i11, j2)));
        if (j2 == 4294967295L) {
            return 1;
        }
        if (i3 <= 0) {
            long jY = y(i10, i11, j2);
            if (j > jY) {
                return 1;
            }
            return j == jY ? 0 : -1;
        }
        if (i10 > 0) {
            return I6.d.b(i11, j).a(I6.d.b(i11, j2));
        }
        long jY2 = y(i3, i11, j);
        if (jY2 > j2) {
            return 1;
        }
        return jY2 == j2 ? 0 : -1;
    }

    public static String k0(int i3) {
        if (i3 == 1) {
            return "Text";
        }
        if (i3 == 2) {
            return "Ascii";
        }
        if (i3 == 3) {
            return "Number";
        }
        if (i3 == 4) {
            return "Phone";
        }
        if (i3 == 5) {
            return "Uri";
        }
        if (i3 == 6) {
            return "Email";
        }
        if (i3 == 7) {
            return "Password";
        }
        if (i3 == 8) {
            return "NumberPassword";
        }
        return i3 == 9 ? "Decimal" : "Invalid";
    }

    public static int l(int i3, int i10, int i11, long j, int i12, int i13, long j2, int i14, int i15, boolean z10) {
        if (i12 >= 2 && i10 == 1040) {
            i15 = 516;
        }
        if (i12 <= 0) {
            i15 = 7;
        }
        return I6.d.b(i15, j).a(I6.d.b(U6.b.g(i3, i13, i14, i11, z10), j2));
    }

    public static List l0(String str) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                return q.Y0(str, new String[]{"|||"});
            }
        }
        return null;
    }

    public static void m(int i3, int[] iArr, int[] iArr2) {
        iArr2[i3] = iArr[0];
        iArr2[i3 + 1] = iArr[1];
        iArr2[i3 + 2] = iArr[2];
        iArr2[i3 + 3] = iArr[3];
        iArr2[i3 + 4] = iArr[4];
        iArr2[i3 + 5] = iArr[5];
    }

    public static void n(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
        jArr2[i3 + 2] = jArr[2];
    }

    public static final long o(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i3 = inputStream.read(bArr);
        long j = 0;
        while (i3 >= 0) {
            outputStream.write(bArr, 0, i3);
            j += (long) i3;
            i3 = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    public static p224rc.b p(Class klass) {
        Ac.b bVar;
        kotlin.reflect.jvm.internal.impl.load.kotlin.q aVar;
        KotlinClassHeader$Kind kotlinClassHeader$Kind;
        kotlin.jvm.internal.h.g(klass, "klass");
        Ac.g gVar = new Ac.g();
        gVar.f164a = null;
        gVar.f165b = null;
        gVar.c = 0;
        gVar.f166d = null;
        gVar.f167e = null;
        gVar.f168f = null;
        gVar.f169g = null;
        gVar.f170h = null;
        C0896t c0896tK = kotlin.jvm.internal.h.k(klass.getDeclaredAnnotations());
        while (c0896tK.hasNext()) {
            Annotation annotation = (Annotation) c0896tK.next();
            kotlin.jvm.internal.h.d(annotation);
            Class clsC = ve.a.C(ve.a.A(annotation));
            kotlin.reflect.jvm.internal.impl.name.b bVarA = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(clsC);
            kotlin.reflect.jvm.internal.impl.name.c cVarA = bVarA.a();
            if (cVarA.equals(v.f34299a)) {
                aVar = new Ac.e(gVar, 0);
            } else if (cVarA.equals(v.f34310o)) {
                aVar = new p056e1.h(gVar, 1);
            } else if (Ac.g.f163i || gVar.f169g != null || (kotlinClassHeader$Kind = (KotlinClassHeader$Kind) Ac.g.j.get(bVarA)) == null) {
                aVar = null;
            } else {
                gVar.f169g = kotlinClassHeader$Kind;
                aVar = new org.bouncycastle.jcajce.util.a(gVar, 1);
            }
            if (aVar != null) {
                G2.a.K(aVar, annotation, clsC);
            }
        }
        Fc.f fVar = Fc.f.f2078g;
        if (gVar.f169g == null || gVar.f164a == null) {
            bVar = null;
        } else {
            Fc.f fVar2 = new Fc.f(gVar.f164a, (gVar.c & 8) != 0);
            if (fVar2.b(fVar)) {
                KotlinClassHeader$Kind kotlinClassHeader$Kind2 = gVar.f169g;
                if ((kotlinClassHeader$Kind2 == KotlinClassHeader$Kind.CLASS || kotlinClassHeader$Kind2 == KotlinClassHeader$Kind.FILE_FACADE || kotlinClassHeader$Kind2 == KotlinClassHeader$Kind.MULTIFILE_CLASS_PART) && gVar.f166d == null) {
                    bVar = null;
                }
            } else {
                gVar.f168f = gVar.f166d;
                gVar.f166d = null;
            }
            String[] strArr = gVar.f170h;
            if (strArr != null) {
                Fc.a.a(strArr);
            }
            bVar = new Ac.b(gVar.f169g, fVar2, gVar.f166d, gVar.f168f, gVar.f167e, gVar.f165b, gVar.c);
        }
        if (bVar == null) {
            return null;
        }
        return new p224rc.b(klass, bVar);
    }

    public static J.c q(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? new p031c5.i() : new p031c5.d();
        }
        return new p031c5.i();
    }

    public static boolean r(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z10;
        int i3 = 5;
        while (true) {
            z10 = true;
            if (i3 < 0) {
                break;
            }
            int i10 = iArr[6 + i3] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i3];
            if (i10 < i11) {
                z10 = false;
                break;
            }
            if (i10 > i11) {
                break;
            }
            i3--;
        }
        if (z10) {
            b0(6, 0, iArr, iArr2, iArr3);
            return z10;
        }
        b0(0, 6, iArr2, iArr, iArr3);
        return z10;
    }

    public static void s(String str) {
        Log.e("", "******************************SKIN-ERROR-START********************************");
        Log.e("", "******************************************************************************");
        Log.e("szj出错了", str.toString());
        Log.e("", "******************************************************************************");
        Log.e("", "*******************************SKIN-ERROR-END*********************************");
    }

    public static boolean t(int[] iArr, int[] iArr2) {
        for (int i3 = 5; i3 >= 0; i3--) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static int u(float f10) {
        return ((int) (((double) f10) + 16384.0d)) - 16384;
    }

    public static final void v(long j, byte[] bArr, int i3, int i10, int i11) {
        int i12 = 7 - i10;
        int i13 = 8 - i11;
        if (i13 > i12) {
            return;
        }
        while (true) {
            int i14 = kotlin.text.g.f35013a[(int) ((j >> (i12 << 3)) & 255)];
            int i15 = i3 + 1;
            bArr[i3] = (byte) (i14 >> 8);
            i3 += 2;
            bArr[i15] = (byte) i14;
            if (i12 == i13) {
                return;
            } else {
                i12--;
            }
        }
    }

    public static int[] w(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[6];
        for (int i3 = 0; i3 < 6; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static int x(int[] iArr) {
        return iArr[0] & 1;
    }

    public static int y(int i3, int i10, long j) {
        long j2;
        long j3;
        long j9;
        long j10;
        if (i3 <= 0) {
            return (int) j;
        }
        if (i10 == 1) {
            j10 = j >> 24;
        } else {
            if (i10 != 515) {
                if (i10 == 2) {
                    j9 = j & 255;
                } else {
                    if (i10 == 3) {
                        j2 = j >> 27;
                        j3 = 31;
                    } else if (i10 == 5) {
                        j2 = j >> 21;
                        j3 = 2047;
                    } else {
                        if (i10 == 4) {
                            return (int) j;
                        }
                        if (i10 == 7) {
                            return (int) j;
                        }
                        if (i10 != 514) {
                            return (int) j;
                        }
                    }
                    j9 = j2 & j3;
                }
                return (int) j9;
            }
            j10 = (j >> 8) | j;
        }
        j9 = j10 & 255;
        return (int) j9;
    }

    public static String z() {
        String strJ = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").j("countryId", "");
        return strJ == null ? "" : strJ;
    }
}
