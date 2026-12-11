package com.airbnb.lottie.parser.moshi;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.hermes.intl.Constants;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f14638l = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f14639m = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f14640n = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BufferedSource f14641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Buffer f14642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f14644i;
    public int j;
    public String k;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public c(BufferedSource bufferedSource) {
        this.f14636b = new int[32];
        this.c = new String[32];
        this.f14637d = new int[32];
        this.f14643h = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f14641f = bufferedSource;
        this.f14642g = bufferedSource.getBufferField();
        C(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final JsonReader$Token B() throws JsonEncodingException, EOFException {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        switch (iE0) {
            case 1:
                return JsonReader$Token.BEGIN_OBJECT;
            case 2:
                return JsonReader$Token.END_OBJECT;
            case 3:
                return JsonReader$Token.BEGIN_ARRAY;
            case 4:
                return JsonReader$Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader$Token.BOOLEAN;
            case 7:
                return JsonReader$Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.NAME;
            case 16:
            case 17:
                return JsonReader$Token.NUMBER;
            case 18:
                return JsonReader$Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final int F(a aVar) {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 < 12 || iE0 > 15) {
            return -1;
        }
        if (iE0 == 15) {
            return f0(this.k, aVar);
        }
        int iSelect = this.f14641f.select(aVar.f14633b);
        if (iSelect != -1) {
            this.f14643h = 0;
            this.c[this.f14635a - 1] = aVar.f14632a[iSelect];
            return iSelect;
        }
        String str = this.c[this.f14635a - 1];
        String strH0 = h0();
        int iF0 = f0(strH0, aVar);
        if (iF0 == -1) {
            this.f14643h = 15;
            this.k = strH0;
            this.c[this.f14635a - 1] = str;
        }
        return iF0;
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void J() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 14) {
            long jIndexOfElement = this.f14641f.indexOfElement(f14640n);
            Buffer buffer = this.f14642g;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iE0 == 13) {
            m0(f14639m);
        } else if (iE0 == 12) {
            m0(f14638l);
        } else if (iE0 != 15) {
            throw new JsonDataException("Expected a name but was " + B() + " at path " + getPath());
        }
        this.f14643h = 0;
        this.c[this.f14635a - 1] = TmpConstant.GROUP_ROLE_UNKNOWN;
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void a() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 3) {
            C(1);
            this.f14637d[this.f14635a - 1] = 0;
            this.f14643h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + B() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void b0() {
        int i3 = 0;
        do {
            int iE0 = this.f14643h;
            if (iE0 == 0) {
                iE0 = e0();
            }
            if (iE0 == 3) {
                C(1);
            } else {
                if (iE0 == 1) {
                    C(3);
                } else if (iE0 == 4) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                    this.f14635a--;
                } else if (iE0 == 2) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                    this.f14635a--;
                } else {
                    Buffer buffer = this.f14642g;
                    if (iE0 == 14 || iE0 == 10) {
                        long jIndexOfElement = this.f14641f.indexOfElement(f14640n);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iE0 == 9 || iE0 == 13) {
                        m0(f14639m);
                    } else if (iE0 == 8 || iE0 == 12) {
                        m0(f14638l);
                    } else if (iE0 == 17) {
                        buffer.skip(this.j);
                    } else if (iE0 == 18) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                }
                this.f14643h = 0;
            }
            i3++;
            this.f14643h = 0;
        } while (i3 != 0);
        int[] iArr = this.f14637d;
        int i10 = this.f14635a - 1;
        iArr[i10] = iArr[i10] + 1;
        this.c[i10] = TmpConstant.GROUP_ROLE_UNKNOWN;
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void c() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 1) {
            C(3);
            this.f14643h = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + B() + " at path " + getPath());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f14643h = 0;
        this.f14636b[0] = 8;
        this.f14635a = 1;
        this.f14642g.clear();
        this.f14641f.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void d() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + B() + " at path " + getPath());
        }
        int i3 = this.f14635a;
        this.f14635a = i3 - 1;
        int[] iArr = this.f14637d;
        int i10 = i3 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f14643h = 0;
    }

    public final void d0() throws JsonEncodingException {
        c0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:164:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:175:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x0200  */
    /* JADX WARN: Code duplicated, block: B:230:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    public final int e0() throws JsonEncodingException, EOFException {
        int i3;
        String str;
        String str2;
        long j;
        char c;
        char c10;
        int i10;
        int i11;
        int i12;
        byte b10;
        char c11;
        int[] iArr = this.f14636b;
        int i13 = this.f14635a - 1;
        int i14 = iArr[i13];
        Buffer buffer = this.f14642g;
        if (i14 == 1) {
            iArr[i13] = 2;
        } else if (i14 == 2) {
            int iI0 = i0(true);
            buffer.readByte();
            if (iI0 != 44) {
                if (iI0 == 59) {
                    d0();
                    throw null;
                }
                if (iI0 == 93) {
                    this.f14643h = 4;
                    return 4;
                }
                c0("Unterminated array");
                throw null;
            }
        } else {
            if (i14 == 3 || i14 == 5) {
                iArr[i13] = 4;
                if (i14 == 5) {
                    int iI1 = i0(true);
                    buffer.readByte();
                    if (iI1 != 44) {
                        if (iI1 == 59) {
                            d0();
                            throw null;
                        }
                        if (iI1 == 125) {
                            this.f14643h = 2;
                            return 2;
                        }
                        c0("Unterminated object");
                        throw null;
                    }
                }
                int iI2 = i0(true);
                if (iI2 == 34) {
                    buffer.readByte();
                    this.f14643h = 13;
                    return 13;
                }
                if (iI2 == 39) {
                    buffer.readByte();
                    d0();
                    throw null;
                }
                if (iI2 != 125) {
                    d0();
                    throw null;
                }
                if (i14 == 5) {
                    c0("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f14643h = 2;
                return 2;
            }
            if (i14 == 4) {
                iArr[i13] = 5;
                int iI3 = i0(true);
                buffer.readByte();
                if (iI3 != 58) {
                    if (iI3 != 61) {
                        c0("Expected ':'");
                        throw null;
                    }
                    d0();
                    throw null;
                }
            } else if (i14 == 6) {
                iArr[i13] = 7;
            } else {
                if (i14 == 7) {
                    if (i0(false) == -1) {
                        this.f14643h = 18;
                        return 18;
                    }
                    d0();
                    throw null;
                }
                if (i14 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iI4 = i0(true);
        if (iI4 == 34) {
            buffer.readByte();
            this.f14643h = 9;
            return 9;
        }
        if (iI4 == 39) {
            d0();
            throw null;
        }
        if (iI4 != 44 && iI4 != 59) {
            if (iI4 == 91) {
                buffer.readByte();
                this.f14643h = 3;
                return 3;
            }
            if (iI4 != 93) {
                if (iI4 == 123) {
                    buffer.readByte();
                    this.f14643h = 1;
                    return 1;
                }
                byte b11 = buffer.getByte(0L);
                BufferedSource bufferedSource = this.f14641f;
                if (b11 == 116 || b11 == 84) {
                    i3 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (b11 != 102 && b11 != 70) {
                        if (b11 == 110 || b11 == 78) {
                            i3 = 7;
                            str2 = TmpConstant.GROUP_ROLE_UNKNOWN;
                            str = "NULL";
                        } else {
                            j = 0;
                            i3 = 0;
                        }
                        if (i3 != 0) {
                            return i3;
                        }
                        boolean z10 = true;
                        long j2 = j;
                        c10 = 0;
                        i10 = 0;
                        boolean z11 = false;
                        while (true) {
                            i11 = i10 + 1;
                            if (bufferedSource.request(i11)) {
                                b10 = buffer.getByte(i10);
                                if (b10 != 43) {
                                    if (b10 != 69 || b10 == 101) {
                                        c11 = 6;
                                        if (c10 != 2 || c10 == 4) {
                                            c10 = 5;
                                            i10 = i11;
                                        } else {
                                            i12 = 0;
                                        }
                                    } else if (b10 == 45) {
                                        c11 = 6;
                                        if (c10 == 0) {
                                            c10 = 1;
                                            z11 = true;
                                        } else {
                                            if (c10 != 5) {
                                                i12 = 0;
                                            }
                                            c10 = c11;
                                        }
                                        i10 = i11;
                                    } else if (b10 != 46) {
                                        if (b10 >= 48 && b10 <= 57) {
                                            if (c10 == 1 || c10 == 0) {
                                                c11 = 6;
                                                j2 = -(b10 + Mmi.AU_MMI_ANC_ON_OFF);
                                                c10 = 2;
                                            } else {
                                                if (c10 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (b10 + Mmi.AU_MMI_ANC_ON_OFF));
                                                        z10 &= j2 > okio.internal.Buffer.OVERFLOW_ZONE || (j2 == okio.internal.Buffer.OVERFLOW_ZONE && j3 < j2);
                                                        j2 = j3;
                                                    }
                                                } else if (c10 == 3) {
                                                    c10 = 4;
                                                } else {
                                                    c11 = 6;
                                                    if (c10 == 5 || c10 == 6) {
                                                        c10 = 7;
                                                    }
                                                }
                                                c11 = 6;
                                                i10 = i11;
                                            }
                                            i10 = i11;
                                        } else if (!g0(b10)) {
                                        }
                                        i12 = 0;
                                    } else {
                                        c11 = 6;
                                        if (c10 == 2) {
                                            c10 = 3;
                                            i10 = i11;
                                        } else {
                                            i12 = 0;
                                        }
                                    }
                                    if (i12 != 0) {
                                        return i12;
                                    }
                                    if (g0(buffer.getByte(j))) {
                                        d0();
                                        throw null;
                                    }
                                    c0("Expected value");
                                    throw null;
                                }
                                c11 = 6;
                                if (c10 != 5) {
                                    i12 = 0;
                                    if (i12 != 0) {
                                        return i12;
                                    }
                                    if (g0(buffer.getByte(j))) {
                                        c0("Expected value");
                                        throw null;
                                    }
                                    d0();
                                    throw null;
                                }
                                c10 = c11;
                                i10 = i11;
                            }
                            if (c10 != 2 && z10 && ((j2 != Long.MIN_VALUE || z11) && (j2 != j || !z11))) {
                                if (!z11) {
                                    j2 = -j2;
                                }
                                this.f14644i = j2;
                                buffer.skip(i10);
                                i12 = 16;
                                this.f14643h = 16;
                            } else if (c10 != 2 || c10 == 4 || c10 == 7) {
                                this.j = i10;
                                i12 = 17;
                                this.f14643h = 17;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                return i12;
                            }
                            if (g0(buffer.getByte(j))) {
                                c0("Expected value");
                                throw null;
                            }
                            d0();
                            throw null;
                        }
                    }
                    i3 = 6;
                    str2 = Constants.CASEFIRST_FALSE;
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i15 = 1;
                while (true) {
                    if (i15 >= length) {
                        if (!bufferedSource.request(length + 1) || !g0(buffer.getByte(length))) {
                            buffer.skip(length);
                            this.f14643h = i3;
                            break;
                        }
                    } else {
                        int i16 = i15 + 1;
                        if (bufferedSource.request(i16) && ((c = buffer.getByte(i15)) == str2.charAt(i15) || c == str.charAt(i15))) {
                            i15 = i16;
                        }
                    }
                    i3 = 0;
                    break;
                }
                if (i3 != 0) {
                    return i3;
                }
                boolean z12 = true;
                long j9 = j;
                c10 = 0;
                i10 = 0;
                boolean z13 = false;
                while (true) {
                    i11 = i10 + 1;
                    if (bufferedSource.request(i11)) {
                        b10 = buffer.getByte(i10);
                        if (b10 != 43) {
                            if (b10 != 69) {
                                c11 = 6;
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i10 = i11;
                            } else {
                                c11 = 6;
                                if (c10 != 2) {
                                }
                                c10 = 5;
                                i10 = i11;
                            }
                            if (i12 != 0) {
                                return i12;
                            }
                            if (g0(buffer.getByte(j))) {
                                c0("Expected value");
                                throw null;
                            }
                            d0();
                            throw null;
                        }
                        c11 = 6;
                        if (c10 != 5) {
                            i12 = 0;
                            if (i12 != 0) {
                                return i12;
                            }
                            if (g0(buffer.getByte(j))) {
                                c0("Expected value");
                                throw null;
                            }
                            d0();
                            throw null;
                        }
                        c10 = c11;
                        i10 = i11;
                    }
                    if (c10 != 2) {
                        if (c10 != 2) {
                        }
                        this.j = i10;
                        i12 = 17;
                        this.f14643h = 17;
                    } else {
                        if (c10 != 2) {
                        }
                        this.j = i10;
                        i12 = 17;
                        this.f14643h = 17;
                    }
                    if (i12 != 0) {
                        return i12;
                    }
                    if (g0(buffer.getByte(j))) {
                        c0("Expected value");
                        throw null;
                    }
                    d0();
                    throw null;
                }
            }
            if (i14 == 1) {
                buffer.readByte();
                this.f14643h = 4;
                return 4;
            }
        }
        if (i14 == 1 || i14 == 2) {
            d0();
            throw null;
        }
        c0("Unexpected value");
        throw null;
    }

    public final int f0(String str, a aVar) {
        int length = aVar.f14632a.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(aVar.f14632a[i3])) {
                this.f14643h = 0;
                this.c[this.f14635a - 1] = str;
                return i3;
            }
        }
        return -1;
    }

    public final boolean g0(int i3) throws JsonEncodingException {
        if (i3 == 9 || i3 == 10 || i3 == 12 || i3 == 13 || i3 == 32) {
            return false;
        }
        if (i3 != 35) {
            if (i3 == 44) {
                return false;
            }
            if (i3 != 47 && i3 != 61) {
                if (i3 == 123 || i3 == 125 || i3 == 58) {
                    return false;
                }
                if (i3 != 59) {
                    switch (i3) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d0();
        throw null;
    }

    public final String h0() {
        String strJ0;
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 14) {
            strJ0 = k0();
        } else if (iE0 == 13) {
            strJ0 = j0(f14639m);
        } else if (iE0 == 12) {
            strJ0 = j0(f14638l);
        } else {
            if (iE0 != 15) {
                throw new JsonDataException("Expected a name but was " + B() + " at path " + getPath());
            }
            strJ0 = this.k;
        }
        this.f14643h = 0;
        this.c[this.f14635a - 1] = strJ0;
        return strJ0;
    }

    public final int i0(boolean z10) throws JsonEncodingException, EOFException {
        int i3 = 0;
        while (true) {
            int i10 = i3 + 1;
            BufferedSource bufferedSource = this.f14641f;
            if (!bufferedSource.request(i10)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i3;
            Buffer buffer = this.f14642g;
            byte b10 = buffer.getByte(j);
            if (b10 != 10 && b10 != 32 && b10 != 13 && b10 != 9) {
                buffer.skip(j);
                if (b10 == 47) {
                    if (bufferedSource.request(2L)) {
                        d0();
                        throw null;
                    }
                } else if (b10 == 35) {
                    d0();
                    throw null;
                }
                return b10;
            }
            i3 = i10;
        }
    }

    public final String j0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f14641f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                c0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f14642g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                if (sb2 == null) {
                    String utf8 = buffer.readUtf8(jIndexOfElement);
                    buffer.readByte();
                    return utf8;
                }
                sb2.append(buffer.readUtf8(jIndexOfElement));
                buffer.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(buffer.readUtf8(jIndexOfElement));
            buffer.readByte();
            sb2.append(l0());
        }
    }

    public final String k0() throws IOException {
        long jIndexOfElement = this.f14641f.indexOfElement(f14640n);
        Buffer buffer = this.f14642g;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final void l() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + B() + " at path " + getPath());
        }
        int i3 = this.f14635a;
        int i10 = i3 - 1;
        this.f14635a = i10;
        this.c[i10] = null;
        int[] iArr = this.f14637d;
        int i11 = i3 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f14643h = 0;
    }

    public final char l0() throws JsonEncodingException, EOFException {
        int i3;
        BufferedSource bufferedSource = this.f14641f;
        if (!bufferedSource.request(1L)) {
            c0("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f14642g;
        byte b10 = buffer.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return StringUtil.CARRIAGE_RETURN;
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            c0("Invalid escape sequence: \\" + ((char) b10));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            byte b11 = buffer.getByte(i10);
            char c10 = (char) (c << 4);
            if (b11 >= 48 && b11 <= 57) {
                i3 = b11 + Mmi.AU_MMI_ANC_ON_OFF;
            } else if (b11 >= 97 && b11 <= 102) {
                i3 = b11 - 87;
            } else {
                if (b11 < 65 || b11 > 70) {
                    c0("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i3 = b11 - 55;
            }
            c = (char) (i3 + c10);
        }
        buffer.skip(4L);
        return c;
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final boolean m() throws JsonEncodingException, EOFException {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        return (iE0 == 2 || iE0 == 4 || iE0 == 18) ? false : true;
    }

    public final void m0(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f14641f.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                c0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f14642g;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                l0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final boolean n() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 5) {
            this.f14643h = 0;
            int[] iArr = this.f14637d;
            int i3 = this.f14635a - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iE0 == 6) {
            this.f14643h = 0;
            int[] iArr2 = this.f14637d;
            int i10 = this.f14635a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + B() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final double r() throws JsonEncodingException, EOFException {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 16) {
            this.f14643h = 0;
            int[] iArr = this.f14637d;
            int i3 = this.f14635a - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.f14644i;
        }
        if (iE0 == 17) {
            this.k = this.f14642g.readUtf8(this.j);
        } else if (iE0 == 9) {
            this.k = j0(f14639m);
        } else if (iE0 == 8) {
            this.k = j0(f14638l);
        } else if (iE0 == 10) {
            this.k = k0();
        } else if (iE0 != 11) {
            throw new JsonDataException("Expected a double but was " + B() + " at path " + getPath());
        }
        this.f14643h = 11;
        try {
            double d10 = Double.parseDouble(this.k);
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
            }
            this.k = null;
            this.f14643h = 0;
            int[] iArr2 = this.f14637d;
            int i10 = this.f14635a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return d10;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.k + " at path " + getPath());
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f14641f + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final int v() {
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 16) {
            long j = this.f14644i;
            int i3 = (int) j;
            if (j == i3) {
                this.f14643h = 0;
                int[] iArr = this.f14637d;
                int i10 = this.f14635a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i3;
            }
            throw new JsonDataException("Expected an int but was " + this.f14644i + " at path " + getPath());
        }
        if (iE0 == 17) {
            this.k = this.f14642g.readUtf8(this.j);
        } else if (iE0 == 9 || iE0 == 8) {
            String strJ0 = iE0 == 9 ? j0(f14639m) : j0(f14638l);
            this.k = strJ0;
            try {
                int i11 = Integer.parseInt(strJ0);
                this.f14643h = 0;
                int[] iArr2 = this.f14637d;
                int i12 = this.f14635a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iE0 != 11) {
            throw new JsonDataException("Expected an int but was " + B() + " at path " + getPath());
        }
        this.f14643h = 11;
        try {
            double d10 = Double.parseDouble(this.k);
            int i13 = (int) d10;
            if (i13 != d10) {
                throw new JsonDataException("Expected an int but was " + this.k + " at path " + getPath());
            }
            this.k = null;
            this.f14643h = 0;
            int[] iArr3 = this.f14637d;
            int i14 = this.f14635a - 1;
            iArr3[i14] = iArr3[i14] + 1;
            return i13;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.b
    public final String w() {
        String utf8;
        int iE0 = this.f14643h;
        if (iE0 == 0) {
            iE0 = e0();
        }
        if (iE0 == 10) {
            utf8 = k0();
        } else if (iE0 == 9) {
            utf8 = j0(f14639m);
        } else if (iE0 == 8) {
            utf8 = j0(f14638l);
        } else if (iE0 == 11) {
            utf8 = this.k;
            this.k = null;
        } else if (iE0 == 16) {
            utf8 = Long.toString(this.f14644i);
        } else {
            if (iE0 != 17) {
                throw new JsonDataException("Expected a string but was " + B() + " at path " + getPath());
            }
            utf8 = this.f14642g.readUtf8(this.j);
        }
        this.f14643h = 0;
        int[] iArr = this.f14637d;
        int i3 = this.f14635a - 1;
        iArr[i3] = iArr[i3] + 1;
        return utf8;
    }
}
