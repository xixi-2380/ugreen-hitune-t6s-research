package p000a;

import A.n;
import B4.C0165e;
import Ne.d;
import R1.B;
import R1.y;
import T.i;
import T0.a;
import X1.j;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.StatFs;
import android.view.View;
import android.view.ViewStub;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.r;
import androidx.compose.foundation.text.o;
import androidx.compose.ui.graphics.vector.e;
import androidx.room.RoomDatabase;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.bumptech.glide.g;
import com.bumptech.glide.load.resource.bitmap.C1039a;
import com.bumptech.glide.load.resource.bitmap.C1040b;
import com.bumptech.glide.load.resource.bitmap.D;
import com.bumptech.glide.load.resource.bitmap.l;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.bluetooth_connect.constant.GattError;
import com.quick.qt.analytics.pro.u;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.text.c;
import kotlin.text.q;
import kotlin.text.x;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p130jd.AbstractC1924t;
import p130jd.InterfaceC1912g;
import p130jd.InterfaceC1929y;
import p130jd.f0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f6900a = {"POST", "GET", OkHttpUtils.METHOD.PUT, OkHttpUtils.METHOD.PATCH, OkHttpUtils.METHOD.DELETE, OkHttpUtils.METHOD.HEAD, "OPTIONS"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f6901b;

    public static final void A(a db2) throws IOException {
        h.g(db2, "db");
        ListBuilder listBuilderP = kotlin.reflect.full.a.p();
        Cursor cursorS = db2.S("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorS.moveToNext()) {
            try {
                listBuilderP.add(cursorS.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(cursorS, th);
                    throw th2;
                }
            }
        }
        cursorS.close();
        for (String triggerName : listBuilderP.build()) {
            h.f(triggerName, "triggerName");
            if (x.v0(triggerName, "room_fts_content_sync_", false)) {
                db2.h("DROP TRIGGER IF EXISTS ".concat(triggerName));
            }
        }
    }

    public static boolean B(short[] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean z10 = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            z10 &= sArr[length] == sArr2[length];
        }
        return z10;
    }

    public static boolean C(short[][] sArr, short[][] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean zB = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            zB &= B(sArr[length], sArr2[length]);
        }
        return zB;
    }

    public static String D(byte[] bArr, boolean z10) {
        if (bArr == null || bArr.length < 1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
            if (z10) {
                sb2.append(" ");
            }
        }
        return sb2.toString().trim();
    }

    public static Object E(byte[] bytes) {
        h.g(bytes, "bytes");
        if (bytes.length < 7) {
            return Result.m708constructorimpl(f.a(new IllegalArgumentException("bytes size < 7")));
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        if (byteBufferWrap.get() != -67) {
            return Result.m708constructorimpl(f.a(new IllegalArgumentException("header != 0xBD")));
        }
        byte b10 = byteBufferWrap.get();
        byte b11 = byteBufferWrap.get();
        short s10 = byteBufferWrap.getShort();
        int i3 = byteBufferWrap.getShort() & 65535;
        if (bytes.length != i3 + 7) {
            return Result.m708constructorimpl(f.a(new IllegalArgumentException(d1.m(i3, "bytes size != 7 + length(", ")"))));
        }
        byte[] bArr = new byte[i3];
        byteBufferWrap.get(bArr);
        return Result.m708constructorimpl(new com.ugreen.device.device.ipc.b(b10, b11, s10, bArr));
    }

    public static final byte[] F(SharedPreferences sharedPreferences, String key) {
        h.g(key, "key");
        String string = sharedPreferences.getString(key, null);
        if (string == null) {
            return null;
        }
        int length = (string.length() / 2) * 2;
        byte[] bArr = new byte[length / 2];
        for (int i3 = 0; i3 < length; i3 += 2) {
            bArr[i3 / 2] = (byte) (Character.digit(string.charAt(i3 + 1), 16) + (Character.digit(string.charAt(i3), 16) << 4));
        }
        return bArr;
    }

    public static Object G(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return D6.a.c(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static boolean I(File file) {
        StatFs statFs;
        h.g(file, "<this>");
        try {
            statFs = new StatFs(file.getAbsolutePath());
        } catch (Exception e10) {
            d.f3853a.m(e10);
            statFs = null;
        }
        if (statFs == null) {
            return false;
        }
        return (((float) (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong())) / 1024.0f) / 1024.0f > ((float) 20);
    }

    public static String J(String str) {
        Object objM708constructorimpl;
        int i3;
        String string = str != null ? q.l1(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return null;
        }
        if (string.length() == 64) {
            while (i3 < string.length()) {
                char cCharAt = string.charAt(i3);
                i3 = (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) ? i3 + 1 : 0;
            }
            return string;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = string.getBytes(c.f35000a);
            h.f(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            h.f(bArrDigest, "digest(...)");
            objM708constructorimpl = Result.m708constructorimpl(p.D0(bArrDigest, "", new com.ugreen.rnmodule.ear.controller.e(3)));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(f.a(th));
        }
        return (String) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
    }

    public static byte[] K(int i3) {
        return new byte[]{(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) ((i3 >> 24) & 255)};
    }

    public static final boolean L(InterfaceC1964e interfaceC1964e) {
        LinkedHashSet linkedHashSet = p152lc.d.f35681a;
        if (!Gc.e.l(interfaceC1964e)) {
            return false;
        }
        LinkedHashSet linkedHashSet2 = p152lc.d.f35681a;
        kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964e);
        return s.x0(bVarF != null ? bVarF.e() : null, linkedHashSet2);
    }

    public static final io.mimi.sdk.ux.flow.d M(String str, String str2, boolean z10) {
        return new io.mimi.sdk.ux.flow.d(t.b0(Arrays.copyOf(new io.mimi.sdk.ux.flow.p[]{new io.mimi.sdk.authflow.step.login.a(new io.mimi.sdk.authflow.step.login.b(str, str2, z10)), new io.mimi.sdk.authflow.step.password.input.a(), new io.mimi.sdk.authflow.step.password.result.a()}, 3)));
    }

    public static final int N(r rVar, Orientation orientation) {
        long j;
        if (orientation == Orientation.Vertical) {
            long j2 = rVar.f8871n;
            int i3 = i.c;
            j = j2 & 4294967295L;
        } else {
            long j3 = rVar.f8871n;
            int i10 = i.c;
            j = j3 >> 32;
        }
        return (int) j;
    }

    public static final Cursor O(RoomDatabase db2, T0.d sqLiteQuery, boolean z10) throws IOException {
        h.g(db2, "db");
        h.g(sqLiteQuery, "sqLiteQuery");
        Cursor cursorQuery = db2.query(sqLiteQuery, (CancellationSignal) null);
        if (z10 && (cursorQuery instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
            int count = abstractWindowedCursor.getCount();
            if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Object[] objArr = new Object[cursorQuery.getColumnCount()];
                        int columnCount = cursorQuery.getColumnCount();
                        for (int i3 = 0; i3 < columnCount; i3++) {
                            int type = cursorQuery.getType(i3);
                            if (type == 0) {
                                objArr[i3] = null;
                            } else if (type == 1) {
                                objArr[i3] = Long.valueOf(cursorQuery.getLong(i3));
                            } else if (type == 2) {
                                objArr[i3] = Double.valueOf(cursorQuery.getDouble(i3));
                            } else if (type == 3) {
                                objArr[i3] = cursorQuery.getString(i3);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i3] = cursorQuery.getBlob(i3);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    cursorQuery.close();
                    return matrixCursor;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        R5.a.k(cursorQuery, th);
                        throw th2;
                    }
                }
            }
        }
        return cursorQuery;
    }

    public static final String P(BufferedReader bufferedReader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i3 = bufferedReader.read(cArr);
        while (i3 >= 0) {
            stringWriter.write(cArr, 0, i3);
            i3 = bufferedReader.read(cArr);
        }
        String string = stringWriter.toString();
        h.f(string, "toString(...)");
        return string;
    }

    public static byte[] R(short s10) {
        return new byte[]{(byte) (s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE), (byte) ((s10 >> 8) & 255)};
    }

    public static final String S(String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            h.f(messageDigest, "getInstance(\"MD5\")");
            byte[] bytes = str.getBytes(c.f35000a);
            h.f(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] b10 = messageDigest.digest();
            h.f(b10, "b");
            int length = b10.length;
            for (int i3 = 0; i3 < length; i3++) {
                int i10 = b10[i3];
                if (i10 < 0) {
                    i10 += 256;
                }
                if (i10 < 16) {
                    sb2.append("0");
                }
                sb2.append(Integer.toHexString(i10));
            }
            String string = sb2.toString();
            h.f(string, "sb.toString()");
            return string;
        } catch (NoSuchAlgorithmException e10) {
            d.f3853a.m(e10);
            return str;
        }
    }

    public static void T(int i3, org.bouncycastle.crypto.d dVar) {
        dVar.a((byte) (i3 >>> 24));
        dVar.a((byte) (i3 >>> 16));
        dVar.a((byte) (i3 >>> 8));
        dVar.a((byte) i3);
    }

    public static String U(String str) {
        int i3;
        if (str.length() == 0 || (str.indexOf(92) < 0 && str.indexOf(34) < 0)) {
            return str.trim();
        }
        char[] charArray = str.toCharArray();
        StringBuffer stringBuffer = new StringBuffer(str.length());
        if (charArray[0] == '\\' && charArray[1] == '#') {
            stringBuffer.append("\\#");
            i3 = 2;
        } else {
            i3 = 0;
        }
        boolean z10 = false;
        int length = 0;
        boolean z11 = false;
        boolean z12 = false;
        char c = 0;
        while (i3 != charArray.length) {
            char c10 = charArray[i3];
            if (c10 != ' ') {
                z12 = true;
            }
            if (c10 != '\"') {
                if (c10 == '\\' && !z10 && !z11) {
                    length = stringBuffer.length();
                    z10 = true;
                } else if (c10 != ' ' || z10 || z12) {
                    if (!z10 || (('0' > c10 || c10 > '9') && (('a' > c10 || c10 > 'f') && ('A' > c10 || c10 > 'F')))) {
                        stringBuffer.append(c10);
                    } else if (c != 0) {
                        stringBuffer.append((char) (x(c10) + (x(c) * 16)));
                        z10 = false;
                        c = 0;
                    } else {
                        c = c10;
                    }
                }
                i3++;
            } else if (z10) {
                stringBuffer.append(c10);
            } else {
                z11 = !z11;
            }
            z10 = false;
            i3++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.charAt(stringBuffer.length() - 1) == ' ' && length != stringBuffer.length() - 1) {
                stringBuffer.setLength(stringBuffer.length() - 1);
            }
        }
        return stringBuffer.toString();
    }

    public static String V(InterfaceC1912g interfaceC1912g) {
        StringBuffer stringBuffer = new StringBuffer();
        if (!(interfaceC1912g instanceof InterfaceC1929y) || (interfaceC1912g instanceof f0)) {
            try {
                stringBuffer.append('#');
                byte[] bArrG = interfaceC1912g.e().g();
                z zVar = se.b.f37708a;
                stringBuffer.append(se.b.e(bArrG, 0, bArrG.length));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String string = ((InterfaceC1929y) interfaceC1912g).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(string);
        }
        int length = stringBuffer.length();
        int i3 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i3 != length) {
            char cCharAt = stringBuffer.charAt(i3);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        i3++;
                        break;
                }
            }
            stringBuffer.insert(i3, "\\");
            i3 += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            for (int i10 = 0; stringBuffer.length() > i10 && stringBuffer.charAt(i10) == ' '; i10 += 2) {
                stringBuffer.insert(i10, "\\");
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= 0 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }

    public static void a(int i3, int i10, byte[] bArr) {
        bArr[i10] = (byte) i3;
        bArr[i10 + 1] = (byte) (i3 >>> 8);
        bArr[i10 + 2] = (byte) (i3 >>> 16);
        bArr[i10 + 3] = (byte) (i3 >>> 24);
    }

    public static int b(int i3, byte[] bArr) {
        int i10 = ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
        return ((bArr[i3 + 3] & 255) << 24) | i10 | ((bArr[i3 + 2] & 255) << 16);
    }

    public static final F.d c(long j, long j2) {
        return new F.d(F.c.d(j), F.c.e(j), F.f.d(j2) + F.c.d(j), F.f.b(j2) + F.c.e(j));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0022  */
    public static int d(int i3, int i10, int i11) {
        if (i3 == 2) {
            if (i10 > 16) {
                i11 = (i10 / 16) * 16;
            } else {
                i11 = 16;
            }
        } else if (i3 == 1) {
            i11 = 256;
            if (i10 < 256) {
                i11 = 128;
                if (i10 < 128) {
                    i11 = 64;
                    if (i10 < 64) {
                        i11 = 32;
                        if (i10 < 32) {
                            i11 = 16;
                        }
                    }
                }
            }
        }
        F6.b.i(String.format("allocateBufferCheckPacketSize,mechanism=%d,mtuSize=%d/%d", Integer.valueOf(i3), Integer.valueOf(i11), Integer.valueOf(i10)));
        return i11;
    }

    public static short e(byte[] bArr, int i3) {
        int i10 = i3 / 2;
        short s10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = i11 * 2;
            s10 = (short) (s10 ^ ((short) ((bArr[i12] & Http2CodecUtil.MAX_UNSIGNED_BYTE) | (bArr[i12 + 1] << 8))));
        }
        return (short) (((s10 & Http2CodecUtil.MAX_UNSIGNED_BYTE) << 8) | ((65280 & s10) >> 8));
    }

    public static Ba.i f(byte[] bArr) {
        String str;
        Ba.i iVar = new Ba.i();
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                i3 = 0;
                break;
            }
            if (bArr2[i3] == 0) {
                break;
            }
            i3++;
        }
        iVar.f396f = p078fc.b.i(new byte[]{67}, bArr);
        F0.a.c(i3, "analysisHttp--urlLen==", "BleDataTool");
        byte[] bArr3 = new byte[i3];
        System.arraycopy(bArr2, 0, bArr3, 0, i3);
        String strS = p078fc.b.s(bArr3);
        p169n2.a.b("BleDataTool", "analysisHttp--url==".concat(strS));
        iVar.c = strS;
        int i10 = bArr[0] & 255;
        iVar.f392a = i10;
        if (i10 < 7) {
            iVar.f393b = f6900a[i10];
        } else {
            if (i10 == 64) {
                str = "FILEDOWNLOAD";
            } else if (i10 != 65) {
                switch (i10) {
                    case 128:
                        str = "JS_POST";
                        break;
                    case 129:
                        str = "JS_GET";
                        break;
                    case 130:
                        str = "JS_PUT";
                        break;
                    case 131:
                        str = "JS_PATCH";
                        break;
                    case OptionNumberRegistry.RESERVED_2 /* 132 */:
                        str = "JS_DELETE";
                        break;
                    case GattError.GATT_ERROR /* 133 */:
                        str = "JS_HEAD";
                        break;
                    case 134:
                        str = "JS_OPTIONS";
                        break;
                    default:
                        str = "GET";
                        break;
                }
            } else {
                str = "JS_FILEDOWNLOAD";
            }
            iVar.f393b = str;
        }
        if (!iVar.f393b.equals("FILEDOWNLOAD") && !iVar.f393b.equals("JS_FILEDOWNLOAD")) {
            return iVar;
        }
        int i11 = (length - i3) - 2;
        byte[] bArr4 = new byte[i11];
        System.arraycopy(bArr2, i3 + 1, bArr4, 0, i11);
        String strS2 = p078fc.b.s(bArr4);
        iVar.f394d = strS2.substring(strS2.lastIndexOf("/") + 1, strS2.length());
        iVar.f395e = strS2;
        return iVar;
    }

    public static String g(File file) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(file.getName());
        p169n2.a.b("BleDataTool", "ext---" + fileExtensionFromUrl);
        singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
        return fileExtensionFromUrl;
    }

    public static StringBuffer h(int i3, boolean z10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.format("%02x", Byte.valueOf(p078fc.b.d("0000000".concat(z10 ? "1" : "0")))).toUpperCase());
        stringBuffer.append(p078fc.b.f(p078fc.b.q(i3, 2)));
        p169n2.a.b("BleDataTool", "getMsgHeader--headSb--" + stringBuffer.toString());
        return stringBuffer;
    }

    public static final io.mimi.sdk.ux.flow.view.a i(InterfaceC1944d interfaceC1944d, FrameLayout frameLayout) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance = ve.a.C(interfaceC1944d).getConstructors()[0].newInstance(frameLayout);
        h.e(objNewInstance, "null cannot be cast to non-null type T of io.mimi.sdk.ux.flow.view.StepFragmentKt.makeSection");
        io.mimi.sdk.ux.flow.view.a aVar = (io.mimi.sdk.ux.flow.view.a) objNewInstance;
        View childAt = frameLayout.getChildAt(0);
        h.e(childAt, "null cannot be cast to non-null type android.view.ViewStub");
        ViewStub viewStub = (ViewStub) childAt;
        viewStub.setLayoutResource(aVar.getF32470b());
        viewStub.inflate();
        return aVar;
    }

    public static void j(StringBuffer stringBuffer, p308zd.b bVar, Hashtable hashtable) {
        boolean z10 = true;
        if (bVar.f39642a.f33710a.length <= 1) {
            if (bVar.h() != null) {
                k(stringBuffer, bVar.h(), hashtable);
                return;
            }
            return;
        }
        p308zd.a[] aVarArrI = bVar.i();
        for (int i3 = 0; i3 != aVarArrI.length; i3++) {
            if (z10) {
                z10 = false;
            } else {
                stringBuffer.append('+');
            }
            k(stringBuffer, aVarArrI[i3], hashtable);
        }
    }

    public static void k(StringBuffer stringBuffer, p308zd.a aVar, Hashtable hashtable) {
        String str = (String) hashtable.get(aVar.f39640a);
        if (str == null) {
            str = aVar.f39640a.f33691a;
        }
        stringBuffer.append(str);
        stringBuffer.append('=');
        stringBuffer.append(V(aVar.f39641b));
    }

    public static long l(int i3) {
        if (i3 > 1048576) {
            return Math.max((((i3 / 1048576) + 1) * 4000) + 5000, 30000);
        }
        return 30000L;
    }

    public static String m(byte[] bArr) {
        int i3 = 65535;
        for (byte b10 : bArr) {
            for (int i10 = 0; i10 < 8; i10++) {
                int i11 = (32768 & i3) >> 8;
                i3 <<= 1;
                if ((i11 ^ ((b10 << i10) & 128)) != 0) {
                    i3 ^= u.a.f24532o;
                }
            }
        }
        String strF = p078fc.b.f(p078fc.b.q(i3, 2));
        com.ugreen.unisdk.h6magic.custom.ota.a.c("CRC ---result=", strF, "BleDataTool");
        return strF;
    }

    public static byte[] n(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static String o(InterfaceC1912g interfaceC1912g) {
        String strV = V(interfaceC1912g);
        if (strV.length() > 0 && strV.charAt(0) == '#') {
            try {
                InterfaceC1912g interfaceC1912gP = AbstractC1924t.p(se.b.b(strV.length() - 1, strV));
                if (interfaceC1912gP instanceof InterfaceC1929y) {
                    strV = ((InterfaceC1929y) interfaceC1912gP).getString();
                }
            } catch (IOException e10) {
                throw new IllegalStateException("unknown encoding in name: " + e10);
            }
        }
        String strC = org.bouncycastle.util.h.c(strV);
        int length = strC.length();
        if (length < 2) {
            return strC;
        }
        int i3 = length - 1;
        int i10 = 0;
        while (i10 < i3 && strC.charAt(i10) == '\\' && strC.charAt(i10 + 1) == ' ') {
            i10 += 2;
        }
        int i11 = i10 + 1;
        int i12 = i3;
        while (i12 > i11 && strC.charAt(i12 - 1) == '\\' && strC.charAt(i12) == ' ') {
            i12 -= 2;
        }
        if (i10 > 0 || i12 < i3) {
            strC = strC.substring(i10, i12 + 1);
        }
        if (strC.indexOf("  ") < 0) {
            return strC;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char cCharAt = strC.charAt(0);
        stringBuffer.append(cCharAt);
        for (int i13 = 1; i13 < strC.length(); i13++) {
            char cCharAt2 = strC.charAt(i13);
            if (cCharAt != ' ' || cCharAt2 != ' ') {
                stringBuffer.append(cCharAt2);
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static byte[] p(byte[] bArr) {
        int i3 = 65535;
        for (byte b10 : bArr) {
            for (int i10 = 0; i10 < 8; i10++) {
                int i11 = (32768 & i3) >> 8;
                i3 <<= 1;
                if ((i11 ^ ((b10 << i10) & 128)) != 0) {
                    i3 ^= u.a.f24532o;
                }
            }
        }
        byte[] bArrQ = p078fc.b.q(i3, 2);
        p169n2.a.b("BleDataTool", "CRC ---result=" + p078fc.b.f(bArrQ));
        return bArrQ;
    }

    public static void q(p129jc.f fVar, Object[] args) {
        h.g(args, "args");
        if (com.bumptech.glide.c.q(fVar) == args.length) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Callable expects ");
        sb2.append(com.bumptech.glide.c.q(fVar));
        sb2.append(" arguments, but ");
        throw new IllegalArgumentException(o.p(sb2, args.length, " were provided."));
    }

    public static byte[] r(short[] sArr) {
        byte[] bArr = new byte[sArr.length];
        for (int i3 = 0; i3 < sArr.length; i3++) {
            bArr[i3] = (byte) sArr[i3];
        }
        return bArr;
    }

    public static short[] s(byte[] bArr) {
        short[] sArr = new short[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            sArr[i3] = (short) (bArr[i3] & 255);
        }
        return sArr;
    }

    public static byte[][] t(short[][] sArr) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, sArr.length, sArr[0].length);
        for (int i3 = 0; i3 < sArr.length; i3++) {
            for (int i10 = 0; i10 < sArr[0].length; i10++) {
                bArr[i3][i10] = (byte) sArr[i3][i10];
            }
        }
        return bArr;
    }

    public static short[][] u(byte[][] bArr) {
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, bArr.length, bArr[0].length);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            for (int i10 = 0; i10 < bArr[0].length; i10++) {
                sArr[i3][i10] = (short) (bArr[i3][i10] & 255);
            }
        }
        return sArr;
    }

    public static byte[][][] v(short[][][] sArr) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        byte[][][] bArr = (byte[][][]) Array.newInstance((Class<?>) Byte.TYPE, length, sArr2.length, sArr2[0].length);
        for (int i3 = 0; i3 < sArr.length; i3++) {
            for (int i10 = 0; i10 < sArr[0].length; i10++) {
                for (int i11 = 0; i11 < sArr[0][0].length; i11++) {
                    bArr[i3][i10][i11] = (byte) sArr[i3][i10][i11];
                }
            }
        }
        return bArr;
    }

    public static short[][][] w(byte[][][] bArr) {
        int length = bArr.length;
        byte[][] bArr2 = bArr[0];
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, length, bArr2.length, bArr2[0].length);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            for (int i10 = 0; i10 < bArr[0].length; i10++) {
                for (int i11 = 0; i11 < bArr[0][0].length; i11++) {
                    sArr[i3][i10][i11] = (short) (bArr[i3][i10][i11] & 255);
                }
            }
        }
        return sArr;
    }

    public static int x(char c) {
        if ('0' > c || c > '9') {
            return ('a' > c || c > 'f') ? c - '7' : c - 'W';
        }
        return c - '0';
    }

    public static void y(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
        jArr2[i3 + 2] = jArr[2];
        jArr2[i3 + 3] = jArr[3];
        jArr2[i3 + 4] = jArr[4];
    }

    public static g z(com.bumptech.glide.b bVar, ArrayList arrayList) {
        N1.h fVar;
        N1.h c1039a;
        Class cls;
        com.bumptech.glide.load.engine.bitmap_recycle.a aVar = bVar.f19254a;
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar2 = bVar.f19256d;
        com.bumptech.glide.f fVar3 = bVar.c;
        Context applicationContext = fVar3.getApplicationContext();
        G1.d dVar = fVar3.f19279h;
        g gVar = new g();
        l lVar = new l();
        p016b2.b bVar2 = gVar.f19286g;
        synchronized (bVar2) {
            bVar2.f13791a.add(lVar);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 27) {
            com.bumptech.glide.load.resource.bitmap.s sVar = new com.bumptech.glide.load.resource.bitmap.s();
            p016b2.b bVar3 = gVar.f19286g;
            synchronized (bVar3) {
                bVar3.f13791a.add(sVar);
            }
        }
        Resources resources = applicationContext.getResources();
        ArrayList arrayListE = gVar.e();
        X1.a aVar2 = new X1.a(applicationContext, arrayListE, aVar, fVar2);
        D d10 = new D(aVar, new p183o6.a(14));
        com.bumptech.glide.load.resource.bitmap.o oVar = new com.bumptech.glide.load.resource.bitmap.o(gVar.e(), resources.getDisplayMetrics(), aVar, fVar2);
        if (i3 < 28 || !((Map) dVar.f2105b).containsKey(com.bumptech.glide.c.class)) {
            fVar = new com.bumptech.glide.load.resource.bitmap.f(oVar, 0);
            c1039a = new C1039a(2, oVar, fVar2);
        } else {
            c1039a = new com.bumptech.glide.load.resource.bitmap.g(1);
            fVar = new com.bumptech.glide.load.resource.bitmap.g(0);
        }
        if (i3 >= 28) {
            gVar.d("Animation", InputStream.class, Drawable.class, new V1.b(new V1.c(arrayListE, fVar2), 1));
            gVar.d("Animation", ByteBuffer.class, Drawable.class, new V1.b(new V1.c(arrayListE, fVar2), 0));
        }
        V1.e eVar = new V1.e(applicationContext);
        C1040b c1040b = new C1040b(fVar2);
        n nVar = new n(9);
        Y1.d dVar2 = new Y1.d(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        gVar.a(ByteBuffer.class, new B(5));
        gVar.a(InputStream.class, new Ac.e(fVar2, 13));
        gVar.d("Bitmap", ByteBuffer.class, Bitmap.class, fVar);
        gVar.d("Bitmap", InputStream.class, Bitmap.class, c1039a);
        String str = Build.FINGERPRINT;
        if ("robolectric".equals(str)) {
            cls = ParcelFileDescriptor.class;
        } else {
            com.bumptech.glide.load.resource.bitmap.f fVar4 = new com.bumptech.glide.load.resource.bitmap.f(oVar, 1);
            cls = ParcelFileDescriptor.class;
            gVar.d("Bitmap", cls, Bitmap.class, fVar4);
        }
        gVar.d("Bitmap", cls, Bitmap.class, d10);
        gVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new D(aVar, new p031c5.e()));
        B b10 = B.f4378b;
        gVar.c(Bitmap.class, Bitmap.class, b10);
        gVar.d("Bitmap", Bitmap.class, Bitmap.class, new V1.f(2));
        gVar.b(Bitmap.class, c1040b);
        gVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1039a(resources, fVar));
        gVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1039a(resources, c1039a));
        gVar.d("BitmapDrawable", cls, BitmapDrawable.class, new C1039a(resources, d10));
        gVar.b(BitmapDrawable.class, new X1.b(29, aVar, c1040b));
        gVar.d("Animation", InputStream.class, X1.d.class, new j(arrayListE, aVar2, fVar2));
        gVar.d("Animation", ByteBuffer.class, X1.d.class, aVar2);
        gVar.b(X1.d.class, new p206q2.a(6));
        gVar.c(M1.d.class, M1.d.class, b10);
        gVar.d("Bitmap", M1.d.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.f(aVar, 2));
        gVar.d("legacy_append", Uri.class, Drawable.class, eVar);
        gVar.d("legacy_append", Uri.class, Bitmap.class, new C1039a(1, eVar, aVar));
        gVar.h(new U1.a(0));
        gVar.c(File.class, ByteBuffer.class, new B(6));
        gVar.c(File.class, InputStream.class, new R1.g(new B(9), 3));
        gVar.d("legacy_append", File.class, File.class, new V1.f(1));
        gVar.c(File.class, cls, new R1.g(new B(8), 3));
        gVar.c(File.class, File.class, b10);
        gVar.h(new com.bumptech.glide.load.data.l(fVar2));
        if (!"robolectric".equals(str)) {
            gVar.h(new U1.a(2));
        }
        C0165e c0165e = new C0165e(applicationContext, 10);
        P1.d dVar3 = new P1.d(applicationContext);
        Je.a aVar3 = new Je.a();
        aVar3.f2999a = applicationContext;
        Class cls2 = Integer.TYPE;
        gVar.c(cls2, InputStream.class, c0165e);
        gVar.c(Integer.class, InputStream.class, c0165e);
        gVar.c(cls2, AssetFileDescriptor.class, dVar3);
        gVar.c(Integer.class, AssetFileDescriptor.class, dVar3);
        gVar.c(cls2, Drawable.class, aVar3);
        gVar.c(Integer.class, Drawable.class, aVar3);
        gVar.c(Uri.class, InputStream.class, new R1.z(applicationContext, 0));
        gVar.c(Uri.class, AssetFileDescriptor.class, new A3.b(applicationContext, 2));
        C0165e c0165e2 = new C0165e(resources, 11);
        y yVar = new y(resources);
        org.bouncycastle.jcajce.util.a aVar4 = new org.bouncycastle.jcajce.util.a(resources, 11);
        gVar.c(Integer.class, Uri.class, c0165e2);
        gVar.c(cls2, Uri.class, c0165e2);
        gVar.c(Integer.class, AssetFileDescriptor.class, yVar);
        gVar.c(cls2, AssetFileDescriptor.class, yVar);
        gVar.c(Integer.class, InputStream.class, aVar4);
        gVar.c(cls2, InputStream.class, aVar4);
        gVar.c(String.class, InputStream.class, new Ac.e(12));
        gVar.c(Uri.class, InputStream.class, new Ac.e(12));
        gVar.c(String.class, InputStream.class, new B(13));
        gVar.c(String.class, cls, new B(12));
        gVar.c(String.class, AssetFileDescriptor.class, new B(11));
        gVar.c(Uri.class, InputStream.class, new G1.d(applicationContext.getAssets(), 13));
        gVar.c(Uri.class, AssetFileDescriptor.class, new G1.b(applicationContext.getAssets(), 9));
        gVar.c(Uri.class, InputStream.class, new R1.z(applicationContext, 1));
        gVar.c(Uri.class, InputStream.class, new S1.b(applicationContext, false));
        if (i3 >= 29) {
            gVar.c(Uri.class, InputStream.class, new S1.d(applicationContext, InputStream.class));
            gVar.c(Uri.class, cls, new S1.d(applicationContext, cls));
        }
        int i10 = 12;
        gVar.c(Uri.class, InputStream.class, new C0165e(contentResolver, i10));
        gVar.c(Uri.class, cls, new org.bouncycastle.jcajce.util.a(contentResolver, i10));
        gVar.c(Uri.class, AssetFileDescriptor.class, new p056e1.h(contentResolver, 9));
        gVar.c(Uri.class, InputStream.class, new B(14));
        gVar.c(URL.class, InputStream.class, new p183o6.a(5));
        gVar.c(Uri.class, File.class, new A3.b(applicationContext, 1));
        gVar.c(R1.h.class, InputStream.class, new G1.b(11));
        gVar.c(byte[].class, ByteBuffer.class, new B(2));
        gVar.c(byte[].class, InputStream.class, new B(4));
        gVar.c(Uri.class, Uri.class, b10);
        gVar.c(Drawable.class, Drawable.class, b10);
        gVar.d("legacy_append", Drawable.class, Drawable.class, new V1.f(0));
        gVar.i(Bitmap.class, BitmapDrawable.class, new y(resources));
        gVar.i(Bitmap.class, byte[].class, nVar);
        gVar.i(Drawable.class, byte[].class, new com.ugreen.unisdk.h6magic.jl.operate.c(9, aVar, nVar, dVar2));
        gVar.i(X1.d.class, byte[].class, dVar2);
        D d11 = new D(aVar, new com.facebook.imagepipeline.cache.g(14));
        gVar.d("legacy_append", ByteBuffer.class, Bitmap.class, d11);
        gVar.d("legacy_append", ByteBuffer.class, BitmapDrawable.class, new C1039a(resources, d11));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw AbstractC1141j.j(it);
        }
        return gVar;
    }

    public abstract float H(Y4.f fVar);

    public abstract void Q(Y4.f fVar, float f10);
}
