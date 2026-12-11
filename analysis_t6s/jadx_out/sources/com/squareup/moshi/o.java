package com.squareup.moshi;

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
/* JADX INFO: loaded from: classes4.dex */
public final class o extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f25997m = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ByteString f25998n = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ByteString f25999o = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ByteString f26000p = ByteString.encodeUtf8("\n\r");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ByteString f26001q = ByteString.encodeUtf8("*/");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BufferedSource f26002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Buffer f26003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f26004i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26005l;

    public o(BufferedSource bufferedSource) {
        this.f25993b = new int[32];
        this.c = new String[32];
        this.f25994d = new int[32];
        this.f26004i = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f26002g = bufferedSource;
        this.f26003h = bufferedSource.getBuffer();
        C(6);
    }

    @Override // com.squareup.moshi.n
    public final JsonReader$Token B() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        switch (iF0) {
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

    @Override // com.squareup.moshi.n
    public final int F(com.airbnb.lottie.parser.moshi.a aVar) throws IOException {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 < 12 || iF0 > 15) {
            return -1;
        }
        if (iF0 == 15) {
            return g0(this.f26005l, aVar);
        }
        int iSelect = this.f26002g.select(aVar.f14633b);
        if (iSelect != -1) {
            this.f26004i = 0;
            this.c[this.f25992a - 1] = aVar.f14632a[iSelect];
            return iSelect;
        }
        String str = this.c[this.f25992a - 1];
        String strJ0 = j0();
        int iG0 = g0(strJ0, aVar);
        if (iG0 == -1) {
            this.f26004i = 15;
            this.f26005l = strJ0;
            this.c[this.f25992a - 1] = str;
        }
        return iG0;
    }

    @Override // com.squareup.moshi.n
    public final int J(com.airbnb.lottie.parser.moshi.a aVar) throws IOException {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 < 8 || iF0 > 11) {
            return -1;
        }
        if (iF0 == 11) {
            return h0(this.f26005l, aVar);
        }
        int iSelect = this.f26002g.select(aVar.f14633b);
        if (iSelect != -1) {
            this.f26004i = 0;
            int[] iArr = this.f25994d;
            int i3 = this.f25992a - 1;
            iArr[i3] = iArr[i3] + 1;
            return iSelect;
        }
        String strW = w();
        int iH0 = h0(strW, aVar);
        if (iH0 == -1) {
            this.f26004i = 11;
            this.f26005l = strW;
            int[] iArr2 = this.f25994d;
            int i10 = this.f25992a - 1;
            iArr2[i10] = iArr2[i10] - 1;
        }
        return iH0;
    }

    @Override // com.squareup.moshi.n
    public final void a() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 3) {
            C(1);
            this.f25994d[this.f25992a - 1] = 0;
            this.f26004i = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + B() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.n
    public final void b0() throws IOException {
        if (this.f25996f) {
            JsonReader$Token jsonReader$TokenB = B();
            j0();
            throw new JsonDataException("Cannot skip unexpected " + jsonReader$TokenB + " at " + getPath());
        }
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 14) {
            long jIndexOfElement = this.f26002g.indexOfElement(f25999o);
            Buffer buffer = this.f26003h;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iF0 == 13) {
            o0(f25998n);
        } else if (iF0 == 12) {
            o0(f25997m);
        } else if (iF0 != 15) {
            throw new JsonDataException("Expected a name but was " + B() + " at path " + getPath());
        }
        this.f26004i = 0;
        this.c[this.f25992a - 1] = TmpConstant.GROUP_ROLE_UNKNOWN;
    }

    @Override // com.squareup.moshi.n
    public final void c() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 1) {
            C(3);
            this.f26004i = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_OBJECT but was " + B() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.n
    public final void c0() throws IOException {
        if (this.f25996f) {
            throw new JsonDataException("Cannot skip unexpected " + B() + " at " + getPath());
        }
        int i3 = 0;
        do {
            int iF0 = this.f26004i;
            if (iF0 == 0) {
                iF0 = f0();
            }
            if (iF0 == 3) {
                C(1);
            } else {
                if (iF0 == 1) {
                    C(3);
                } else if (iF0 == 4) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                    this.f25992a--;
                } else if (iF0 == 2) {
                    i3--;
                    if (i3 < 0) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                    this.f25992a--;
                } else {
                    Buffer buffer = this.f26003h;
                    if (iF0 == 14 || iF0 == 10) {
                        long jIndexOfElement = this.f26002g.indexOfElement(f25999o);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iF0 == 9 || iF0 == 13) {
                        o0(f25998n);
                    } else if (iF0 == 8 || iF0 == 12) {
                        o0(f25997m);
                    } else if (iF0 == 17) {
                        buffer.skip(this.k);
                    } else if (iF0 == 18) {
                        throw new JsonDataException("Expected a value but was " + B() + " at path " + getPath());
                    }
                }
                this.f26004i = 0;
            }
            i3++;
            this.f26004i = 0;
        } while (i3 != 0);
        int[] iArr = this.f25994d;
        int i10 = this.f25992a - 1;
        iArr[i10] = iArr[i10] + 1;
        this.c[i10] = TmpConstant.GROUP_ROLE_UNKNOWN;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f26004i = 0;
        this.f25993b[0] = 8;
        this.f25992a = 1;
        this.f26003h.clear();
        this.f26002g.close();
    }

    @Override // com.squareup.moshi.n
    public final void d() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + B() + " at path " + getPath());
        }
        int i3 = this.f25992a;
        this.f25992a = i3 - 1;
        int[] iArr = this.f25994d;
        int i10 = i3 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f26004i = 0;
    }

    public final void e0() throws JsonEncodingException {
        if (this.f25995e) {
            return;
        }
        d0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dc A[DONT_INVERT, PHI: r3
  0x01dc: PHI (r3v9 int) = (r3v8 int), (r3v12 int) binds: [B:139:0x01b4, B:145:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:154:0x01de  */
    /* JADX WARN: Code duplicated, block: B:167:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0200  */
    /* JADX WARN: Code duplicated, block: B:172:0x0205  */
    /* JADX WARN: Code duplicated, block: B:177:0x0212 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:178:0x0213  */
    /* JADX WARN: Code duplicated, block: B:180:0x021f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0227  */
    /* JADX WARN: Code duplicated, block: B:192:0x0244  */
    /* JADX WARN: Code duplicated, block: B:201:0x0258  */
    /* JADX WARN: Code duplicated, block: B:203:0x0263  */
    /* JADX WARN: Code duplicated, block: B:242:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:91:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:98:0x014e  */
    public final int f0() {
        int i3;
        int iK0;
        int i10;
        int i11;
        String str;
        String str2;
        long j;
        char c;
        int i12;
        int i13;
        int i14;
        long j2;
        int i15;
        long j3;
        int i16;
        int i17;
        byte b10;
        int i18;
        int[] iArr = this.f25993b;
        int i19 = 1;
        int i20 = this.f25992a - 1;
        int i21 = iArr[i20];
        BufferedSource bufferedSource = this.f26002g;
        long j9 = 0;
        Buffer buffer = this.f26003h;
        if (i21 == 1) {
            iArr[i20] = 2;
        } else if (i21 == 2) {
            int iK1 = k0(true);
            buffer.readByte();
            if (iK1 != 44) {
                if (iK1 != 59) {
                    if (iK1 == 93) {
                        this.f26004i = 4;
                        return 4;
                    }
                    d0("Unterminated array");
                    throw null;
                }
                e0();
            }
        } else {
            if (i21 == 3 || i21 == 5) {
                iArr[i20] = 4;
                if (i21 == 5) {
                    int iK2 = k0(true);
                    buffer.readByte();
                    if (iK2 != 44) {
                        if (iK2 != 59) {
                            if (iK2 == 125) {
                                this.f26004i = 2;
                                return 2;
                            }
                            d0("Unterminated object");
                            throw null;
                        }
                        e0();
                    }
                }
                int iK3 = k0(true);
                if (iK3 == 34) {
                    buffer.readByte();
                    this.f26004i = 13;
                    return 13;
                }
                if (iK3 == 39) {
                    buffer.readByte();
                    e0();
                    this.f26004i = 12;
                    return 12;
                }
                if (iK3 != 125) {
                    e0();
                    if (i0((char) iK3)) {
                        this.f26004i = 14;
                        return 14;
                    }
                    d0("Expected name");
                    throw null;
                }
                if (i21 == 5) {
                    d0("Expected name");
                    throw null;
                }
                buffer.readByte();
                this.f26004i = 2;
                return 2;
            }
            if (i21 != 4) {
                if (i21 == 6) {
                    iArr[i20] = 7;
                } else if (i21 == 7) {
                    i3 = 0;
                    if (k0(false) == -1) {
                        this.f26004i = 18;
                        return 18;
                    }
                    e0();
                } else {
                    i3 = 0;
                    if (i21 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iK0 = k0(true);
                if (iK0 != 34) {
                    buffer.readByte();
                    this.f26004i = 9;
                    return 9;
                }
                if (iK0 != 39) {
                    e0();
                    buffer.readByte();
                    this.f26004i = 8;
                    return 8;
                }
                if (iK0 != 44 || iK0 == 59) {
                    i10 = 1;
                } else {
                    if (iK0 == 91) {
                        buffer.readByte();
                        this.f26004i = 3;
                        return 3;
                    }
                    if (iK0 != 93) {
                        if (iK0 == 123) {
                            buffer.readByte();
                            this.f26004i = 1;
                            return 1;
                        }
                        byte b11 = buffer.getByte(0L);
                        if (b11 == 116 || b11 == 84) {
                            i11 = 5;
                            str2 = "true";
                            str = "TRUE";
                        } else {
                            if (b11 != 102 && b11 != 70) {
                                if (b11 == 110 || b11 == 78) {
                                    i11 = 7;
                                    str2 = TmpConstant.GROUP_ROLE_UNKNOWN;
                                    str = "NULL";
                                } else {
                                    i11 = i3;
                                    j = 0;
                                }
                                if (i11 != 0) {
                                    return i11;
                                }
                                i12 = i3;
                                i13 = i12;
                                int i22 = i13;
                                i14 = 1;
                                j2 = j;
                                while (true) {
                                    i15 = i13 + 1;
                                    j3 = j2;
                                    if (bufferedSource.request(i15)) {
                                        b10 = buffer.getByte(i13);
                                        if (b10 != 43) {
                                            if (b10 != 69 || b10 == 101) {
                                                if (i12 != 2 || i12 == 4) {
                                                    i12 = 5;
                                                    i13 = i15;
                                                    j2 = j3;
                                                    i19 = 1;
                                                } else {
                                                    i17 = i3;
                                                }
                                            } else if (b10 == 45) {
                                                i18 = 6;
                                                if (i12 == 0) {
                                                    i12 = 1;
                                                    i22 = 1;
                                                } else {
                                                    if (i12 != 5) {
                                                        i17 = i3;
                                                    }
                                                    i12 = i18;
                                                }
                                                i13 = i15;
                                                j2 = j3;
                                                i19 = 1;
                                            } else if (b10 != 46) {
                                                if (b10 >= 48 && b10 <= 57) {
                                                    if (i12 == i19 || i12 == 0) {
                                                        j3 = -(b10 + Mmi.AU_MMI_ANC_ON_OFF);
                                                        i12 = 2;
                                                    } else if (i12 == 2) {
                                                        if (j3 != j) {
                                                            long j10 = (10 * j3) - ((long) (b10 + Mmi.AU_MMI_ANC_ON_OFF));
                                                            i14 &= (j3 > okio.internal.Buffer.OVERFLOW_ZONE || (j3 == okio.internal.Buffer.OVERFLOW_ZONE && j10 < j3)) ? 1 : i3;
                                                            j3 = j10;
                                                        }
                                                    } else if (i12 == 3) {
                                                        i12 = 4;
                                                    } else if (i12 == 5 || i12 == 6) {
                                                        i12 = 7;
                                                    }
                                                    i13 = i15;
                                                    j2 = j3;
                                                    i19 = 1;
                                                } else if (!i0(b10)) {
                                                }
                                                i17 = i3;
                                            } else if (i12 == 2) {
                                                i12 = 3;
                                                i13 = i15;
                                                j2 = j3;
                                                i19 = 1;
                                            } else {
                                                i17 = i3;
                                            }
                                            if (i17 != 0) {
                                                return i17;
                                            }
                                            if (i0(buffer.getByte(j))) {
                                                d0("Expected value");
                                                throw null;
                                            }
                                            e0();
                                            this.f26004i = 10;
                                            return 10;
                                        }
                                        i18 = 6;
                                        if (i12 != 5) {
                                            i17 = i3;
                                            if (i17 != 0) {
                                                return i17;
                                            }
                                            if (i0(buffer.getByte(j))) {
                                                d0("Expected value");
                                                throw null;
                                            }
                                            e0();
                                            this.f26004i = 10;
                                            return 10;
                                        }
                                        i12 = i18;
                                        i13 = i15;
                                        j2 = j3;
                                        i19 = 1;
                                    }
                                    i16 = 2;
                                    if (i12 != 2) {
                                        if (i12 != i16 || i12 == 4 || i12 == 7) {
                                            this.k = i13;
                                            i17 = 17;
                                            this.f26004i = 17;
                                        } else {
                                            i17 = i3;
                                        }
                                    } else if (i14 != 0 || ((j3 == Long.MIN_VALUE && i22 == 0) || (j3 == j && i22 != 0))) {
                                        i16 = 2;
                                        if (i12 != i16) {
                                        }
                                        this.k = i13;
                                        i17 = 17;
                                        this.f26004i = 17;
                                    } else {
                                        this.j = i22 != 0 ? j3 : -j3;
                                        buffer.skip(i13);
                                        i17 = 16;
                                        this.f26004i = 16;
                                    }
                                    if (i17 != 0) {
                                        return i17;
                                    }
                                    if (i0(buffer.getByte(j))) {
                                        d0("Expected value");
                                        throw null;
                                    }
                                    e0();
                                    this.f26004i = 10;
                                    return 10;
                                }
                            }
                            i11 = 6;
                            str2 = Constants.CASEFIRST_FALSE;
                            str = "FALSE";
                        }
                        int length = str2.length();
                        int i23 = 1;
                        while (true) {
                            if (i23 >= length) {
                                j = j9;
                                if (!bufferedSource.request(length + 1) || !i0(buffer.getByte(length))) {
                                    buffer.skip(length);
                                    this.f26004i = i11;
                                    break;
                                }
                            } else {
                                int i24 = i23 + 1;
                                j = j9;
                                if (bufferedSource.request(i24) && ((c = buffer.getByte(i23)) == str2.charAt(i23) || c == str.charAt(i23))) {
                                    i23 = i24;
                                    j9 = j;
                                }
                            }
                            i11 = i3;
                            break;
                        }
                        if (i11 != 0) {
                            return i11;
                        }
                        i12 = i3;
                        i13 = i12;
                        int i25 = i13;
                        i14 = 1;
                        j2 = j;
                        while (true) {
                            i15 = i13 + 1;
                            j3 = j2;
                            if (bufferedSource.request(i15)) {
                                b10 = buffer.getByte(i13);
                                if (b10 != 43) {
                                    if (b10 != 69) {
                                        if (i12 != 2) {
                                        }
                                        i12 = 5;
                                        i13 = i15;
                                        j2 = j3;
                                        i19 = 1;
                                    } else {
                                        if (i12 != 2) {
                                        }
                                        i12 = 5;
                                        i13 = i15;
                                        j2 = j3;
                                        i19 = 1;
                                    }
                                    if (i17 != 0) {
                                        return i17;
                                    }
                                    if (i0(buffer.getByte(j))) {
                                        d0("Expected value");
                                        throw null;
                                    }
                                    e0();
                                    this.f26004i = 10;
                                    return 10;
                                }
                                i18 = 6;
                                if (i12 != 5) {
                                    i17 = i3;
                                    if (i17 != 0) {
                                        return i17;
                                    }
                                    if (i0(buffer.getByte(j))) {
                                        d0("Expected value");
                                        throw null;
                                    }
                                    e0();
                                    this.f26004i = 10;
                                    return 10;
                                }
                                i12 = i18;
                                i13 = i15;
                                j2 = j3;
                                i19 = 1;
                            }
                            i16 = 2;
                            if (i12 != 2) {
                                if (i12 != i16) {
                                }
                                this.k = i13;
                                i17 = 17;
                                this.f26004i = 17;
                            } else {
                                if (i14 != 0) {
                                }
                                i16 = 2;
                                if (i12 != i16) {
                                }
                                this.k = i13;
                                i17 = 17;
                                this.f26004i = 17;
                            }
                            if (i17 != 0) {
                                return i17;
                            }
                            if (i0(buffer.getByte(j))) {
                                d0("Expected value");
                                throw null;
                            }
                            e0();
                            this.f26004i = 10;
                            return 10;
                        }
                    }
                    i10 = 1;
                    if (i21 == 1) {
                        buffer.readByte();
                        this.f26004i = 4;
                        return 4;
                    }
                }
                if (i21 == i10 && i21 != 2) {
                    d0("Unexpected value");
                    throw null;
                }
                e0();
                this.f26004i = 7;
                return 7;
            }
            iArr[i20] = 5;
            int iK4 = k0(true);
            buffer.readByte();
            if (iK4 != 58) {
                if (iK4 != 61) {
                    d0("Expected ':'");
                    throw null;
                }
                e0();
                if (bufferedSource.request(1L) && buffer.getByte(0L) == 62) {
                    buffer.readByte();
                }
            }
        }
        i3 = 0;
        iK0 = k0(true);
        if (iK0 != 34) {
            buffer.readByte();
            this.f26004i = 9;
            return 9;
        }
        if (iK0 != 39) {
            e0();
            buffer.readByte();
            this.f26004i = 8;
            return 8;
        }
        if (iK0 != 44) {
            i10 = 1;
        } else {
            i10 = 1;
        }
        if (i21 == i10) {
        }
        e0();
        this.f26004i = 7;
        return 7;
    }

    public final int g0(String str, com.airbnb.lottie.parser.moshi.a aVar) {
        int length = aVar.f14632a.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(aVar.f14632a[i3])) {
                this.f26004i = 0;
                this.c[this.f25992a - 1] = str;
                return i3;
            }
        }
        return -1;
    }

    public final int h0(String str, com.airbnb.lottie.parser.moshi.a aVar) {
        int length = aVar.f14632a.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(aVar.f14632a[i3])) {
                this.f26004i = 0;
                int[] iArr = this.f25994d;
                int i10 = this.f25992a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i3;
            }
        }
        return -1;
    }

    public final boolean i0(int i3) throws JsonEncodingException {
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
        e0();
        return false;
    }

    public final String j0() throws IOException {
        String strL0;
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 14) {
            strL0 = m0();
        } else if (iF0 == 13) {
            strL0 = l0(f25998n);
        } else if (iF0 == 12) {
            strL0 = l0(f25997m);
        } else {
            if (iF0 != 15) {
                throw new JsonDataException("Expected a name but was " + B() + " at path " + getPath());
            }
            strL0 = this.f26005l;
        }
        this.f26004i = 0;
        this.c[this.f25992a - 1] = strL0;
        return strL0;
    }

    public final int k0(boolean z10) throws IOException {
        BufferedSource bufferedSource;
        long j;
        Buffer buffer;
        byte b10;
        while (true) {
            int i3 = 0;
            while (true) {
                int i10 = i3 + 1;
                bufferedSource = this.f26002g;
                if (!bufferedSource.request(i10)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                j = i3;
                buffer = this.f26003h;
                b10 = buffer.getByte(j);
                if (b10 == 10 || b10 == 32 || b10 == 13 || b10 == 9) {
                    i3 = i10;
                }
            }
            buffer.skip(j);
            ByteString byteString = f26000p;
            if (b10 == 47) {
                if (bufferedSource.request(2L)) {
                    e0();
                    byte b11 = buffer.getByte(1L);
                    if (b11 == 42) {
                        buffer.readByte();
                        buffer.readByte();
                        ByteString byteString2 = f26001q;
                        long jIndexOf = bufferedSource.indexOf(byteString2);
                        boolean z11 = jIndexOf != -1;
                        buffer.skip(z11 ? jIndexOf + ((long) byteString2.size()) : buffer.size());
                        if (!z11) {
                            d0("Unterminated comment");
                            throw null;
                        }
                    } else if (b11 == 47) {
                        buffer.readByte();
                        buffer.readByte();
                        long jIndexOfElement = bufferedSource.indexOfElement(byteString);
                        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
                    }
                }
                return b10;
            }
            if (b10 != 35) {
                return b10;
            }
            e0();
            long jIndexOfElement2 = bufferedSource.indexOfElement(byteString);
            buffer.skip(jIndexOfElement2 != -1 ? jIndexOfElement2 + 1 : buffer.size());
        }
    }

    @Override // com.squareup.moshi.n
    public final void l() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + B() + " at path " + getPath());
        }
        int i3 = this.f25992a;
        int i10 = i3 - 1;
        this.f25992a = i10;
        this.c[i10] = null;
        int[] iArr = this.f25994d;
        int i11 = i3 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f26004i = 0;
    }

    public final String l0(ByteString byteString) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jIndexOfElement = this.f26002g.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                d0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f26003h;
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
            sb2.append(n0());
        }
    }

    @Override // com.squareup.moshi.n
    public final boolean m() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        return (iF0 == 2 || iF0 == 4 || iF0 == 18) ? false : true;
    }

    public final String m0() throws IOException {
        long jIndexOfElement = this.f26002g.indexOfElement(f25999o);
        Buffer buffer = this.f26003h;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    @Override // com.squareup.moshi.n
    public final double n() throws JsonEncodingException {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 16) {
            this.f26004i = 0;
            int[] iArr = this.f25994d;
            int i3 = this.f25992a - 1;
            iArr[i3] = iArr[i3] + 1;
            return this.j;
        }
        if (iF0 == 17) {
            this.f26005l = this.f26003h.readUtf8(this.k);
        } else if (iF0 == 9) {
            this.f26005l = l0(f25998n);
        } else if (iF0 == 8) {
            this.f26005l = l0(f25997m);
        } else if (iF0 == 10) {
            this.f26005l = m0();
        } else if (iF0 != 11) {
            throw new JsonDataException("Expected a double but was " + B() + " at path " + getPath());
        }
        this.f26004i = 11;
        try {
            double d10 = Double.parseDouble(this.f26005l);
            if (!this.f25995e && (Double.isNaN(d10) || Double.isInfinite(d10))) {
                throw new JsonEncodingException("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
            }
            this.f26005l = null;
            this.f26004i = 0;
            int[] iArr2 = this.f25994d;
            int i10 = this.f25992a - 1;
            iArr2[i10] = iArr2[i10] + 1;
            return d10;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f26005l + " at path " + getPath());
        }
    }

    public final char n0() throws EOFException, JsonEncodingException {
        int i3;
        BufferedSource bufferedSource = this.f26002g;
        if (!bufferedSource.request(1L)) {
            d0("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.f26003h;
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
            if (this.f25995e) {
                return (char) b10;
            }
            d0("Invalid escape sequence: \\" + ((char) b10));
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
                    d0("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i3 = b11 - 55;
            }
            c = (char) (i3 + c10);
        }
        buffer.skip(4L);
        return c;
    }

    public final void o0(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f26002g.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                d0("Unterminated string");
                throw null;
            }
            Buffer buffer = this.f26003h;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                n0();
            }
        }
    }

    @Override // com.squareup.moshi.n
    public final int r() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 16) {
            long j = this.j;
            int i3 = (int) j;
            if (j == i3) {
                this.f26004i = 0;
                int[] iArr = this.f25994d;
                int i10 = this.f25992a - 1;
                iArr[i10] = iArr[i10] + 1;
                return i3;
            }
            throw new JsonDataException("Expected an int but was " + this.j + " at path " + getPath());
        }
        if (iF0 == 17) {
            this.f26005l = this.f26003h.readUtf8(this.k);
        } else if (iF0 == 9 || iF0 == 8) {
            String strL0 = iF0 == 9 ? l0(f25998n) : l0(f25997m);
            this.f26005l = strL0;
            try {
                int i11 = Integer.parseInt(strL0);
                this.f26004i = 0;
                int[] iArr2 = this.f25994d;
                int i12 = this.f25992a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return i11;
            } catch (NumberFormatException unused) {
            }
        } else if (iF0 != 11) {
            throw new JsonDataException("Expected an int but was " + B() + " at path " + getPath());
        }
        this.f26004i = 11;
        try {
            double d10 = Double.parseDouble(this.f26005l);
            int i13 = (int) d10;
            if (i13 != d10) {
                throw new JsonDataException("Expected an int but was " + this.f26005l + " at path " + getPath());
            }
            this.f26005l = null;
            this.f26004i = 0;
            int[] iArr3 = this.f25994d;
            int i14 = this.f25992a - 1;
            iArr3[i14] = iArr3[i14] + 1;
            return i13;
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f26005l + " at path " + getPath());
        }
    }

    public final String toString() {
        return "JsonReader(" + this.f26002g + ")";
    }

    @Override // com.squareup.moshi.n
    public final void v() {
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 7) {
            this.f26004i = 0;
            int[] iArr = this.f25994d;
            int i3 = this.f25992a - 1;
            iArr[i3] = iArr[i3] + 1;
            return;
        }
        throw new JsonDataException("Expected null but was " + B() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.n
    public final String w() throws IOException {
        String utf8;
        int iF0 = this.f26004i;
        if (iF0 == 0) {
            iF0 = f0();
        }
        if (iF0 == 10) {
            utf8 = m0();
        } else if (iF0 == 9) {
            utf8 = l0(f25998n);
        } else if (iF0 == 8) {
            utf8 = l0(f25997m);
        } else if (iF0 == 11) {
            utf8 = this.f26005l;
            this.f26005l = null;
        } else if (iF0 == 16) {
            utf8 = Long.toString(this.j);
        } else {
            if (iF0 != 17) {
                throw new JsonDataException("Expected a string but was " + B() + " at path " + getPath());
            }
            utf8 = this.f26003h.readUtf8(this.k);
        }
        this.f26004i = 0;
        int[] iArr = this.f25994d;
        int i3 = this.f25992a - 1;
        iArr[i3] = iArr[i3] + 1;
        return utf8;
    }

    public o(o oVar) {
        this.f25992a = oVar.f25992a;
        this.f25993b = (int[]) oVar.f25993b.clone();
        this.c = (String[]) oVar.c.clone();
        this.f25994d = (int[]) oVar.f25994d.clone();
        this.f25995e = oVar.f25995e;
        this.f25996f = oVar.f25996f;
        this.f26004i = 0;
        BufferedSource bufferedSourcePeek = oVar.f26002g.peek();
        this.f26002g = bufferedSourcePeek;
        this.f26003h = bufferedSourcePeek.getBuffer();
        this.f26004i = oVar.f26004i;
        this.j = oVar.j;
        this.k = oVar.k;
        this.f26005l = oVar.f26005l;
        try {
            bufferedSourcePeek.require(oVar.f26003h.size());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
