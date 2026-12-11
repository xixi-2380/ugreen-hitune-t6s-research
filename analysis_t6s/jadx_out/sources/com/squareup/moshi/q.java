package com.squareup.moshi;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends r {
    public static final String[] k = new String[128];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Buffer f26007i;
    public String j;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            k[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public q(Buffer buffer) {
        int[] iArr = new int[32];
        this.f26009b = iArr;
        this.c = new String[32];
        this.f26010d = new int[32];
        this.f26014h = -1;
        this.f26007i = buffer;
        this.f26008a = 1;
        iArr[0] = 6;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void F(Buffer buffer, String str) {
        String str2;
        buffer.writeByte(34);
        int length = str.length();
        int i3 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                str2 = k[cCharAt];
                if (str2 != null) {
                    if (i3 < i10) {
                        buffer.writeUtf8(str, i3, i10);
                    }
                    buffer.writeUtf8(str2);
                    i3 = i10 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i3 < i10) {
                    buffer.writeUtf8(str, i3, i10);
                }
                buffer.writeUtf8(str2);
                i3 = i10 + 1;
            }
        }
        if (i3 < length) {
            buffer.writeUtf8(str, i3, length);
        }
        buffer.writeByte(34);
    }

    public final void B(int i3, int i10, char c) throws IOException {
        int iN = n();
        if (iN != i10 && iN != i3) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.j != null) {
            throw new IllegalStateException("Dangling name: " + this.j);
        }
        int i11 = this.f26008a;
        int i12 = ~this.f26014h;
        if (i11 == i12) {
            this.f26014h = i12;
            return;
        }
        int i13 = i11 - 1;
        this.f26008a = i13;
        this.c[i13] = null;
        int[] iArr = this.f26010d;
        int i14 = i11 - 2;
        iArr[i14] = iArr[i14] + 1;
        this.f26007i.writeByte((int) c);
    }

    public final void C(int i3, int i10, char c) throws IOException {
        int i11;
        int i12 = this.f26008a;
        int i13 = this.f26014h;
        if (i12 == i13 && ((i11 = this.f26009b[i12 - 1]) == i3 || i11 == i10)) {
            this.f26014h = ~i13;
            return;
        }
        w();
        int i14 = this.f26008a;
        int[] iArr = this.f26009b;
        if (i14 == iArr.length) {
            if (i14 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath() + ": circular reference?");
            }
            this.f26009b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f26010d;
            this.f26010d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f26009b;
        int i15 = this.f26008a;
        this.f26008a = i15 + 1;
        iArr3[i15] = i3;
        this.f26010d[i15] = 0;
        this.f26007i.writeByte((int) c);
    }

    public final void J() throws IOException {
        if (this.j != null) {
            int iN = n();
            Buffer buffer = this.f26007i;
            if (iN == 5) {
                buffer.writeByte(44);
            } else if (iN != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            this.f26009b[this.f26008a - 1] = 4;
            F(buffer, this.j);
            this.j = null;
        }
    }

    @Override // com.squareup.moshi.r
    public final q a() throws IOException {
        if (this.f26013g) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + getPath());
        }
        J();
        C(1, 2, '[');
        return this;
    }

    @Override // com.squareup.moshi.r
    public final q c() throws IOException {
        if (this.f26013g) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + getPath());
        }
        J();
        C(3, 5, '{');
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f26007i.close();
        int i3 = this.f26008a;
        if (i3 > 1 || (i3 == 1 && this.f26009b[i3 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f26008a = 0;
    }

    @Override // com.squareup.moshi.r
    public final q d() throws IOException {
        this.f26013g = false;
        B(3, 5, '}');
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f26008a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f26007i.flush();
    }

    @Override // com.squareup.moshi.r
    public final q l(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f26008a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int iN = n();
        if ((iN != 3 && iN != 5) || this.j != null) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.j = str;
        this.c[this.f26008a - 1] = str;
        this.f26013g = false;
        return this;
    }

    @Override // com.squareup.moshi.r
    public final q m() throws IOException {
        if (this.f26013g) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + getPath());
        }
        if (this.j != null) {
            if (!this.f26012f) {
                this.j = null;
                return this;
            }
            J();
        }
        w();
        this.f26007i.writeUtf8(TmpConstant.GROUP_ROLE_UNKNOWN);
        int[] iArr = this.f26010d;
        int i3 = this.f26008a - 1;
        iArr[i3] = iArr[i3] + 1;
        return this;
    }

    @Override // com.squareup.moshi.r
    public final q r(long j) throws IOException {
        if (this.f26013g) {
            l(Long.toString(j));
            return this;
        }
        J();
        w();
        this.f26007i.writeUtf8(Long.toString(j));
        int[] iArr = this.f26010d;
        int i3 = this.f26008a - 1;
        iArr[i3] = iArr[i3] + 1;
        return this;
    }

    @Override // com.squareup.moshi.r
    public final q v(String str) throws IOException {
        if (str == null) {
            m();
            return this;
        }
        if (this.f26013g) {
            l(str);
            return this;
        }
        J();
        w();
        F(this.f26007i, str);
        int[] iArr = this.f26010d;
        int i3 = this.f26008a - 1;
        iArr[i3] = iArr[i3] + 1;
        return this;
    }

    public final void w() throws IOException {
        int iN = n();
        int i3 = 2;
        if (iN != 1) {
            Buffer buffer = this.f26007i;
            if (iN == 2) {
                buffer.writeByte(44);
            } else if (iN == 4) {
                buffer.writeUtf8(":");
                i3 = 5;
            } else {
                if (iN == 9) {
                    throw new IllegalStateException("Sink from valueSink() was not closed");
                }
                if (iN != 6) {
                    if (iN != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.f26011e) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                i3 = 7;
            }
        }
        this.f26009b[this.f26008a - 1] = i3;
    }
}
