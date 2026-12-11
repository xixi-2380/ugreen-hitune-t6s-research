package kotlin.reflect.jvm.internal.impl.load.java;

import B4.C0165e;
import C4.AbstractC0166a;
import C4.G;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.widget.EditText;
import androidx.cardview.widget.CardView;
import com.aliyun.alink.linksdk.alcs.coap.option.OptionNumberRegistry;
import com.jieli.bluetooth_connect.constant.GattError;
import com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener;
import com.jieli.jl_fatfs.utils.FatUtil;
import com.polidea.rxandroidble3.exceptions.BleGattCannotStartException;
import com.realsil.sdk.bbpro.params.Mmi;
import com.tencent.mars.xlog.Log;
import com.topstep.fitcloud.sdk.exception.FcDfuException;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuMode;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuType;
import com.topstep.fitcloud.sdk.v2.features.builtin.preview.PreviewFeature;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.CRC32;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.M;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.W;
import okio.Utf8;
import org.joda.time.DateTimeFieldType;
import org.joda.time.format.C2163b;
import org.joda.time.format.C2164c;
import org.joda.time.format.C2165d;
import org.joda.time.format.C2166e;
import org.joda.time.format.C2167f;
import org.joda.time.format.D;
import p130jd.C1913h;
import p130jd.C1922q;
import p130jd.InterfaceC1912g;
import p130jd.b0;
import p130jd.c0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements y, kotlin.reflect.jvm.internal.impl.serialization.deserialization.h, p139ka.a, org.joda.time.format.B, p191p1.i, OnFatFileProgressListener, p182o4.e, p268w0.m, Ob.g, p272wb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34331b;
    public Object c;

    public /* synthetic */ z(int i3, Object obj, Object obj2) {
        this.f34330a = i3;
        this.f34331b = obj;
        this.c = obj2;
    }

    public static void N(StringBuffer stringBuffer, int i3) {
        while (true) {
            i3--;
            if (i3 < 0) {
                return;
            } else {
                stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
            }
        }
    }

    public static boolean Q(File file) {
        if (!file.exists()) {
            return true;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (file2.delete()) {
                        }
                    } else if (!file2.isDirectory() || Q(file2)) {
                    }
                }
            }
            return file.delete();
        }
        return false;
    }

    public static H R(List list) {
        return list.isEmpty() ? H.c : new H(list);
    }

    public static boolean d0(char c) {
        return c == '\n' || c == '\r' || c == '\t' || c == ' ';
    }

    public static boolean e0(Object obj) {
        if (obj instanceof org.joda.time.format.p) {
            return ((obj instanceof C2165d) && ((C2165d) obj).f36802b == null) ? false : true;
        }
        return false;
    }

    public static com.google.zxing.g h0(com.google.zxing.g gVar, float f10, float f11) {
        float f12 = gVar.f22156a;
        float f13 = gVar.f22157b;
        return new com.google.zxing.g(f12 < f10 ? f12 - 1.0f : f12 + 1.0f, f13 < f11 ? f13 - 1.0f : f13 + 1.0f);
    }

    public static com.google.zxing.g n0(com.google.zxing.g gVar, com.google.zxing.g gVar2, int i3) {
        float f10 = gVar2.f22156a;
        float f11 = gVar.f22156a;
        float f12 = i3 + 1;
        float f13 = gVar2.f22157b;
        float f14 = gVar.f22157b;
        return new com.google.zxing.g(f11 + ((f10 - f11) / f12), f14 + ((f13 - f14) / f12));
    }

    public static int r(FcDfuManager$DfuType fcDfuManager$DfuType, int i3) {
        if (i3 == 0) {
            return 0;
        }
        switch (p210q8.k.f37458b[fcDfuManager$DfuType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return 0;
            case 4:
                if (i3 == 161) {
                    return 0;
                }
                return i3 - 164;
            case 5:
                return i3 - 208;
            case 6:
                return i3 - 192;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    public static File v(File file, FcDfuManager$DfuMode fcDfuManager$DfuMode, FcDfuManager$DfuType fcDfuManager$DfuType, byte b10) throws IOException {
        File file2;
        byte b11;
        int i3 = p210q8.k.f37457a[fcDfuManager$DfuMode.ordinal()];
        if (i3 == 1) {
            Ne.d.f3853a.e("rewriteFile8762C:" + file.getAbsolutePath() + " dfuType:" + fcDfuManager$DfuType + " binFlag:" + ((int) b10), new Object[0]);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                byte[] bArr = {b10};
                randomAccessFile.seek(61L);
                randomAccessFile.write(bArr);
                randomAccessFile.seek(516L);
                randomAccessFile.write(bArr);
                randomAccessFile.close();
                return file;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(randomAccessFile, th);
                    throw th2;
                }
            }
        }
        if (i3 != 2) {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Ne.d.f3853a.e("rewriteFile568x:" + file.getAbsolutePath() + " dfuType:" + fcDfuManager$DfuType + " binFlag:" + ((int) b10), new Object[0]);
            int iR = r(fcDfuManager$DfuType, b10 & 255);
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            try {
                randomAccessFile2.seek(35L);
                randomAccessFile2.write(new byte[]{(byte) iR});
                randomAccessFile2.close();
                return file;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    R5.a.k(randomAccessFile2, th3);
                    throw th4;
                }
            }
        }
        Ne.d.f3853a.e("rewriteFile6621:" + file.getAbsolutePath() + " dfuType:" + fcDfuManager$DfuType + " binFlag:" + ((int) b10), new Object[0]);
        String name = file.getName();
        kotlin.jvm.internal.h.f(name, "file.name");
        if (!kotlin.text.x.m0(name, ".zip", false)) {
            throw p021b8.c.b(FcDfuException.Companion, 5, null, 6);
        }
        File file3 = new File(file.getParent(), file.getName() + "TempDir");
        try {
            ArrayList arrayListK = Q8.l.k(file, file3);
            Iterator it = arrayListK.iterator();
            do {
                if (!it.hasNext()) {
                    file2 = null;
                    break;
                }
                file2 = (File) it.next();
            } while (!kotlin.jvm.internal.h.b(file2.getName(), "firmware.dat"));
            if (file2 == null) {
                throw p021b8.c.b(FcDfuException.Companion, 5, null, 6);
            }
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file2, "rw");
            try {
                if (fcDfuManager$DfuType != FcDfuManager$DfuType.DIAL) {
                    b11 = 0;
                } else if (b10 == -95) {
                    b11 = 17;
                } else if (b10 == -91) {
                    b11 = 18;
                } else if (b10 == -90) {
                    b11 = 19;
                } else if (b10 == -89) {
                    b11 = 20;
                } else if (b10 == -88) {
                    b11 = 21;
                } else if (b10 == -87) {
                    b11 = 22;
                } else if (b10 == -86) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                } else if (b10 == -85) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                } else {
                    b11 = 0;
                }
                randomAccessFile3.seek(12L);
                randomAccessFile3.write(new byte[]{b11});
                randomAccessFile3.close();
                Q8.l.l(arrayListK, file);
                try {
                    Q(file3);
                    return file;
                } catch (Exception e10) {
                    Ne.d.f3853a.m(e10);
                    return file;
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    R5.a.k(randomAccessFile3, th5);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            try {
                Q(file3);
            } catch (Exception e11) {
                Ne.d.f3853a.m(e11);
            }
            throw th7;
        }
    }

    public static void w(File file) {
        if (!file.exists()) {
            throw p021b8.c.b(FcDfuException.Companion, 3, null, 6);
        }
        if (!file.canRead()) {
            throw p021b8.c.b(FcDfuException.Companion, 4, null, 6);
        }
        String name = file.getName();
        kotlin.jvm.internal.h.f(name, "file.name");
        if (kotlin.text.x.m0(name, ".bin", true)) {
            return;
        }
        String name2 = file.getName();
        kotlin.jvm.internal.h.f(name2, "file.name");
        if (!kotlin.text.x.m0(name2, ".zip", true)) {
            throw p021b8.c.b(FcDfuException.Companion, 5, null, 6);
        }
    }

    public void A(org.joda.time.format.p[] pVarArr) {
        int length = pVarArr.length;
        int i3 = 0;
        if (length == 1) {
            org.joda.time.format.p pVar = pVarArr[0];
            if (pVar == null) {
                throw new IllegalArgumentException("No parser supplied");
            }
            C(null, pVar);
            return;
        }
        org.joda.time.format.p[] pVarArr2 = new org.joda.time.format.p[length];
        while (i3 < length - 1) {
            org.joda.time.format.p pVar2 = pVarArr[i3];
            pVarArr2[i3] = pVar2;
            if (pVar2 == null) {
                throw new IllegalArgumentException("Incomplete parser array");
            }
            i3++;
        }
        pVarArr2[i3] = pVarArr[i3];
        C(null, new org.joda.time.format.g(pVarArr2));
    }

    public void B(Object obj) {
        this.f34331b = null;
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.add(obj);
        arrayList.add(obj);
    }

    public void C(org.joda.time.format.t tVar, org.joda.time.format.p pVar) {
        this.f34331b = null;
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.add(tVar);
        arrayList.add(pVar);
    }

    public void D(int i3) {
        F(DateTimeFieldType.dayOfMonth(), i3, 2);
    }

    public void E(int i3) {
        F(DateTimeFieldType.dayOfWeek(), i3, 1);
    }

    public void F(DateTimeFieldType dateTimeFieldType, int i3, int i10) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i10 < i3) {
            i10 = i3;
        }
        if (i3 < 0 || i10 <= 0) {
            throw new IllegalArgumentException();
        }
        if (i3 <= 1) {
            B(new org.joda.time.format.o(dateTimeFieldType, i10, false));
        } else {
            B(new org.joda.time.format.i(dateTimeFieldType, i10, false, i3));
        }
    }

    public void G(DateTimeFieldType dateTimeFieldType, int i3) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Illegal number of digits: "));
        }
        B(new C2166e(dateTimeFieldType, i3, false, i3));
    }

    public void H(DateTimeFieldType dateTimeFieldType, int i3, int i10) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i10 < i3) {
            i10 = i3;
        }
        if (i3 < 0 || i10 <= 0) {
            throw new IllegalArgumentException();
        }
        B(new C2167f(dateTimeFieldType, i3, i10));
    }

    public void I(char c) {
        B(new C2164c(c));
    }

    public void J(String str) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                B(new org.joda.time.format.j(str));
            } else {
                B(new C2164c(str.charAt(0)));
            }
        }
    }

    public void K(org.joda.time.format.p pVar) {
        if (pVar == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
        C(null, new org.joda.time.format.g(new org.joda.time.format.p[]{pVar, null}));
    }

    public void L(DateTimeFieldType dateTimeFieldType, int i3, int i10) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i10 < i3) {
            i10 = i3;
        }
        if (i3 < 0 || i10 <= 0) {
            throw new IllegalArgumentException();
        }
        if (i3 <= 1) {
            B(new org.joda.time.format.o(dateTimeFieldType, i10, true));
        } else {
            B(new org.joda.time.format.i(dateTimeFieldType, i10, true, i3));
        }
    }

    public void M(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        B(new org.joda.time.format.k(dateTimeFieldType, false));
    }

    public void O() {
        synchronized (this.f34331b) {
            while (!((AtomicBoolean) this.c).get()) {
                try {
                    this.f34331b.wait();
                } catch (InterruptedException e10) {
                    if (!((AtomicBoolean) this.c).get()) {
                        Ne.b bVar = Ne.d.f3853a;
                        bVar.o("Fc#Semaphore");
                        bVar.n(e10, "awaitRelease() has been interrupted abruptly  while it wasn't released by the release() method.", new Object[0]);
                    }
                }
            }
        }
    }

    public File P(File file) {
        String strConcat;
        Ne.d.f3853a.e("copy file", new Object[0]);
        w(file);
        String name = file.getName();
        kotlin.jvm.internal.h.f(name, "file.name");
        if (kotlin.text.x.m0(name, ".zip", true)) {
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "file.absolutePath");
            strConcat = p000a.b.S(absolutePath).concat(".zip");
        } else {
            String name2 = file.getName();
            kotlin.jvm.internal.h.f(name2, "file.name");
            if (kotlin.text.x.m0(name2, ".bin", true)) {
                String absolutePath2 = file.getAbsolutePath();
                kotlin.jvm.internal.h.f(absolutePath2, "file.absolutePath");
                strConcat = p000a.b.S(absolutePath2).concat(".bin");
            } else {
                strConcat = null;
            }
        }
        Uri uriFromFile = Uri.fromFile(file);
        kotlin.jvm.internal.h.f(uriFromFile, "fromFile(file)");
        return u(uriFromFile, strConcat);
    }

    public void S(String str, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        byte[] bArr = (byte[]) this.c;
        byte[] bArr2 = new byte[36];
        int length = str.length();
        while (length > 0 && d0(str.charAt(length - 1))) {
            length--;
        }
        int i3 = 0;
        int i10 = 0;
        while (i3 < length) {
            while (i3 < length && d0(str.charAt(i3))) {
                i3++;
            }
            int i11 = i3 + 1;
            byte b10 = bArr[str.charAt(i3)];
            while (i11 < length && d0(str.charAt(i11))) {
                i11++;
            }
            int i12 = i11 + 1;
            byte b11 = bArr[str.charAt(i11)];
            if ((b10 | b11) < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            int i13 = i10 + 1;
            bArr2[i10] = (byte) ((b10 << 4) | b11);
            if (i13 == 36) {
                byteArrayOutputStream.write(bArr2);
                i10 = 0;
            } else {
                i10 = i13;
            }
            i3 = i12;
        }
        if (i10 > 0) {
            byteArrayOutputStream.write(bArr2, 0, i10);
        }
    }

    public byte[] T(int i3, int i10, String str) throws IOException {
        byte[] bArr = (byte[]) this.c;
        if (str == null) {
            throw new NullPointerException("'str' cannot be null");
        }
        if (i3 < 0 || i10 < 0 || i3 > str.length() - i10) {
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        if ((i10 & 1) != 0) {
            throw new IOException("a hexadecimal encoding must have an even number of characters");
        }
        int i11 = i10 >>> 1;
        byte[] bArr2 = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = i3 + 1;
            byte b10 = bArr[str.charAt(i3)];
            i3 += 2;
            int i14 = bArr[str.charAt(i13)] | (b10 << 4);
            if (i14 < 0) {
                throw new IOException("invalid characters encountered in Hex string");
            }
            bArr2[i12] = (byte) i14;
        }
        return bArr2;
    }

    public synchronized void U(we.i iVar) {
        try {
            we.i iVar2 = (we.i) this.c;
            if (iVar2 != null) {
                iVar2.c = iVar;
                this.c = iVar;
            } else {
                if (((we.i) this.f34331b) != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.c = iVar;
                this.f34331b = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public int V(int i3) {
        int[] iArr = (int[]) this.c;
        if (i3 == 0) {
            return X(0);
        }
        if (i3 != 1) {
            int iB = iArr[0];
            int length = iArr.length;
            for (int i10 = 1; i10 < length; i10++) {
                iB = ((p232s5.a) this.f34331b).b(i3, iB) ^ iArr[i10];
            }
            return iB;
        }
        int i11 = 0;
        for (int i12 : iArr) {
            p232s5.a aVar = p232s5.a.f37593h;
            i11 ^= i12;
        }
        return i11;
    }

    public void W(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) ((com.ugreen.unisdk.h6magic.utlis.g) this.c).f29948b;
        p307zc.l lVar = new p307zc.l(this, str, str2);
        function1.invoke(lVar);
        String internalName = (String) this.f34331b;
        ArrayList arrayList = lVar.f39635b;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).getFirst());
        }
        String ret = (String) lVar.c.getFirst();
        kotlin.jvm.internal.h.g(ret, "ret");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('(');
        sb2.append(kotlin.collections.s.I0(arrayList2, "", null, null, kotlin.reflect.jvm.internal.impl.load.kotlin.v.f34365a, 30));
        sb2.append(')');
        if (ret.length() > 1) {
            ret = D0.c.h(';', "L", ret);
        }
        sb2.append(ret);
        String jvmDescriptor = sb2.toString();
        kotlin.jvm.internal.h.g(internalName, "internalName");
        kotlin.jvm.internal.h.g(jvmDescriptor, "jvmDescriptor");
        String strG = androidx.compose.foundation.text.o.g('.', internalName, jvmDescriptor);
        p307zc.m mVar = (p307zc.m) lVar.c.getSecond();
        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((p307zc.m) ((Pair) it2.next()).getSecond());
        }
        Pair pair = new Pair(strG, new p307zc.j(mVar, arrayList3, lVar.f39634a));
        linkedHashMap.put(pair.getFirst(), pair.getSecond());
    }

    public int X(int i3) {
        int[] iArr = (int[]) this.c;
        return iArr[(iArr.length - 1) - i3];
    }

    public W Y(p273wc.a aVar) {
        W wT;
        kotlin.reflect.jvm.internal.impl.types.A a2 = aVar.f38258g;
        return (a2 == null || (wT = kotlin.reflect.full.a.T(a2)) == null) ? (Oc.g) ((Lazy) this.f34331b).getValue() : wT;
    }

    public int Z() {
        return ((int[]) this.c).length - 1;
    }

    @Override // p191p1.i
    public void a(int i3) {
        int i10;
        if (i3 >= 40) {
            b();
            return;
        }
        if (10 > i3 || i3 >= 20) {
            return;
        }
        p191p1.g gVar = (p191p1.g) this.c;
        synchronized (((com.facebook.imagepipeline.cache.g) gVar.f8064g)) {
            i10 = gVar.c;
        }
        gVar.n(i10 / 2);
    }

    public AbstractC2037w a0(Q typeParameter, p273wc.a typeAttr) {
        kotlin.jvm.internal.h.g(typeParameter, "typeParameter");
        kotlin.jvm.internal.h.g(typeAttr, "typeAttr");
        return (AbstractC2037w) ((kotlin.reflect.jvm.internal.impl.storage.e) this.c).invoke(new M(typeParameter, typeAttr));
    }

    @Override // Ob.g
    public void accept(Object obj) {
        switch (this.f34330a) {
            case 23:
                Throwable it = (Throwable) obj;
                PreviewFeature previewFeature = (PreviewFeature) this.f34331b;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.c;
                kotlin.jvm.internal.h.g(it, "it");
                Ne.b bVar = Ne.d.f3853a;
                bVar.o("Fc#PreviewImpl feat");
                bVar.n(it, "failed to sendReplyInfo", new Object[0]);
                if (it instanceof BleGattCannotStartException) {
                    int i3 = previewFeature.MAX_RETRIES;
                    int i10 = ref$IntRef.element;
                    if (i3 > i10) {
                        ref$IntRef.element = i10 + 1;
                        StringBuilder sbM = androidx.media3.common.d.m(bVar, "Fc#PreviewImpl feat", "GATT error, retry: ");
                        sbM.append(ref$IntRef.element);
                        bVar.l(sbM.toString(), new Object[0]);
                    }
                }
                if ((it instanceof TimeoutException) && ref$IntRef.element < previewFeature.MAX_RETRIES) {
                    ref$IntRef.element++;
                    StringBuilder sbM2 = androidx.media3.common.d.m(bVar, "Fc#PreviewImpl feat", "Timeout error, retry: ");
                    sbM2.append(ref$IntRef.element);
                    bVar.l(sbM2.toString(), new Object[0]);
                } else {
                    bVar.c(it, androidx.compose.foundation.text.o.p(androidx.media3.common.d.m(bVar, "Fc#PreviewImpl feat", "Write failed after "), ref$IntRef.element, " retries"), new Object[0]);
                }
                break;
            default:
                byte[] array = (byte[]) obj;
                kotlin.jvm.internal.h.g(array, "array");
                Ne.b bVar2 = Ne.d.f3853a;
                StringBuilder sbM3 = androidx.media3.common.d.m(bVar2, "Fc#PreviewImpl feat", "Upload preview callback ");
                sbM3.append(Q8.l.c(array));
                bVar2.e(sbM3.toString(), new Object[0]);
                bVar2.o("Fc#PreviewImpl feat");
                StringBuilder sb2 = new StringBuilder("Upload preview callback currentBytesArray == null : ");
                PreviewFeature previewFeature2 = (PreviewFeature) this.f34331b;
                sb2.append(previewFeature2.currentBytesArray == null);
                bVar2.e(sb2.toString(), new Object[0]);
                if (array[0] == -86 && array[1] == 85) {
                    int iD = Q8.l.d(array, 5, 2, true);
                    int iD2 = Q8.l.d(array, 7, 2, true);
                    bVar2.o("Fc#PreviewImpl feat");
                    bVar2.e("width * height  == " + iD + " * " + iD2, new Object[0]);
                    int iD3 = Q8.l.d(array, 10, 2, true);
                    bVar2.o("Fc#PreviewImpl feat");
                    bVar2.e("size  == " + iD3, new Object[0]);
                    int iD4 = Q8.l.d(array, 14, 1, true);
                    bVar2.o("Fc#PreviewImpl feat");
                    bVar2.e("sliceSize  == " + iD4, new Object[0]);
                    if (iD4 != 0) {
                        iD3 *= iD4;
                    }
                    bVar2.o("Fc#PreviewImpl feat");
                    bVar2.e("maxMemory  == " + iD3, new Object[0]);
                    if (previewFeature2.currentBytesArray == null) {
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(((Context) this.c).getResources(), R.drawable.img_camera_black);
                        kotlin.jvm.internal.h.f(bitmapDecodeResource, "decodeResource(context.r…rawable.img_camera_black)");
                        previewFeature2.writeData(p000a.a.e0(bitmapDecodeResource, iD, iD2, iD3));
                    } else {
                        byte[] bArr = previewFeature2.currentBytesArray;
                        kotlin.jvm.internal.h.d(bArr);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                        kotlin.jvm.internal.h.d(bitmapDecodeByteArray);
                        previewFeature2.writeData(p000a.a.e0(bitmapDecodeByteArray, iD, iD2, iD3));
                    }
                    break;
                }
                break;
        }
    }

    @Override // p191p1.i
    public void b() {
        ((p191p1.g) this.c).n(-1);
    }

    public Object b0() {
        ArrayList arrayList = (ArrayList) this.c;
        Object c2165d = this.f34331b;
        if (c2165d == null) {
            if (arrayList.size() == 2) {
                Object obj = arrayList.get(0);
                Object obj2 = arrayList.get(1);
                if (obj == null) {
                    c2165d = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    c2165d = obj;
                }
            }
            if (c2165d == null) {
                c2165d = new C2165d(arrayList);
            }
            this.f34331b = c2165d;
        }
        return c2165d;
    }

    @Override // p272wb.e
    public void c(Canvas canvas) {
        Iterator it = ((List) this.f34331b).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            Paint paint = ((p283xb.c) this.c).f38470a;
            throw null;
        }
    }

    public int c0(String str) {
        int iIntValue;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f34331b;
        kotlin.jvm.internal.h.g(concurrentHashMap, "<this>");
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    int andIncrement = ((AtomicInteger) this.c).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                    iIntValue = andIncrement;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    @Override // p191p1.i
    public p191p1.c d(p191p1.b bVar) {
        p191p1.f fVar = (p191p1.f) ((p191p1.g) this.c).g(bVar);
        if (fVar != null) {
            return new p191p1.c(fVar.f36962a, fVar.f36963b);
        }
        return null;
    }

    @Override // p182o4.e
    public int e(long j) {
        int i3;
        switch (this.f34330a) {
            case 19:
                ArrayList arrayList = (ArrayList) this.c;
                Long lValueOf = Long.valueOf(j);
                int i10 = G.f575a;
                int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
                if (iBinarySearch < 0) {
                    i3 = ~iBinarySearch;
                } else {
                    int size = arrayList.size();
                    do {
                        iBinarySearch++;
                        if (iBinarySearch < size) {
                        }
                        i3 = iBinarySearch;
                    } while (((Comparable) arrayList.get(iBinarySearch)).compareTo(lValueOf) == 0);
                    i3 = iBinarySearch;
                }
                if (i3 < arrayList.size()) {
                    return i3;
                }
                return -1;
            default:
                long[] jArr = (long[]) this.c;
                int iB = G.b(jArr, j, false);
                if (iB < jArr.length) {
                    return iB;
                }
                return -1;
        }
    }

    @Override // org.joda.time.format.B
    public int f(int i3) {
        return ((D) this.c).f36793a.length() + ((org.joda.time.format.B) this.f34331b).f(i3);
    }

    public boolean f0(com.google.zxing.g gVar) {
        float f10 = gVar.f22156a;
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            return false;
        }
        p208q5.b bVar = (p208q5.b) this.f34331b;
        if (f10 > bVar.f37401a - 1) {
            return false;
        }
        float f11 = gVar.f22157b;
        return f11 > CropImageView.DEFAULT_ASPECT_RATIO && f11 <= ((float) (bVar.f37402b - 1));
    }

    @Override // p191p1.i
    public void g(p191p1.b bVar, Bitmap bitmap, Map map) {
        int i3;
        Object objRemove;
        int iA = coil.util.a.a(bitmap);
        p191p1.g gVar = (p191p1.g) this.c;
        synchronized (((com.facebook.imagepipeline.cache.g) gVar.f8064g)) {
            i3 = gVar.f8060b;
        }
        if (iA <= i3) {
            ((p191p1.g) this.c).k(bVar, new p191p1.f(bitmap, map, iA));
            return;
        }
        p191p1.g gVar2 = (p191p1.g) this.c;
        gVar2.getClass();
        synchronized (((com.facebook.imagepipeline.cache.g) gVar2.f8064g)) {
            androidx.room.v vVar = (androidx.room.v) gVar2.f8063f;
            vVar.getClass();
            objRemove = vVar.f13646a.remove(bVar);
            if (objRemove != null) {
                gVar2.c -= gVar2.l(bVar, objRemove);
            }
        }
        if (objRemove != null) {
            gVar2.c(bVar, objRemove, null);
        }
        ((p191p1.j) this.f34331b).m(bVar, bitmap, map, iA);
    }

    public boolean g0() {
        return ((int[]) this.c)[0] == 0;
    }

    @Override // p268w0.m
    public Object getResult() {
        return (p268w0.w) this.f34331b;
    }

    @Override // p182o4.e
    public List h(long j) {
        int i3;
        p182o4.b bVar;
        switch (this.f34330a) {
            case 19:
                ArrayList arrayList = (ArrayList) this.c;
                Long lValueOf = Long.valueOf(j);
                int i10 = G.f575a;
                int iBinarySearch = Collections.binarySearch(arrayList, lValueOf);
                if (iBinarySearch < 0) {
                    i3 = -(iBinarySearch + 2);
                } else {
                    while (true) {
                        int i11 = iBinarySearch - 1;
                        if (i11 >= 0 && ((Comparable) arrayList.get(i11)).compareTo(lValueOf) == 0) {
                            iBinarySearch = i11;
                        }
                    }
                    i3 = iBinarySearch;
                }
                return i3 == -1 ? Collections.EMPTY_LIST : (List) ((ArrayList) this.f34331b).get(i3);
            default:
                int iD = G.d((long[]) this.c, j, false);
                return (iD == -1 || (bVar = ((p182o4.b[]) this.f34331b)[iD]) == p182o4.b.f36248r) ? Collections.EMPTY_LIST : Collections.singletonList(bVar);
        }
    }

    @Override // p268w0.m
    public boolean i(CharSequence charSequence, int i3, int i10, p268w0.t tVar) {
        if ((tVar.c & 4) > 0) {
            return true;
        }
        if (((p268w0.w) this.f34331b) == null) {
            this.f34331b = new p268w0.w(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((p192p2.c) this.c).getClass();
        ((p268w0.w) this.f34331b).setSpan(new p268w0.u(tVar), i3, i10, 33);
        return true;
    }

    public z i0(int i3) {
        int[] iArr = (int[]) this.c;
        p232s5.a aVar = (p232s5.a) this.f34331b;
        if (i3 == 0) {
            return aVar.c;
        }
        if (i3 == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = aVar.b(iArr[i10], i3);
        }
        return new z(aVar, iArr2);
    }

    @Override // p139ka.a
    public void j(int i3, byte[] bArr) {
        boolean z10 = com.ugreen.common.l.f27667a;
        p139ka.b bVar = (p139ka.b) this.f34331b;
        Log.i(bVar.f33787a, "onDataAvailble: length = " + i3);
        p163ma.b bVar2 = (p163ma.b) this.c;
        if (bVar2.k == null) {
            bVar2.k = new CRC32();
        }
        CRC32 crc32 = bVar2.k;
        if (crc32 != null) {
            crc32.update(bArr, 0, i3);
        }
        String str = bVar.f33787a;
        CRC32 crc33 = bVar2.k;
        Log.i(str, "onDataAvailble: crc32: " + (crc33 != null ? Long.valueOf(crc33.getValue()) : null));
        kotlin.jvm.internal.h.d(bArr);
        bVar2.getClass();
        byte[] bArr2 = new byte[i3 + 1];
        bArr2[0] = (byte) GattError.GATT_ERROR;
        System.arraycopy(bArr, 0, bArr2, 1, i3);
        bVar2.b().sendEmptyMessageDelayed(102, 3000L);
        bVar2.f35927a.O(bArr2);
        long j = i3;
        long j2 = bVar2.c + j;
        bVar2.c = j2;
        bVar2.f35930e += j;
        String str2 = bVar.f33787a;
        long j3 = bVar2.f35933h;
        StringBuilder sbV = androidx.compose.foundation.text.o.v(j2, "onDataAvailble: transmitSize / totalsize = ", " / ");
        sbV.append(j3);
        Log.i(str2, sbV.toString());
    }

    public void j0(p143l0.f fVar) {
        p132k1.b bVar = (p132k1.b) this.c;
        com.ugreen.unisdk.h6magic.utlis.f fVar2 = (com.ugreen.unisdk.h6magic.utlis.f) this.f34331b;
        int i3 = fVar.f35436b;
        if (i3 != 0) {
            bVar.execute(new M5.e(fVar2, i3, 6));
        } else {
            bVar.execute(new Ba.m(fVar2, 21, fVar.f35435a, false));
        }
    }

    @Override // org.joda.time.format.B
    public int k(int i3, String str) {
        int iK = ((org.joda.time.format.B) this.f34331b).k(i3, str);
        return iK >= 0 ? ((D) this.c).k(iK, str) : iK;
    }

    public synchronized we.i k0() {
        we.i iVar;
        iVar = (we.i) this.f34331b;
        if (iVar != null) {
            we.i iVar2 = iVar.c;
            this.f34331b = iVar2;
            if (iVar2 == null) {
                this.c = null;
            }
        }
        return iVar;
    }

    @Override // p139ka.a
    public void l() {
        boolean z10 = com.ugreen.common.l.f27667a;
        String str = ((p139ka.b) this.f34331b).f33787a;
        p163ma.b bVar = (p163ma.b) this.c;
        CRC32 crc32 = bVar.k;
        Log.i(str, "prepare: crc32: " + (crc32 != null ? Long.valueOf(crc32.getValue()) : null));
        long j = bVar.c + bVar.f35930e;
        bVar.c = j;
        long j2 = bVar.f35933h;
        if (j2 > 0) {
            bVar.h((int) ((j * ((long) 100)) / j2));
        }
    }

    public void l0() {
        synchronized (this.f34331b) {
            if (((AtomicBoolean) this.c).compareAndSet(false, true)) {
                this.f34331b.notify();
            }
        }
    }

    @Override // p182o4.e
    public long m(int i3) {
        switch (this.f34330a) {
            case 19:
                ArrayList arrayList = (ArrayList) this.c;
                AbstractC0166a.e(i3 >= 0);
                AbstractC0166a.e(i3 < arrayList.size());
                return ((Long) arrayList.get(i3)).longValue();
            default:
                long[] jArr = (long[]) this.c;
                AbstractC0166a.e(i3 >= 0);
                AbstractC0166a.e(i3 < jArr.length);
                return jArr[i3];
        }
    }

    public void m0(int i3, int i10, int i11, int i12) {
        CardView cardView = (CardView) this.c;
        cardView.f8024d.set(i3, i10, i11, i12);
        Rect rect = cardView.c;
        super/*android.view.View*/.setPadding(i3 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
    }

    @Override // org.joda.time.format.B
    public void n(StringBuffer stringBuffer, int i3) {
        ((org.joda.time.format.B) this.f34331b).n(stringBuffer, i3);
        stringBuffer.append(((D) this.c).f36793a);
    }

    @Override // org.joda.time.format.B
    public int o(int i3, String str) {
        int iO = ((org.joda.time.format.B) this.f34331b).o(i3, str);
        return iO >= 0 ? ((D) this.c).o(iO, str) : ~i3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a8  */
    public Set o0(S s10, List list, p273wc.a aVar) {
        W wQ;
        SetBuilder setBuilder = new SetBuilder();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC2037w abstractC2037w = (AbstractC2037w) it.next();
            InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
            if (interfaceC1966gA instanceof InterfaceC1964e) {
                Set set = aVar.f38257f;
                W w = abstractC2037w.w();
                if (w instanceof AbstractC2032q) {
                    AbstractC2032q abstractC2032q = (AbstractC2032q) w;
                    kotlin.reflect.jvm.internal.impl.types.A aQ = abstractC2032q.f34890b;
                    if (!aQ.s().getParameters().isEmpty() && aQ.s().a() != null) {
                        List<Q> parameters = aQ.s().getParameters();
                        kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(parameters));
                        for (Q q3 : parameters) {
                            N f10 = (N) kotlin.collections.s.F0(q3.getIndex(), abstractC2037w.p());
                            boolean z10 = set != null && set.contains(q3);
                            if (f10 == null || z10) {
                                f10 = new F(q3);
                            } else {
                                P pF = s10.f();
                                AbstractC2037w abstractC2037wB = f10.b();
                                kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
                                if (pF.d(abstractC2037wB) == null) {
                                    f10 = new F(q3);
                                }
                            }
                            arrayList.add(f10);
                        }
                        aQ = AbstractC2018c.q(aQ, arrayList, null, 2);
                    }
                    kotlin.reflect.jvm.internal.impl.types.A aQ2 = abstractC2032q.c;
                    if (!aQ2.s().getParameters().isEmpty() && aQ2.s().a() != null) {
                        List<Q> parameters2 = aQ2.s().getParameters();
                        kotlin.jvm.internal.h.f(parameters2, "getParameters(...)");
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(parameters2));
                        for (Q q6 : parameters2) {
                            N f11 = (N) kotlin.collections.s.F0(q6.getIndex(), abstractC2037w.p());
                            boolean z11 = set != null && set.contains(q6);
                            if (f11 == null || z11) {
                                f11 = new F(q6);
                            } else {
                                P pF2 = s10.f();
                                AbstractC2037w abstractC2037wB2 = f11.b();
                                kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
                                if (pF2.d(abstractC2037wB2) == null) {
                                    f11 = new F(q6);
                                }
                            }
                            arrayList2.add(f11);
                        }
                        aQ2 = AbstractC2018c.q(aQ2, arrayList2, null, 2);
                    }
                    wQ = AbstractC2018c.e(aQ, aQ2);
                } else {
                    if (!(w instanceof kotlin.reflect.jvm.internal.impl.types.A)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    kotlin.reflect.jvm.internal.impl.types.A a2 = (kotlin.reflect.jvm.internal.impl.types.A) w;
                    if (a2.s().getParameters().isEmpty() || a2.s().a() == null) {
                        wQ = a2;
                    } else {
                        List<Q> parameters3 = a2.s().getParameters();
                        kotlin.jvm.internal.h.f(parameters3, "getParameters(...)");
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(parameters3));
                        for (Q q10 : parameters3) {
                            N f12 = (N) kotlin.collections.s.F0(q10.getIndex(), abstractC2037w.p());
                            boolean z12 = set != null && set.contains(q10);
                            if (f12 == null || z12) {
                                f12 = new F(q10);
                            } else {
                                P pF3 = s10.f();
                                AbstractC2037w abstractC2037wB3 = f12.b();
                                kotlin.jvm.internal.h.f(abstractC2037wB3, "getType(...)");
                                if (pF3.d(abstractC2037wB3) == null) {
                                    f12 = new F(q10);
                                }
                            }
                            arrayList3.add(f12);
                        }
                        wQ = AbstractC2018c.q(a2, arrayList3, null, 2);
                    }
                }
                setBuilder.add(s10.g(AbstractC2018c.h(wQ, w), Variance.OUT_VARIANCE));
            } else if (interfaceC1966gA instanceof Q) {
                Set set2 = aVar.f38257f;
                if (set2 == null || !set2.contains(interfaceC1966gA)) {
                    List upperBounds = ((Q) interfaceC1966gA).getUpperBounds();
                    kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
                    setBuilder.addAll(o0(s10, upperBounds, aVar));
                } else {
                    setBuilder.add(Y(aVar));
                }
            }
        }
        return setBuilder.build();
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onProgress(float f10) {
        int iX = p078fc.b.X(f10);
        if (iX > 100) {
            iX = 99;
        }
        ((C0165e) this.f34331b).onProgress(f10);
        String str = String.format(Locale.getDefault(), "----插入%s进度---- %d", Arrays.copyOf(new Object[]{"壁纸", Integer.valueOf(iX)}, 2));
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", str);
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStart(String str) {
        String str2 = String.format(Locale.getDefault(), "----插入%s开始----\n路径: %s", Arrays.copyOf(new Object[]{"表盘壁纸", FatUtil.getFatFilePath(str)}, 2));
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("FatFileHelper", str2);
        ((C0165e) this.f34331b).onStart(str);
    }

    @Override // com.jieli.jl_fatfs.interfaces.OnFatFileProgressListener
    public void onStop(int i3) {
        C0165e c0165e = (C0165e) this.f34331b;
        String str = String.format(Locale.getDefault(), "----插入%s结束----\n结果：", Arrays.copyOf(new Object[]{"壁纸"}, 1));
        if (i3 == 0) {
            String log = str + "成功，路径：" + FatUtil.getFatFilePath((String) this.c);
            kotlin.jvm.internal.h.g(log, "log");
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log);
            c0165e.onSuccess();
            return;
        }
        if (i3 == 20) {
            String log2 = str.concat("失败， 空间不足");
            kotlin.jvm.internal.h.g(log2, "log");
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log2);
        } else if (i3 != 12545) {
            String log3 = str + "失败， " + i3 + " " + FatUtil.getFatFsErrorCodeMsg(i3);
            kotlin.jvm.internal.h.g(log3, "log");
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log3);
            c0165e.onError(i3);
        } else {
            String log4 = str.concat("失败， 设备繁忙，处于通话状态");
            kotlin.jvm.internal.h.g(log4, "log");
            boolean z13 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", log4);
            c0165e.onError(i3);
        }
        c0165e.onError(i3);
    }

    @Override // p182o4.e
    public int p() {
        switch (this.f34330a) {
            case 19:
                return ((ArrayList) this.c).size();
            default:
                return ((long[]) this.c).length;
        }
    }

    public C2163b p0() {
        Object objB0 = b0();
        org.joda.time.format.t tVar = (!(objB0 instanceof org.joda.time.format.t) || ((objB0 instanceof C2165d) && ((C2165d) objB0).f36801a == null)) ? null : (org.joda.time.format.t) objB0;
        org.joda.time.format.p pVar = e0(objB0) ? (org.joda.time.format.p) objB0 : null;
        if (tVar == null && pVar == null) {
            throw new UnsupportedOperationException("Both printing and parsing not supported");
        }
        return new C2163b(tVar, pVar);
    }

    @Override // p139ka.a
    public void q(boolean z10) {
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i(((p139ka.b) this.f34331b).f33787a, "onDataFinish: lastBufferFull" + z10);
        p163ma.b bVar = (p163ma.b) this.c;
        byte[] bArr = {(byte) OptionNumberRegistry.RESERVED_3};
        bVar.b().sendEmptyMessageDelayed(104, 3000L);
        bVar.f35927a.O(bArr);
    }

    public org.joda.time.format.p q0() {
        Object objB0 = b0();
        if (e0(objB0)) {
            return (org.joda.time.format.p) objB0;
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public int r0(com.google.zxing.g gVar, com.google.zxing.g gVar2) {
        int i3 = (int) gVar.f22156a;
        int i10 = (int) gVar.f22157b;
        int i11 = (int) gVar2.f22156a;
        p208q5.b bVar = (p208q5.b) this.f34331b;
        int iMin = Math.min(bVar.f37402b - 1, (int) gVar2.f22157b);
        int i12 = 0;
        boolean z10 = Math.abs(iMin - i10) > Math.abs(i11 - i3);
        if (z10) {
            i3 = i10;
            i10 = i3;
            i11 = iMin;
            iMin = i11;
        }
        int iAbs = Math.abs(i11 - i3);
        int iAbs2 = Math.abs(iMin - i10);
        int i13 = (-iAbs) / 2;
        int i14 = i10 < iMin ? 1 : -1;
        int i15 = i3 >= i11 ? -1 : 1;
        boolean zC = bVar.c(z10 ? i10 : i3, z10 ? i3 : i10);
        while (i3 != i11) {
            boolean zC2 = bVar.c(z10 ? i10 : i3, z10 ? i3 : i10);
            if (zC2 != zC) {
                i12++;
                zC = zC2;
            }
            i13 += iAbs2;
            if (i13 > 0) {
                if (i10 == iMin) {
                    return i12;
                }
                i10 += i14;
                i13 -= iAbs;
            }
            i3 += i15;
        }
        return i12;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.h
    public kotlin.reflect.jvm.internal.impl.serialization.deserialization.g s(kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.h.g(classId, "classId");
        p082g1.a aVar = (p082g1.a) this.f34331b;
        kotlin.reflect.jvm.internal.impl.load.kotlin.i iVar = (kotlin.reflect.jvm.internal.impl.load.kotlin.i) this.c;
        kotlin.jvm.internal.h.g(iVar.c().c, "<this>");
        p224rc.b bVarA = com.bumptech.glide.d.A(aVar, classId, Fc.f.f2078g);
        if (bVarA == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(bVarA.f37533a).equals(classId);
        return iVar.f(bVarA);
    }

    public D1.e s0(kotlin.reflect.jvm.internal.impl.name.h name, String str) {
        kotlin.jvm.internal.h.g(name, "name");
        String strB = name.b();
        kotlin.jvm.internal.h.f(strB, "asString(...)");
        return new D1.e(this, new kotlin.reflect.jvm.internal.impl.load.kotlin.u(strB.concat(str)));
    }

    public File t(Uri uri) {
        String strConcat;
        Ne.d.f3853a.e("copy file", new Object[0]);
        String type = ((Context) this.f34331b).getContentResolver().getType(uri);
        if (type != null && type.equalsIgnoreCase("application/zip")) {
            String string = uri.toString();
            kotlin.jvm.internal.h.f(string, "uri.toString()");
            strConcat = p000a.b.S(string).concat(".zip");
        } else if (type == null || !type.equalsIgnoreCase("application/octet-stream")) {
            strConcat = null;
        } else {
            String string2 = uri.toString();
            kotlin.jvm.internal.h.f(string2, "uri.toString()");
            strConcat = p000a.b.S(string2).concat(".bin");
        }
        return u(uri, strConcat);
    }

    public String toString() {
        switch (this.f34330a) {
            case 16:
                if (g0()) {
                    return "0";
                }
                StringBuilder sb2 = new StringBuilder(Z() * 8);
                for (int iZ = Z(); iZ >= 0; iZ--) {
                    int iX = X(iZ);
                    if (iX != 0) {
                        if (iX < 0) {
                            if (iZ == Z()) {
                                sb2.append("-");
                            } else {
                                sb2.append(" - ");
                            }
                            iX = -iX;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (iZ == 0 || iX != 1) {
                            p232s5.a aVar = (p232s5.a) this.f34331b;
                            if (iX == 0) {
                                aVar.getClass();
                                throw new IllegalArgumentException();
                            }
                            int i3 = aVar.f37600b[iX];
                            if (i3 == 0) {
                                sb2.append('1');
                            } else if (i3 == 1) {
                                sb2.append('a');
                            } else {
                                sb2.append("a^");
                                sb2.append(i3);
                            }
                        }
                        if (iZ != 0) {
                            if (iZ == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(iZ);
                            }
                        }
                    }
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public File u(Uri uri, String str) throws IOException {
        File file = (File) this.c;
        if (str == null || str.length() == 0) {
            throw p021b8.c.b(FcDfuException.Companion, 5, null, 6);
        }
        if (file == null) {
            throw p021b8.c.a(FcDfuException.Companion, 3);
        }
        if (!file.exists() && !file.mkdirs()) {
            throw p021b8.c.b(FcDfuException.Companion, 1, null, 6);
        }
        if (!p000a.b.I(file)) {
            throw p021b8.c.a(FcDfuException.Companion, 4);
        }
        File file2 = new File(file, str);
        if (file2.exists()) {
            file2.delete();
        }
        InputStream inputStreamOpenInputStream = ((Context) this.f34331b).getContentResolver().openInputStream(uri);
        try {
            if (inputStreamOpenInputStream == null) {
                throw p021b8.c.b(FcDfuException.Companion, 4, null, 6);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i3 = inputStreamOpenInputStream.read(bArr);
                    if (i3 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                        return file2;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        R5.a.k(inputStreamOpenInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    R5.a.k(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public z x(z zVar) {
        p232s5.a aVar = (p232s5.a) this.f34331b;
        if (!aVar.equals((p232s5.a) zVar.f34331b)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (g0()) {
            return zVar;
        }
        if (zVar.g0()) {
            return this;
        }
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) zVar.c;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i3 = length; i3 < iArr.length; i3++) {
            iArr3[i3] = iArr2[i3 - length] ^ iArr[i3];
        }
        return new z(aVar, iArr3);
    }

    public void y(String str, C1922q c1922q) {
        InterfaceC1912g interfaceC1912gW0 = ((p000a.a) this.f34331b).w0(str, c1922q);
        Vector vector = (Vector) this.c;
        p308zd.b bVar = new p308zd.b();
        C1913h c1913h = new C1913h(2);
        c1913h.a(c1922q);
        c1913h.a(interfaceC1912gW0);
        b0 b0Var = new b0(c1913h, 0);
        b0Var.f33656d = -1;
        c0 c0Var = new c0(b0Var);
        c0Var.f33660e = -1;
        bVar.f39642a = c0Var;
        vector.addElement(bVar);
    }

    public void z(C2163b c2163b) {
        if (c2163b == null) {
            throw new IllegalArgumentException("No formatter supplied");
        }
        C(c2163b.f36795a, c2163b.f36796b);
    }

    public /* synthetic */ z(int i3, boolean z10) {
        this.f34330a = i3;
    }

    public z(Application application, p034c8.e eVar, SharedPreferences sharedPreferences, p078fc.b bVar) {
        this.f34330a = 18;
        kotlin.jvm.internal.h.g(application, "application");
        this.f34331b = eVar;
        this.c = sharedPreferences;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        reentrantReadWriteLock.readLock();
        reentrantReadWriteLock.writeLock();
        new AtomicReference(io.reactivex.rxjava3.subjects.c.f33122g);
        new AtomicReference(-1);
        new AtomicReference();
        eVar.c.n(new com.ugreen.unisdk.h6magic.utlis.f(this, 22), io.reactivex.rxjava3.internal.functions.c.f32734e, io.reactivex.rxjava3.internal.functions.c.c);
    }

    public z(Context context, File file) {
        this.f34330a = 13;
        kotlin.jvm.internal.h.g(context, "context");
        this.f34331b = context;
        this.c = file;
    }

    public z(p272wb.d transformer, RectF plotWithTickLabelsBounds, List fieldLabels, p283xb.c style) {
        this.f34330a = 27;
        kotlin.jvm.internal.h.g(transformer, "transformer");
        kotlin.jvm.internal.h.g(plotWithTickLabelsBounds, "plotWithTickLabelsBounds");
        kotlin.jvm.internal.h.g(fieldLabels, "fieldLabels");
        kotlin.jvm.internal.h.g(style, "style");
        this.f34331b = fieldLabels;
        this.c = style;
        new Rect();
        new Paint.FontMetrics();
    }

    public z(p273wc.e eVar) {
        this.f34330a = 5;
        kotlin.reflect.jvm.internal.impl.storage.k kVar = new kotlin.reflect.jvm.internal.impl.storage.k("Type parameter upper bound erasure results");
        this.f34331b = kotlin.d.b(new Hc.d(this, 19));
        this.c = kVar.c(new Gc.o(this, 17));
    }

    public z(Object obj) {
        this.f34330a = 3;
        this.f34331b = obj;
        this.c = Thread.currentThread();
    }

    public z(p208q5.b bVar) {
        this.f34330a = 20;
        this.f34331b = bVar;
        this.c = new N3.z(bVar);
    }

    public z(p232s5.a aVar, int[] iArr) {
        this.f34330a = 16;
        if (iArr.length != 0) {
            this.f34331b = aVar;
            int length = iArr.length;
            int i3 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i3 < length && iArr[i3] == 0) {
                    i3++;
                }
                if (i3 == length) {
                    this.c = new int[]{0};
                    return;
                }
                int i10 = length - i3;
                int[] iArr2 = new int[i10];
                this.c = iArr2;
                System.arraycopy(iArr, i3, iArr2, 0, i10);
                return;
            }
            this.c = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public z(int i3, p191p1.j jVar) {
        this.f34330a = 12;
        this.f34331b = jVar;
        this.c = new p191p1.g(i3, this);
    }

    public z(int i3) {
        this.f34330a = i3;
        int i10 = 0;
        switch (i3) {
            case 8:
                this.f34331b = new Object();
                this.c = new AtomicBoolean(false);
                break;
            case 10:
                this.c = new ArrayList();
                break;
            case 17:
                this.f34331b = new byte[]{48, 49, Mmi.AU_MMI_AV_PLAY_PAUSE, Mmi.AU_MMI_AV_STOP, Mmi.AU_MMAU_MMI_AV_FWD, Mmi.AU_MMI_AV_BWD, Mmi.AU_MMI_AV_FASTFORWARD, Mmi.AU_MMI_AV_REWIND, Mmi.AU_MMI_AV_EQ_MODE_UP, Mmi.AU_MMI_AV_EQ_MODE_DOWN, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_NFC_DETECT, Mmi.AU_MMI_AUDIO_EFFECT_NEXT, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE};
                byte[] bArr = new byte[128];
                this.c = bArr;
                for (int i11 = 0; i11 < bArr.length; i11++) {
                    bArr[i11] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.f34331b;
                    if (i10 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                    } else {
                        bArr[bArr2[i10]] = (byte) i10;
                        i10++;
                    }
                    break;
                }
                break;
            default:
                this.f34331b = new ConcurrentHashMap();
                this.c = new AtomicInteger(0);
                break;
        }
    }

    public z(kotlin.reflect.jvm.internal.impl.load.kotlin.g gVar, HashMap map, HashMap map2) {
        this.f34330a = 1;
        this.f34331b = gVar;
        this.c = map;
    }

    public z(Map map) {
        this.f34330a = 0;
        this.f34331b = map;
        this.c = new kotlin.reflect.jvm.internal.impl.storage.k("Java nullability annotation states").d(new Gc.o(this, 5));
    }

    public z(EditText editText) {
        this.f34330a = 26;
        this.f34331b = editText;
        p275x0.i iVar = new p275x0.i(editText);
        this.c = iVar;
        editText.addTextChangedListener(iVar);
        if (p275x0.a.f38345b == null) {
            synchronized (p275x0.a.f38344a) {
                try {
                    if (p275x0.a.f38345b == null) {
                        p275x0.a aVar = new p275x0.a();
                        try {
                            p275x0.a.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, p275x0.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        p275x0.a.f38345b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        editText.setEditableFactory(p275x0.a.f38345b);
    }

    public z(com.ugreen.unisdk.h6magic.utlis.g gVar, String className) {
        this.f34330a = 28;
        kotlin.jvm.internal.h.g(className, "className");
        this.c = gVar;
        this.f34331b = className;
    }

    public z(CardView cardView) {
        this.f34330a = 15;
        this.c = cardView;
    }
}
