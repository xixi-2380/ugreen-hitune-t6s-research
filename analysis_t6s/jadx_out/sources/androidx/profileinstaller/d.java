package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.lazy.staggeredgrid.n;
import androidx.compose.foundation.text.o;
import com.realsil.sdk.bbpro.params.Mmi;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p192p2.c f13244a = new p192p2.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f13245b = {112, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_RESET_TO_UNINITIAL_STATE_BY_SPP, 0};
    public static final byte[] c = {112, Mmi.AU_MMI_RWS_CANCEL_PAIRING, Mmi.AU_MMI_LED2_SWITCH, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f13246d = {48, 49, Mmi.AU_MMI_AV_BWD, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f13247e = {48, 49, 48, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f13248f = {48, 48, Mmi.AU_MMI_AV_EQ_MODE_DOWN, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f13249g = {48, 48, Mmi.AU_MMI_AV_BWD, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f13250h = {48, 48, 49, 0};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f13251i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, Mmi.AU_MMI_AV_PLAY_PAUSE, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static byte[] b(a[] aVarArr, byte[] bArr) throws IOException {
        int i3 = 0;
        int length = 0;
        for (a aVar : aVarArr) {
            length += ((((aVar.f13240g * 2) + 7) & (-8)) / 8) + (aVar.f13238e * 2) + d(aVar.f13235a, aVar.f13236b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + aVar.f13239f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f13248f)) {
            int length2 = aVarArr.length;
            while (i3 < length2) {
                a aVar2 = aVarArr[i3];
                q(byteArrayOutputStream, aVar2, d(aVar2.f13235a, aVar2.f13236b, bArr));
                p(byteArrayOutputStream, aVar2);
                i3++;
            }
        } else {
            for (a aVar3 : aVarArr) {
                q(byteArrayOutputStream, aVar3, d(aVar3.f13235a, aVar3.f13236b, bArr));
            }
            int length3 = aVarArr.length;
            while (i3 < length3) {
                p(byteArrayOutputStream, aVarArr[i3]);
                i3++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static boolean c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            z10 = c(file2) && z10;
        }
        return z10;
    }

    public static String d(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f13250h;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f13249g;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return d1.p((Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2, o.w(str));
            }
        }
        return str2;
    }

    public static void e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] f(InputStream inputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i10 = 0;
        while (i10 < i3) {
            int i11 = inputStream.read(bArr, i10, i3 - i10);
            if (i11 < 0) {
                throw new IllegalStateException(B.b(i3, "Not enough bytes to read: "));
            }
            i10 += i11;
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i3) {
        int[] iArr = new int[i3];
        int iM = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            iM += (int) m(byteArrayInputStream, 2);
            iArr[i10] = iM;
        }
        return iArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i3, int i10) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i10];
            byte[] bArr2 = new byte[2048];
            int i11 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i11 < i3) {
                int i12 = fileInputStream.read(bArr2);
                if (i12 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i3 + " bytes");
                }
                inflater.setInput(bArr2, 0, i12);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i10 - iInflate);
                    i11 += i12;
                } catch (DataFormatException e10) {
                    throw new IllegalStateException(e10.getMessage());
                }
            }
            if (i11 == i3) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i3 + " actual=" + i11);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static a[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, a[] aVarArr) throws IOException {
        byte[] bArr3 = f13251i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, j)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iM = (int) m(fileInputStream, 2);
            byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                a[] aVarArrK = k(byteArrayInputStream, bArr2, iM, aVarArr);
                byteArrayInputStream.close();
                return aVarArrK;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f13246d, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iM2 = (int) m(fileInputStream, 1);
        byte[] bArrH2 = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            a[] aVarArrJ = j(byteArrayInputStream2, iM2, aVarArr);
            byteArrayInputStream2.close();
            return aVarArrJ;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static a[] j(ByteArrayInputStream byteArrayInputStream, int i3, a[] aVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i3 != aVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i3];
        int[] iArr = new int[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            int iM = (int) m(byteArrayInputStream, 2);
            iArr[i10] = (int) m(byteArrayInputStream, 2);
            strArr[i10] = new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8);
        }
        for (int i11 = 0; i11 < i3; i11++) {
            a aVar = aVarArr[i11];
            if (!aVar.f13236b.equals(strArr[i11])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i12 = iArr[i11];
            aVar.f13238e = i12;
            aVar.f13241h = g(byteArrayInputStream, i12);
        }
        return aVarArr;
    }

    public static a[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i3, a[] aVarArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        if (i3 != aVarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i10 = 0; i10 < i3; i10++) {
            m(byteArrayInputStream, 2);
            String str = new String(f(byteArrayInputStream, (int) m(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM = m(byteArrayInputStream, 4);
            int iM = (int) m(byteArrayInputStream, 2);
            a aVar = null;
            if (aVarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i11 = 0; i11 < aVarArr.length; i11++) {
                    if (aVarArr[i11].f13236b.equals(strSubstring)) {
                        aVar = aVarArr[i11];
                        break;
                    }
                }
            }
            if (aVar == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            aVar.f13237d = jM;
            int[] iArrG = g(byteArrayInputStream, iM);
            if (Arrays.equals(bArr, f13250h)) {
                aVar.f13238e = iM;
                aVar.f13241h = iArrG;
            }
        }
        return aVarArr;
    }

    public static a[] l(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f13247e)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iM = (int) m(fileInputStream, 1);
        byte[] bArrH = h(fileInputStream, (int) m(fileInputStream, 4), (int) m(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            a[] aVarArrN = n(byteArrayInputStream, str, iM);
            byteArrayInputStream.close();
            return aVarArrN;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long m(InputStream inputStream, int i3) throws IOException {
        byte[] bArrF = f(inputStream, i3);
        long j2 = 0;
        for (int i10 = 0; i10 < i3; i10++) {
            j2 += ((long) (bArrF[i10] & 255)) << (i10 * 8);
        }
        return j2;
    }

    public static a[] n(ByteArrayInputStream byteArrayInputStream, String str, int i3) throws IOException {
        int i10 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new a[0];
        }
        a[] aVarArr = new a[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            int iM = (int) m(byteArrayInputStream, 2);
            int iM2 = (int) m(byteArrayInputStream, 2);
            aVarArr[i11] = new a(str, new String(f(byteArrayInputStream, iM), StandardCharsets.UTF_8), m(byteArrayInputStream, 4), iM2, (int) m(byteArrayInputStream, 4), (int) m(byteArrayInputStream, 4), new int[iM2], new TreeMap());
        }
        int i12 = 0;
        while (i12 < i3) {
            a aVar = aVarArr[i12];
            int iAvailable = byteArrayInputStream.available();
            int i13 = aVar.f13239f;
            int i14 = aVar.f13240g;
            TreeMap treeMap = aVar.f13242i;
            int i15 = iAvailable - i13;
            int iM3 = i10;
            while (byteArrayInputStream.available() > i15) {
                iM3 += (int) m(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM3), 1);
                int iM4 = (int) m(byteArrayInputStream, 2);
                while (iM4 > 0) {
                    m(byteArrayInputStream, 2);
                    int iM5 = (int) m(byteArrayInputStream, 1);
                    if (iM5 != 6 && iM5 != 7) {
                        while (iM5 > 0) {
                            m(byteArrayInputStream, 1);
                            int i16 = i10;
                            int i17 = i12;
                            for (int iM6 = (int) m(byteArrayInputStream, 1); iM6 > 0; iM6--) {
                                m(byteArrayInputStream, 2);
                            }
                            iM5--;
                            i10 = i16;
                            i12 = i17;
                        }
                    }
                    iM4--;
                    i10 = i10;
                    i12 = i12;
                }
            }
            int i18 = i10;
            int i19 = i12;
            if (byteArrayInputStream.available() != i15) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            aVar.f13241h = g(byteArrayInputStream, aVar.f13238e);
            BitSet bitSetValueOf = BitSet.valueOf(f(byteArrayInputStream, (((i14 * 2) + 7) & (-8)) / 8));
            for (int i20 = i18; i20 < i14; i20++) {
                int i21 = bitSetValueOf.get(i20) ? 2 : i18;
                if (bitSetValueOf.get(i20 + i14)) {
                    i21 |= 4;
                }
                if (i21 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i20));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i18);
                    }
                    treeMap.put(Integer.valueOf(i20), Integer.valueOf(i21 | numValueOf.intValue()));
                }
            }
            i12 = i19 + 1;
            i10 = i18;
        }
        return aVarArr;
    }

    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, a[] aVarArr) throws IOException {
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f13246d;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f13247e;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrB = b(aVarArr, bArr3);
                u(byteArrayOutputStream, aVarArr.length, 1);
                u(byteArrayOutputStream, bArrB.length, 4);
                byte[] bArrA = a(bArrB);
                u(byteArrayOutputStream, bArrA.length, 4);
                byteArrayOutputStream.write(bArrA);
                return true;
            }
            byte[] bArr4 = f13249g;
            if (Arrays.equals(bArr, bArr4)) {
                u(byteArrayOutputStream, aVarArr.length, 1);
                for (a aVar : aVarArr) {
                    int size = aVar.f13242i.size() * 4;
                    String strD = d(aVar.f13235a, aVar.f13236b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    v(strD.getBytes(charset).length, byteArrayOutputStream);
                    v(aVar.f13241h.length, byteArrayOutputStream);
                    u(byteArrayOutputStream, size, 4);
                    u(byteArrayOutputStream, aVar.c, 4);
                    byteArrayOutputStream.write(strD.getBytes(charset));
                    Iterator it = aVar.f13242i.keySet().iterator();
                    while (it.hasNext()) {
                        v(((Integer) it.next()).intValue(), byteArrayOutputStream);
                        v(0, byteArrayOutputStream);
                    }
                    for (int i10 : aVar.f13241h) {
                        v(i10, byteArrayOutputStream);
                    }
                }
                return true;
            }
            byte[] bArr5 = f13248f;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrB2 = b(aVarArr, bArr5);
                u(byteArrayOutputStream, aVarArr.length, 1);
                u(byteArrayOutputStream, bArrB2.length, 4);
                byte[] bArrA2 = a(bArrB2);
                u(byteArrayOutputStream, bArrA2.length, 4);
                byteArrayOutputStream.write(bArrA2);
                return true;
            }
            byte[] bArr6 = f13250h;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            v(aVarArr.length, byteArrayOutputStream);
            for (a aVar2 : aVarArr) {
                String str = aVar2.f13235a;
                TreeMap treeMap = aVar2.f13242i;
                String strD2 = d(str, aVar2.f13236b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                v(strD2.getBytes(charset2).length, byteArrayOutputStream);
                v(treeMap.size(), byteArrayOutputStream);
                v(aVar2.f13241h.length, byteArrayOutputStream);
                u(byteArrayOutputStream, aVar2.c, 4);
                byteArrayOutputStream.write(strD2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    v(((Integer) it2.next()).intValue(), byteArrayOutputStream);
                }
                for (int i11 : aVar2.f13241h) {
                    v(i11, byteArrayOutputStream);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            v(aVarArr.length, byteArrayOutputStream2);
            int i12 = 2;
            int i13 = 2;
            for (a aVar3 : aVarArr) {
                u(byteArrayOutputStream2, aVar3.c, 4);
                u(byteArrayOutputStream2, aVar3.f13237d, 4);
                u(byteArrayOutputStream2, aVar3.f13240g, 4);
                String strD3 = d(aVar3.f13235a, aVar3.f13236b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strD3.getBytes(charset3).length;
                v(length2, byteArrayOutputStream2);
                i13 = i13 + 14 + length2;
                byteArrayOutputStream2.write(strD3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i13 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray.length);
            }
            j jVar = new j(FileSectionType.DEX_FILES, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(jVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i14 = 0;
            for (int i15 = 0; i15 < aVarArr.length; i15++) {
                try {
                    a aVar4 = aVarArr[i15];
                    v(i15, byteArrayOutputStream3);
                    v(aVar4.f13238e, byteArrayOutputStream3);
                    i14 = i14 + 4 + (aVar4.f13238e * i12);
                    int[] iArr = aVar4.f13241h;
                    int length3 = iArr.length;
                    int i16 = 0;
                    int i17 = 0;
                    while (i16 < length3) {
                        int i18 = iArr[i16];
                        v(i18 - i17, byteArrayOutputStream3);
                        i16++;
                        i12 = i12;
                        i17 = i18;
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i14 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray2.length);
            }
            j jVar2 = new j(FileSectionType.CLASSES, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(jVar2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i19 = 0;
            int i20 = 0;
            while (i19 < aVarArr.length) {
                try {
                    a aVar5 = aVarArr[i19];
                    Iterator it3 = aVar5.f13242i.entrySet().iterator();
                    int iIntValue = i3;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        r(byteArrayOutputStream5, iIntValue, aVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            s(byteArrayOutputStream6, aVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            v(i19, byteArrayOutputStream4);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i21 = i20 + 6;
                            ArrayList arrayList4 = arrayList3;
                            u(byteArrayOutputStream4, length4, 4);
                            v(iIntValue, byteArrayOutputStream4);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i20 = i21 + length4;
                            i19++;
                            arrayList3 = arrayList4;
                            i3 = 0;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i20 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i20 + ", does not match actual size " + byteArray5.length);
            }
            j jVar3 = new j(FileSectionType.METHODS, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList2.add(jVar3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + ((long) (arrayList2.size() * 16));
            u(byteArrayOutputStream, arrayList2.size(), 4);
            int i22 = 0;
            while (i22 < arrayList2.size()) {
                j jVar4 = (j) arrayList2.get(i22);
                FileSectionType fileSectionType = jVar4.f13259a;
                byte[] bArr7 = jVar4.f13260b;
                u(byteArrayOutputStream, fileSectionType.getValue(), 4);
                u(byteArrayOutputStream, size2, 4);
                if (jVar4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrA3 = a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrA3);
                    u(byteArrayOutputStream, bArrA3.length, 4);
                    u(byteArrayOutputStream, length5, 4);
                    length = bArrA3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    u(byteArrayOutputStream, bArr7.length, 4);
                    u(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i22++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i23));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, a aVar) throws IOException {
        s(byteArrayOutputStream, aVar);
        int i3 = aVar.f13240g;
        int[] iArr = aVar.f13241h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            v(i12 - i11, byteArrayOutputStream);
            i10++;
            i11 = i12;
        }
        byte[] bArr = new byte[(((i3 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : aVar.f13242i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i13 = iIntValue / 8;
                bArr[i13] = (byte) (bArr[i13] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i14 = iIntValue + i3;
                int i15 = i14 / 8;
                bArr[i15] = (byte) ((1 << (i14 % 8)) | bArr[i15]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, a aVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        v(str.getBytes(charset).length, byteArrayOutputStream);
        v(aVar.f13238e, byteArrayOutputStream);
        u(byteArrayOutputStream, aVar.f13239f, 4);
        u(byteArrayOutputStream, aVar.c, 4);
        u(byteArrayOutputStream, aVar.f13240g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i3, a aVar) throws IOException {
        int i10 = aVar.f13240g;
        byte[] bArr = new byte[(((Integer.bitCount(i3 & (-2)) * i10) + 7) & (-8)) / 8];
        for (Map.Entry entry : aVar.f13242i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i3) != 0) {
                    if ((i12 & iIntValue2) == i12) {
                        int i13 = (i11 * i10) + iIntValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, a aVar) throws IOException {
        int i3 = 0;
        for (Map.Entry entry : aVar.f13242i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                v(iIntValue - i3, byteArrayOutputStream);
                v(0, byteArrayOutputStream);
                i3 = iIntValue;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0192 A[Catch: all -> 0x018f, TRY_ENTER, TryCatch #31 {all -> 0x018f, blocks: (B:94:0x016e, B:96:0x017a, B:107:0x0192, B:108:0x0197), top: B:283:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a3 A[Catch: IllegalStateException -> 0x0189, IOException -> 0x018b, FileNotFoundException -> 0x018d, TRY_LEAVE, TryCatch #34 {FileNotFoundException -> 0x018d, IOException -> 0x018b, IllegalStateException -> 0x0189, blocks: (B:92:0x0166, B:97:0x0184, B:115:0x01a3, B:113:0x01a0, B:112:0x019d), top: B:299:0x0166 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e3 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #14 {all -> 0x01f1, blocks: (B:130:0x01d7, B:132:0x01e3, B:141:0x01f4), top: B:272:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f4 A[Catch: all -> 0x01f1, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x01f1, blocks: (B:130:0x01d7, B:132:0x01e3, B:141:0x01f4), top: B:272:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0211  */
    /* JADX WARN: Code duplicated, block: B:156:0x021d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0221  */
    /* JADX WARN: Code duplicated, block: B:166:0x0243 A[Catch: all -> 0x0281, TryCatch #26 {all -> 0x0281, blocks: (B:164:0x023d, B:166:0x0243, B:167:0x0247, B:169:0x024d), top: B:277:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:169:0x024d A[Catch: all -> 0x0281, TRY_LEAVE, TryCatch #26 {all -> 0x0281, blocks: (B:164:0x023d, B:166:0x0243, B:167:0x0247, B:169:0x024d), top: B:277:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:235:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:239:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:246:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:269:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0252 A[EDGE_INSN: B:300:0x0252->B:171:0x0252 BREAK  A[LOOP:0: B:167:0x0247->B:301:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111 A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_LEAVE, TryCatch #11 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:269:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_ENTER, TryCatch #11 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:269:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x017a A[Catch: all -> 0x018f, TRY_LEAVE, TryCatch #31 {all -> 0x018f, blocks: (B:94:0x016e, B:96:0x017a, B:107:0x0192, B:108:0x0197), top: B:283:0x016e }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25, types: [int] */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v18 */
    public static void t(Context context, Executor executor, c cVar, boolean z10) {
        boolean z11;
        ?? E6;
        byte[] bArr;
        a[] aVarArrL;
        a[] aVarArr;
        c cVar2;
        a[] aVarArr2;
        byte[] bArr2;
        ?? r8;
        byte[] bArr3;
        ?? r10;
        boolean z12;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i3;
        ?? r11;
        boolean z13;
        boolean z14;
        ?? r12;
        ByteArrayOutputStream byteArrayOutputStream;
        n nVar;
        ?? r13;
        String str;
        FileInputStream fileInputStreamE;
        ?? r14;
        ?? r15;
        boolean z15;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            z15 = j2 == packageInfo.lastUpdateTime;
                            if (z15) {
                                cVar.h(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z15 = false;
                    }
                } else {
                    z15 = false;
                }
                if (z15) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    i.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            n nVar2 = new n(assets, executor, cVar, name, file2);
            byte[] bArr5 = (byte[]) nVar2.f9046d;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            nVar2.f9044a = true;
                            E6 = nVar2.e(assets, "dexopt/baseline.prof");
                            bArr = f13245b;
                            if (E6 != 0) {
                                if (Arrays.equals(bArr, f(E6, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                aVarArrL = l(E6, f(E6, 4), (String) nVar2.f9048f);
                                E6.close();
                                nVar2.f9049g = aVarArrL;
                            }
                            aVarArr = (a[]) nVar2.f9049g;
                            if (aVarArr != null) {
                                str = "dexopt/baseline.profm";
                                fileInputStreamE = nVar2.e(assets, "dexopt/baseline.profm");
                                r13 = str;
                                if (fileInputStreamE == null) {
                                    if (fileInputStreamE != null) {
                                        fileInputStreamE.close();
                                        r13 = str;
                                    }
                                    nVar = null;
                                    E6 = r13;
                                } else {
                                    if (Arrays.equals(c, f(fileInputStreamE, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrF = f(fileInputStreamE, 4);
                                    nVar2.f9049g = i(fileInputStreamE, bArrF, bArr5, aVarArr);
                                    fileInputStreamE.close();
                                    nVar = nVar2;
                                    E6 = bArrF;
                                }
                                if (nVar != null) {
                                    nVar2 = nVar;
                                }
                            }
                            cVar2 = (c) nVar2.c;
                            aVarArr2 = (a[]) nVar2.f9049g;
                            bArr2 = (byte[]) nVar2.f9046d;
                            r8 = E6;
                            r8 = E6;
                            if (aVarArr2 != null) {
                                z14 = nVar2.f9044a;
                                if (z14) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (o(byteArrayOutputStream, bArr2, aVarArr2)) {
                                    nVar2.f9050h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r12 = byteArrayOutputStream;
                                    nVar2.f9049g = null;
                                    r8 = r12;
                                } else {
                                    cVar2.h(5, null);
                                    nVar2.f9049g = null;
                                    byteArrayOutputStream.close();
                                    r8 = byteArrayOutputStream;
                                }
                            }
                            bArr3 = (byte[]) nVar2.f9050h;
                            if (bArr3 != null) {
                                if (nVar2.f9044a) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream((File) nVar2.f9047e);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i3 = byteArrayInputStream.read(bArr4);
                                            if (i3 > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr4, 0, i3);
                                        }
                                        r11 = 1;
                                        nVar2.f(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        nVar2.f9050h = null;
                                        nVar2.f9049g = null;
                                        z12 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z12 = false;
                            r11 = 1;
                            if (z12) {
                                e(packageInfo, filesDir);
                            }
                            z13 = z12;
                            r14 = r11;
                        } else {
                            nVar2.f(4, null);
                        }
                    } catch (IOException unused2) {
                        z11 = true;
                        nVar2.f(4, null);
                    }
                } else if (file2.canWrite()) {
                    nVar2.f9044a = true;
                    try {
                        E6 = nVar2.e(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e10) {
                        cVar.h(6, e10);
                        E6 = 0;
                    } catch (IOException e11) {
                        cVar.h(7, e11);
                        E6 = 0;
                    }
                    bArr = f13245b;
                    try {
                        if (E6 != 0) {
                            try {
                                try {
                                    if (Arrays.equals(bArr, f(E6, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    aVarArrL = l(E6, f(E6, 4), (String) nVar2.f9048f);
                                    try {
                                        E6.close();
                                    } catch (IOException e12) {
                                        cVar.h(7, e12);
                                    }
                                    nVar2.f9049g = aVarArrL;
                                } catch (IOException e13) {
                                    cVar.h(7, e13);
                                    try {
                                        E6.close();
                                    } catch (IOException e14) {
                                        cVar.h(7, e14);
                                    }
                                    aVarArrL = null;
                                }
                            } catch (IllegalStateException e15) {
                                cVar.h(8, e15);
                                E6.close();
                                aVarArrL = null;
                            }
                        }
                        aVarArr = (a[]) nVar2.f9049g;
                        if (aVarArr != null && ((E6 = Build.VERSION.SDK_INT) >= 31 || E6 == 24 || E6 == 25)) {
                            try {
                                str = "dexopt/baseline.profm";
                                fileInputStreamE = nVar2.e(assets, "dexopt/baseline.profm");
                                r13 = str;
                                if (fileInputStreamE == null) {
                                    try {
                                        if (Arrays.equals(c, f(fileInputStreamE, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrF2 = f(fileInputStreamE, 4);
                                        nVar2.f9049g = i(fileInputStreamE, bArrF2, bArr5, aVarArr);
                                        fileInputStreamE.close();
                                        nVar = nVar2;
                                        E6 = bArrF2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamE.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamE != null) {
                                        fileInputStreamE.close();
                                        r13 = str;
                                    }
                                    nVar = null;
                                    E6 = r13;
                                }
                            } catch (FileNotFoundException e16) {
                                cVar.h(9, e16);
                                r13 = E6;
                            } catch (IOException e17) {
                                cVar.h(7, e17);
                                r13 = E6;
                            } catch (IllegalStateException e18) {
                                nVar2.f9049g = null;
                                cVar.h(8, e18);
                                r13 = E6;
                            }
                            if (nVar != null) {
                                nVar2 = nVar;
                            }
                        }
                        cVar2 = (c) nVar2.c;
                        aVarArr2 = (a[]) nVar2.f9049g;
                        bArr2 = (byte[]) nVar2.f9046d;
                        r8 = E6;
                        r8 = E6;
                        if (aVarArr2 != null && bArr2 != null) {
                            z14 = nVar2.f9044a;
                            if (z14) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr2);
                                    if (o(byteArrayOutputStream, bArr2, aVarArr2)) {
                                        cVar2.h(5, null);
                                        nVar2.f9049g = null;
                                        byteArrayOutputStream.close();
                                        r8 = byteArrayOutputStream;
                                    } else {
                                        nVar2.f9050h = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r12 = byteArrayOutputStream;
                                        nVar2.f9049g = null;
                                        r8 = r12;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e19) {
                                cVar2.h(7, e19);
                                r12 = z14;
                            } catch (IllegalStateException e20) {
                                cVar2.h(8, e20);
                                r12 = z14;
                            }
                        }
                        bArr3 = (byte[]) nVar2.f9050h;
                        if (bArr3 != null) {
                            z12 = false;
                            r11 = 1;
                        } else {
                            try {
                                if (nVar2.f9044a) {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream((File) nVar2.f9047e);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr4 = new byte[512];
                                                                                while (true) {
                                                                                    i3 = byteArrayInputStream.read(bArr4);
                                                                                    if (i3 > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr4, 0, i3);
                                                                                    }
                                                                                }
                                                                                r11 = 1;
                                                                                nVar2.f(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                nVar2.f9050h = null;
                                                                                nVar2.f9049g = null;
                                                                                z12 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e21) {
                                        e = e21;
                                        nVar2.f(6, e);
                                        r10 = r8;
                                        nVar2.f9050h = null;
                                        nVar2.f9049g = null;
                                        z12 = false;
                                        r11 = r10;
                                    } catch (IOException e22) {
                                        e = e22;
                                        nVar2.f(7, e);
                                        r10 = r8;
                                        nVar2.f9050h = null;
                                        nVar2.f9049g = null;
                                        z12 = false;
                                        r11 = r10;
                                    }
                                } catch (FileNotFoundException e23) {
                                    e = e23;
                                    r8 = 1;
                                    nVar2.f(6, e);
                                    r10 = r8;
                                    nVar2.f9050h = null;
                                    nVar2.f9049g = null;
                                    z12 = false;
                                    r11 = r10;
                                } catch (IOException e24) {
                                    e = e24;
                                    r8 = 1;
                                    nVar2.f(7, e);
                                    r10 = r8;
                                    nVar2.f9050h = null;
                                    nVar2.f9049g = null;
                                    z12 = false;
                                    r11 = r10;
                                }
                            } catch (Throwable th23) {
                                nVar2.f9050h = null;
                                nVar2.f9049g = null;
                                throw th23;
                            }
                        }
                        if (z12) {
                            e(packageInfo, filesDir);
                        }
                        z13 = z12;
                        r14 = r11;
                    } catch (Throwable th24) {
                        try {
                            E6.close();
                            throw th24;
                        } catch (IOException e25) {
                            cVar.h(7, e25);
                            throw th24;
                        }
                    }
                } else {
                    nVar2.f(4, null);
                }
                if (z13 || !z10) {
                    r15 = 0;
                } else {
                    r15 = r14;
                }
                i.c(context, r15);
            }
            nVar2.f(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z11 = true;
            z13 = false;
            r14 = z11;
            if (z13) {
                r15 = 0;
            } else {
                r15 = 0;
            }
            i.c(context, r15);
        } catch (PackageManager.NameNotFoundException e26) {
            cVar.h(7, e26);
            i.c(context, false);
        }
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j2, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            bArr[i10] = (byte) ((j2 >> (i10 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void v(int i3, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        u(byteArrayOutputStream, i3, 2);
    }
}
