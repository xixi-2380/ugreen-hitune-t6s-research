package p078fc;

import Dd.f;
import Dd.k;
import Lc.m;
import Nb.t;
import Ne.d;
import Q8.l;
import Sc.e;
import Y0.H;
import Z6.j;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import androidx.appcompat.widget.d1;
import androidx.sqlite.db.framework.c;
import com.alibaba.fastjson.asm.Opcodes;
import com.realsil.sdk.dfu.DfuException;
import com.th3rdwave.safeareacontext.g;
import com.topstep.fitcloud.sdk.v2.utils.dial.DialDrawer$ScaleType;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.C;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.renderer.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.G;
import kotlin.text.q;
import kotlin.text.x;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p119ic.i;
import p130jd.C1922q;
import p130jd.W;
import p167n.B;
import p292y8.a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30400a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static byte[] f30401b;
    public static byte[] c;

    public static String A(int i3) {
        if (i3 == 5) {
            return "qTESLA-p-I";
        }
        if (i3 == 6) {
            return "qTESLA-p-III";
        }
        throw new IllegalArgumentException(B.b(i3, "unknown security category: "));
    }

    public static androidx.sqlite.db.framework.b B(c refHolder, SQLiteDatabase sQLiteDatabase) {
        h.g(refHolder, "refHolder");
        androidx.sqlite.db.framework.b bVar = refHolder.f13669a;
        if (bVar != null && bVar.f13668a.equals(sQLiteDatabase)) {
            return bVar;
        }
        androidx.sqlite.db.framework.b bVar2 = new androidx.sqlite.db.framework.b(sQLiteDatabase);
        refHolder.f13669a = bVar2;
        return bVar2;
    }

    public static final boolean C(int i3, byte[] byteArray, byte[] pattern) {
        h.g(byteArray, "byteArray");
        h.g(pattern, "pattern");
        if (pattern.length + i3 <= byteArray.length) {
            Iterable iVar = new i(0, pattern.length - 1, 1);
            if (!(iVar instanceof Collection) || !((Collection) iVar).isEmpty()) {
                Iterator it = iVar.iterator();
                while (((p119ic.h) it).c) {
                    int iNextInt = ((C) it).nextInt();
                    if (byteArray[i3 + iNextInt] != pattern[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static byte[] D(long j) {
        byte[] bArr = new byte[44];
        E(0, "RIFF", bArr);
        G(4, ((long) 36) + j, bArr);
        E(8, "WAVE", bArr);
        E(12, "fmt ", bArr);
        G(16, 16L, bArr);
        F(20, 1, bArr);
        F(22, 1, bArr);
        G(24, 16000, bArr);
        G(28, 32000, bArr);
        F(32, 2, bArr);
        F(34, 16, bArr);
        E(36, "data", bArr);
        G(40, j, bArr);
        return bArr;
    }

    public static final void E(int i3, String str, byte[] bArr) {
        byte[] bytes = str.getBytes(kotlin.text.c.f35002d);
        h.f(bytes, "getBytes(...)");
        p.k0(bytes, i3, 0, bArr, 0, 12);
    }

    public static final void F(int i3, int i10, byte[] bArr) {
        bArr[i3] = (byte) i10;
        bArr[i3 + 1] = (byte) (i10 >>> 8);
    }

    public static final void G(int i3, long j, byte[] bArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i3 + i10] = (byte) (j >>> (i10 * 8));
        }
    }

    public static String H(e eVar, kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar2) {
        if (eVar.a(eVar2)) {
            return null;
        }
        return eVar.getDescription();
    }

    public static boolean I(String str) {
        return str == null || str.length() == 0;
    }

    public static final boolean J(a aVar, int i3) {
        h.g(aVar, "<this>");
        return (aVar.f39367b == null || aVar.c(i3)) ? false : true;
    }

    public static void K(Ae.c cVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(cVar);
        }
    }

    public static void L(t tVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(tVar);
        }
    }

    public static void M(Ae.c cVar, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.tryAddThrowableOrReport(th) && atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(cVar);
        }
    }

    public static void N(t tVar, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.tryAddThrowableOrReport(th) && atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(tVar);
        }
    }

    public static void Q(t tVar, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            tVar.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                atomicThrowable.tryTerminateConsumer(tVar);
            }
        }
    }

    public static boolean R(Ae.c cVar, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            cVar.onNext(obj);
            if (atomicInteger.decrementAndGet() == 0) {
                return true;
            }
            atomicThrowable.tryTerminateConsumer(cVar);
        }
        return false;
    }

    public static float S(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return p204q0.c.c(edgeEffect, f10, f11);
        }
        p204q0.b.a(edgeEffect, f10, f11);
        return f10;
    }

    public static final String T(kotlin.reflect.jvm.internal.impl.name.h hVar) {
        h.g(hVar, "<this>");
        String strB = hVar.b();
        h.f(strB, "asString(...)");
        if (!n.f34623a.contains(strB)) {
            for (int i3 = 0; i3 < strB.length(); i3++) {
                char cCharAt = strB.charAt(i3);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                String strB2 = hVar.b();
                h.f(strB2, "asString(...)");
                return strB2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strB3 = hVar.b();
        h.f(strB3, "asString(...)");
        sb2.append("`".concat(strB3));
        sb2.append('`');
        return sb2.toString();
    }

    public static final String U(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(T(hVar));
        }
        String string = sb2.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static final String V(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        h.g(lowerRendered, "lowerRendered");
        h.g(lowerPrefix, "lowerPrefix");
        h.g(upperRendered, "upperRendered");
        h.g(upperPrefix, "upperPrefix");
        h.g(foldedPrefix, "foldedPrefix");
        if (!x.v0(lowerRendered, lowerPrefix, false) || !x.v0(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        h.f(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        h.f(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!a0(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    public static int W(double d10) {
        if (Double.isNaN(d10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d10 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d10 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d10);
    }

    public static int X(float f10) {
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f10);
    }

    public static final boolean Y(byte[] byteArray, byte[] pattern) {
        h.g(byteArray, "byteArray");
        h.g(pattern, "pattern");
        return C(0, byteArray, pattern);
    }

    public static void Z(ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            H.b(viewGroup, z10);
        } else if (f30400a) {
            try {
                H.b(viewGroup, z10);
            } catch (NoSuchMethodError unused) {
                f30400a = false;
            }
        }
    }

    public static ArrayList a(int i3, boolean z10, byte[] bArr, byte[] bArr2) {
        short s10;
        long jM0;
        if (bArr == null || bArr.length == 0) {
            F6.b.i("imageVersionValues is empty");
            return new ArrayList();
        }
        int i10 = bArr[0] & 255;
        F6.b.i(String.format("wrapperImageVersionWithImageId, updateBankIndicator=0x%08x, imageNum=%d,\nvalues=%s", Integer.valueOf(i3), Integer.valueOf(i10), g.d(bArr)));
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int i11 = z10 ? 10 : 6;
        int i12 = 0;
        int i13 = 1;
        while (i12 < i10) {
            int i14 = i13 + i11;
            if (i14 <= bArr.length) {
                int iN0 = com.facebook.imagepipeline.nativecode.b.n0(i13, bArr) & 65535;
                if (z10) {
                    s10 = 65535;
                    jM0 = com.facebook.imagepipeline.nativecode.b.m0(i13 + 2, bArr);
                } else {
                    s10 = 65535;
                    jM0 = iN0 == 10128 ? com.facebook.imagepipeline.nativecode.b.l0(i13 + 2, 1, bArr) : com.facebook.imagepipeline.nativecode.b.l0(i13 + 2, 0, bArr);
                }
                map.put(Integer.valueOf(iN0), Long.valueOf(jM0));
            } else {
                arrayList = arrayList;
                s10 = 65535;
            }
            if (bArr2 != null && i13 + 6 <= bArr2.length) {
                map2.put(Integer.valueOf(com.facebook.imagepipeline.nativecode.b.n0(i13, bArr2) & s10), Integer.valueOf(com.facebook.imagepipeline.nativecode.b.l0(i13 + 2, 0, bArr2)));
            }
            i12++;
            i13 = i14;
            arrayList = arrayList;
        }
        ArrayList arrayList2 = arrayList;
        for (Integer num : map.keySet()) {
            int iIntValue = num.intValue();
            int i15 = i3 != 1 ? i3 == 2 ? 1 : 3 : 2;
            long jLongValue = (!map.containsKey(num) || map.get(num) == null) ? 0L : ((Long) map.get(num)).longValue();
            int iIntValue2 = (!map2.containsKey(num) || map2.get(num) == null) ? 0 : ((Integer) map2.get(num)).intValue();
            j jVar = new j();
            jVar.f6738a = 255;
            jVar.c = i15;
            jVar.f6740d = jLongValue;
            jVar.f6741e = iIntValue2;
            jVar.f6739b = iIntValue;
            F6.b.i(jVar.toString());
            arrayList2.add(jVar);
        }
        return arrayList2;
    }

    public static final boolean a0(String lower, String upper) {
        h.g(lower, "lower");
        h.g(upper, "upper");
        if (lower.equals(x.s0(upper, "?", ""))) {
            return true;
        }
        if (x.m0(upper, "?", false) && h.b(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(lower);
        sb2.append(")?");
        return h.b(sb2.toString(), upper);
    }

    public static void b(Bitmap bitmap, float f10, float f11, DialDrawer$ScaleType dialDrawer$ScaleType, Matrix matrix) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        matrix.reset();
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        matrix.setTranslate(f12 - (bitmap.getWidth() / 2.0f), f13 - (bitmap.getHeight() / 2.0f));
        if (dialDrawer$ScaleType == DialDrawer$ScaleType.AUTO_CROP && (f10 > bitmap.getWidth() || f11 > bitmap.getHeight())) {
            dialDrawer$ScaleType = DialDrawer$ScaleType.CENTER_CROP;
        }
        if (dialDrawer$ScaleType == DialDrawer$ScaleType.CENTER_CROP) {
            float fMax = Math.max(f10 / bitmap.getWidth(), f11 / bitmap.getHeight());
            matrix.postScale(fMax, fMax, f12, f13);
        }
    }

    public static ArrayList b0(int i3, int i10, int i11, int i12, byte[] bArr, byte[] bArr2, boolean z10) {
        int i13;
        int iL0;
        int iL1;
        if (i3 == 20 || i3 == 21 || i3 == 22) {
            return a(i11, z10, bArr, bArr2);
        }
        int i14 = 17;
        if (i3 == 17 && i10 >= 6) {
            return a(i11, z10, bArr, bArr2);
        }
        int i15 = 3;
        if (i3 == 16 && i10 >= 3) {
            return a(i11, z10, bArr, bArr2);
        }
        F6.b.i(String.format("wrapperImageVersionWithBitNumber:indicator = 0x%08x, \nvalues = %s", Integer.valueOf(i12), g.d(bArr)));
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i18 < 16) {
            int i20 = (i12 >> (i18 * 2)) & i15;
            if (i20 == 0) {
                i13 = i17;
                j jVar = new j(i18, i20, 0, 4294967295L);
                F6.b.i(jVar.toString());
                arrayList.add(jVar);
            } else {
                i13 = i17;
                if (bArr == null || i19 + 3 >= bArr.length) {
                    F6.b.i("imageVersion loss, offset=" + i19);
                    iL0 = i16;
                } else {
                    iL0 = (i3 == i14 && i10 >= 5 && i18 == 2) ? com.facebook.imagepipeline.nativecode.b.l0(i19, 1, bArr) : com.facebook.imagepipeline.nativecode.b.l0(i19, i16, bArr);
                    i19 += 4;
                }
                if (bArr2 == null || i13 + 3 >= bArr2.length) {
                    F6.b.i("section size loss, offset=" + i13);
                    iL1 = i16;
                } else {
                    iL1 = com.facebook.imagepipeline.nativecode.b.l0(i13, i16, bArr2);
                    i13 += 4;
                }
                j jVar2 = new j(i18, i20, iL1, iL0);
                F6.b.i(jVar2.toString());
                arrayList.add(jVar2);
            }
            i17 = i13;
            i18++;
            i16 = 0;
            i14 = 17;
            i15 = 3;
        }
        return arrayList;
    }

    public static void c(Canvas canvas, C8.e eVar, Paint paint, Matrix matrix, Bitmap bitmap) {
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, eVar.f707b, eVar.c);
        int iSaveLayer = canvas.saveLayer(rectF, paint, 31);
        if (eVar.f706a == 1) {
            float f10 = eVar.f707b / 2.0f;
            canvas.drawCircle(f10, f10, f10, paint);
        } else {
            float f11 = eVar.f708d;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        }
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, matrix, paint);
        canvas.restoreToCount(iSaveLayer);
        paint.setXfermode(null);
    }

    public static byte d(String str) {
        if (str == null) {
            return (byte) 0;
        }
        int length = str.length();
        if (length == 4 || length == 8) {
            return (byte) ((length != 8 || str.charAt(0) == '0') ? Integer.parseInt(str, 2) : Integer.parseInt(str, 2) - 256);
        }
        return (byte) 0;
    }

    public static int e(byte b10) {
        return b10 & 255;
    }

    public static String f(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b10)).toUpperCase());
        }
        return sb2.toString();
    }

    public static void g(String str, String str2, StringBuilder sb2) {
        sb2.append(str);
        p169n2.a.b(str2, sb2.toString());
    }

    public static byte[] h(int i3, int i10) {
        byte[] bArr = new byte[i10];
        if (i10 == 1) {
            bArr[0] = (byte) (i3 & 255);
            return bArr;
        }
        if (i10 == 2) {
            bArr[0] = (byte) ((i3 >> 8) & 255);
            bArr[1] = (byte) (i3 & 255);
            return bArr;
        }
        if (i10 == 3) {
            bArr[0] = (byte) ((i3 >> 16) & 255);
            bArr[1] = (byte) ((i3 >> 8) & 255);
            bArr[2] = (byte) (i3 & 255);
            return bArr;
        }
        if (i10 != 4) {
            return bArr;
        }
        bArr[0] = (byte) ((i3 >> 24) & 255);
        bArr[1] = (byte) ((i3 >> 16) & 255);
        bArr[2] = (byte) ((i3 >> 8) & 255);
        bArr[3] = (byte) (i3 & 255);
        return bArr;
    }

    public static byte[] i(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static byte[] j(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static final void k(int i3, List list) {
        int size = list.size();
        if (i3 < 0 || i3 >= size) {
            throw new IndexOutOfBoundsException(d1.l(i3, size, "Index ", " is out of bounds. The list has ", " elements."));
        }
    }

    public static final void l(List list, int i3, int i10) {
        int size = list.size();
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.l(i3, i10, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
        }
        if (i3 < 0) {
            throw new IndexOutOfBoundsException(d1.m(i3, "fromIndex (", ") is less than 0."));
        }
        if (i10 <= size) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + size + ')');
    }

    public static final String m(String str) {
        if (str == null) {
            str = "";
        }
        return q.m1(str, '/');
    }

    public static byte[] n(int i3, byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        h.g(data, "data");
        byte[] bArr = c;
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Key must be 32 bytes");
        }
        byte[] bArr2 = f30401b;
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("IV must be 16 bytes");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
        h.f(bArrCopyOf, "copyOf(this, size)");
        bArrCopyOf[14] = (byte) ((i3 >> 8) & 255);
        bArrCopyOf[15] = (byte) (i3 & 255);
        Ne.b bVar = d.f3853a;
        StringBuilder sbM = androidx.media3.common.d.m(bVar, "Aes256CtrUtil", "key = ");
        byte[] bArr3 = c;
        h.d(bArr3);
        sbM.append(l.c(bArr3));
        sbM.append(", iv = ");
        sbM.append(l.c(bArrCopyOf));
        bVar.e(sbM.toString(), new Object[0]);
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        cipher.init(1, new SecretKeySpec(c, "AES"));
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOf);
        StringBuilder sbM2 = androidx.media3.common.d.m(bVar, "Aes256CtrUtil", "keyStream = ");
        sbM2.append(l.c(bArrDoFinal));
        bVar.e(sbM2.toString(), new Object[0]);
        byte[] bArr4 = new byte[data.length];
        int length = data.length;
        for (int i10 = 0; i10 < length; i10++) {
            bArr4[i10] = (byte) (data[i10] ^ bArrDoFinal[i10 % 16]);
        }
        Ne.b bVar2 = d.f3853a;
        StringBuilder sbM3 = androidx.media3.common.d.m(bVar2, "Aes256CtrUtil", "data = ");
        sbM3.append(l.c(data));
        bVar2.e(sbM3.toString(), new Object[0]);
        bVar2.o("Aes256CtrUtil");
        bVar2.e("result = " + l.c(bArr4), new Object[0]);
        return bArr4;
    }

    public static final byte[] o(String str) {
        try {
            Charset charsetForName = Charset.forName("ASCII");
            h.f(charsetForName, "forName(...)");
            byte[] bytes = str.getBytes(charsetForName);
            h.f(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    public static String p(byte b10) {
        return "" + ((int) ((byte) ((b10 >> 7) & 1))) + ((int) ((byte) ((b10 >> 6) & 1))) + ((int) ((byte) ((b10 >> 5) & 1))) + ((int) ((byte) ((b10 >> 4) & 1))) + ((int) ((byte) ((b10 >> 3) & 1))) + ((int) ((byte) ((b10 >> 2) & 1))) + ((int) ((byte) ((b10 >> 1) & 1))) + ((int) ((byte) (b10 & 1)));
    }

    public static byte[] q(int i3, int i10) {
        byte[] bArr = new byte[i10];
        if (i10 == 1) {
            bArr[0] = (byte) (i3 & 255);
            return bArr;
        }
        if (i10 == 2) {
            bArr[0] = (byte) (i3 & 255);
            bArr[1] = (byte) ((i3 & 65280) >> 8);
            return bArr;
        }
        bArr[0] = (byte) (i3 & 255);
        bArr[1] = (byte) ((i3 & 65280) >> 8);
        bArr[2] = (byte) ((16711680 & i3) >> 16);
        bArr[3] = (byte) ((i3 & (-16777216)) >> 24);
        return bArr;
    }

    public static byte[] r(String str) {
        byte[] bArr;
        int length = str.length();
        if ((length & 1) == 1) {
            length++;
            bArr = new byte[length / 2];
            str = "0".concat(str);
        } else {
            bArr = new byte[length / 2];
        }
        int i3 = 0;
        int i10 = 0;
        while (i3 < length) {
            int i11 = i3 + 2;
            bArr[i10] = (byte) Integer.parseInt(str.substring(i3, i11), 16);
            i10++;
            i3 = i11;
        }
        return bArr;
    }

    public static String s(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF8"));
    }

    public static Lc.n t(Collection types, String message) {
        Lc.n aVar;
        h.g(message, "message");
        h.g(types, "types");
        Collection collection = types;
        ArrayList arrayList = new ArrayList(u.h0(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC2037w) it.next()).M());
        }
        Vc.g gVarI = p095h3.d.I(arrayList);
        int i3 = gVarI.f5390a;
        if (i3 != 0) {
            aVar = i3 != 1 ? new Lc.a(message, (Lc.n[]) gVarI.toArray(new Lc.n[0])) : (Lc.n) gVarI.get(0);
        } else {
            aVar = m.f3262b;
        }
        return gVarI.f5390a <= 1 ? aVar : new Lc.j(aVar);
    }

    public static final G u(InterfaceC1964e from, InterfaceC1964e to) {
        h.g(from, "from");
        h.g(to, "to");
        from.n().size();
        to.n().size();
        List listN = from.n();
        h.f(listN, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(u.h0(listN));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(((Q) it.next()).x());
        }
        List listN2 = to.n();
        h.f(listN2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(u.h0(listN2));
        Iterator it2 = listN2.iterator();
        while (it2.hasNext()) {
            A aL = ((Q) it2.next()).l();
            h.f(aL, "getDefaultType(...)");
            arrayList2.add(kotlin.reflect.full.a.g(aL));
        }
        return new G(E.S(s.l1(arrayList, arrayList2)), 1);
    }

    public static int v(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        if (bArr.length == 2) {
            return ((bArr[1] << 8) & 65280) | (bArr[0] & 255);
        }
        if (bArr.length == 3) {
            return ((bArr[2] << 16) & 16711680) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280);
        }
        return ((bArr[3] << BinaryMemcacheOpcodes.FLUSHQ) & (-16777216)) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280) | ((bArr[2] << 16) & 16711680);
    }

    public static final int w(int i3) {
        if (i3 == 0 || i3 == 1) {
            return 0;
        }
        if (i3 == 3) {
            return Opcodes.GETFIELD;
        }
        if (i3 == 6) {
            return 90;
        }
        if (i3 != 8) {
            return 0;
        }
        return DfuException.ERROR_READ_DEVICE_INFO_ERROR;
    }

    public static Bd.a x(String str) {
        if (str.equals(MessageDigestAlgorithms.SHA_1)) {
            return new Bd.a(p248td.b.f37760a, W.f33651a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_224)) {
            return new Bd.a(p238sd.b.f37702d);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_256)) {
            return new Bd.a(p238sd.b.f37700a);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_384)) {
            return new Bd.a(p238sd.b.f37701b);
        }
        if (str.equals(MessageDigestAlgorithms.SHA_512)) {
            return new Bd.a(p238sd.b.c);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: ".concat(str));
    }

    public static org.bouncycastle.crypto.d y(Bd.a aVar) {
        C1922q c1922q = aVar.f490a;
        if (c1922q.o(p248td.b.f37760a)) {
            int i3 = org.bouncycastle.crypto.util.a.f36536a;
            f fVar = new f();
            fVar.f1138i = new int[80];
            fVar.reset();
            return fVar;
        }
        if (c1922q.o(p238sd.b.f37702d)) {
            int i10 = org.bouncycastle.crypto.util.a.f36536a;
            Dd.g gVar = new Dd.g();
            gVar.f1146l = new int[64];
            gVar.reset();
            return gVar;
        }
        if (c1922q.o(p238sd.b.f37700a)) {
            int i11 = org.bouncycastle.crypto.util.a.f36536a;
            return new Dd.h();
        }
        if (c1922q.o(p238sd.b.f37701b)) {
            int i12 = org.bouncycastle.crypto.util.a.f36536a;
            return new Dd.i();
        }
        if (c1922q.o(p238sd.b.c)) {
            int i13 = org.bouncycastle.crypto.util.a.f36536a;
            return new k();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + c1922q);
    }

    public static float z(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? p204q0.c.b(edgeEffect) : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public abstract void O(Throwable th);

    public abstract void P(kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i iVar);
}
