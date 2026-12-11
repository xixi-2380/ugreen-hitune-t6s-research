package com.facebook.imagepipeline.nativecode;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Base64;
import androidx.compose.foundation.text2.input.i;
import androidx.compose.foundation.text2.input.j;
import androidx.compose.ui.text.A;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import com.facebook.common.file.FileUtils$FileDeleteException;
import com.facebook.common.file.FileUtils$RenameException;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.quick.qt.analytics.pro.az;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.e;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.types.C2034t;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.y;
import kotlin.text.q;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p056e1.d;
import p056e1.l;
import p107i.J;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f20074a;

    public b() {
        new ConcurrentHashMap();
    }

    public static int[] A(BigInteger bigInteger, int i3) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i3) {
            throw new IllegalArgumentException();
        }
        int i10 = (i3 + 31) >> 5;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static long[] B(BigInteger bigInteger, int i3) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i3) {
            throw new IllegalArgumentException();
        }
        int i10 = (i3 + 63) >> 6;
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArr;
    }

    public static int C(int[] iArr) {
        return iArr[0] & 1;
    }

    public static final ArrayList D(p192p2.a key) {
        h.g(key, "key");
        try {
            if (!(key instanceof p192p2.b)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(key.c() ? key.a() : a0(key));
                return arrayList;
            }
            ArrayList arrayList2 = ((p192p2.b) key).f36968a;
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = arrayList2.get(i3);
                h.f(obj, "get(...)");
                arrayList3.add(a0((p192p2.a) obj));
            }
            return arrayList3;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final CharSequence E(i iVar) {
        int iF = A.f(((j) iVar).f9709b);
        j jVar = (j) iVar;
        return jVar.f9708a.subSequence(iF, A.e(jVar.f9709b));
    }

    public static boolean F(int i3, int[] iArr, int[] iArr2) {
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static boolean G(g gVar, c fqName) {
        h.g(fqName, "fqName");
        return gVar.c(fqName) != null;
    }

    public static int H(int i3, int[] iArr, int[] iArr2) {
        int i10 = 0;
        while (i10 < i3) {
            int i11 = iArr[i10] + 1;
            iArr2[i10] = i11;
            i10++;
            if (i11 != 0) {
                while (i10 < i3) {
                    iArr2[i10] = iArr[i10];
                    i10++;
                }
                return 0;
            }
        }
        return 1;
    }

    public static int I(int[] iArr) {
        for (int i3 = 0; i3 < 16; i3++) {
            int i10 = iArr[i3] + 1;
            iArr[i3] = i10;
            if (i10 != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int J(int i3, int i10, int[] iArr) {
        while (i10 < i3) {
            int i11 = iArr[i10] + 1;
            iArr[i10] = i11;
            if (i11 != 0) {
                return 0;
            }
            i10++;
        }
        return 1;
    }

    public static int K(int i3, int i10, int[] iArr) {
        while (i10 < i3) {
            int i11 = iArr[i10] + 1;
            iArr[i10] = i11;
            if (i11 != 0) {
                return 0;
            }
            i10++;
        }
        return 1;
    }

    public static boolean L(int i3, Rect rect, Rect rect2) {
        if (i3 == 17) {
            int i10 = rect.right;
            int i11 = rect2.right;
            return (i10 > i11 || rect.left >= i11) && rect.left > rect2.left;
        }
        if (i3 == 33) {
            int i12 = rect.bottom;
            int i13 = rect2.bottom;
            return (i12 > i13 || rect.top >= i13) && rect.top > rect2.top;
        }
        if (i3 == 66) {
            int i14 = rect.left;
            int i15 = rect2.left;
            return (i14 < i15 || rect.right <= i15) && rect.right < rect2.right;
        }
        if (i3 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        return (i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom;
    }

    public static boolean M(String str) {
        p056e1.b bVar = l.f30187a;
        Set<d> setUnmodifiableSet = Collections.unmodifiableSet(p056e1.c.c);
        HashSet hashSet = new HashSet();
        for (d dVar : setUnmodifiableSet) {
            if (((p056e1.c) dVar).f30178a.equals(str)) {
                hashSet.add(dVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            p056e1.c cVar = (p056e1.c) ((d) it.next());
            if (cVar.a() || cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(int i3, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < i3; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean O(int i3, int[] iArr) {
        for (int i10 = 0; i10 < i3; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int P(int i3, int[] iArr, int[] iArr2) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            j = (((((long) iArr[i10]) & 4294967295L) - (4294967295L & ((long) iArr2[i10]))) + j) >> 32;
        }
        return (int) j;
    }

    public static int Q(int i3, Rect rect, Rect rect2) {
        int i10;
        int i11;
        if (i3 == 17) {
            i10 = rect.left;
            i11 = rect2.right;
        } else if (i3 == 33) {
            i10 = rect.top;
            i11 = rect2.bottom;
        } else if (i3 == 66) {
            i10 = rect2.left;
            i11 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i10 = rect2.top;
            i11 = rect.bottom;
        }
        return Math.max(0, i10 - i11);
    }

    public static final long R(float f10, float f11) {
        return ((long) Float.floatToRawIntBits(f11)) | (((long) Float.floatToRawIntBits(f10)) << 32);
    }

    public static int S(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static void T(File file) throws FileUtils$CreateDirectoryException {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                throw new FileUtils$CreateDirectoryException(file.getAbsolutePath(), new FileUtils$FileDeleteException(file.getAbsolutePath()));
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new FileUtils$CreateDirectoryException(file.getAbsolutePath());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:123:0x0156 A[RETURN] */
    public static String U(String canonicalLanguageCode) {
        h.g(canonicalLanguageCode, "canonicalLanguageCode");
        switch (canonicalLanguageCode) {
            case "fil-PH":
                return "Filipino";
            case "ar":
                return "العربية";
            case "de":
                return "Deutsch";
            case "es":
                return "Español";
            case "fr":
                return "Français";
            case "id":
                return "Bahasa Indonesia";
            case "ms":
                return "Bahasa Melayu";
            case "ru":
                return "Русский";
            case "th":
                return "ไทย";
            case "vi":
                return "Tiếng Việt";
            case "fil":
                return "Filipino";
            case "ar-SA":
                return "العربية";
            case "de-DE":
                return "Deutsch";
            case "en-US":
                return "English";
            case "es-ES":
                return "Español";
            case "es-MX":
                return "Español";
            case "fr-FR":
                return "Français";
            case "id-ID":
                return "Bahasa Indonesia";
            case "ja-JP":
                return "日本語";
            case "ko-KR":
                return "한국어";
            case "ms-MY":
                return "Bahasa Melayu";
            case "pt-BR":
                return "Português";
            case "ru-RU":
                return "Русский";
            case "th-TH":
                return "ไทย";
            case "vi-VN":
                return "Tiếng Việt";
            case "zh-CN":
                return "简体中文";
            case "zh-HK":
                return "粵語";
            case "zh-TW":
                return "繁體中文";
            case "yue-Hant-HK":
                return "粵語";
            default:
                return canonicalLanguageCode;
        }
    }

    public static final List V(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex(RtspHeaders.Values.SEQ);
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(columnIndex);
            int i10 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            h.f(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            h.f(string2, "cursor.getString(toColumnIndex)");
            listBuilderP.add(new S0.c(i3, i10, string, string2));
        }
        return s.X0(listBuilderP.build());
    }

    public static final S0.d W(T0.a aVar, String str, boolean z10) throws IOException {
        Cursor cursorS = aVar.S("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorS.getColumnIndex("seqno");
            int columnIndex2 = cursorS.getColumnIndex("cid");
            int columnIndex3 = cursorS.getColumnIndex("name");
            int columnIndex4 = cursorS.getColumnIndex(TmpConstant.SERVICE_DESC);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorS.moveToNext()) {
                    if (cursorS.getInt(columnIndex2) >= 0) {
                        int i3 = cursorS.getInt(columnIndex);
                        String columnName = cursorS.getString(columnIndex3);
                        String str2 = cursorS.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i3);
                        h.f(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i3), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                h.f(collectionValues, "columnsMap.values");
                List listE1 = s.e1(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                h.f(collectionValues2, "ordersMap.values");
                S0.d dVar = new S0.d(str, z10, listE1, s.e1(collectionValues2));
                cursorS.close();
                return dVar;
            }
            cursorS.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(cursorS, th);
                throw th2;
            }
        }
    }

    public static void X(File file) {
        File[] fileArrListFiles;
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    X(file2);
                }
            }
            if (file.getName().contains("MixpanelAPI.Images.") || file.getName().contains("MP_IMG_")) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public static void Y(File file, File file2) throws FileUtils$RenameException {
        Throwable fileUtils$FileDeleteException;
        file.getClass();
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            fileUtils$FileDeleteException = new FileUtils$FileDeleteException(file2.getAbsolutePath());
        } else if (file.getParentFile().exists()) {
            fileUtils$FileDeleteException = !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null;
        } else {
            final String absolutePath = file.getAbsolutePath();
            fileUtils$FileDeleteException = new FileNotFoundException(absolutePath) { // from class: com.facebook.common.file.FileUtils$ParentDirNotFoundException
            };
        }
        throw new FileUtils$RenameException("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath(), fileUtils$FileDeleteException);
    }

    public static final p266vc.c Z(U2.a aVar, yc.b annotationsOwner) {
        h.g(aVar, "<this>");
        h.g(annotationsOwner, "annotationsOwner");
        return new p266vc.c(aVar, annotationsOwner, false);
    }

    public static int a(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            long j2 = (((long) iArr[i10]) & 4294967295L) + (4294967295L & ((long) iArr2[i10])) + j;
            iArr3[i10] = (int) j2;
            j = j2 >>> 32;
        }
        return (int) j;
    }

    public static String a0(p192p2.a aVar) {
        String strA = aVar.a();
        h.f(strA, "getUriString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        h.f(charsetForName, "forName(...)");
        byte[] bytes = strA.getBytes(charsetForName);
        h.f(bytes, "getBytes(...)");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            h.f(strEncodeToString, "makeSHA1HashBase64(...)");
            return strEncodeToString;
        } catch (NoSuchAlgorithmException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void b(int i3, int i10, int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) + (((long) i10) & 4294967295L);
        iArr[0] = (int) j;
        long j2 = (4294967295L & ((long) iArr[1])) + 1 + (j >>> 32);
        iArr[1] = (int) j2;
        if ((j2 >>> 32) == 0) {
            return;
        }
        J(i3, 2, iArr);
    }

    public static int b0(int i3, int i10, int[] iArr, int[] iArr2) {
        int i11 = 0;
        while (i11 < i3) {
            int i12 = iArr[i11];
            iArr2[i11] = (i10 >>> 31) | (i12 << 1);
            i11++;
            i10 = i12;
        }
        return i10 >>> 31;
    }

    public static int c(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            long j2 = (((long) iArr[i10]) & 4294967295L) + (((long) iArr2[i10]) & 4294967295L) + (4294967295L & ((long) iArr3[i10])) + j;
            iArr3[i10] = (int) j2;
            j = j2 >>> 32;
        }
        return (int) j;
    }

    public static int c0(int i3, int[] iArr) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            int i12 = iArr[i10];
            iArr[i10] = (i11 >>> (-2)) | (i12 << 2);
            i10++;
            i11 = i12;
        }
        return i11 >>> (-2);
    }

    public static int d(int i3, int i10, int[] iArr, int[] iArr2) {
        long j = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            int i12 = i10 + i11;
            long j2 = (((long) iArr[i11]) & 4294967295L) + (4294967295L & ((long) iArr2[i12])) + j;
            iArr2[i12] = (int) j2;
            j = j2 >>> 32;
        }
        return (int) j;
    }

    public static int d0(int i3, int[] iArr, int[] iArr2) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            int i12 = iArr[i10];
            iArr2[i10] = (i11 >>> (-3)) | (i12 << 3);
            i10++;
            i11 = i12;
        }
        return i11 >>> (-3);
    }

    public static int e(int i3, int[] iArr, int[] iArr2) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            long j2 = (((long) iArr[i10]) & 4294967295L) + (4294967295L & ((long) iArr2[i10])) + j;
            iArr2[i10] = (int) j2;
            j = j2 >>> 32;
        }
        return (int) j;
    }

    public static final String e0(InterfaceC1964e classDescriptor, String str) {
        h.g(classDescriptor, "classDescriptor");
        String str2 = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f33999a;
        e eVarI = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.g(classDescriptor).i();
        h.f(eVarI, "toUnsafe(...)");
        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.d.f(eVarI);
        String internalName = bVarF != null ? Jc.b.e(bVarF) : com.bumptech.glide.c.f(classDescriptor, kotlin.reflect.jvm.internal.impl.load.kotlin.j.f34349d);
        h.g(internalName, "internalName");
        return internalName + '.' + str;
    }

    public static void f(int[] iArr, int i3, int i10, int i11) {
        long j = (((long) i10) & 4294967295L) + (4294967295L & ((long) iArr[i11]));
        iArr[i11] = (int) j;
        if ((j >>> 32) == 0) {
            return;
        }
        J(i3, i11 + 1, iArr);
    }

    public static int f0(int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            long j2 = ((((long) iArr[i10]) & 4294967295L) - (4294967295L & ((long) iArr2[i10]))) + j;
            iArr3[i10] = (int) j2;
            j = j2 >> 32;
        }
        return (int) j;
    }

    public static int g(int i3, int i10, int[] iArr) {
        long j = (((long) i10) & 4294967295L) + (4294967295L & ((long) iArr[0]));
        iArr[0] = (int) j;
        if ((j >>> 32) == 0) {
            return 0;
        }
        return J(i3, 1, iArr);
    }

    public static void g0(int i3, int i10, int[] iArr) {
        long j = (((long) iArr[0]) & 4294967295L) - (((long) i10) & 4294967295L);
        iArr[0] = (int) j;
        long j2 = ((4294967295L & ((long) iArr[1])) - 1) + (j >> 32);
        iArr[1] = (int) j2;
        if ((j2 >> 32) == 0) {
            return;
        }
        v(i3, 2, iArr);
    }

    public static int h0(int i3, int i10, int[] iArr, int[] iArr2) {
        long j = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            int i12 = i10 + i11;
            long j2 = ((((long) iArr2[i12]) & 4294967295L) - (4294967295L & ((long) iArr[i11]))) + j;
            iArr2[i12] = (int) j2;
            j = j2 >> 32;
        }
        return (int) j;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static boolean i(int i3, Rect rect, Rect rect2, Rect rect3) {
        int iQ;
        int i10;
        int i11;
        boolean zJ = j(i3, rect, rect2);
        if (j(i3, rect, rect3) || !zJ) {
            return false;
        }
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i3 != 17 && i3 != 66) {
                            iQ = Q(i3, rect, rect2);
                            if (i3 != 17) {
                                i10 = rect.left;
                                i11 = rect3.left;
                            } else if (i3 != 33) {
                                i10 = rect.top;
                                i11 = rect3.top;
                            } else if (i3 != 66) {
                                i10 = rect3.right;
                                i11 = rect.right;
                            } else {
                                if (i3 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i10 = rect3.bottom;
                                i11 = rect.bottom;
                            }
                            if (iQ < Math.max(1, i10 - i11)) {
                                return false;
                            }
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i3 != 17) {
                        iQ = Q(i3, rect, rect2);
                        if (i3 != 17) {
                            i10 = rect.left;
                            i11 = rect3.left;
                        } else if (i3 != 33) {
                            i10 = rect.top;
                            i11 = rect3.top;
                        } else if (i3 != 66) {
                            i10 = rect3.right;
                            i11 = rect.right;
                        } else {
                            if (i3 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i10 = rect3.bottom;
                            i11 = rect.bottom;
                        }
                        if (iQ < Math.max(1, i10 - i11)) {
                            return false;
                        }
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i3 != 17) {
                    iQ = Q(i3, rect, rect2);
                    if (i3 != 17) {
                        i10 = rect.left;
                        i11 = rect3.left;
                    } else if (i3 != 33) {
                        i10 = rect.top;
                        i11 = rect3.top;
                    } else if (i3 != 66) {
                        i10 = rect3.right;
                        i11 = rect.right;
                    } else {
                        if (i3 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i10 = rect3.bottom;
                        i11 = rect.bottom;
                    }
                    if (iQ < Math.max(1, i10 - i11)) {
                        return false;
                    }
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i3 != 17) {
                iQ = Q(i3, rect, rect2);
                if (i3 != 17) {
                    i10 = rect.left;
                    i11 = rect3.left;
                } else if (i3 != 33) {
                    i10 = rect.top;
                    i11 = rect3.top;
                } else if (i3 != 66) {
                    i10 = rect3.right;
                    i11 = rect.right;
                } else {
                    if (i3 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i10 = rect3.bottom;
                    i11 = rect.bottom;
                }
                if (iQ < Math.max(1, i10 - i11)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void i0(int i3, int[] iArr, int[] iArr2) {
        long j = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            long j2 = ((((long) iArr2[i10]) & 4294967295L) - (4294967295L & ((long) iArr[i10]))) + j;
            iArr2[i10] = (int) j2;
            j = j2 >> 32;
        }
    }

    public static boolean j(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static void j0(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static int k(int i3, int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) (-(i10 & 1))) & 4294967295L;
        long j2 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            long j3 = (((long) iArr[i11]) & 4294967295L) + (((long) iArr2[i11]) & j) + j2;
            iArr3[i11] = (int) j3;
            j2 = j3 >>> 32;
        }
        return (int) j2;
    }

    public static BigInteger k0(int i3, int[] iArr) {
        byte[] bArr = new byte[i3 << 2];
        for (int i10 = 0; i10 < i3; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                org.bouncycastle.util.d.n(i11, ((i3 - 1) - i10) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final com.facebook.imagepipeline.cache.d l(com.facebook.imagepipeline.request.b imageRequest, com.facebook.imagepipeline.cache.d dVar, com.facebook.imagepipeline.cache.d dVar2, ImmutableMap immutableMap) {
        String diskCacheId;
        h.g(imageRequest, "imageRequest");
        if (imageRequest.getCacheChoice() == ImageRequest$CacheChoice.SMALL) {
            return dVar;
        }
        if (imageRequest.getCacheChoice() == ImageRequest$CacheChoice.DEFAULT) {
            return dVar2;
        }
        if (imageRequest.getCacheChoice() != ImageRequest$CacheChoice.DYNAMIC || (diskCacheId = imageRequest.getDiskCacheId()) == null) {
            return null;
        }
        return (com.facebook.imagepipeline.cache.d) immutableMap.get(diskCacheId);
    }

    public static int l0(int i3, int i10, byte[] bArr) {
        int i11;
        byte b10;
        if (bArr == null || bArr.length - i3 < 4) {
            return 0;
        }
        if (i10 == 0) {
            i11 = ((bArr[i3 + 3] << BinaryMemcacheOpcodes.FLUSHQ) & (-16777216)) | (16711680 & (bArr[i3 + 2] << 16)) | (65280 & (bArr[i3 + 1] << 8));
            b10 = bArr[i3];
        } else {
            i11 = ((bArr[i3] << BinaryMemcacheOpcodes.FLUSHQ) & (-16777216)) | (16711680 & (bArr[i3 + 1] << 16)) | (65280 & (bArr[i3 + 2] << 8));
            b10 = bArr[i3 + 3];
        }
        return (b10 & 255) | i11;
    }

    public static float m(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    public static long m0(int i3, byte[] bArr) {
        if (bArr == null || bArr.length - i3 < 8) {
            return 0L;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong(i3);
    }

    public static int n(int i3, int i10, int i11) {
        if (i3 < i10) {
            return i10;
        }
        return i3 > i11 ? i11 : i3;
    }

    public static short n0(int i3, byte[] bArr) {
        int length;
        if (bArr != null && (length = bArr.length - i3) >= 1) {
            return (short) (length < 2 ? bArr[i3] & 255 : ((bArr[i3] & 255) | ((bArr[i3 + 1] << 8) & 65280)) & 65535);
        }
        return (short) 0;
    }

    public static final N o(N n6, Q q3) {
        if (q3 == null || n6.a() == Variance.INVARIANT) {
            return n6;
        }
        if (q3.F() != n6.a()) {
            Hc.c cVar = new Hc.c(n6);
            H.f34826b.getClass();
            return new F(new Hc.a(n6, cVar, false, H.c));
        }
        if (!n6.c()) {
            return new F(n6.b());
        }
        kotlin.reflect.jvm.internal.impl.storage.b NO_LOCKS = k.f34814e;
        h.f(NO_LOCKS, "NO_LOCKS");
        return new F(new y(NO_LOCKS, new Hc.d(n6, 0)));
    }

    public static final J o0(androidx.fragment.app.H h10, Function1 viewBindingFactory) {
        h.g(h10, "<this>");
        h.g(viewBindingFactory, "viewBindingFactory");
        return new J(h10, viewBindingFactory);
    }

    public static final Map p0(Map map, Pair... pairArr) {
        Map mapJ;
        Map map2;
        Map mapN;
        LinkedHashMap linkedHashMap;
        int length = pairArr.length;
        if (length == 0) {
            mapJ = E.J();
        } else if (length != 1) {
            linkedHashMap = new LinkedHashMap(E.M(pairArr.length));
            E.R(linkedHashMap, pairArr);
        } else {
            mapN = E.N(pairArr[0]);
        }
        if (map == null) {
            map2 = mapJ;
            map2 = mapN;
            map2 = linkedHashMap;
            return map2;
        }
        map2 = mapJ;
        map2 = mapN;
        map2 = linkedHashMap;
        return E.Q(map, map2);
    }

    public static Map q0(String str, Map map) {
        Pair pair = new Pair("sdk_version_string", "13.0.0");
        Pair pair2 = new Pair("sdk_build_number", 2317);
        Pair pair3 = new Pair("sdk_framework_id", str);
        String string = (String) s.K0(q.Y0(str, new String[]{"."}));
        if (string.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            char cCharAt = string.charAt(0);
            sb2.append((Object) (Character.isLowerCase(cCharAt) ? F0.a.e0(cCharAt) : String.valueOf(cCharAt)));
            String strSubstring = string.substring(1);
            h.f(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb2.append(strSubstring);
            string = sb2.toString();
        }
        return p0(map, pair, pair2, pair3, new Pair("sdk_framework_name", string));
    }

    public static P r0(P p3) {
        if (!(p3 instanceof C2034t)) {
            return new Hc.e(p3, 0);
        }
        C2034t c2034t = (C2034t) p3;
        Q[] other = c2034t.f34893b;
        N[] nArr = c2034t.c;
        h.g(nArr, "<this>");
        h.g(other, "other");
        int iMin = Math.min(nArr.length, other.length);
        ArrayList<Pair> arrayList = new ArrayList(iMin);
        for (int i3 = 0; i3 < iMin; i3++) {
            arrayList.add(new Pair(nArr[i3], other[i3]));
        }
        ArrayList arrayList2 = new ArrayList(u.h0(arrayList));
        for (Pair pair : arrayList) {
            arrayList2.add(o((N) pair.getFirst(), (Q) pair.getSecond()));
        }
        return new C2034t(other, (N[]) arrayList2.toArray(new N[0]), true);
    }

    public static Bundle u() {
        Bundle bundle = new Bundle();
        bundle.putString("arg_component_name", "WhiteNoise");
        boolean z10 = com.ugreen.iot.ui.fragment.home.s.c;
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(BuildConfig.BUILD_TYPE, false);
        bundle2.putBoolean("isGuest", !Q3.l.H());
        bundle2.putBoolean("isOverseas", !q.z0(com.ugreen.webview.BuildConfig.FLAVOR, com.ugreen.webview.BuildConfig.FLAVOR, false));
        bundle2.putString("userId", Q3.l.B());
        bundle2.putString(az.f24034N, Q3.l.A());
        bundle2.putString("countryCode", Q3.l.z());
        bundle2.putString("theme", "light");
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean(BuildConfig.BUILD_TYPE, false);
        bundle3.putBoolean("isWhiteNoisePreview", true);
        bundle3.putBundle("userInfo", bundle2);
        bundle.putBundle("arg_launch_options", bundle3);
        bundle.putBoolean("arg_fabric_enabled", DefaultNewArchitectureEntryPoint.getFabricEnabled());
        return bundle;
    }

    public static int v(int i3, int i10, int[] iArr) {
        while (i10 < i3) {
            int i11 = iArr[i10] - 1;
            iArr[i10] = i11;
            if (i11 != -1) {
                return 0;
            }
            i10++;
        }
        return -1;
    }

    public static synchronized void w() {
        if (!f20074a) {
            p289y3.a.L("native-imagetranscoder");
            f20074a = true;
        }
    }

    public static boolean x(int i3, int[] iArr, int[] iArr2) {
        for (int i10 = i3 - 1; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static p177nc.b y(g gVar, c fqName) {
        Object next;
        h.g(fqName, "fqName");
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (h.b(((p177nc.b) next).c(), fqName)) {
                return (p177nc.b) next;
            }
        }
        next = null;
        return (p177nc.b) next;
    }

    public abstract String h();

    public abstract Typeface p(Context context, p081g0.e eVar, Resources resources, int i3);

    public abstract Typeface q(Context context, p143l0.h[] hVarArr, int i3);

    public Typeface r(List list, Context context, int i3) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface s(Context context, InputStream inputStream) {
        File fileA = com.th3rdwave.safeareacontext.g.A(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (com.th3rdwave.safeareacontext.g.q(fileA, inputStream)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    public Typeface t(Context context, Resources resources, int i3, String str, int i10) {
        File fileA = com.th3rdwave.safeareacontext.g.A(context);
        if (fileA == null) {
            return null;
        }
        try {
            if (com.th3rdwave.safeareacontext.g.p(fileA, resources, i3)) {
                return Typeface.createFromFile(fileA.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileA.delete();
        }
    }

    public p143l0.h z(p143l0.h[] hVarArr, int i3) {
        int i10 = (i3 & 1) == 0 ? 400 : ReactFontManager.TypefaceStyle.BOLD;
        boolean z10 = (i3 & 2) != 0;
        p143l0.h hVar = null;
        int i11 = Integer.MAX_VALUE;
        for (p143l0.h hVar2 : hVarArr) {
            int iAbs = (Math.abs(hVar2.c - i10) * 2) + (hVar2.f35442d == z10 ? 0 : 1);
            if (hVar == null || i11 > iAbs) {
                hVar = hVar2;
                i11 = iAbs;
            }
        }
        return hVar;
    }
}
