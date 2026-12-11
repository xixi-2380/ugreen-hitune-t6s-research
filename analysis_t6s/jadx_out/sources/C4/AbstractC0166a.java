package C4;

import android.media.MediaFormat;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.exoplayer2.AbstractC1141j;
import com.luck.picture.lib.config.PictureMimeType;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: C4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0166a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f583a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f584b = {"", "A", "B", "C"};
    public static final byte[] c = {0, 0, 0, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f585d = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f586e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int[] f587f = new int[10];

    public static void a(int i3, int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i3);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(AbstractC1141j.b(10, strGlGetShaderInfoLog), str));
            sb2.append(strGlGetShaderInfoLog);
            sb2.append(", source: ");
            sb2.append(str);
            Log.e("GlUtil", sb2.toString());
        }
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        g();
    }

    public static String b(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                    break;
                }
                if (cause instanceof UnknownHostException) {
                    strReplace = "UnknownHostException (no network)";
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        String strValueOf = String.valueOf(str);
        String strReplace2 = strReplace.replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\n  ");
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(strValueOf.length() + 4, strReplace2));
        sb2.append(strValueOf);
        sb2.append("\n  ");
        sb2.append(strReplace2);
        sb2.append('\n');
        return sb2.toString();
    }

    public static void c(String str) {
        if (G.f575a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static String d(v vVar) {
        vVar.q(24);
        int iH = vVar.h(2);
        boolean zG = vVar.g();
        int iH2 = vVar.h(5);
        int i3 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (vVar.g()) {
                i3 |= 1 << i10;
            }
        }
        int i11 = 6;
        int[] iArr = new int[6];
        for (int i12 = 0; i12 < 6; i12++) {
            iArr[i12] = vVar.h(8);
        }
        Object[] objArr = {f584b[iH], Integer.valueOf(iH2), Integer.valueOf(i3), Character.valueOf(zG ? 'H' : 'L'), Integer.valueOf(vVar.h(8))};
        int i13 = G.f575a;
        StringBuilder sb2 = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        while (i11 > 0 && iArr[i11 - 1] == 0) {
            i11--;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    public static void e(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void g() {
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                return;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            Log.e("GlUtil", strValueOf.length() != 0 ? "glError ".concat(strValueOf) : new String("glError "));
        }
    }

    public static void h(int i3, int i10) {
        if (i3 < 0 || i3 >= i10) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void i(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static void j(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void k(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void l(String str, String str2, Throwable th) {
        Log.e(str, b(str2, th));
    }

    public static void m() {
        if (G.f575a >= 18) {
            Trace.endSection();
        }
    }

    public static int n(byte[] bArr, int i3, int i10, boolean[] zArr) {
        int i11 = i10 - i3;
        i(i11 >= 0);
        if (i11 == 0) {
            return i10;
        }
        if (zArr[0]) {
            k(zArr);
            return i3 - 3;
        }
        if (i11 > 1 && zArr[1] && bArr[i3] == 1) {
            k(zArr);
            return i3 - 2;
        }
        if (i11 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            k(zArr);
            return i3 - 1;
        }
        int i12 = i10 - 1;
        int i13 = i3 + 2;
        while (i13 < i12) {
            byte b10 = bArr[i13];
            if ((b10 & 254) == 0) {
                int i14 = i13 - 2;
                if (bArr[i14] == 0 && bArr[i13 - 1] == 0 && b10 == 1) {
                    k(zArr);
                    return i14;
                }
                i13 -= 2;
            }
            i13 += 3;
        }
        zArr[0] = i11 <= 2 ? !(i11 != 2 ? !(zArr[1] && bArr[i12] == 1) : !(zArr[2] && bArr[i10 + (-2)] == 0 && bArr[i12] == 1)) : bArr[i10 + (-3)] == 0 && bArr[i10 + (-2)] == 0 && bArr[i12] == 1;
        zArr[1] = i11 <= 1 ? zArr[2] && bArr[i12] == 0 : bArr[i10 + (-2)] == 0 && bArr[i12] == 0;
        zArr[2] = bArr[i12] == 0;
        return i10;
    }

    public static String o(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if (xmlPullParser.getAttributeName(i3).equals(str)) {
                return xmlPullParser.getAttributeValue(i3);
            }
        }
        return null;
    }

    public static int p(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(PictureMimeType.AMR)) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(PictureMimeType.MP3)) {
            return 7;
        }
        if (lastPathSegment.endsWith(PictureMimeType.MP4) || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(PictureMimeType.MP4, lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(PictureMimeType.WAV) || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(PictureMimeType.JPG) || lastPathSegment.endsWith(PictureMimeType.JPEG)) ? 14 : -1;
    }

    public static boolean q(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean r(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void s(MediaFormat mediaFormat, String str, int i3) {
        if (i3 != -1) {
            mediaFormat.setInteger(str, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0115  */
    /* JADX WARN: Code duplicated, block: B:69:0x0127  */
    /* JADX WARN: Code duplicated, block: B:70:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    public static s t(int i3, int i10, byte[] bArr) {
        int iK;
        boolean z10;
        int i11;
        int iK2;
        boolean z11;
        boolean zG;
        int i12;
        int i13;
        int i14;
        float f10;
        int iH;
        int iH2;
        int iH3;
        int i15;
        int i16;
        v vVar = new v(bArr, i3, i10);
        vVar.q(8);
        int iH4 = vVar.h(8);
        int iH5 = vVar.h(8);
        int iH6 = vVar.h(8);
        int iK3 = vVar.k();
        int i17 = 1;
        if (iH4 == 100 || iH4 == 110 || iH4 == 122 || iH4 == 244 || iH4 == 44 || iH4 == 83 || iH4 == 86 || iH4 == 118 || iH4 == 128 || iH4 == 138) {
            iK = vVar.k();
            boolean zG2 = iK == 3 ? vVar.g() : false;
            vVar.k();
            vVar.k();
            vVar.p();
            if (vVar.g()) {
                int i18 = iK != 3 ? 8 : 12;
                int i19 = 0;
                while (i19 < i18) {
                    if (vVar.g()) {
                        int i20 = i19 < 6 ? 16 : 64;
                        int iL = 8;
                        int i21 = 8;
                        for (int i22 = 0; i22 < i20; i22++) {
                            if (iL != 0) {
                                iL = ((vVar.l() + i21) + 256) % 256;
                            }
                            if (iL != 0) {
                                i21 = iL;
                            }
                        }
                    }
                    i19++;
                }
            }
            z10 = zG2;
        } else {
            iK = 1;
            z10 = false;
        }
        int iK4 = vVar.k() + 4;
        int iK5 = vVar.k();
        if (iK5 != 0) {
            if (iK5 == 1) {
                boolean zG3 = vVar.g();
                vVar.l();
                vVar.l();
                long jK = vVar.k();
                i17 = 1;
                z10 = z10;
                i11 = 16;
                for (int i23 = 0; i23 < jK; i23++) {
                    vVar.k();
                }
                z11 = zG3;
                iK2 = 0;
            } else {
                i11 = 16;
                iK2 = 0;
            }
            vVar.k();
            vVar.p();
            int iK6 = vVar.k() + 1;
            int iK7 = vVar.k() + 1;
            zG = vVar.g();
            i12 = 2 - (zG ? 1 : 0);
            int i24 = iK7 * i12;
            if (!zG) {
                vVar.p();
            }
            vVar.p();
            i13 = iK6 * 16;
            i14 = i24 * 16;
            if (vVar.g()) {
                int iK8 = vVar.k();
                int iK9 = vVar.k();
                int iK10 = vVar.k();
                int iK11 = vVar.k();
                if (iK == 0) {
                    i16 = i17;
                } else {
                    i15 = i17;
                    if (iK == 3) {
                        i16 = i15;
                    } else {
                        i16 = 2;
                    }
                    if (iK == i15) {
                        i15 = 2;
                    }
                    i12 *= i15;
                }
                i13 -= (iK8 + iK9) * i16;
                i14 -= (iK10 + iK11) * i12;
            }
            int i25 = i13;
            int i26 = i14;
            f10 = 1.0f;
            if (vVar.g() && vVar.g()) {
                iH = vVar.h(8);
                if (iH == 255) {
                    int i27 = i11;
                    iH2 = vVar.h(i27);
                    iH3 = vVar.h(i27);
                    if (iH2 != 0 && iH3 != 0) {
                        f10 = iH2 / iH3;
                    }
                } else if (iH < 17) {
                    f10 = f585d[iH];
                } else {
                    androidx.media3.common.d.t(46, iH, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            return new s(iH4, iH5, iH6, iK3, i25, i26, f10, z10, zG, iK4, iK5, iK2, z11);
        }
        iK2 = vVar.k() + 4;
        i11 = 16;
        z11 = false;
        vVar.k();
        vVar.p();
        int iK12 = vVar.k() + 1;
        int iK13 = vVar.k() + 1;
        zG = vVar.g();
        i12 = 2 - (zG ? 1 : 0);
        int i28 = iK13 * i12;
        if (!zG) {
            vVar.p();
        }
        vVar.p();
        i13 = iK12 * 16;
        i14 = i28 * 16;
        if (vVar.g()) {
            int iK14 = vVar.k();
            int iK15 = vVar.k();
            int iK16 = vVar.k();
            int iK17 = vVar.k();
            if (iK == 0) {
                i16 = i17;
            } else {
                i15 = i17;
                if (iK == 3) {
                    i16 = i15;
                } else {
                    i16 = 2;
                }
                if (iK == i15) {
                    i15 = 2;
                }
                i12 *= i15;
            }
            i13 -= (iK14 + iK15) * i16;
            i14 -= (iK16 + iK17) * i12;
        }
        int i29 = i13;
        int i210 = i14;
        f10 = 1.0f;
        if (vVar.g()) {
            iH = vVar.h(8);
            if (iH == 255) {
                int i211 = i11;
                iH2 = vVar.h(i211);
                iH3 = vVar.h(i211);
                if (iH2 != 0) {
                    f10 = iH2 / iH3;
                }
            } else if (iH < 17) {
                f10 = f585d[iH];
            } else {
                androidx.media3.common.d.t(46, iH, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
            }
        }
        return new s(iH4, iH5, iH6, iK3, i29, i210, f10, z10, zG, iK4, iK5, iK2, z11);
    }

    public static void u(MediaFormat mediaFormat, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            mediaFormat.setByteBuffer(D0.c.i(15, i3, "csd-"), ByteBuffer.wrap((byte[]) list.get(i3)));
        }
    }

    public static int v(int i3, byte[] bArr) {
        int i10;
        synchronized (f586e) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i3) {
                while (true) {
                    if (i11 >= i3 - 2) {
                        i11 = i3;
                        break;
                    }
                    try {
                        if (bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 3) {
                            break;
                        }
                        i11++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i11 < i3) {
                    int[] iArr = f587f;
                    if (iArr.length <= i12) {
                        f587f = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f587f[i12] = i11;
                    i11 += 3;
                    i12++;
                }
            }
            i10 = i3 - i12;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                int i16 = f587f[i15] - i14;
                System.arraycopy(bArr, i14, bArr, i13, i16);
                int i17 = i13 + i16;
                int i18 = i17 + 1;
                bArr[i17] = 0;
                i13 = i17 + 2;
                bArr[i18] = 0;
                i14 += i16 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i13, i10 - i13);
        }
        return i10;
    }

    public static void w(String str, String str2, Exception exc) {
        Log.w(str, b(str2, exc));
    }
}
