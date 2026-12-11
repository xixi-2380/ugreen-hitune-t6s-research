package com.tencent.bugly.proguard;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1415i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f26725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26726b;

    public C1415i(StringBuilder sb2, int i3) {
        this.f26725a = sb2;
        this.f26726b = i3;
    }

    private void a(String str) {
        for (int i3 = 0; i3 < this.f26726b; i3++) {
            this.f26725a.append('\t');
        }
        if (str != null) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(str);
            sb2.append(": ");
        }
    }

    public final C1415i a(boolean z10, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(z10 ? 'T' : 'F');
        sb2.append('\n');
        return this;
    }

    public final C1415i a(byte b10, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append((int) b10);
        sb2.append('\n');
        return this;
    }

    private C1415i a(char c, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(c);
        sb2.append('\n');
        return this;
    }

    public final C1415i a(short s10, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append((int) s10);
        sb2.append('\n');
        return this;
    }

    public final C1415i a(int i3, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(i3);
        sb2.append('\n');
        return this;
    }

    public final C1415i a(long j, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(j);
        sb2.append('\n');
        return this;
    }

    private C1415i a(float f10, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(f10);
        sb2.append('\n');
        return this;
    }

    private C1415i a(double d10, String str) {
        a(str);
        StringBuilder sb2 = this.f26725a;
        sb2.append(d10);
        sb2.append('\n');
        return this;
    }

    public final C1415i a(String str, String str2) {
        a(str2);
        if (str == null) {
            this.f26725a.append("null\n");
            return this;
        }
        StringBuilder sb2 = this.f26725a;
        sb2.append(str);
        sb2.append('\n');
        return this;
    }

    public final C1415i a(byte[] bArr, String str) {
        a(str);
        if (bArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (bArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(bArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(bArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (byte b10 : bArr) {
            c1415i.a(b10, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private C1415i a(short[] sArr, String str) {
        a(str);
        if (sArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (sArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(sArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(sArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (short s10 : sArr) {
            c1415i.a(s10, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private C1415i a(int[] iArr, String str) {
        a(str);
        if (iArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (iArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(iArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(iArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (int i3 : iArr) {
            c1415i.a(i3, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private C1415i a(long[] jArr, String str) {
        a(str);
        if (jArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (jArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(jArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(jArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (long j : jArr) {
            c1415i.a(j, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private C1415i a(float[] fArr, String str) {
        a(str);
        if (fArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (fArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(fArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(fArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (float f10 : fArr) {
            c1415i.a(f10, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    private C1415i a(double[] dArr, String str) {
        a(str);
        if (dArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (dArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(dArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(dArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (double d10 : dArr) {
            c1415i.a(d10, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    public final <K, V> C1415i a(Map<K, V> map, String str) {
        a(str);
        if (map == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (map.isEmpty()) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(map.size());
            sb2.append(", {}\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(map.size());
        sb3.append(", {\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        C1415i c1415i2 = new C1415i(this.f26725a, this.f26726b + 2);
        for (Map.Entry<K, V> entry : map.entrySet()) {
            c1415i.a('(', (String) null);
            c1415i2.a(entry.getKey(), (String) null);
            c1415i2.a(entry.getValue(), (String) null);
            c1415i.a(')', (String) null);
        }
        a('}', (String) null);
        return this;
    }

    private <T> C1415i a(T[] tArr, String str) {
        a(str);
        if (tArr == null) {
            this.f26725a.append("null\n");
            return this;
        }
        if (tArr.length == 0) {
            StringBuilder sb2 = this.f26725a;
            sb2.append(tArr.length);
            sb2.append(", []\n");
            return this;
        }
        StringBuilder sb3 = this.f26725a;
        sb3.append(tArr.length);
        sb3.append(", [\n");
        C1415i c1415i = new C1415i(this.f26725a, this.f26726b + 1);
        for (T t3 : tArr) {
            c1415i.a(t3, (String) null);
        }
        a(']', (String) null);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> C1415i a(Collection<T> collection, String str) {
        if (collection == null) {
            a(str);
            this.f26725a.append("null\t");
            return this;
        }
        return a(collection.toArray(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> C1415i a(T t3, String str) {
        if (t3 == 0) {
            this.f26725a.append("null\n");
            return this;
        }
        if (t3 instanceof Byte) {
            a(((Byte) t3).byteValue(), str);
            return this;
        }
        if (t3 instanceof Boolean) {
            a(((Boolean) t3).booleanValue(), str);
            return this;
        }
        if (t3 instanceof Short) {
            a(((Short) t3).shortValue(), str);
            return this;
        }
        if (t3 instanceof Integer) {
            a(((Integer) t3).intValue(), str);
            return this;
        }
        if (t3 instanceof Long) {
            a(((Long) t3).longValue(), str);
            return this;
        }
        if (t3 instanceof Float) {
            a(((Float) t3).floatValue(), str);
            return this;
        }
        if (t3 instanceof Double) {
            a(((Double) t3).doubleValue(), str);
            return this;
        }
        if (t3 instanceof String) {
            a((String) t3, str);
            return this;
        }
        if (t3 instanceof Map) {
            a((Map) t3, str);
            return this;
        }
        if (t3 instanceof List) {
            a((Collection) t3, str);
            return this;
        }
        if (t3 instanceof AbstractC1419m) {
            a((AbstractC1419m) t3, str);
            return this;
        }
        if (t3 instanceof byte[]) {
            a((byte[]) t3, str);
            return this;
        }
        if (t3 instanceof boolean[]) {
            a((boolean[]) t3, str);
            return this;
        }
        if (t3 instanceof short[]) {
            a((short[]) t3, str);
            return this;
        }
        if (t3 instanceof int[]) {
            a((int[]) t3, str);
            return this;
        }
        if (t3 instanceof long[]) {
            a((long[]) t3, str);
            return this;
        }
        if (t3 instanceof float[]) {
            a((float[]) t3, str);
            return this;
        }
        if (t3 instanceof double[]) {
            a((double[]) t3, str);
            return this;
        }
        if (t3.getClass().isArray()) {
            a((Object[]) t3, str);
            return this;
        }
        throw new C1416j("write object error: unsupport type.");
    }

    public final C1415i a(AbstractC1419m abstractC1419m, String str) {
        a('{', str);
        if (abstractC1419m == null) {
            StringBuilder sb2 = this.f26725a;
            sb2.append('\t');
            sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
        } else {
            abstractC1419m.a(this.f26725a, this.f26726b + 1);
        }
        a('}', (String) null);
        return this;
    }
}
