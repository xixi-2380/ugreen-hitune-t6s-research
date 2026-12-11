package com.tencent.bugly.proguard;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1418l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f26731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f26732b;

    public C1418l(int i3) {
        this.f26732b = "GBK";
        this.f26731a = ByteBuffer.allocate(i3);
    }

    private void a(int i3) {
        if (this.f26731a.remaining() < i3) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.f26731a.capacity() + i3) * 2);
            byteBufferAllocate.put(this.f26731a.array(), 0, this.f26731a.position());
            this.f26731a = byteBufferAllocate;
        }
    }

    private void b(byte b10, int i3) {
        if (i3 < 15) {
            this.f26731a.put((byte) (b10 | (i3 << 4)));
        } else {
            if (i3 >= 256) {
                throw new C1416j("tag is too large: ".concat(String.valueOf(i3)));
            }
            this.f26731a.put((byte) (b10 | Mmi.AU_MMI_START_ROLESWAP));
            this.f26731a.put((byte) i3);
        }
    }

    public C1418l() {
        this(128);
    }

    public final void a(boolean z10, int i3) {
        a(z10 ? (byte) 1 : (byte) 0, i3);
    }

    public final void a(byte b10, int i3) {
        a(3);
        if (b10 == 0) {
            b((byte) 12, i3);
        } else {
            b((byte) 0, i3);
            this.f26731a.put(b10);
        }
    }

    public final void a(short s10, int i3) {
        a(4);
        if (s10 >= -128 && s10 <= 127) {
            a((byte) s10, i3);
        } else {
            b((byte) 1, i3);
            this.f26731a.putShort(s10);
        }
    }

    public final void a(int i3, int i10) {
        a(6);
        if (i3 >= -32768 && i3 <= 32767) {
            a((short) i3, i10);
        } else {
            b((byte) 2, i10);
            this.f26731a.putInt(i3);
        }
    }

    public final void a(long j, int i3) {
        a(10);
        if (j >= -2147483648L && j <= 2147483647L) {
            a((int) j, i3);
        } else {
            b((byte) 3, i3);
            this.f26731a.putLong(j);
        }
    }

    private void a(float f10, int i3) {
        a(6);
        b((byte) 4, i3);
        this.f26731a.putFloat(f10);
    }

    private void a(double d10, int i3) {
        a(10);
        b((byte) 5, i3);
        this.f26731a.putDouble(d10);
    }

    public final void a(String str, int i3) {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.f26732b);
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        a(bytes.length + 10);
        if (bytes.length > 255) {
            b((byte) 7, i3);
            this.f26731a.putInt(bytes.length);
            this.f26731a.put(bytes);
        } else {
            b((byte) 6, i3);
            this.f26731a.put((byte) bytes.length);
            this.f26731a.put(bytes);
        }
    }

    public final <K, V> void a(Map<K, V> map, int i3) {
        a(8);
        b((byte) 8, i3);
        a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                a(entry.getKey(), 0);
                a(entry.getValue(), 1);
            }
        }
    }

    private void a(boolean[] zArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(zArr.length, 0);
        for (boolean z10 : zArr) {
            a(z10, 0);
        }
    }

    public final void a(byte[] bArr, int i3) {
        a(bArr.length + 8);
        b((byte) 13, i3);
        b((byte) 0, 0);
        a(bArr.length, 0);
        this.f26731a.put(bArr);
    }

    private void a(short[] sArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(sArr.length, 0);
        for (short s10 : sArr) {
            a(s10, 0);
        }
    }

    private void a(int[] iArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(iArr.length, 0);
        for (int i10 : iArr) {
            a(i10, 0);
        }
    }

    private void a(long[] jArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(jArr.length, 0);
        for (long j : jArr) {
            a(j, 0);
        }
    }

    private void a(float[] fArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(fArr.length, 0);
        for (float f10 : fArr) {
            a(f10, 0);
        }
    }

    private void a(double[] dArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(dArr.length, 0);
        for (double d10 : dArr) {
            a(d10, 0);
        }
    }

    private void a(Object[] objArr, int i3) {
        a(8);
        b((byte) 9, i3);
        a(objArr.length, 0);
        for (Object obj : objArr) {
            a(obj, 0);
        }
    }

    public final <T> void a(Collection<T> collection, int i3) {
        a(8);
        b((byte) 9, i3);
        a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next(), 0);
            }
        }
    }

    public final void a(AbstractC1419m abstractC1419m, int i3) {
        a(2);
        b((byte) 10, i3);
        abstractC1419m.a(this);
        a(2);
        b((byte) 11, 0);
    }

    public final void a(Object obj, int i3) {
        if (obj instanceof Byte) {
            a(((Byte) obj).byteValue(), i3);
            return;
        }
        if (obj instanceof Boolean) {
            a(((Boolean) obj).booleanValue(), i3);
            return;
        }
        if (obj instanceof Short) {
            a(((Short) obj).shortValue(), i3);
            return;
        }
        if (obj instanceof Integer) {
            a(((Integer) obj).intValue(), i3);
            return;
        }
        if (obj instanceof Long) {
            a(((Long) obj).longValue(), i3);
            return;
        }
        if (obj instanceof Float) {
            a(((Float) obj).floatValue(), i3);
            return;
        }
        if (obj instanceof Double) {
            a(((Double) obj).doubleValue(), i3);
            return;
        }
        if (obj instanceof String) {
            a((String) obj, i3);
            return;
        }
        if (obj instanceof Map) {
            a((Map) obj, i3);
            return;
        }
        if (obj instanceof List) {
            a((Collection) obj, i3);
            return;
        }
        if (obj instanceof AbstractC1419m) {
            a((AbstractC1419m) obj, i3);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj, i3);
            return;
        }
        if (obj instanceof boolean[]) {
            a((boolean[]) obj, i3);
            return;
        }
        if (obj instanceof short[]) {
            a((short[]) obj, i3);
            return;
        }
        if (obj instanceof int[]) {
            a((int[]) obj, i3);
            return;
        }
        if (obj instanceof long[]) {
            a((long[]) obj, i3);
            return;
        }
        if (obj instanceof float[]) {
            a((float[]) obj, i3);
            return;
        }
        if (obj instanceof double[]) {
            a((double[]) obj, i3);
            return;
        }
        if (obj.getClass().isArray()) {
            a((Object[]) obj, i3);
        } else if (obj instanceof Collection) {
            a((Collection) obj, i3);
        } else {
            throw new C1416j("write object error: unsupport type. " + obj.getClass());
        }
    }

    public final int a(String str) {
        this.f26732b = str;
        return 0;
    }
}
