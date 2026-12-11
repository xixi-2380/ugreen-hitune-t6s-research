package com.tencent.bugly.proguard;

import com.realsil.sdk.bbpro.params.Mmi;
import com.yalantis.ucrop.view.CropImageView;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1417k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f26727a = "GBK";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f26728b;

    /* JADX INFO: renamed from: com.tencent.bugly.proguard.k$a */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte f26729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26730b;
    }

    public C1417k() {
    }

    private boolean b(int i3) {
        int i10;
        try {
            a aVar = new a();
            while (true) {
                int iA = a(aVar, this.f26728b.duplicate());
                i10 = aVar.f26730b;
                if (i3 <= i10 || aVar.f26729a == 11) {
                    break;
                    break;
                }
                a(iA);
                a(aVar.f26729a);
            }
            return i3 == i10;
        } catch (C1414h | BufferUnderflowException unused) {
        }
    }

    private boolean[] d(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        boolean[] zArr = new boolean[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            zArr[i10] = a(0, true);
        }
        return zArr;
    }

    private short[] e(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        short[] sArr = new short[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            sArr[i10] = a(sArr[0], 0, true);
        }
        return sArr;
    }

    private int[] f(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        int[] iArr = new int[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            iArr[i10] = a(iArr[0], 0, true);
        }
        return iArr;
    }

    private long[] g(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        long[] jArr = new long[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            jArr[i10] = a(jArr[0], 0, true);
        }
        return jArr;
    }

    private float[] h(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        float[] fArr = new float[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            fArr[i10] = a(fArr[0], 0, true);
        }
        return fArr;
    }

    private double[] i(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a != 9) {
            throw new C1414h("type mismatch.");
        }
        int iA = a(0, 0, true);
        if (iA < 0) {
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        double[] dArr = new double[iA];
        for (int i10 = 0; i10 < iA; i10++) {
            dArr[i10] = a(dArr[0], 0, true);
        }
        return dArr;
    }

    public final void a(byte[] bArr) {
        ByteBuffer byteBuffer = this.f26728b;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.f26728b = ByteBuffer.wrap(bArr);
    }

    public final byte[] c(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 9) {
            int iA = a(0, 0, true);
            if (iA < 0) {
                throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
            }
            byte[] bArr = new byte[iA];
            for (int i10 = 0; i10 < iA; i10++) {
                bArr[i10] = a(bArr[0], 0, true);
            }
            return bArr;
        }
        if (b10 != 13) {
            throw new C1414h("type mismatch.");
        }
        a aVar2 = new a();
        a(aVar2);
        if (aVar2.f26729a != 0) {
            StringBuilder sbP = D0.c.p(i3, "type mismatch, tag: ", ", type: ");
            sbP.append((int) aVar.f26729a);
            sbP.append(", ");
            sbP.append((int) aVar2.f26729a);
            throw new C1414h(sbP.toString());
        }
        int iA2 = a(0, 0, true);
        if (iA2 >= 0) {
            byte[] bArr2 = new byte[iA2];
            this.f26728b.get(bArr2);
            return bArr2;
        }
        StringBuilder sbP2 = D0.c.p(i3, "invalid size, tag: ", ", type: ");
        sbP2.append((int) aVar.f26729a);
        sbP2.append(", ");
        throw new C1414h(androidx.compose.foundation.text.o.h(aVar2.f26729a, iA2, ", size: ", sbP2));
    }

    public C1417k(byte[] bArr) {
        this.f26728b = ByteBuffer.wrap(bArr);
    }

    private static int a(a aVar, ByteBuffer byteBuffer) {
        byte b10 = byteBuffer.get();
        aVar.f26729a = (byte) (b10 & 15);
        int i3 = (b10 & Mmi.AU_MMI_START_ROLESWAP) >> 4;
        aVar.f26730b = i3;
        if (i3 != 15) {
            return 1;
        }
        aVar.f26730b = byteBuffer.get();
        return 2;
    }

    public C1417k(byte[] bArr, byte b10) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.f26728b = byteBufferWrap;
        byteBufferWrap.position(4);
    }

    private void b() {
        a aVar = new a();
        a(aVar);
        a(aVar.f26729a);
    }

    private void a(a aVar) {
        a(aVar, this.f26728b);
    }

    private void a(int i3) {
        ByteBuffer byteBuffer = this.f26728b;
        byteBuffer.position(byteBuffer.position() + i3);
    }

    public final String b(int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 6) {
            int i10 = this.f26728b.get();
            if (i10 < 0) {
                i10 += 256;
            }
            byte[] bArr = new byte[i10];
            this.f26728b.get(bArr);
            try {
                return new String(bArr, this.f26727a);
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        if (b10 == 7) {
            int i11 = this.f26728b.getInt();
            if (i11 <= 104857600 && i11 >= 0) {
                byte[] bArr2 = new byte[i11];
                this.f26728b.get(bArr2);
                try {
                    return new String(bArr2, this.f26727a);
                } catch (UnsupportedEncodingException unused2) {
                    return new String(bArr2);
                }
            }
            throw new C1414h("String too long: ".concat(String.valueOf(i11)));
        }
        throw new C1414h("type mismatch.");
    }

    private void a() {
        a aVar = new a();
        do {
            a(aVar);
            a(aVar.f26729a);
        } while (aVar.f26729a != 11);
    }

    private void a(byte b10) {
        int i3 = 0;
        switch (b10) {
            case 0:
                a(1);
                return;
            case 1:
                a(2);
                return;
            case 2:
                a(4);
                return;
            case 3:
                a(8);
                return;
            case 4:
                a(4);
                return;
            case 5:
                a(8);
                return;
            case 6:
                int i10 = this.f26728b.get();
                if (i10 < 0) {
                    i10 += 256;
                }
                a(i10);
                return;
            case 7:
                a(this.f26728b.getInt());
                return;
            case 8:
                int iA = a(0, 0, true);
                while (i3 < iA * 2) {
                    b();
                    i3++;
                }
                return;
            case 9:
                int iA2 = a(0, 0, true);
                while (i3 < iA2) {
                    b();
                    i3++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                a aVar = new a();
                a(aVar);
                if (aVar.f26729a == 0) {
                    a(a(0, 0, true));
                    return;
                } else {
                    StringBuilder sbP = D0.c.p(b10, "skipField with invalid type, type value: ", ", ");
                    sbP.append((int) aVar.f26729a);
                    throw new C1414h(sbP.toString());
                }
            default:
                throw new C1414h("invalid type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t3, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        a aVar = new a();
        a(aVar);
        if (aVar.f26729a == 9) {
            int iA = a(0, 0, true);
            if (iA >= 0) {
                T[] tArr = (T[]) ((Object[]) Array.newInstance(t3.getClass(), iA));
                for (int i10 = 0; i10 < iA; i10++) {
                    tArr[i10] = a((Object) t3, 0, true);
                }
                return tArr;
            }
            throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
        }
        throw new C1414h("type mismatch.");
    }

    public final boolean a(int i3, boolean z10) {
        return a((byte) 0, i3, z10) != 0;
    }

    public final byte a(byte b10, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return b10;
        }
        a aVar = new a();
        a(aVar);
        byte b11 = aVar.f26729a;
        if (b11 == 0) {
            return this.f26728b.get();
        }
        if (b11 == 12) {
            return (byte) 0;
        }
        throw new C1414h("type mismatch.");
    }

    public final short a(short s10, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return s10;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 0) {
            return this.f26728b.get();
        }
        if (b10 == 1) {
            return this.f26728b.getShort();
        }
        if (b10 == 12) {
            return (short) 0;
        }
        throw new C1414h("type mismatch.");
    }

    public final int a(int i3, int i10, boolean z10) {
        if (!b(i10)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return i3;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 0) {
            return this.f26728b.get();
        }
        if (b10 == 1) {
            return this.f26728b.getShort();
        }
        if (b10 == 2) {
            return this.f26728b.getInt();
        }
        if (b10 == 12) {
            return 0;
        }
        throw new C1414h("type mismatch.");
    }

    public final long a(long j, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return j;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 0) {
            return this.f26728b.get();
        }
        if (b10 == 1) {
            return this.f26728b.getShort();
        }
        if (b10 == 2) {
            return this.f26728b.getInt();
        }
        if (b10 == 3) {
            return this.f26728b.getLong();
        }
        if (b10 == 12) {
            return 0L;
        }
        throw new C1414h("type mismatch.");
    }

    private float a(float f10, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return f10;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 4) {
            return this.f26728b.getFloat();
        }
        if (b10 == 12) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        throw new C1414h("type mismatch.");
    }

    private double a(double d10, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return d10;
        }
        a aVar = new a();
        a(aVar);
        byte b10 = aVar.f26729a;
        if (b10 == 4) {
            return this.f26728b.getFloat();
        }
        if (b10 == 5) {
            return this.f26728b.getDouble();
        }
        if (b10 == 12) {
            return 0.0d;
        }
        throw new C1414h("type mismatch.");
    }

    public final <K, V> HashMap<K, V> a(Map<K, V> map, int i3, boolean z10) {
        return (HashMap) a(new HashMap(), map, i3, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i3, boolean z10) {
        if (map2 != null && !map2.isEmpty()) {
            Map.Entry<K, V> next = map2.entrySet().iterator().next();
            K key = next.getKey();
            V value = next.getValue();
            if (b(i3)) {
                a aVar = new a();
                a(aVar);
                if (aVar.f26729a == 8) {
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new C1414h("size invalid: ".concat(String.valueOf(iA)));
                    }
                    for (int i10 = 0; i10 < iA; i10++) {
                        map.put(a(key, 0, true), a(value, 1, true));
                    }
                } else {
                    throw new C1414h("type mismatch.");
                }
            } else if (z10) {
                throw new C1414h("require field not exist.");
            }
            return map;
        }
        return new HashMap();
    }

    private <T> T[] a(T[] tArr, int i3, boolean z10) {
        if (tArr != null && tArr.length != 0) {
            return (T[]) b(tArr[0], i3, z10);
        }
        throw new C1414h("unable to get type of key and value.");
    }

    private <T> List<T> a(List<T> list, int i3, boolean z10) {
        if (list != null && !list.isEmpty()) {
            Object[] objArrB = b(list.get(0), i3, z10);
            if (objArrB == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : objArrB) {
                arrayList.add(obj);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final AbstractC1419m a(AbstractC1419m abstractC1419m, int i3, boolean z10) {
        if (!b(i3)) {
            if (z10) {
                throw new C1414h("require field not exist.");
            }
            return null;
        }
        try {
            AbstractC1419m abstractC1419m2 = (AbstractC1419m) abstractC1419m.getClass().newInstance();
            a aVar = new a();
            a(aVar);
            if (aVar.f26729a == 10) {
                abstractC1419m2.a(this);
                a();
                return abstractC1419m2;
            }
            throw new C1414h("type mismatch.");
        } catch (Exception e10) {
            throw new C1414h(e10.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> Object a(T t3, int i3, boolean z10) {
        if (t3 instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i3, z10));
        }
        if (t3 instanceof Boolean) {
            return Boolean.valueOf(a(i3, z10));
        }
        if (t3 instanceof Short) {
            return Short.valueOf(a((short) 0, i3, z10));
        }
        if (t3 instanceof Integer) {
            return Integer.valueOf(a(0, i3, z10));
        }
        if (t3 instanceof Long) {
            return Long.valueOf(a(0L, i3, z10));
        }
        if (t3 instanceof Float) {
            return Float.valueOf(a(CropImageView.DEFAULT_ASPECT_RATIO, i3, z10));
        }
        if (t3 instanceof Double) {
            return Double.valueOf(a(0.0d, i3, z10));
        }
        if (t3 instanceof String) {
            return String.valueOf(b(i3, z10));
        }
        if (t3 instanceof Map) {
            return a((Map) t3, i3, z10);
        }
        if (t3 instanceof List) {
            return a((List) t3, i3, z10);
        }
        if (t3 instanceof AbstractC1419m) {
            return a((AbstractC1419m) t3, i3, z10);
        }
        if (t3.getClass().isArray()) {
            if (!(t3 instanceof byte[]) && !(t3 instanceof Byte[])) {
                if (t3 instanceof boolean[]) {
                    return d(i3, z10);
                }
                if (t3 instanceof short[]) {
                    return e(i3, z10);
                }
                if (t3 instanceof int[]) {
                    return f(i3, z10);
                }
                if (t3 instanceof long[]) {
                    return g(i3, z10);
                }
                if (t3 instanceof float[]) {
                    return h(i3, z10);
                }
                if (t3 instanceof double[]) {
                    return i(i3, z10);
                }
                return a((Object[]) t3, i3, z10);
            }
            return c(i3, z10);
        }
        throw new C1414h("read object error: unsupport type.");
    }

    public final int a(String str) {
        this.f26727a = str;
        return 0;
    }
}
