package p000a;

import D0.c;
import F6.b;
import Gc.n;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.v1;
import androidx.appcompat.widget.x1;
import androidx.compose.ui.graphics.vector.e;
import com.google.android.exoplayer2.AbstractC1141j;
import com.luck.picture.lib.config.PictureMimeType;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.common.map.CoordType;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Proxy;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.p;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.text.q;
import kotlin.text.x;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.pqc.crypto.lms.h;
import org.bouncycastle.pqc.crypto.lms.k;
import org.bouncycastle.util.d;
import p119ic.f;
import p119ic.i;
import p129jc.C1905b;
import p130jd.AbstractC1924t;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p201pc.AbstractC2180m;
import p201pc.C2176i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6897a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6898b = false;
    public static volatile com.ugreen.iot.utils.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static e f6899d;

    public static BigInteger A0(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i3 = 0; i3 < 8; i3++) {
            int i10 = iArr[i3];
            if (i10 != 0) {
                d.n(i10, (7 - i3) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static boolean B(int[] iArr, int[] iArr2) {
        for (int i3 = 7; i3 >= 0; i3--) {
            if (iArr[i3] != iArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static BigInteger B0(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i3 = 0; i3 < 4; i3++) {
            long j = jArr[i3];
            if (j != 0) {
                d.s((3 - i3) << 3, j, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static boolean C(long[] jArr, long[] jArr2) {
        for (int i3 = 3; i3 >= 0; i3--) {
            if (jArr[i3] != jArr2[i3]) {
                return false;
            }
        }
        return true;
    }

    public static boolean D(int[] iArr, int[] iArr2) {
        if (iArr.length != iArr2.length) {
            return false;
        }
        boolean z10 = true;
        for (int length = iArr.length - 1; length >= 0; length--) {
            z10 &= iArr[length] == iArr2[length];
        }
        return z10;
    }

    public static i D0(int i3, int i10) {
        if (i10 > Integer.MIN_VALUE) {
            return new i(i3, i10 - 1, 1);
        }
        i iVar = i.f31158d;
        return i.f31158d;
    }

    public static int[] E(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[8];
        for (int i3 = 0; i3 < 8; i3++) {
            iArr[i3] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static Pair E0(double d10, double d11) {
        return W(d10, d11) ? new Pair(Double.valueOf(d10), Double.valueOf(d11)) : h(d10, d11);
    }

    public static Pair F(double d10, double d11) {
        double dSin = (Math.sin(d10 * 52.35987755982988d) * 2.0E-5d) + Math.sqrt((d10 * d10) + (d11 * d11));
        double dCos = (Math.cos(d11 * 52.35987755982988d) * 3.0E-6d) + Math.atan2(d10, d11);
        return new Pair(Double.valueOf((Math.sin(dCos) * dSin) + 0.006d), Double.valueOf((Math.cos(dCos) * dSin) + 0.0065d));
    }

    public static Pair G(double d10, double d11) {
        if (W(d10, d11)) {
            return new Pair(Double.valueOf(d10), Double.valueOf(d11));
        }
        Pair pairE0 = E0(d10, d11);
        double d12 = 2;
        return new Pair(Double.valueOf((d10 * d12) - ((Number) pairE0.component1()).doubleValue()), Double.valueOf((d11 * d12) - ((Number) pairE0.component2()).doubleValue()));
    }

    public static h H(k kVar, org.bouncycastle.pqc.crypto.lms.d dVar, int i3, byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            int length = bArr2.length;
            kVar.getClass();
            if (length >= 32) {
                return new h(kVar, dVar, i3, bArr, 1 << kVar.f36619b, bArr2);
            }
        }
        kVar.getClass();
        throw new IllegalArgumentException("root seed is less than 32");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static U I(kotlin.reflect.jvm.internal.impl.name.h hVar, InterfaceC1964e interfaceC1964e) {
        if (hVar == null) {
            a(19);
            throw null;
        }
        if (interfaceC1964e == null) {
            a(20);
            throw null;
        }
        Collection collectionZ = interfaceC1964e.z();
        if (collectionZ.size() != 1) {
            return null;
        }
        for (U u3 : ((C2176i) collectionZ.iterator().next()).N()) {
            if (((AbstractC2180m) u3).getName().equals(hVar)) {
                return u3;
            }
        }
        return null;
    }

    public static int J(int[] iArr) {
        return iArr[0] & 1;
    }

    public static final int K(Cursor c10, String str) {
        kotlin.jvm.internal.h.g(c10, "c");
        int columnIndex = c10.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c10.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = c10.getColumnNames();
        kotlin.jvm.internal.h.f(columnNames, "columnNames");
        String strConcat = ".".concat(str);
        String strH = c.h('`', ".", str);
        int length = columnNames.length;
        int i3 = 0;
        int i10 = 0;
        while (i3 < length) {
            String str2 = columnNames[i3];
            int i11 = i10 + 1;
            if (str2.length() >= str.length() + 2 && (x.m0(str2, strConcat, false) || (str2.charAt(0) == '`' && x.m0(str2, strH, false)))) {
                return i10;
            }
            i3++;
            i10 = i11;
        }
        return -1;
    }

    public static final int L(Cursor c10, String str) {
        String strE0;
        kotlin.jvm.internal.h.g(c10, "c");
        int iK = K(c10, str);
        if (iK >= 0) {
            return iK;
        }
        try {
            String[] columnNames = c10.getColumnNames();
            kotlin.jvm.internal.h.f(columnNames, "c.columnNames");
            strE0 = p.E0(columnNames, null, null, null, null, 63);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            strE0 = "unknown";
        }
        throw new IllegalArgumentException(androidx.media3.common.d.h("column '", str, "' does not exist. Available columns: ", strE0));
    }

    public static com.ugreen.common.session.c M() {
        return (com.ugreen.common.session.c) com.ugreen.common.session.c.f27675e.getValue();
    }

    public static float N(int i3, String[] strArr) {
        float f10 = Float.parseFloat(strArr[i3]);
        if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    public static boolean O(int[] iArr, int[] iArr2) {
        for (int i3 = 7; i3 >= 0; i3--) {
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

    public static void P(Context context, boolean z10) {
        f6897a = z10;
        f6898b = true;
        Locale locale = Locale.US;
        boolean z11 = f6897a;
        b.e("{\nLIBRARY_PACKAGE_NAME=com.realsil.sdk.dfu\ncom.realsil.sdk:rtk-dfu:3.14.25\nDEBUG=" + Boolean.FALSE + "\nBUILD_TYPE=release\nDEBUG_ENABLE=" + z11 + "\n}", true);
        if (t6.c.f37741q == null) {
            t6.c.o(context);
        }
        t6.b.g(context);
        t6.d.b(context);
        int i3 = P6.a.f4070L;
    }

    public static final boolean Q(long j) {
        float fD = F.c.d(j);
        if (Float.isInfinite(fD) || Float.isNaN(fD)) {
            return false;
        }
        float fE = F.c.e(j);
        return (Float.isInfinite(fE) || Float.isNaN(fE)) ? false : true;
    }

    public static final boolean R(J j) {
        kotlin.jvm.internal.h.g(j, "<this>");
        return j.getGetter() == null;
    }

    public static boolean S(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static boolean T(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean U(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 8; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean V(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i3 = 1; i3 < 4; i3++) {
            if (jArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean W(double d10, double d11) {
        return d11 < 72.004d || d11 > 137.8347d || d10 < 0.8293d || d10 > 55.8271d;
    }

    public static final boolean X(Context context) {
        kotlin.jvm.internal.h.g(context, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0;
    }

    public static final boolean Y(long j) {
        int i3 = F.c.f1552e;
        return j != F.c.f1551d;
    }

    public static final boolean Z(long j) {
        int i3 = F.c.f1552e;
        return j == F.c.f1551d;
    }

    public static /* synthetic */ void a(int i3) {
        String str = i3 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 18 ? 3 : 2];
        switch (i3) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i3 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i3) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static boolean a0(int[] iArr) {
        for (int i3 = 0; i3 < 8; i3++) {
            if (iArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final long b(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i3 = F.c.f1552e;
        return jFloatToRawIntBits;
    }

    public static boolean b0(long[] jArr) {
        for (int i3 = 0; i3 < 4; i3++) {
            if (jArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static byte[] c(String str, String str2, String str3) throws Exception {
        int i3;
        byte[] bArr = new byte[16];
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int i10 = 8;
        if (bytes.length < 8) {
            throw new Exception("sonce 小于8字节");
        }
        for (int i11 = 0; i11 < 8; i11++) {
            bArr[i11] = bytes[i11];
        }
        byte[] bytes2 = str2.getBytes(StandardCharsets.UTF_8);
        if (bytes2.length < 4) {
            throw new Exception("ts 小于4个字节");
        }
        while (true) {
            if (i10 >= 12) {
                break;
            }
            bArr[i10] = bytes2[i10 - 8];
            i10++;
        }
        byte[] bytes3 = str3.getBytes(StandardCharsets.UTF_8);
        if (bytes3.length < 4) {
            throw new Exception("pk 小于4个字节");
        }
        for (i3 = 12; i3 < 16; i3++) {
            bArr[i3] = bytes3[i3 - 12];
        }
        return bArr;
    }

    public static void c0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        long j12 = ((long) iArr2[6]) & 4294967295L;
        long j13 = ((long) iArr2[7]) & 4294967295L;
        long j14 = ((long) iArr[0]) & 4294967295L;
        long j15 = j14 * j;
        iArr3[0] = (int) j15;
        long j16 = (j14 * j2) + (j15 >>> 32);
        iArr3[1] = (int) j16;
        long j17 = (j14 * j3) + (j16 >>> 32);
        iArr3[2] = (int) j17;
        long j18 = (j14 * j9) + (j17 >>> 32);
        iArr3[3] = (int) j18;
        long j19 = (j14 * j10) + (j18 >>> 32);
        iArr3[4] = (int) j19;
        long j20 = (j14 * j11) + (j19 >>> 32);
        iArr3[5] = (int) j20;
        long j21 = (j14 * j12) + (j20 >>> 32);
        iArr3[6] = (int) j21;
        long j22 = (j14 * j13) + (j21 >>> 32);
        iArr3[7] = (int) j22;
        int i3 = (int) (j22 >>> 32);
        iArr3[8] = i3;
        int i10 = 1;
        for (int i11 = 8; i10 < i11; i11 = 8) {
            long j23 = ((long) iArr[i10]) & 4294967295L;
            long j24 = j10;
            long j25 = (j23 * j) + (((long) iArr3[i10]) & 4294967295L);
            iArr3[i10] = (int) j25;
            int i12 = i10 + 1;
            long j26 = (j23 * j2) + (((long) iArr3[i12]) & 4294967295L) + (j25 >>> 32);
            iArr3[i12] = (int) j26;
            int i13 = i10 + 2;
            long j27 = (j23 * j3) + (((long) iArr3[i13]) & 4294967295L) + (j26 >>> 32);
            iArr3[i13] = (int) j27;
            int i14 = i10 + 3;
            long j28 = (j23 * j9) + (((long) iArr3[i14]) & 4294967295L) + (j27 >>> 32);
            iArr3[i14] = (int) j28;
            int i15 = i10 + 4;
            long j29 = (j23 * j24) + (((long) iArr3[i15]) & 4294967295L) + (j28 >>> 32);
            iArr3[i15] = (int) j29;
            int i16 = i10 + 5;
            long j30 = (j23 * j11) + (((long) iArr3[i16]) & 4294967295L) + (j29 >>> 32);
            iArr3[i16] = (int) j30;
            int i17 = i10 + 6;
            long j31 = (j23 * j12) + (((long) iArr3[i17]) & 4294967295L) + (j30 >>> 32);
            iArr3[i17] = (int) j31;
            long j32 = j31 >>> 32;
            int i18 = i10 + 7;
            long j33 = (j23 * j13) + (((long) iArr3[i18]) & 4294967295L) + j32;
            iArr3[i18] = (int) j33;
            iArr3[i10 + 8] = (int) (j33 >>> 32);
            i10 = i12;
            j10 = j24;
        }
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
        long j12 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (j11 >>> 32);
        iArr3[6] = (int) j12;
        long j13 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (j12 >>> 32);
        iArr3[7] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int d0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & 4294967295L;
        long j2 = ((long) iArr2[1]) & 4294967295L;
        long j3 = ((long) iArr2[2]) & 4294967295L;
        long j9 = ((long) iArr2[3]) & 4294967295L;
        long j10 = ((long) iArr2[4]) & 4294967295L;
        long j11 = ((long) iArr2[5]) & 4294967295L;
        long j12 = ((long) iArr2[6]) & 4294967295L;
        long j13 = ((long) iArr2[7]) & 4294967295L;
        long j14 = 0;
        int i3 = 0;
        while (i3 < 8) {
            long j15 = ((long) iArr[i3]) & 4294967295L;
            long j16 = (j15 * j) + (((long) iArr3[i3]) & 4294967295L);
            int i10 = i3;
            iArr3[i10] = (int) j16;
            int i11 = i10 + 1;
            long j17 = (j15 * j2) + (((long) iArr3[i11]) & 4294967295L) + (j16 >>> 32);
            iArr3[i11] = (int) j17;
            int i12 = i10 + 2;
            long j18 = (j15 * j3) + (((long) iArr3[i12]) & 4294967295L) + (j17 >>> 32);
            iArr3[i12] = (int) j18;
            int i13 = i10 + 3;
            long j19 = (j15 * j9) + (((long) iArr3[i13]) & 4294967295L) + (j18 >>> 32);
            iArr3[i13] = (int) j19;
            int i14 = i10 + 4;
            long j20 = (j15 * j10) + (((long) iArr3[i14]) & 4294967295L) + (j19 >>> 32);
            iArr3[i14] = (int) j20;
            int i15 = i10 + 5;
            long j21 = (j15 * j11) + (((long) iArr3[i15]) & 4294967295L) + (j20 >>> 32);
            iArr3[i15] = (int) j21;
            int i16 = i10 + 6;
            long j22 = (j15 * j12) + (((long) iArr3[i16]) & 4294967295L) + (j21 >>> 32);
            iArr3[i16] = (int) j22;
            int i17 = i10 + 7;
            long j23 = (j15 * j13) + (((long) iArr3[i17]) & 4294967295L) + (j22 >>> 32);
            iArr3[i17] = (int) j23;
            int i18 = i10 + 8;
            long j24 = (j23 >>> 32) + (((long) iArr3[i18]) & 4294967295L) + j14;
            iArr3[i18] = (int) j24;
            j14 = j24 >>> 32;
            i3 = i11;
        }
        return (int) j14;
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
        long j12 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L) + (j11 >>> 32);
        iArr3[6] = (int) j12;
        long j13 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (((long) iArr3[7]) & 4294967295L) + (j12 >>> 32);
        iArr3[7] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static byte[] e0(Bitmap bitmap, int i3, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            width = height;
        }
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        int i12 = width2 > width ? width : width2;
        if (height2 <= width) {
            width = height2;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (width2 - i12) / 2, (height2 - width) / 2, i12, width);
        kotlin.jvm.internal.h.f(bitmapCreateBitmap, "createBitmap(bitmap, sta…Y, cropWidth, cropHeight)");
        Bitmap bitmapS0 = s0(bitmapCreateBitmap, i3, i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i13 = 100;
        while (true) {
            byteArrayOutputStream.reset();
            bitmapS0.compress(Bitmap.CompressFormat.JPEG, i13, byteArrayOutputStream);
            if (byteArrayOutputStream.size() <= i11) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.h.f(byteArray, "byteArray");
                return byteArray;
            }
            i13 -= 5;
        }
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
        long j11 = (((long) iArr[i3 + 5]) & 4294967295L) + (((long) iArr2[i16]) & 4294967295L) + (j10 >>> 32);
        iArr2[i16] = (int) j11;
        int i17 = i10 + 6;
        long j12 = (((long) iArr[i3 + 6]) & 4294967295L) + (((long) iArr2[i17]) & 4294967295L) + (j11 >>> 32);
        iArr2[i17] = (int) j12;
        int i18 = i10 + 7;
        long j13 = (((long) iArr[i3 + 7]) & 4294967295L) + (4294967295L & ((long) iArr2[i18])) + (j12 >>> 32);
        iArr2[i18] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static void f0(LinkedHashMap linkedHashMap, String str, String str2) {
        if (str2 == null || q.N0(str2)) {
            return;
        }
        Object obj = linkedHashMap.get(str);
        if (obj == null || ((obj instanceof String) && q.N0((CharSequence) obj))) {
            linkedHashMap.put(str, str2 != null ? q.l1(str2).toString() : null);
        }
    }

    public static int g(int[] iArr, int[] iArr2) {
        long j = (((long) iArr[8]) & 4294967295L) + (((long) iArr2[16]) & 4294967295L);
        int i3 = (int) j;
        iArr[8] = i3;
        iArr2[16] = i3;
        long j2 = (((long) iArr[9]) & 4294967295L) + (((long) iArr2[17]) & 4294967295L) + (j >>> 32);
        int i10 = (int) j2;
        iArr[9] = i10;
        iArr2[17] = i10;
        long j3 = (((long) iArr[10]) & 4294967295L) + (((long) iArr2[18]) & 4294967295L) + (j2 >>> 32);
        int i11 = (int) j3;
        iArr[10] = i11;
        iArr2[18] = i11;
        long j9 = (((long) iArr[11]) & 4294967295L) + (((long) iArr2[19]) & 4294967295L) + (j3 >>> 32);
        int i12 = (int) j9;
        iArr[11] = i12;
        iArr2[19] = i12;
        long j10 = (((long) iArr[12]) & 4294967295L) + (((long) iArr2[20]) & 4294967295L) + (j9 >>> 32);
        int i13 = (int) j10;
        iArr[12] = i13;
        iArr2[20] = i13;
        long j11 = (((long) iArr[13]) & 4294967295L) + (((long) iArr2[21]) & 4294967295L) + (j10 >>> 32);
        int i14 = (int) j11;
        iArr[13] = i14;
        iArr2[21] = i14;
        long j12 = (((long) iArr[14]) & 4294967295L) + (((long) iArr2[22]) & 4294967295L) + (j11 >>> 32);
        int i15 = (int) j12;
        iArr[14] = i15;
        iArr2[22] = i15;
        long j13 = (((long) iArr[15]) & 4294967295L) + (4294967295L & ((long) iArr2[23])) + (j12 >>> 32);
        int i16 = (int) j13;
        iArr[15] = i16;
        iArr2[23] = i16;
        return (int) (j13 >>> 32);
    }

    public static Pair h(double d10, double d11) {
        double d12 = d11 - 105.0d;
        double d13 = d10 - 35.0d;
        double d14 = d12 * 2.0d;
        double d15 = d13 * 0.2d * d13;
        double d16 = d12 * 0.1d;
        double d17 = d16 * d13;
        double dSqrt = Math.sqrt(Math.abs(d12)) * 0.2d;
        double d18 = 6.0d * d12 * 3.141592653589793d;
        double d19 = d14 * 3.141592653589793d;
        double dSin = ((((Math.sin(d19) * 20.0d) + (Math.sin(d18) * 20.0d)) * 2.0d) / 3.0d) + dSqrt + d17 + d15 + (d13 * 3.0d) + (-100.0d) + d14;
        double d20 = d13 * 3.141592653589793d;
        double dSin2 = ((((Math.sin(d20 / 30.0d) * 320.0d) + (Math.sin((d13 / 12.0d) * 3.141592653589793d) * 160.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d13 / 3.0d) * 3.141592653589793d) * 40.0d) + (Math.sin(d20) * 20.0d)) * 2.0d) / 3.0d) + dSin;
        double d21 = d16 * d12;
        double dSin3 = ((((Math.sin((d12 / 30.0d) * 3.141592653589793d) * 300.0d) + (Math.sin((d12 / 12.0d) * 3.141592653589793d) * 150.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d12 / 3.0d) * 3.141592653589793d) * 40.0d) + (Math.sin(d12 * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d19) * 20.0d) + (Math.sin(d18) * 20.0d)) * 2.0d) / 3.0d) + (Math.sqrt(Math.abs(d12)) * 0.1d) + d21 + (d13 * 2.0d) + d12 + 300.0d + d17;
        double d22 = (d10 / 180.0d) * 3.141592653589793d;
        double dSin4 = Math.sin(d22);
        double d23 = ((double) 1) - ((0.006693421622965943d * dSin4) * dSin4);
        double dSqrt2 = Math.sqrt(d23);
        return new Pair(Double.valueOf(d10 + ((dSin2 * 180.0d) / ((6335552.717000426d / (d23 * dSqrt2)) * 3.141592653589793d))), Double.valueOf(d11 + ((dSin3 * 180.0d) / ((Math.cos(d22) * (6378245.0d / dSqrt2)) * 3.141592653589793d))));
    }

    public static boolean i(X500Name x500Name, X500Name x500Name2) {
        p308zd.b[] bVarArrI = x500Name.i();
        p308zd.b[] bVarArrI2 = x500Name2.i();
        if (bVarArrI.length == bVarArrI2.length) {
            boolean z10 = (bVarArrI[0].h() == null || bVarArrI2[0].h() == null) ? false : !bVarArrI[0].h().f39640a.o(bVarArrI2[0].h().f39640a);
            for (int i3 = 0; i3 != bVarArrI.length; i3++) {
                p308zd.b bVar = bVarArrI[i3];
                if (z10) {
                    for (int length = bVarArrI2.length - 1; length >= 0; length--) {
                        p308zd.b bVar2 = bVarArrI2[length];
                        if (bVar2 != null && i0(bVar, bVar2)) {
                            bVarArrI2[length] = null;
                        }
                    }
                } else {
                    for (int i10 = 0; i10 != bVarArrI2.length; i10++) {
                        p308zd.b bVar3 = bVarArrI2[i10];
                        if (bVar3 != null && i0(bVar, bVar3)) {
                            bVarArrI2[i10] = null;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i0(p308zd.b bVar, p308zd.b bVar2) {
        if (bVar.f39642a.f33710a.length == bVar2.f39642a.f33710a.length) {
            p308zd.a[] aVarArrI = bVar.i();
            p308zd.a[] aVarArrI2 = bVar2.i();
            if (aVarArrI.length == aVarArrI2.length) {
                for (int i3 = 0; i3 != aVarArrI.length; i3++) {
                    p308zd.a aVar = aVarArrI[i3];
                    p308zd.a aVar2 = aVarArrI2[i3];
                    if (aVar == aVar2 || (aVar != null && aVar2 != null && aVar.f39640a.o(aVar2.f39640a) && b.o(aVar.f39641b).equals(b.o(aVar2.f39641b)))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static Pair j(double d10, double d11) {
        double d12 = d11 - 0.0065d;
        double d13 = d10 - 0.006d;
        double dSqrt = Math.sqrt((d13 * d13) + (d12 * d12)) - (Math.sin(d13 * 52.35987755982988d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d13, d12) - (Math.cos(d12 * 52.35987755982988d) * 3.0E-6d);
        return new Pair(Double.valueOf(Math.sin(dAtan2) * dSqrt), Double.valueOf(Math.cos(dAtan2) * dSqrt));
    }

    public static String j0() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream("/proc/self/cgroup");
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            bufferedReader.close();
                            fileInputStream.close();
                            return string;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    }
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                bufferedReader = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Exception unused3) {
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            fileInputStream = null;
        }
    }

    public static final void k0(View view) {
        kotlin.jvm.internal.h.g(view, "<this>");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.endViewTransition(view);
            viewGroup.removeView(view);
        }
        view.setVisibility(0);
        view.setTranslationY(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public static LinkedHashSet l0(kotlin.reflect.jvm.internal.impl.name.h hVar, Collection collection, Collection collection2, InterfaceC1964e interfaceC1964e, o oVar, n nVar, boolean z10) {
        if (hVar == null) {
            a(12);
            throw null;
        }
        if (collection == null) {
            a(13);
            throw null;
        }
        if (collection2 == null) {
            a(14);
            throw null;
        }
        if (interfaceC1964e == null) {
            a(15);
            throw null;
        }
        if (oVar == null) {
            a(16);
            throw null;
        }
        if (nVar == null) {
            a(17);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        nVar.h(hVar, collection, collection2, interfaceC1964e, new uc.a(oVar, linkedHashSet, z10));
        return linkedHashSet;
    }

    public static LinkedHashSet m0(kotlin.reflect.jvm.internal.impl.name.h hVar, AbstractCollection abstractCollection, Collection collection, InterfaceC1964e interfaceC1964e, o oVar, n nVar) {
        if (hVar == null) {
            a(0);
            throw null;
        }
        if (collection == null) {
            a(2);
            throw null;
        }
        if (interfaceC1964e == null) {
            a(3);
            throw null;
        }
        if (oVar == null) {
            a(4);
            throw null;
        }
        if (nVar != null) {
            return l0(hVar, abstractCollection, collection, interfaceC1964e, oVar, nVar, false);
        }
        a(5);
        throw null;
    }

    public static double n(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    public static LinkedHashSet n0(kotlin.reflect.jvm.internal.impl.name.h hVar, Collection collection, AbstractCollection abstractCollection, j jVar, o oVar, n nVar) {
        if (hVar == null) {
            a(6);
            throw null;
        }
        if (collection == null) {
            a(7);
            throw null;
        }
        if (jVar == null) {
            a(9);
            throw null;
        }
        if (oVar == null) {
            a(10);
            throw null;
        }
        if (nVar != null) {
            return l0(hVar, collection, abstractCollection, jVar, oVar, nVar, true);
        }
        a(11);
        throw null;
    }

    public static float o(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    public static int o0(Context context, int i3, int i10) {
        TypedValue typedValueQ = g.Q(i3, context);
        return (typedValueQ == null || typedValueQ.type != 16) ? i10 : typedValueQ.data;
    }

    public static int p(int i3, int i10, int i11) {
        if (i10 <= i11) {
            if (i3 < i10) {
                return i10;
            }
            return i3 > i11 ? i11 : i3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i11 + " is less than minimum " + i10 + '.');
    }

    public static TimeInterpolator p0(Context context, int i3, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!S(strValueOf, "cubic-bezier") && !S(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (S(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(N(0, strArrSplit), N(1, strArrSplit), N(2, strArrSplit), N(3, strArrSplit));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!S(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strL = AbstractC1141j.l(1, 5, strValueOf);
        Path path = new Path();
        try {
            com.bumptech.glide.e.D(com.bumptech.glide.e.n(strL), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e10) {
            throw new RuntimeException("Error in parsing ".concat(strL), e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int q(int i3, i iVar) {
        int i10 = iVar.f31154b;
        int i11 = iVar.f31153a;
        if (iVar instanceof f) {
            return ((Number) s(Integer.valueOf(i3), (f) iVar)).intValue();
        }
        if (!iVar.isEmpty()) {
            if (i3 < Integer.valueOf(i11).intValue()) {
                return Integer.valueOf(i11).intValue();
            }
            return i3 > Integer.valueOf(i10).intValue() ? Integer.valueOf(i10).intValue() : i3;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + iVar + '.');
    }

    public static p119ic.g q0(i iVar) {
        return new p119ic.g(iVar.f31154b, iVar.f31153a, -iVar.c);
    }

    public static long r(long j, long j2, long j3) {
        if (j2 > j3) {
            throw new IllegalArgumentException(d1.s(androidx.compose.foundation.text.o.v(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j2, '.'));
        }
        if (j < j2) {
            return j2;
        }
        return j > j3 ? j3 : j;
    }

    public static String r0(Context context, Bitmap bitmap, int i3) throws IOException {
        kotlin.jvm.internal.h.g(context, "context");
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "cp_" + System.currentTimeMillis() + PictureMimeType.JPG);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, i3, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            String path = file.getPath();
            kotlin.jvm.internal.h.f(path, "file.path");
            return path;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static Comparable s(Comparable comparable, f range) {
        kotlin.jvm.internal.h.g(range, "range");
        p119ic.e eVar = (p119ic.e) range;
        float f10 = eVar.f31152b;
        float f11 = eVar.f31151a;
        if (eVar.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
        }
        if (!eVar.b(comparable, Float.valueOf(f11)) || eVar.b(Float.valueOf(f11), comparable)) {
            return (!eVar.b(Float.valueOf(f10), comparable) || eVar.b(comparable, Float.valueOf(f10))) ? comparable : Float.valueOf(f10);
        }
        return Float.valueOf(f11);
    }

    public static Bitmap s0(Bitmap bitmap, int i3, int i10) {
        Math.min(i3 / bitmap.getWidth(), i10 / bitmap.getHeight());
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i10, true);
        kotlin.jvm.internal.h.f(bitmapCreateScaledBitmap, "createScaledBitmap(sourc…axWidth, maxHeight, true)");
        return bitmapCreateScaledBitmap;
    }

    public static Pair t(double d10, double d11, CoordType from, CoordType to) {
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(to, "to");
        if (from == to) {
            return new Pair(Double.valueOf(d10), Double.valueOf(d11));
        }
        int[] iArr = l9.b.f35657a;
        int i3 = iArr[from.ordinal()];
        if (i3 == 1) {
            int i10 = iArr[to.ordinal()];
            if (i10 != 2) {
                return i10 != 3 ? new Pair(Double.valueOf(d10), Double.valueOf(d11)) : G(d10, d11);
            }
            return F(d10, d11);
        }
        if (i3 == 2) {
            int i11 = iArr[to.ordinal()];
            if (i11 == 1) {
                return j(d10, d11);
            }
            if (i11 != 3) {
                return new Pair(Double.valueOf(d10), Double.valueOf(d11));
            }
            Pair pairJ = j(d10, d11);
            return G(((Number) pairJ.component1()).doubleValue(), ((Number) pairJ.component2()).doubleValue());
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = iArr[to.ordinal()];
        if (i12 == 1) {
            return E0(d10, d11);
        }
        if (i12 != 2) {
            return new Pair(Double.valueOf(d10), Double.valueOf(d11));
        }
        Pair pairE0 = E0(d10, d11);
        return F(((Number) pairE0.component1()).doubleValue(), ((Number) pairE0.component2()).doubleValue());
    }

    public static void t0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            v1.a(view, charSequence);
            return;
        }
        x1 x1Var = x1.k;
        if (x1Var != null && x1Var.f7997a == view) {
            x1.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new x1(view, charSequence);
            return;
        }
        x1 x1Var2 = x1.f7996l;
        if (x1Var2 != null && x1Var2.f7997a == view) {
            x1Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static void u(int i3, int[] iArr, int[] iArr2) {
        iArr2[i3] = iArr[0];
        iArr2[i3 + 1] = iArr[1];
        iArr2[i3 + 2] = iArr[2];
        iArr2[i3 + 3] = iArr[3];
        iArr2[i3 + 4] = iArr[4];
        iArr2[i3 + 5] = iArr[5];
        iArr2[i3 + 6] = iArr[6];
        iArr2[i3 + 7] = iArr[7];
    }

    public static void u0(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & 4294967295L;
        int i3 = 16;
        int i10 = 0;
        int i11 = 7;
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
                long jC = c.c(j14, j11, j17 >>> 32, j15);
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
                long jC2 = c.c(j19, j11, j24 >>> 32, j21);
                long jC3 = c.c(j19, j14, jC2 >>> 32, j23);
                long j25 = j22 + (jC3 >>> 32);
                long j26 = jC3 & 4294967295L;
                long j27 = ((long) iArr[4]) & 4294967295L;
                long j28 = (((long) iArr2[7]) & 4294967295L) + (j25 >>> 32);
                long j29 = (((long) iArr2[8]) & 4294967295L) + (j28 >>> 32);
                long j30 = j28 & 4294967295L;
                long j31 = (j27 * j) + (jC2 & 4294967295L);
                int i18 = (int) j31;
                iArr2[4] = i17 | (i18 << 1);
                long jC4 = c.c(j27, j11, j31 >>> 32, j26);
                long jC5 = c.c(j27, j14, jC4 >>> 32, j25 & 4294967295L);
                long jC6 = c.c(j27, j19, jC5 >>> 32, j30);
                long j32 = jC5 & 4294967295L;
                long j33 = j29 + (jC6 >>> 32);
                long j34 = jC6 & 4294967295L;
                long j35 = ((long) iArr[5]) & 4294967295L;
                long j36 = (((long) iArr2[9]) & 4294967295L) + (j33 >>> 32);
                long j37 = (((long) iArr2[10]) & 4294967295L) + (j36 >>> 32);
                long j38 = (j35 * j) + (jC4 & 4294967295L);
                int i19 = (int) j38;
                iArr2[5] = (i18 >>> 31) | (i19 << 1);
                int i20 = i19 >>> 31;
                long jC7 = c.c(j35, j11, j38 >>> 32, j32);
                long jC8 = c.c(j35, j14, jC7 >>> 32, j34);
                long jC9 = c.c(j35, j19, jC8 >>> 32, j33 & 4294967295L);
                long j39 = jC8 & 4294967295L;
                long jC10 = c.c(j35, j27, jC9 >>> 32, j36 & 4294967295L);
                long j40 = jC9 & 4294967295L;
                long j41 = j37 + (jC10 >>> 32);
                long j42 = ((long) iArr[6]) & 4294967295L;
                long j43 = (((long) iArr2[11]) & 4294967295L) + (j41 >>> 32);
                long j44 = (((long) iArr2[12]) & 4294967295L) + (j43 >>> 32);
                long j45 = (j42 * j) + (jC7 & 4294967295L);
                int i21 = (int) j45;
                iArr2[6] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                long jC11 = c.c(j42, j11, j45 >>> 32, j39);
                long jC12 = c.c(j42, j14, jC11 >>> 32, j40);
                long jC13 = c.c(j42, j19, jC12 >>> 32, jC10 & 4294967295L);
                long j46 = jC12 & 4294967295L;
                long jC14 = c.c(j42, j27, jC13 >>> 32, j41 & 4294967295L);
                long j47 = jC13 & 4294967295L;
                long jC15 = c.c(j42, j35, jC14 >>> 32, j43 & 4294967295L);
                long j48 = j44 + (jC15 >>> 32);
                long j49 = ((long) iArr[7]) & 4294967295L;
                long j50 = (((long) iArr2[13]) & 4294967295L) + (j48 >>> 32);
                long j51 = (((long) iArr2[14]) & 4294967295L) + (j50 >>> 32);
                long j52 = j50 & 4294967295L;
                long j53 = (j49 * j) + (jC11 & 4294967295L);
                int i23 = (int) j53;
                iArr2[7] = (i23 << 1) | i22;
                int i24 = i23 >>> 31;
                long jC16 = c.c(j49, j11, j53 >>> 32, j46);
                long jC17 = c.c(j49, j14, jC16 >>> 32, j47);
                long jC18 = c.c(j49, j19, jC17 >>> 32, jC14 & 4294967295L);
                long jC19 = c.c(j49, j27, jC18 >>> 32, jC15 & 4294967295L);
                long jC20 = c.c(j49, j35, jC19 >>> 32, j48 & 4294967295L);
                long jC21 = c.c(j49, j42, jC20 >>> 32, j52);
                long j54 = j51 + (jC21 >>> 32);
                int i25 = (int) jC16;
                iArr2[8] = (i25 << 1) | i24;
                int i26 = (int) jC17;
                iArr2[9] = (i25 >>> 31) | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) jC18;
                iArr2[10] = i27 | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) jC19;
                iArr2[11] = i29 | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) jC20;
                iArr2[12] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) jC21;
                iArr2[13] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j54;
                iArr2[14] = i35 | (i36 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j54 >>> 32))) << 1) | (i36 >>> 31);
                return;
            }
            i11 = i12;
        }
    }

    public static void v(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
        jArr2[i3 + 2] = jArr[2];
        jArr2[i3 + 3] = jArr[3];
    }

    public static p119ic.g v0(int i3, i iVar) {
        kotlin.jvm.internal.h.g(iVar, "<this>");
        boolean z10 = i3 > 0;
        Integer numValueOf = Integer.valueOf(i3);
        if (!z10) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i10 = iVar.f31153a;
        int i11 = iVar.f31154b;
        if (iVar.c <= 0) {
            i3 = -i3;
        }
        return new p119ic.g(i10, i11, i3);
    }

    public static void w(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static Hashtable x(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    public static int x0(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j12 = ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L)) + (j11 >> 32);
        iArr3[6] = (int) j12;
        long j13 = ((((long) iArr[7]) & 4294967295L) - (((long) iArr2[7]) & 4294967295L)) + (j12 >> 32);
        iArr3[7] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static final Object y(Class annotationClass, Map map, List methods) {
        kotlin.jvm.internal.h.g(annotationClass, "annotationClass");
        kotlin.jvm.internal.h.g(methods, "methods");
        Lazy lazyB = kotlin.d.b(new Hc.d(map, 5));
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new p129jc.c(annotationClass, map, kotlin.d.b(new C1905b(0, annotationClass, map)), lazyB, methods));
        kotlin.jvm.internal.h.e(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }

    public static void y0(int i3, int i10, int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j11 = ((((long) iArr[i3 + 5]) & 4294967295L) - (((long) iArr2[i10 + 5]) & 4294967295L)) + (j10 >> 32);
        iArr3[5] = (int) j11;
        long j12 = ((((long) iArr[i3 + 6]) & 4294967295L) - (((long) iArr2[i10 + 6]) & 4294967295L)) + (j11 >> 32);
        iArr3[6] = (int) j12;
        iArr3[7] = (int) (((((long) iArr[i3 + 7]) & 4294967295L) - (((long) iArr2[i10 + 7]) & 4294967295L)) + (j12 >> 32));
    }

    public static boolean z(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z10;
        int i3 = 7;
        while (true) {
            z10 = true;
            if (i3 < 0) {
                break;
            }
            int i10 = iArr[8 + i3] ^ Integer.MIN_VALUE;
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
            y0(8, 0, iArr, iArr2, iArr3);
            return z10;
        }
        y0(0, 8, iArr2, iArr, iArr3);
        return z10;
    }

    public static void z0(int[] iArr, int[] iArr2) {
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
        long j11 = ((((long) iArr2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) + (j10 >> 32);
        iArr2[5] = (int) j11;
        long j12 = ((((long) iArr2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) + (j11 >> 32);
        iArr2[6] = (int) j12;
        iArr2[7] = (int) (((((long) iArr2[7]) & 4294967295L) - (4294967295L & ((long) iArr[7]))) + (j12 >> 32));
    }

    public abstract InterfaceC1912g A(String str, C1922q c1922q);

    public abstract String C0(X500Name x500Name);

    public abstract void g0(androidx.concurrent.futures.f fVar, androidx.concurrent.futures.f fVar2);

    public abstract void h0(androidx.concurrent.futures.f fVar, Thread thread);

    public abstract boolean k(androidx.concurrent.futures.g gVar, androidx.concurrent.futures.c cVar, androidx.concurrent.futures.c cVar2);

    public abstract boolean l(androidx.concurrent.futures.g gVar, Object obj, Object obj2);

    public abstract boolean m(androidx.concurrent.futures.g gVar, androidx.concurrent.futures.f fVar, androidx.concurrent.futures.f fVar2);

    public InterfaceC1912g w0(String str, C1922q c1922q) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return A(str, c1922q);
        }
        try {
            int length = (str.length() - 1) / 2;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 != length; i3++) {
                int i10 = i3 * 2;
                char cCharAt = str.charAt(i10 + 1);
                bArr[i3] = (byte) (b.x(str.charAt(i10 + 2)) | (b.x(cCharAt) << 4));
            }
            return AbstractC1924t.p(bArr);
        } catch (IOException unused) {
            throw new ASN1ParsingException("can't recode value for oid " + c1922q.f33691a);
        }
    }
}
