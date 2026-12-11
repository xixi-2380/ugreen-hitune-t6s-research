package com.alibaba.fastjson.parser;

import D0.c;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.util.ASMUtils;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import com.google.android.exoplayer2.AbstractC1141j;
import io.netty.util.internal.StringUtil;
import j$.util.DesugarTimeZone;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    public JSONScanner(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean charArrayCompare(String str, int i3, char[] cArr) {
        int length = cArr.length;
        if (length + i3 > str.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (cArr[i10] != str.charAt(i3 + i10)) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkDate(char c, char c10, char c11, char c12, char c13, char c14, int i3, int i10) {
        if (c >= '0' && c <= '9' && c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            if (c13 == '0') {
                if (c14 < '1' || c14 > '9') {
                    return false;
                }
            } else if (c13 != '1' || (c14 != '0' && c14 != '1' && c14 != '2')) {
                return false;
            }
            if (i3 == 48) {
                return i10 >= 49 && i10 <= 57;
            }
            if (i3 != 49 && i3 != 50) {
                return i3 == 51 && (i10 == 48 || i10 == 49);
            }
            if (i10 >= 48 && i10 <= 57) {
                return true;
            }
        }
        return false;
    }

    private boolean checkTime(char c, char c10, char c11, char c12, char c13, char c14) {
        if (c == '0') {
            if (c10 < '0' || c10 > '9') {
                return false;
            }
        } else {
            if (c != '1') {
                if (c == '2' && c10 >= '0' && c10 <= '4') {
                }
                return false;
            }
            if (c10 < '0' || c10 > '9') {
                return false;
            }
        }
        if (c11 < '0' || c11 > '5') {
            if (c11 != '6' || c12 != '0') {
                return false;
            }
        } else if (c12 < '0' || c12 > '9') {
            return false;
        }
        if (c13 < '0' || c13 > '5') {
            return c13 == '6' && c14 == '0';
        }
        return c14 >= '0' && c14 <= '9';
    }

    private void setCalendar(char c, char c10, char c11, char c12, char c13, char c14, char c15, char c16) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        calendar.set(1, (c12 - '0') + AbstractC1141j.a(c11, 48, 10, AbstractC1141j.a(c10, 48, 100, (c - '0') * 1000)));
        Calendar calendar2 = this.calendar;
        calendar2.set(2, ((c14 - '0') + ((c13 - '0') * 10)) - 1);
        Calendar calendar3 = this.calendar;
        calendar3.set(5, (c16 - '0') + ((c15 - '0') * 10));
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String addSymbol(int i3, int i10, int i11, SymbolTable symbolTable) {
        return symbolTable.addSymbol(this.text, i3, i10, i11);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void arrayCopy(int i3, char[] cArr, int i10, int i11) {
        this.text.getChars(i3, i11 + i3, cArr, i10);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public byte[] bytesValue() {
        if (this.token != 26) {
            return !this.hasSpecial ? IOUtils.decodeBase64(this.text, this.np + 1, this.sp) : IOUtils.decodeBase64(new String(this.sbuf, 0, this.sp));
        }
        int i3 = this.np + 1;
        int i10 = this.sp;
        if (i10 % 2 != 0) {
            throw new JSONException(B.b(i10, "illegal state. "));
        }
        int i11 = i10 / 2;
        byte[] bArr = new byte[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = (i12 * 2) + i3;
            char cCharAt = this.text.charAt(i13);
            char cCharAt2 = this.text.charAt(i13 + 1);
            char c = '7';
            int i14 = cCharAt - (cCharAt <= '9' ? '0' : '7');
            if (cCharAt2 <= '9') {
                c = '0';
            }
            bArr[i12] = (byte) ((i14 << 4) | (cCharAt2 - c));
        }
        return bArr;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char charAt(int i3) {
        return i3 >= this.len ? JSONLexer.EOI : this.text.charAt(i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void copyTo(int i3, int i10, char[] cArr) {
        this.text.getChars(i3, i10 + i3, cArr, 0);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i3 = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i3--;
        }
        if (i3 > 65535) {
            throw new JSONException("decimal overflow");
        }
        int i10 = this.np;
        char[] cArr = this.sbuf;
        if (i3 < cArr.length) {
            this.text.getChars(i10, i10 + i3, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i3, MathContext.UNLIMITED);
        }
        char[] cArr2 = new char[i3];
        this.text.getChars(i10, i10 + i3, cArr2, 0);
        return new BigDecimal(cArr2, 0, i3, MathContext.UNLIMITED);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final int indexOf(char c, int i3) {
        return this.text.indexOf(c, i3);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String info() {
        StringBuilder sb2 = new StringBuilder();
        int i3 = 1;
        int i10 = 1;
        int i11 = 0;
        while (i11 < this.bp) {
            if (this.text.charAt(i11) == '\n') {
                i3++;
                i10 = 1;
            }
            i11++;
            i10++;
        }
        sb2.append("pos ");
        d.B(sb2, this.bp, ", line ", i3, ", column ");
        sb2.append(i10);
        if (this.text.length() < 65535) {
            sb2.append(this.text);
        } else {
            sb2.append(this.text.substring(0, 65535));
        }
        return sb2.toString();
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean isEOF() {
        int i3 = this.bp;
        int i10 = this.len;
        return i3 == i10 || (this.ch == 26 && i3 + 1 >= i10);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean matchField2(char[] cArr) {
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (!charArrayCompare(cArr)) {
            this.matchStat = -2;
            return false;
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt = this.text.charAt(length);
        while (JSONLexerBase.isWhitespace(cCharAt)) {
            cCharAt = this.text.charAt(i3);
            i3++;
        }
        if (cCharAt != ':') {
            this.matchStat = -2;
            return false;
        }
        this.bp = i3;
        this.ch = charAt(i3);
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final char next() {
        int i3 = this.bp + 1;
        this.bp = i3;
        char cCharAt = i3 >= this.len ? JSONLexer.EOI : this.text.charAt(i3);
        this.ch = cCharAt;
        return cCharAt;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String numberString() {
        char cCharAt = charAt((this.np + this.sp) - 1);
        int i3 = this.sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i3--;
        }
        return subString(this.np, i3);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0104  */
    /* JADX WARN: Code duplicated, block: B:64:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x0120  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanDate(char c) {
        Date date;
        char cCharAt;
        long j;
        Date date2;
        char cCharAt2;
        char cCharAt3;
        boolean z10 = false;
        this.matchStat = 0;
        int i3 = this.bp;
        char c10 = this.ch;
        int i10 = i3 + 1;
        char cCharAt4 = charAt(i3);
        Date date3 = null;
        if (cCharAt4 != '\"') {
            char c11 = '9';
            char c12 = '0';
            if (cCharAt4 != '-' && (cCharAt4 < '0' || cCharAt4 > '9')) {
                if (cCharAt4 == 'n') {
                    int i11 = i3 + 2;
                    if (charAt(i10) == 'u') {
                        int i12 = i3 + 3;
                        if (charAt(i11) == 'l') {
                            int i13 = i3 + 4;
                            if (charAt(i12) == 'l') {
                                cCharAt = charAt(i13);
                                this.bp = i13;
                                date2 = null;
                                date = null;
                            }
                        }
                    }
                }
                this.bp = i3;
                this.ch = c10;
                this.matchStat = -1;
                return null;
            }
            if (cCharAt4 == '-') {
                cCharAt4 = charAt(i10);
                i10 = i3 + 2;
                z10 = true;
            }
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                date = null;
                cCharAt = cCharAt4;
                j = 0;
            } else {
                j = cCharAt4 - '0';
                while (true) {
                    int i14 = i10 + 1;
                    date = date3;
                    cCharAt2 = charAt(i10);
                    if (cCharAt2 < c12 || cCharAt2 > c11) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt2 - '0'));
                    i10 = i14;
                    date3 = date;
                    c11 = '9';
                    c12 = '0';
                }
                if (cCharAt2 == ',' || cCharAt2 == ']') {
                    this.bp = i10;
                }
                cCharAt = cCharAt2;
            }
            if (j < 0) {
                this.bp = i3;
                this.ch = c10;
                this.matchStat = -1;
                return date;
            }
            if (z10) {
                j = -j;
            }
            date2 = new Date(j);
            if (cCharAt == ',') {
                int i15 = this.bp + 1;
                this.bp = i15;
                this.ch = charAt(i15);
                this.matchStat = 3;
                return date2;
            }
            int i16 = this.bp + 1;
            this.bp = i16;
            cCharAt3 = charAt(i16);
            if (cCharAt3 == ',') {
                this.token = 16;
                int i17 = this.bp + 1;
                this.bp = i17;
                this.ch = charAt(i17);
            } else if (cCharAt3 == ']') {
                this.token = 15;
                int i18 = this.bp + 1;
                this.bp = i18;
                this.ch = charAt(i18);
            } else if (cCharAt3 == '}') {
                this.token = 13;
                int i19 = this.bp + 1;
                this.bp = i19;
                this.ch = charAt(i19);
            } else {
                if (cCharAt3 == 26) {
                    this.bp = i3;
                    this.ch = c10;
                    this.matchStat = -1;
                    return date;
                }
                this.ch = JSONLexer.EOI;
                this.token = 20;
            }
            this.matchStat = 4;
            return date2;
        }
        int iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, i10);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        this.bp = i10;
        if (!scanISO8601DateIfMatch(false, iIndexOf - i10)) {
            this.bp = i3;
            this.ch = c10;
            this.matchStat = -1;
            return null;
        }
        date2 = this.calendar.getTime();
        cCharAt = charAt(iIndexOf + 1);
        this.bp = i3;
        while (cCharAt != ',' && cCharAt != ']') {
            if (!JSONLexerBase.isWhitespace(cCharAt)) {
                this.bp = i3;
                this.ch = c10;
                this.matchStat = -1;
                return null;
            }
            int i20 = iIndexOf + 1;
            char cCharAt5 = charAt(iIndexOf + 2);
            iIndexOf = i20;
            cCharAt = cCharAt5;
        }
        this.bp = iIndexOf + 1;
        this.ch = cCharAt;
        date = null;
        if (cCharAt == ',') {
            int i110 = this.bp + 1;
            this.bp = i110;
            this.ch = charAt(i110);
            this.matchStat = 3;
            return date2;
        }
        int i111 = this.bp + 1;
        this.bp = i111;
        cCharAt3 = charAt(i111);
        if (cCharAt3 == ',') {
            this.token = 16;
            int i112 = this.bp + 1;
            this.bp = i112;
            this.ch = charAt(i112);
        } else if (cCharAt3 == ']') {
            this.token = 15;
            int i113 = this.bp + 1;
            this.bp = i113;
            this.ch = charAt(i113);
        } else if (cCharAt3 == '}') {
            this.token = 13;
            int i114 = this.bp + 1;
            this.bp = i114;
            this.ch = charAt(i114);
        } else {
            if (cCharAt3 == 26) {
                this.bp = i3;
                this.ch = c10;
                this.matchStat = -1;
                return date;
            }
            this.ch = JSONLexer.EOI;
            this.token = 20;
        }
        this.matchStat = 4;
        return date2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public double scanDouble(char c) {
        int i3;
        char cCharAt;
        boolean z10;
        long j;
        long j2;
        int i10;
        int i11;
        int i12;
        double d10;
        int i13;
        char cCharAt2;
        this.matchStat = 0;
        int i14 = this.bp;
        int i15 = i14 + 1;
        char cCharAt3 = charAt(i14);
        boolean z11 = cCharAt3 == '\"';
        if (z11) {
            cCharAt3 = charAt(i15);
            i15 = i14 + 2;
        }
        boolean z12 = cCharAt3 == '-';
        if (z12) {
            cCharAt3 = charAt(i15);
            i15++;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            boolean z13 = z11;
            if (cCharAt3 == 'n') {
                int i16 = i15 + 1;
                if (charAt(i15) == 'u') {
                    int i17 = i15 + 2;
                    if (charAt(i16) == 'l') {
                        int i18 = i15 + 3;
                        if (charAt(i17) == 'l') {
                            this.matchStat = 5;
                            int i19 = i15 + 4;
                            char cCharAt4 = charAt(i18);
                            if (z13 && cCharAt4 == '\"') {
                                cCharAt4 = charAt(i19);
                                i19 = i15 + 5;
                            }
                            while (cCharAt4 != ',') {
                                if (cCharAt4 == ']') {
                                    this.bp = i19;
                                    this.ch = charAt(i19);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0.0d;
                                }
                                if (!JSONLexerBase.isWhitespace(cCharAt4)) {
                                    this.matchStat = -1;
                                    return 0.0d;
                                }
                                int i20 = i19 + 1;
                                char cCharAt5 = charAt(i19);
                                i19 = i20;
                                cCharAt4 = cCharAt5;
                            }
                            this.bp = i19;
                            this.ch = charAt(i19);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0.0d;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0.0d;
        }
        long j3 = cCharAt3 - '0';
        while (true) {
            i3 = i15 + 1;
            cCharAt = charAt(i15);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j3 = (j3 * 10) + ((long) (cCharAt - '0'));
            i15 = i3;
        }
        if (cCharAt == '.') {
            int i21 = i15 + 2;
            char cCharAt6 = charAt(i3);
            if (cCharAt6 < '0' || cCharAt6 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            boolean z14 = true;
            long j9 = (j3 * 10) + ((long) (cCharAt6 - '0'));
            long j10 = 10;
            while (true) {
                i13 = i21 + 1;
                cCharAt2 = charAt(i21);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                j9 = (j9 * 10) + ((long) (cCharAt2 - '0'));
                j10 *= 10;
                i21 = i13;
                z14 = z14;
            }
            long j11 = j10;
            i3 = i13;
            cCharAt = cCharAt2;
            z10 = z14;
            j = j9;
            j2 = j11;
        } else {
            z10 = true;
            j = j3;
            j2 = 1;
        }
        boolean z15 = (cCharAt == 'e' || cCharAt == 'E') ? z10 : false;
        if (z15) {
            int i22 = i3 + 1;
            char cCharAt7 = charAt(i3);
            if (cCharAt7 == '+' || cCharAt7 == '-') {
                i3 += 2;
                cCharAt = charAt(i22);
            } else {
                i3 = i22;
                cCharAt = cCharAt7;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                char cCharAt8 = charAt(i3);
                i3++;
                cCharAt = cCharAt8;
            }
        }
        if (!z11) {
            i10 = this.bp;
            int i23 = i3;
            i11 = (i3 - i10) - 1;
            i12 = i23;
        } else {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0.0d;
            }
            int i24 = i3 + 1;
            char cCharAt9 = charAt(i3);
            i10 = this.bp + 1;
            i11 = (i24 - i10) - 2;
            i12 = i24;
            cCharAt = cCharAt9;
        }
        if (z15 || i11 >= 18) {
            d10 = Double.parseDouble(subString(i10, i11));
        } else {
            d10 = j / j2;
            if (z12) {
                d10 = -d10;
            }
        }
        if (cCharAt != c) {
            this.matchStat = -1;
            return d10;
        }
        this.bp = i12;
        this.ch = charAt(i12);
        this.matchStat = 3;
        this.token = 16;
        return d10;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0165  */
    /* JADX WARN: Code duplicated, block: B:104:0x016b A[LOOP:0: B:78:0x00ed->B:104:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0147  */
    /* JADX WARN: Code duplicated, block: B:97:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x0158 A[LOOP:1: B:85:0x0111->B:99:0x0158, LOOP_END] */
    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean scanFieldBoolean(char[] cArr) {
        char cCharAt;
        boolean z10;
        char cCharAt2;
        this.matchStat = 0;
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return false;
        }
        int i3 = this.bp;
        int length = cArr.length + i3;
        int i10 = length + 1;
        char cCharAt3 = charAt(length);
        boolean z11 = cCharAt3 == '\"';
        if (z11) {
            cCharAt3 = charAt(i10);
            i10 = length + 2;
        }
        if (cCharAt3 != 't') {
            if (cCharAt3 == 'f') {
                int i11 = i10 + 1;
                if (charAt(i10) != 'a') {
                    this.matchStat = -1;
                    return false;
                }
                int i12 = i10 + 2;
                if (charAt(i11) != 'l') {
                    this.matchStat = -1;
                    return false;
                }
                int i13 = i10 + 3;
                if (charAt(i12) != 's') {
                    this.matchStat = -1;
                    return false;
                }
                int i14 = i10 + 4;
                if (charAt(i13) != 'e') {
                    this.matchStat = -1;
                    return false;
                }
                if (z11) {
                    int i15 = i10 + 5;
                    if (charAt(i14) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i14 = i15;
                }
                this.bp = i14;
                cCharAt = charAt(i14);
            } else if (cCharAt3 == '1') {
                if (z11) {
                    int i16 = i10 + 1;
                    if (charAt(i10) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i10 = i16;
                }
                this.bp = i10;
                cCharAt = charAt(i10);
            } else {
                if (cCharAt3 != '0') {
                    this.matchStat = -1;
                    return false;
                }
                if (z11) {
                    int i17 = i10 + 1;
                    if (charAt(i10) != '\"') {
                        this.matchStat = -1;
                        return false;
                    }
                    i10 = i17;
                }
                this.bp = i10;
                cCharAt = charAt(i10);
            }
            z10 = false;
            while (cCharAt != ',') {
                if (cCharAt == '}') {
                    int i18 = this.bp + 1;
                    this.bp = i18;
                    cCharAt2 = charAt(i18);
                    while (cCharAt2 != ',') {
                        if (cCharAt2 == ']') {
                            this.token = 15;
                            int i19 = this.bp + 1;
                            this.bp = i19;
                            this.ch = charAt(i19);
                        } else if (cCharAt2 == '}') {
                            this.token = 13;
                            int i20 = this.bp + 1;
                            this.bp = i20;
                            this.ch = charAt(i20);
                        } else if (cCharAt2 == 26) {
                            this.token = 20;
                        } else {
                            if (JSONLexerBase.isWhitespace(cCharAt2)) {
                                this.matchStat = -1;
                                return false;
                            }
                            int i21 = this.bp + 1;
                            this.bp = i21;
                            cCharAt2 = charAt(i21);
                        }
                        this.matchStat = 4;
                        return z10;
                    }
                    this.token = 16;
                    int i22 = this.bp + 1;
                    this.bp = i22;
                    this.ch = charAt(i22);
                    this.matchStat = 4;
                    return z10;
                }
                if (JSONLexerBase.isWhitespace(cCharAt)) {
                    this.bp = i3;
                    charAt(i3);
                    this.matchStat = -1;
                    return false;
                }
                int i23 = this.bp + 1;
                this.bp = i23;
                cCharAt = charAt(i23);
            }
            int i24 = this.bp + 1;
            this.bp = i24;
            this.ch = charAt(i24);
            this.matchStat = 3;
            this.token = 16;
            return z10;
        }
        int i25 = i10 + 1;
        if (charAt(i10) != 'r') {
            this.matchStat = -1;
            return false;
        }
        int i26 = i10 + 2;
        if (charAt(i25) != 'u') {
            this.matchStat = -1;
            return false;
        }
        int i27 = i10 + 3;
        if (charAt(i26) != 'e') {
            this.matchStat = -1;
            return false;
        }
        if (z11) {
            int i28 = i10 + 4;
            if (charAt(i27) != '\"') {
                this.matchStat = -1;
                return false;
            }
            i27 = i28;
        }
        this.bp = i27;
        cCharAt = charAt(i27);
        z10 = true;
        while (cCharAt != ',') {
            if (cCharAt == '}') {
                int i110 = this.bp + 1;
                this.bp = i110;
                cCharAt2 = charAt(i110);
                while (cCharAt2 != ',') {
                    if (cCharAt2 == ']') {
                        this.token = 15;
                        int i111 = this.bp + 1;
                        this.bp = i111;
                        this.ch = charAt(i111);
                    } else if (cCharAt2 == '}') {
                        this.token = 13;
                        int i29 = this.bp + 1;
                        this.bp = i29;
                        this.ch = charAt(i29);
                    } else if (cCharAt2 == 26) {
                        this.token = 20;
                    } else {
                        if (JSONLexerBase.isWhitespace(cCharAt2)) {
                            this.matchStat = -1;
                            return false;
                        }
                        int i210 = this.bp + 1;
                        this.bp = i210;
                        cCharAt2 = charAt(i210);
                    }
                    this.matchStat = 4;
                    return z10;
                }
                this.token = 16;
                int i211 = this.bp + 1;
                this.bp = i211;
                this.ch = charAt(i211);
                this.matchStat = 4;
                return z10;
            }
            if (JSONLexerBase.isWhitespace(cCharAt)) {
                this.bp = i3;
                charAt(i3);
                this.matchStat = -1;
                return false;
            }
            int i212 = this.bp + 1;
            this.bp = i212;
            cCharAt = charAt(i212);
        }
        int i213 = this.bp + 1;
        this.bp = i213;
        this.ch = charAt(i213);
        this.matchStat = 3;
        this.token = 16;
        return z10;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Date scanFieldDate(char[] cArr) {
        Date date;
        char cCharAt;
        long j;
        Date date2;
        char cCharAt2;
        boolean z10 = false;
        this.matchStat = 0;
        int i3 = this.bp;
        char c = this.ch;
        Date date3 = null;
        if (!charArrayCompare(this.text, i3, cArr)) {
            this.matchStat = -2;
            return null;
        }
        int length = this.bp + cArr.length;
        int i10 = length + 1;
        char cCharAt3 = charAt(length);
        boolean z11 = true;
        if (cCharAt3 == '\"') {
            int iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, i10);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            this.bp = i10;
            if (!scanISO8601DateIfMatch(false, iIndexOf - i10)) {
                this.bp = i3;
                this.matchStat = -1;
                return null;
            }
            date2 = this.calendar.getTime();
            cCharAt2 = charAt(iIndexOf + 1);
            this.bp = i3;
            while (cCharAt2 != ',' && cCharAt2 != '}') {
                if (!JSONLexerBase.isWhitespace(cCharAt2)) {
                    this.matchStat = -1;
                    return null;
                }
                int i11 = iIndexOf + 1;
                char cCharAt4 = charAt(iIndexOf + 2);
                iIndexOf = i11;
                cCharAt2 = cCharAt4;
            }
            this.bp = iIndexOf + 1;
            this.ch = cCharAt2;
            date = null;
        } else {
            char c10 = '9';
            if (cCharAt3 != '-' && (cCharAt3 < '0' || cCharAt3 > '9')) {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt3 == '-') {
                cCharAt3 = charAt(i10);
                i10 = length + 2;
                z10 = true;
            }
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                date = null;
                cCharAt = cCharAt3;
                j = 0;
            } else {
                j = cCharAt3 - '0';
                while (true) {
                    int i12 = i10 + 1;
                    date = date3;
                    cCharAt = charAt(i10);
                    if (cCharAt < '0' || cCharAt > c10) {
                        break;
                    }
                    j = (j * 10) + ((long) (cCharAt - '0'));
                    z11 = z11;
                    i10 = i12;
                    date3 = date;
                    c10 = '9';
                }
                if (cCharAt == ',' || cCharAt == '}') {
                    this.bp = i10;
                }
            }
            if (j < 0) {
                this.matchStat = -1;
                return date;
            }
            if (z10) {
                j = -j;
            }
            date2 = new Date(j);
            cCharAt2 = cCharAt;
        }
        if (cCharAt2 == ',') {
            int i13 = this.bp + 1;
            this.bp = i13;
            this.ch = charAt(i13);
            this.matchStat = 3;
            this.token = 16;
            return date2;
        }
        int i14 = this.bp + 1;
        this.bp = i14;
        char cCharAt5 = charAt(i14);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i15 = this.bp + 1;
            this.bp = i15;
            this.ch = charAt(i15);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i16 = this.bp + 1;
            this.bp = i16;
            this.ch = charAt(i16);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i17 = this.bp + 1;
            this.bp = i17;
            this.ch = charAt(i17);
        } else {
            if (cCharAt5 != 26) {
                this.bp = i3;
                this.ch = c;
                this.matchStat = -1;
                return date;
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return date2;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int scanFieldInt(char[] cArr) {
        int i3;
        char cCharAt;
        this.matchStat = 0;
        int i10 = this.bp;
        char c = this.ch;
        if (!charArrayCompare(this.text, i10, cArr)) {
            this.matchStat = -2;
            return 0;
        }
        int length = this.bp + cArr.length;
        int i11 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z10 = cCharAt2 == '\"';
        if (z10) {
            cCharAt2 = charAt(i11);
            i11 = length + 2;
        }
        boolean z11 = cCharAt2 == '-';
        if (z11) {
            cCharAt2 = charAt(i11);
            i11++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i12 = cCharAt2 - '0';
        while (true) {
            i3 = i11 + 1;
            cCharAt = charAt(i11);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            int i13 = i12 * 10;
            if (i13 < i12) {
                this.matchStat = -1;
                return 0;
            }
            i12 = (cCharAt - '0') + i13;
            i11 = i3;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if (i12 < 0) {
            this.matchStat = -1;
            return 0;
        }
        if (z10) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0;
            }
            int i14 = i11 + 2;
            cCharAt = charAt(i3);
            i3 = i14;
        }
        while (cCharAt != ',' && cCharAt != '}') {
            if (!JSONLexerBase.isWhitespace(cCharAt)) {
                this.matchStat = -1;
                return 0;
            }
            int i15 = i3 + 1;
            cCharAt = charAt(i3);
            i3 = i15;
        }
        this.bp = i3 - 1;
        if (cCharAt == ',') {
            this.bp = i3;
            this.ch = charAt(i3);
            this.matchStat = 3;
            this.token = 16;
            if (z11) {
                return -i12;
            }
        } else {
            if (cCharAt == '}') {
                this.bp = i3;
                char cCharAt3 = charAt(i3);
                while (true) {
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i16 = this.bp + 1;
                        this.bp = i16;
                        this.ch = charAt(i16);
                        break;
                    }
                    if (cCharAt3 == ']') {
                        this.token = 15;
                        int i17 = this.bp + 1;
                        this.bp = i17;
                        this.ch = charAt(i17);
                        break;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        int i18 = this.bp + 1;
                        this.bp = i18;
                        this.ch = charAt(i18);
                        break;
                    }
                    if (cCharAt3 == 26) {
                        this.token = 20;
                        break;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.bp = i10;
                        this.ch = c;
                        this.matchStat = -1;
                        return 0;
                    }
                    int i19 = this.bp + 1;
                    this.bp = i19;
                    cCharAt3 = charAt(i19);
                }
                this.matchStat = 4;
            }
            if (z11) {
                return -i12;
            }
        }
        return i12;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldLong(char[] cArr) {
        int i3;
        long j;
        char cCharAt;
        boolean z10 = false;
        this.matchStat = 0;
        int i10 = this.bp;
        char c = this.ch;
        long j2 = 0;
        if (!charArrayCompare(this.text, i10, cArr)) {
            this.matchStat = -2;
            return 0L;
        }
        int length = this.bp + cArr.length;
        int i11 = length + 1;
        char cCharAt2 = charAt(length);
        boolean z11 = cCharAt2 == '\"';
        if (z11) {
            cCharAt2 = charAt(i11);
            i11 = length + 2;
        }
        if (cCharAt2 == '-') {
            cCharAt2 = charAt(i11);
            i11++;
            z10 = true;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            this.bp = i10;
            this.ch = c;
            this.matchStat = -1;
            return 0L;
        }
        long j3 = cCharAt2 - '0';
        while (true) {
            i3 = i11 + 1;
            j = j2;
            cCharAt = charAt(i11);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j3 = (j3 * 10) + ((long) (cCharAt - '0'));
            i11 = i3;
            j2 = j;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return j;
        }
        if (z11) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return j;
            }
            cCharAt = charAt(i3);
            i3 = i11 + 2;
        }
        if (cCharAt == ',' || cCharAt == '}') {
            this.bp = i3 - 1;
        }
        if (j3 < j && (j3 != Long.MIN_VALUE || !z10)) {
            this.bp = i10;
            this.ch = c;
            this.matchStat = -1;
            return j;
        }
        while (cCharAt != ',') {
            if (cCharAt == '}') {
                int i12 = this.bp + 1;
                this.bp = i12;
                char cCharAt3 = charAt(i12);
                while (true) {
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i13 = this.bp + 1;
                        this.bp = i13;
                        this.ch = charAt(i13);
                        break;
                    }
                    if (cCharAt3 == ']') {
                        this.token = 15;
                        int i14 = this.bp + 1;
                        this.bp = i14;
                        this.ch = charAt(i14);
                        break;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        int i15 = this.bp + 1;
                        this.bp = i15;
                        this.ch = charAt(i15);
                        break;
                    }
                    if (cCharAt3 == 26) {
                        this.token = 20;
                        break;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.bp = i10;
                        this.ch = c;
                        this.matchStat = -1;
                        return j;
                    }
                    int i16 = this.bp + 1;
                    this.bp = i16;
                    cCharAt3 = charAt(i16);
                }
                this.matchStat = 4;
                if (z10) {
                    return -j3;
                }
                return j3;
            }
            if (!JSONLexerBase.isWhitespace(cCharAt)) {
                this.matchStat = -1;
                return j;
            }
            this.bp = i3;
            char cCharAt4 = charAt(i3);
            i3++;
            cCharAt = cCharAt4;
        }
        int i17 = this.bp + 1;
        this.bp = i17;
        this.ch = charAt(i17);
        this.matchStat = 3;
        this.token = 16;
        if (z10) {
            return -j3;
        }
        return j3;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String scanFieldString(char[] cArr) {
        this.matchStat = 0;
        int i3 = this.bp;
        char c = this.ch;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return stringDefaultValue();
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i10 = length + 1;
        char cCharAt = charAt(length);
        int i11 = 0;
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                i11++;
                int i12 = i10 + 1;
                char cCharAt2 = charAt(i10);
                i10 = i12;
                cCharAt = cCharAt2;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return stringDefaultValue();
            }
        }
        int iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, i10);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str");
        }
        String strSubString = subString(i10, iIndexOf - i10);
        if (strSubString.indexOf(92) != -1) {
            while (true) {
                int i13 = 0;
                for (int i14 = iIndexOf - 1; i14 >= 0 && charAt(i14) == '\\'; i14--) {
                    i13++;
                }
                if (i13 % 2 == 0) {
                    break;
                }
                iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, iIndexOf + 1);
            }
            int i15 = this.bp;
            int length2 = iIndexOf - (((cArr.length + i15) + 1) + i11);
            strSubString = JSONLexerBase.readString(sub_chars(c.a(i15, cArr.length, 1, i11), length2), length2);
        }
        if ((this.features & Feature.TrimStringFieldValue.mask) != 0) {
            strSubString = strSubString.trim();
        }
        char cCharAt3 = charAt(iIndexOf + 1);
        while (cCharAt3 != ',' && cCharAt3 != '}') {
            if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                this.matchStat = -1;
                return stringDefaultValue();
            }
            char cCharAt4 = charAt(iIndexOf + 2);
            iIndexOf++;
            cCharAt3 = cCharAt4;
        }
        this.bp = iIndexOf + 1;
        this.ch = cCharAt3;
        if (cCharAt3 == ',') {
            int i16 = iIndexOf + 2;
            this.bp = i16;
            this.ch = charAt(i16);
            this.matchStat = 3;
            return strSubString;
        }
        int i17 = iIndexOf + 2;
        this.bp = i17;
        char cCharAt5 = charAt(i17);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i18 = this.bp + 1;
            this.bp = i18;
            this.ch = charAt(i18);
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i19 = this.bp + 1;
            this.bp = i19;
            this.ch = charAt(i19);
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i20 = this.bp + 1;
            this.bp = i20;
            this.ch = charAt(i20);
        } else {
            if (cCharAt5 != 26) {
                this.bp = i3;
                this.ch = c;
                this.matchStat = -1;
                return stringDefaultValue();
            }
            this.token = 20;
        }
        this.matchStat = 4;
        return strSubString;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public Collection<String> scanFieldStringArray(char[] cArr, Class<?> cls) {
        boolean z10;
        int i3;
        char cCharAt;
        int i10;
        char cCharAt2;
        this.matchStat = 0;
        while (true) {
            char c = this.ch;
            if (c != '\n' && c != ' ') {
                break;
            }
            int i11 = this.bp + 1;
            this.bp = i11;
            this.ch = i11 >= this.len ? (char) 26 : this.text.charAt(i11);
        }
        if (!charArrayCompare(this.text, this.bp, cArr)) {
            this.matchStat = -2;
            return null;
        }
        Collection<String> collectionNewCollectionByType = newCollectionByType(cls);
        int i12 = this.bp;
        char c10 = this.ch;
        int length = cArr.length + i12;
        int i13 = length + 1;
        if (charAt(length) == '[') {
            int i14 = length + 2;
            char cCharAt3 = charAt(i13);
            while (true) {
                if (cCharAt3 == '\"') {
                    int iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, i14);
                    if (iIndexOf == -1) {
                        throw new JSONException("unclosed str");
                    }
                    String strSubString = subString(i14, iIndexOf - i14);
                    z10 = true;
                    if (strSubString.indexOf(92) != -1) {
                        while (true) {
                            int i15 = 0;
                            for (int i16 = iIndexOf - 1; i16 >= 0 && charAt(i16) == '\\'; i16--) {
                                i15++;
                            }
                            if (i15 % 2 == 0) {
                                break;
                            }
                            iIndexOf = indexOf(StringUtil.DOUBLE_QUOTE, iIndexOf + 1);
                        }
                        int i17 = iIndexOf - i14;
                        strSubString = JSONLexerBase.readString(sub_chars(i14, i17), i17);
                    }
                    int i18 = iIndexOf + 1;
                    i10 = iIndexOf + 2;
                    cCharAt2 = charAt(i18);
                    collectionNewCollectionByType.add(strSubString);
                } else {
                    z10 = true;
                    if (cCharAt3 != 'n' || !this.text.startsWith("ull", i14)) {
                        if (cCharAt3 != ']' || collectionNewCollectionByType.size() != 0) {
                            this.matchStat = -1;
                            return null;
                        }
                        cCharAt = charAt(i14);
                        i3 = i14 + 1;
                        break;
                    }
                    i10 = i14 + 4;
                    cCharAt2 = charAt(i14 + 3);
                    collectionNewCollectionByType.add(null);
                }
                if (cCharAt2 != ',') {
                    if (cCharAt2 != ']') {
                        this.matchStat = -1;
                        return null;
                    }
                    i3 = i10 + 1;
                    cCharAt = charAt(i10);
                    while (JSONLexerBase.isWhitespace(cCharAt)) {
                        cCharAt = charAt(i3);
                        i3++;
                    }
                    break;
                }
                i14 = i10 + 1;
                cCharAt3 = charAt(i10);
            }
        } else {
            z10 = true;
            if (!this.text.startsWith("ull", i13)) {
                this.matchStat = -1;
                return null;
            }
            int i19 = length + 4;
            i3 = length + 5;
            cCharAt = charAt(i19);
            collectionNewCollectionByType = null;
        }
        this.bp = i3;
        if (cCharAt == ',') {
            this.ch = charAt(i3);
            this.matchStat = 3;
            return collectionNewCollectionByType;
        }
        if (cCharAt != '}') {
            this.ch = c10;
            this.bp = i12;
            this.matchStat = -1;
            return null;
        }
        char cCharAt4 = charAt(i3);
        while (cCharAt4 != ',') {
            if (cCharAt4 == ']') {
                this.token = 15;
                int i20 = this.bp + 1;
                this.bp = i20;
                this.ch = charAt(i20);
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i21 = this.bp + 1;
                this.bp = i21;
                this.ch = charAt(i21);
            } else if (cCharAt4 == 26) {
                this.token = 20;
                this.ch = cCharAt4;
            } else {
                boolean z11 = false;
                while (JSONLexerBase.isWhitespace(cCharAt4)) {
                    int i22 = i3 + 1;
                    char cCharAt5 = charAt(i3);
                    this.bp = i22;
                    cCharAt4 = cCharAt5;
                    i3 = i22;
                    z11 = z10;
                }
                if (!z11) {
                    this.matchStat = -1;
                    return null;
                }
            }
            this.matchStat = 4;
            return collectionNewCollectionByType;
        }
        this.token = 16;
        int i23 = this.bp + 1;
        this.bp = i23;
        this.ch = charAt(i23);
        this.matchStat = 4;
        return collectionNewCollectionByType;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public long scanFieldSymbol(char[] cArr) {
        this.matchStat = 0;
        while (!charArrayCompare(this.text, this.bp, cArr)) {
            if (!JSONLexerBase.isWhitespace(this.ch)) {
                this.matchStat = -2;
                return 0L;
            }
            next();
            while (JSONLexerBase.isWhitespace(this.ch)) {
                next();
            }
        }
        int length = this.bp + cArr.length;
        int i3 = length + 1;
        char cCharAt = charAt(length);
        if (cCharAt != '\"') {
            while (JSONLexerBase.isWhitespace(cCharAt)) {
                cCharAt = charAt(i3);
                i3++;
            }
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0L;
            }
        }
        long j = TypeUtils.fnv1a_64_magic_hashcode;
        while (true) {
            int i10 = i3 + 1;
            char cCharAt2 = charAt(i3);
            if (cCharAt2 == '\"') {
                this.bp = i10;
                char cCharAt3 = charAt(i10);
                this.ch = cCharAt3;
                while (cCharAt3 != ',') {
                    if (cCharAt3 == '}') {
                        next();
                        skipWhitespace();
                        char current = getCurrent();
                        if (current == ',') {
                            this.token = 16;
                            int i11 = this.bp + 1;
                            this.bp = i11;
                            this.ch = charAt(i11);
                        } else if (current == ']') {
                            this.token = 15;
                            int i12 = this.bp + 1;
                            this.bp = i12;
                            this.ch = charAt(i12);
                        } else if (current == '}') {
                            this.token = 13;
                            int i13 = this.bp + 1;
                            this.bp = i13;
                            this.ch = charAt(i13);
                        } else {
                            if (current != 26) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            this.token = 20;
                        }
                        this.matchStat = 4;
                        return j;
                    }
                    if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    int i14 = this.bp + 1;
                    this.bp = i14;
                    cCharAt3 = charAt(i14);
                }
                int i15 = this.bp + 1;
                this.bp = i15;
                this.ch = charAt(i15);
                this.matchStat = 3;
                return j;
            }
            if (i10 > this.len) {
                this.matchStat = -1;
                return 0L;
            }
            j = (j ^ ((long) cCharAt2)) * TypeUtils.fnv1a_64_magic_prime;
            i3 = i10;
        }
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final int scanInt(char c) {
        int i3;
        char cCharAt;
        this.matchStat = 0;
        int i10 = this.bp;
        int i11 = i10 + 1;
        char cCharAt2 = charAt(i10);
        while (JSONLexerBase.isWhitespace(cCharAt2)) {
            cCharAt2 = charAt(i11);
            i11++;
        }
        boolean z10 = cCharAt2 == '\"';
        if (z10) {
            cCharAt2 = charAt(i11);
            i11++;
        }
        boolean z11 = cCharAt2 == '-';
        if (z11) {
            cCharAt2 = charAt(i11);
            i11++;
        }
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            if (cCharAt2 == 'n') {
                int i12 = i11 + 1;
                if (charAt(i11) == 'u') {
                    int i13 = i11 + 2;
                    if (charAt(i12) == 'l') {
                        int i14 = i11 + 3;
                        if (charAt(i13) == 'l') {
                            this.matchStat = 5;
                            int i15 = i11 + 4;
                            char cCharAt3 = charAt(i14);
                            if (z10 && cCharAt3 == '\"') {
                                cCharAt3 = charAt(i15);
                                i15 = i11 + 5;
                            }
                            while (cCharAt3 != ',') {
                                if (cCharAt3 == ']') {
                                    this.bp = i15;
                                    this.ch = charAt(i15);
                                    this.matchStat = 5;
                                    this.token = 15;
                                    return 0;
                                }
                                if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                                    this.matchStat = -1;
                                    return 0;
                                }
                                char cCharAt4 = charAt(i15);
                                i15++;
                                cCharAt3 = cCharAt4;
                            }
                            this.bp = i15;
                            this.ch = charAt(i15);
                            this.matchStat = 5;
                            this.token = 16;
                            return 0;
                        }
                    }
                }
            }
            this.matchStat = -1;
            return 0;
        }
        int i16 = cCharAt2 - '0';
        while (true) {
            i3 = i11 + 1;
            cCharAt = charAt(i11);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            int i17 = i16 * 10;
            if (i17 < i16) {
                throw new JSONException("parseInt error : " + subString(i10, i11));
            }
            i16 = (cCharAt - '0') + i17;
            i11 = i3;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if (z10) {
            if (cCharAt != '\"') {
                this.matchStat = -1;
                return 0;
            }
            cCharAt = charAt(i3);
            i3 = i11 + 2;
        }
        if (i16 < 0) {
            this.matchStat = -1;
            return 0;
        }
        while (cCharAt != c) {
            if (!JSONLexerBase.isWhitespace(cCharAt)) {
                this.matchStat = -1;
                if (z11) {
                    return -i16;
                }
                return i16;
            }
            cCharAt = charAt(i3);
            i3++;
        }
        this.bp = i3;
        this.ch = charAt(i3);
        this.matchStat = 3;
        this.token = 16;
        if (z11) {
            return -i16;
        }
        return i16;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public long scanLong(char c) {
        int i3;
        char cCharAt;
        this.matchStat = 0;
        int i10 = this.bp;
        int i11 = i10 + 1;
        char cCharAt2 = charAt(i10);
        boolean z10 = cCharAt2 == '\"';
        if (z10) {
            cCharAt2 = charAt(i11);
            i11 = i10 + 2;
        }
        boolean z11 = cCharAt2 == '-';
        if (z11) {
            cCharAt2 = charAt(i11);
            i11++;
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            long j = cCharAt2 - '0';
            while (true) {
                i3 = i11 + 1;
                cCharAt = charAt(i11);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j = (j * 10) + ((long) (cCharAt - '0'));
                i11 = i3;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return 0L;
            }
            if (z10) {
                if (cCharAt != '\"') {
                    this.matchStat = -1;
                    return 0L;
                }
                cCharAt = charAt(i3);
                i3 = i11 + 2;
            }
            if (j < 0 && (j != Long.MIN_VALUE || !z11)) {
                this.matchStat = -1;
                return 0L;
            }
            while (cCharAt != c) {
                if (!JSONLexerBase.isWhitespace(cCharAt)) {
                    this.matchStat = -1;
                    return j;
                }
                cCharAt = charAt(i3);
                i3++;
            }
            this.bp = i3;
            this.ch = charAt(i3);
            this.matchStat = 3;
            this.token = 16;
            return z11 ? -j : j;
        }
        if (cCharAt2 == 'n') {
            int i12 = i11 + 1;
            if (charAt(i11) == 'u') {
                int i13 = i11 + 2;
                if (charAt(i12) == 'l') {
                    int i14 = i11 + 3;
                    if (charAt(i13) == 'l') {
                        this.matchStat = 5;
                        int i15 = i11 + 4;
                        char cCharAt3 = charAt(i14);
                        if (z10 && cCharAt3 == '\"') {
                            cCharAt3 = charAt(i15);
                            i15 = i11 + 5;
                        }
                        while (cCharAt3 != ',') {
                            if (cCharAt3 == ']') {
                                this.bp = i15;
                                this.ch = charAt(i15);
                                this.matchStat = 5;
                                this.token = 15;
                                return 0L;
                            }
                            if (!JSONLexerBase.isWhitespace(cCharAt3)) {
                                this.matchStat = -1;
                                return 0L;
                            }
                            char cCharAt4 = charAt(i15);
                            i15++;
                            cCharAt3 = cCharAt4;
                        }
                        this.bp = i15;
                        this.ch = charAt(i15);
                        this.matchStat = 5;
                        this.token = 16;
                        return 0L;
                    }
                }
            }
        }
        this.matchStat = -1;
        return 0L;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public String scanTypeName(SymbolTable symbolTable) {
        int iIndexOf;
        if (!this.text.startsWith("\"@type\":\"", this.bp) || (iIndexOf = this.text.indexOf(34, this.bp + 9)) == -1) {
            return null;
        }
        int i3 = this.bp + 9;
        this.bp = i3;
        int iCharAt = 0;
        while (i3 < iIndexOf) {
            iCharAt = (iCharAt * 31) + this.text.charAt(i3);
            i3++;
        }
        int i10 = this.bp;
        String strAddSymbol = addSymbol(i10, iIndexOf - i10, iCharAt, symbolTable);
        char cCharAt = this.text.charAt(iIndexOf + 1);
        if (cCharAt != ',' && cCharAt != ']') {
            return null;
        }
        int i11 = iIndexOf + 2;
        this.bp = i11;
        this.ch = this.text.charAt(i11);
        return strAddSymbol;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public boolean seekArrayToItem(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "index must > 0, but "));
        }
        int i10 = this.token;
        if (i10 == 20) {
            return false;
        }
        if (i10 != 14) {
            throw new UnsupportedOperationException();
        }
        for (int i11 = 0; i11 < i3; i11++) {
            skipWhitespace();
            char c = this.ch;
            if (c == '\"' || c == '\'') {
                skipString();
                char c10 = this.ch;
                if (c10 != ',') {
                    if (c10 != ']') {
                        throw new JSONException("illegal json.");
                    }
                    next();
                    nextToken(16);
                    return false;
                }
                next();
            } else {
                if (c == '{') {
                    next();
                    this.token = 12;
                    skipObject(false);
                } else if (c == '[') {
                    next();
                    this.token = 14;
                    skipArray(false);
                } else {
                    int i12 = this.bp + 1;
                    while (true) {
                        if (i12 >= this.text.length()) {
                            throw new JSONException("illegal json.");
                        }
                        char cCharAt = this.text.charAt(i12);
                        if (cCharAt == ',') {
                            int i13 = i12 + 1;
                            this.bp = i13;
                            this.ch = charAt(i13);
                            break;
                        }
                        if (cCharAt == ']') {
                            int i14 = i12 + 1;
                            this.bp = i14;
                            this.ch = charAt(i14);
                            nextToken();
                            return false;
                        }
                        i12++;
                    }
                }
                int i15 = this.token;
                if (i15 != 16) {
                    if (i15 == 15) {
                        return false;
                    }
                    throw new UnsupportedOperationException();
                }
            }
        }
        nextToken();
        return true;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long j, boolean z10) {
        char c;
        int i3 = this.token;
        int i10 = -1;
        if (i3 == 20) {
            return -1;
        }
        if (i3 != 13) {
            int i11 = 15;
            if (i3 != 15) {
                int i12 = 16;
                if (i3 != 12 && i3 != 16) {
                    throw new UnsupportedOperationException(JSONToken.name(this.token));
                }
                while (true) {
                    char c10 = this.ch;
                    if (c10 == '}') {
                        next();
                        nextToken();
                        return i10;
                    }
                    char cCharAt = JSONLexer.EOI;
                    if (c10 == 26) {
                        return i10;
                    }
                    if (c10 != '\"') {
                        skipWhitespace();
                    }
                    if (this.ch != '\"') {
                        throw new UnsupportedOperationException();
                    }
                    int i13 = this.bp + 1;
                    long j2 = TypeUtils.fnv1a_64_magic_hashcode;
                    while (i13 < this.text.length()) {
                        char cCharAt2 = this.text.charAt(i13);
                        if (cCharAt2 == '\\') {
                            i13++;
                            if (i13 == this.text.length()) {
                                throw new JSONException("unclosed str, " + info());
                            }
                            cCharAt2 = this.text.charAt(i13);
                        }
                        if (cCharAt2 == '\"') {
                            int i14 = i13 + 1;
                            this.bp = i14;
                            this.ch = i14 >= this.text.length() ? (char) 26 : this.text.charAt(this.bp);
                            break;
                        }
                        j2 = (j2 ^ ((long) cCharAt2)) * TypeUtils.fnv1a_64_magic_prime;
                        i13++;
                    }
                    int i15 = i10;
                    if (j2 == j) {
                        if (this.ch != ':') {
                            skipWhitespace();
                        }
                        if (this.ch != ':') {
                            return 3;
                        }
                        int i16 = this.bp + 1;
                        this.bp = i16;
                        char cCharAt3 = i16 >= this.text.length() ? (char) 26 : this.text.charAt(i16);
                        this.ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i17 = this.bp + 1;
                            this.bp = i17;
                            if (i17 < this.text.length()) {
                                cCharAt = this.text.charAt(i17);
                            }
                            this.ch = cCharAt;
                            this.token = i12;
                            return 3;
                        }
                        if (cCharAt3 == ']') {
                            int i18 = this.bp + 1;
                            this.bp = i18;
                            if (i18 < this.text.length()) {
                                cCharAt = this.text.charAt(i18);
                            }
                            this.ch = cCharAt;
                            this.token = i11;
                            return 3;
                        }
                        if (cCharAt3 == '}') {
                            int i19 = this.bp + 1;
                            this.bp = i19;
                            if (i19 < this.text.length()) {
                                cCharAt = this.text.charAt(i19);
                            }
                            this.ch = cCharAt;
                            this.token = 13;
                            return 3;
                        }
                        if (cCharAt3 < '0' || cCharAt3 > '9') {
                            nextToken(2);
                            return 3;
                        }
                        this.sp = 0;
                        this.pos = this.bp;
                        scanNumber();
                        return 3;
                    }
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch != ':') {
                        throw new JSONException("illegal json, " + info());
                    }
                    int i20 = this.bp + 1;
                    this.bp = i20;
                    char cCharAt4 = i20 >= this.text.length() ? (char) 26 : this.text.charAt(i20);
                    this.ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c11 = this.ch;
                    if (c11 == '-' || c11 == '+' || (c11 >= '0' && c11 <= '9')) {
                        next();
                        while (true) {
                            c = this.ch;
                            if (c < '0' || c > '9') {
                                break;
                            }
                            next();
                        }
                        if (c == '.') {
                            next();
                            while (true) {
                                char c12 = this.ch;
                                if (c12 < '0' || c12 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c13 = this.ch;
                        if (c13 == 'E' || c13 == 'e') {
                            next();
                            char c14 = this.ch;
                            if (c14 == '-' || c14 == '+') {
                                next();
                            }
                            while (true) {
                                char c15 = this.ch;
                                if (c15 < '0' || c15 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == '\"') {
                        skipString();
                        char c16 = this.ch;
                        if (c16 != ',' && c16 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == 't') {
                        next();
                        if (this.ch == 'r') {
                            next();
                            if (this.ch == 'u') {
                                next();
                                if (this.ch == 'e') {
                                    next();
                                }
                            }
                        }
                        char c17 = this.ch;
                        if (c17 != ',' && c17 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == 'n') {
                        next();
                        if (this.ch == 'u') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 'l') {
                                    next();
                                }
                            }
                        }
                        char c18 = this.ch;
                        if (c18 != ',' && c18 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == 'f') {
                        next();
                        if (this.ch == 'a') {
                            next();
                            if (this.ch == 'l') {
                                next();
                                if (this.ch == 's') {
                                    next();
                                    if (this.ch == 'e') {
                                        next();
                                    }
                                }
                            }
                        }
                        char c19 = this.ch;
                        if (c19 != ',' && c19 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == '{') {
                        int i21 = this.bp + 1;
                        this.bp = i21;
                        this.ch = i21 >= this.text.length() ? JSONLexer.EOI : this.text.charAt(i21);
                        if (z10) {
                            this.token = 12;
                            return 1;
                        }
                        skipObject(false);
                        if (this.token == 13) {
                            return i15;
                        }
                    } else {
                        if (c11 != '[') {
                            throw new UnsupportedOperationException();
                        }
                        next();
                        if (z10) {
                            this.token = 14;
                            return 2;
                        }
                        skipArray(false);
                        if (this.token == 13) {
                            return i15;
                        }
                    }
                    i10 = i15;
                    i11 = 15;
                    i12 = 16;
                }
            }
        }
        nextToken();
        return -1;
    }

    public void setTime(char c, char c10, char c11, char c12, char c13, char c14) {
        this.calendar.set(11, (c10 - '0') + ((c - '0') * 10));
        this.calendar.set(12, (c12 - '0') + ((c11 - '0') * 10));
        this.calendar.set(13, (c14 - '0') + ((c13 - '0') * 10));
    }

    public void setTimeZone(char c, char c10, char c11) {
        setTimeZone(c, c10, c11, '0', '0');
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    public final void skipString() {
        if (this.ch != '\"') {
            throw new UnsupportedOperationException();
        }
        int i3 = this.bp;
        while (true) {
            i3++;
            if (i3 >= this.text.length()) {
                throw new JSONException("unclosed str");
            }
            char cCharAt = this.text.charAt(i3);
            if (cCharAt == '\\') {
                if (i3 < this.len - 1) {
                    i3++;
                }
            } else if (cCharAt == '\"') {
                String str = this.text;
                int i10 = i3 + 1;
                this.bp = i10;
                this.ch = str.charAt(i10);
                return;
            }
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase, com.alibaba.fastjson.parser.JSONLexer
    public final String stringVal() {
        return !this.hasSpecial ? subString(this.np + 1, this.sp) : new String(this.sbuf, 0, this.sp);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final String subString(int i3, int i10) {
        if (!ASMUtils.IS_ANDROID) {
            return this.text.substring(i3, i10 + i3);
        }
        char[] cArr = this.sbuf;
        if (i10 < cArr.length) {
            this.text.getChars(i3, i3 + i10, cArr, 0);
            return new String(this.sbuf, 0, i10);
        }
        char[] cArr2 = new char[i10];
        this.text.getChars(i3, i10 + i3, cArr2, 0);
        return new String(cArr2);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final char[] sub_chars(int i3, int i10) {
        if (ASMUtils.IS_ANDROID) {
            char[] cArr = this.sbuf;
            if (i10 < cArr.length) {
                this.text.getChars(i3, i10 + i3, cArr, 0);
                return this.sbuf;
            }
        }
        char[] cArr2 = new char[i10];
        this.text.getChars(i3, i10 + i3, cArr2, 0);
        return cArr2;
    }

    public JSONScanner(String str, int i3) {
        super(i3);
        this.text = str;
        this.len = str.length();
        this.bp = -1;
        next();
        if (this.ch == 65279) {
            next();
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z10) {
        return scanISO8601DateIfMatch(z10, this.len - this.bp);
    }

    public void setTimeZone(char c, char c10, char c11, char c12, char c13) {
        int i3 = (((c13 - '0') + ((c12 - '0') * 10)) * AlcsConstUtils.HEARTBEAT_DEFAULT_TIME) + (((c11 - '0') + ((c10 - '0') * 10)) * 3600000);
        if (c == '-') {
            i3 = -i3;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i3) {
            this.calendar.setTimeZone(new SimpleTimeZone(i3, Integer.toString(i3)));
        }
    }

    public final void skipArray(boolean z10) {
        int i3 = this.bp;
        boolean z11 = false;
        int i10 = 0;
        while (i3 < this.text.length()) {
            char cCharAt = this.text.charAt(i3);
            if (cCharAt == '\\') {
                if (i3 >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i3;
                    throw new JSONException("illegal str, " + info());
                }
                i3++;
            } else if (cCharAt == '\"') {
                z11 = !z11;
            } else if (cCharAt != '[') {
                char cCharAt2 = JSONLexer.EOI;
                if (cCharAt == '{' && z10) {
                    int i11 = this.bp + 1;
                    this.bp = i11;
                    if (i11 < this.text.length()) {
                        cCharAt2 = this.text.charAt(i11);
                    }
                    this.ch = cCharAt2;
                    skipObject(z10);
                } else if (cCharAt == ']' && !z11 && (i10 = i10 - 1) == -1) {
                    int i12 = i3 + 1;
                    this.bp = i12;
                    if (i12 == this.text.length()) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    } else {
                        this.ch = this.text.charAt(this.bp);
                        nextToken(16);
                        return;
                    }
                }
            } else if (!z11) {
                i10++;
            }
            i3++;
        }
        if (i3 != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final void skipObject(boolean z10) {
        int i3 = this.bp;
        boolean z11 = false;
        int i10 = 0;
        while (i3 < this.text.length()) {
            char cCharAt = this.text.charAt(i3);
            if (cCharAt == '\\') {
                if (i3 >= this.len - 1) {
                    this.ch = cCharAt;
                    this.bp = i3;
                    throw new JSONException("illegal str, " + info());
                }
                i3++;
            } else if (cCharAt == '\"') {
                z11 = !z11;
            } else if (cCharAt != '{') {
                if (cCharAt == '}' && !z11 && (i10 = i10 - 1) == -1) {
                    int i11 = i3 + 1;
                    this.bp = i11;
                    int length = this.text.length();
                    char cCharAt2 = JSONLexer.EOI;
                    if (i11 == length) {
                        this.ch = JSONLexer.EOI;
                        this.token = 20;
                        return;
                    }
                    char cCharAt3 = this.text.charAt(this.bp);
                    this.ch = cCharAt3;
                    if (cCharAt3 == ',') {
                        this.token = 16;
                        int i12 = this.bp + 1;
                        this.bp = i12;
                        if (i12 < this.text.length()) {
                            cCharAt2 = this.text.charAt(i12);
                        }
                        this.ch = cCharAt2;
                        return;
                    }
                    if (cCharAt3 == '}') {
                        this.token = 13;
                        next();
                        return;
                    } else if (cCharAt3 != ']') {
                        nextToken(16);
                        return;
                    } else {
                        this.token = 15;
                        next();
                        return;
                    }
                }
            } else if (!z11) {
                i10++;
            }
            i3++;
        }
        for (int i13 = 0; i13 < this.bp; i13++) {
            if (i13 < this.text.length() && this.text.charAt(i13) == ' ') {
                i3++;
            }
        }
        if (i3 != this.text.length()) {
            return;
        }
        throw new JSONException("illegal str, " + info());
    }

    private boolean scanISO8601DateIfMatch(boolean z10, int i3) {
        boolean z11;
        int i10;
        char c;
        char c10;
        char c11;
        int i11;
        int i12;
        int i13;
        int i14;
        char c12;
        char c13;
        char cCharAt;
        char c14;
        char c15;
        char c16;
        int iA;
        int i15;
        char c17;
        int i16;
        int i17;
        int i18;
        char cCharAt2;
        char c18;
        char c19;
        char c20;
        char c21;
        int i19;
        char cB;
        int i20;
        char cB2;
        char cB3;
        char cCharAt3;
        if (i3 < 8) {
            return false;
        }
        char cCharAt4 = charAt(this.bp);
        char cCharAt5 = charAt(this.bp + 1);
        char cCharAt6 = charAt(this.bp + 2);
        char cCharAt7 = charAt(this.bp + 3);
        char cCharAt8 = charAt(this.bp + 4);
        char cCharAt9 = charAt(this.bp + 5);
        char cCharAt10 = charAt(this.bp + 6);
        char cCharAt11 = charAt(this.bp + 7);
        if (z10) {
            z11 = true;
            i10 = 2;
        } else {
            i10 = 2;
            if (i3 > 13) {
                char cCharAt12 = charAt((this.bp + i3) - 1);
                z11 = true;
                char cCharAt13 = charAt((this.bp + i3) - 2);
                if (cCharAt4 == '/' && cCharAt5 == 'D' && cCharAt6 == 'a' && cCharAt7 == 't' && cCharAt8 == 'e' && cCharAt9 == '(' && cCharAt12 == '/' && cCharAt13 == ')') {
                    int i21 = -1;
                    for (int i22 = 6; i22 < i3; i22++) {
                        char cCharAt14 = charAt(this.bp + i22);
                        if (cCharAt14 != '+') {
                            if (cCharAt14 < '0' || cCharAt14 > '9') {
                                break;
                            }
                        } else {
                            i21 = i22;
                        }
                    }
                    if (i21 == -1) {
                        return false;
                    }
                    int i23 = this.bp;
                    int i24 = i23 + 6;
                    long j = Long.parseLong(subString(i24, (i23 + i21) - i24));
                    Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
                    this.calendar = calendar;
                    calendar.setTimeInMillis(j);
                    this.token = 5;
                    return true;
                }
            } else {
                z11 = true;
            }
        }
        char c22 = 'T';
        if (i3 != 8 && i3 != 14 && (i3 != 16 || ((cCharAt3 = charAt(this.bp + 10)) != 'T' && cCharAt3 != ' '))) {
            if (i3 == 17) {
                i15 = 10;
                if (charAt(this.bp + 6) != '-') {
                }
            } else {
                i15 = 10;
            }
            if (i3 < 9) {
                return false;
            }
            cCharAt11 = charAt(this.bp + 8);
            char cCharAt15 = charAt(this.bp + 9);
            if ((cCharAt8 == '-' && cCharAt11 == '-') || (cCharAt8 == '/' && cCharAt11 == '/')) {
                if (cCharAt15 == ' ') {
                    cCharAt4 = cCharAt4;
                    cCharAt6 = cCharAt6;
                    cCharAt7 = cCharAt7;
                    c17 = cCharAt9;
                    cCharAt9 = cCharAt10;
                    cCharAt5 = cCharAt5;
                    cCharAt11 = cCharAt11;
                    i16 = 9;
                    cCharAt11 = '0';
                } else {
                    cCharAt4 = cCharAt4;
                    cCharAt6 = cCharAt6;
                    cCharAt7 = cCharAt7;
                    c17 = cCharAt9;
                    cCharAt11 = cCharAt15;
                    cCharAt9 = cCharAt10;
                    cCharAt5 = cCharAt5;
                    cCharAt11 = cCharAt11;
                    i16 = i15;
                }
            } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                if (cCharAt11 == ' ') {
                    i16 = 8;
                    c17 = '0';
                    cCharAt11 = '0';
                } else {
                    i16 = 9;
                    c17 = '0';
                }
            } else if ((cCharAt6 == '.' && cCharAt9 == '.') || (cCharAt6 == '-' && cCharAt9 == '-')) {
                cCharAt11 = cCharAt4;
                cCharAt9 = cCharAt8;
                c17 = cCharAt7;
                cCharAt5 = cCharAt11;
                cCharAt7 = cCharAt15;
                cCharAt4 = cCharAt10;
                cCharAt11 = cCharAt5;
                cCharAt6 = cCharAt11;
                i16 = i15;
            } else if (cCharAt11 == 'T') {
                cCharAt4 = cCharAt4;
                c17 = cCharAt8;
                cCharAt6 = cCharAt6;
                cCharAt7 = cCharAt7;
                cCharAt11 = cCharAt11;
                cCharAt9 = cCharAt9;
                cCharAt11 = cCharAt10;
                cCharAt5 = cCharAt5;
                i16 = 8;
            } else {
                if (cCharAt8 != 24180 && cCharAt8 != 45380) {
                    return false;
                }
                if (cCharAt11 != 26376 && cCharAt11 != 50900) {
                    if (cCharAt10 != 26376 && cCharAt10 != 50900) {
                        return false;
                    }
                    if (cCharAt11 == 26085 || cCharAt11 == 51068) {
                        i16 = i15;
                        c17 = '0';
                        cCharAt11 = '0';
                    } else {
                        if (cCharAt15 != 26085 && cCharAt15 != 51068) {
                            return false;
                        }
                        i16 = i15;
                        c17 = '0';
                    }
                } else if (cCharAt15 == 26085 || cCharAt15 == 51068) {
                    cCharAt4 = cCharAt4;
                    cCharAt6 = cCharAt6;
                    cCharAt7 = cCharAt7;
                    c17 = cCharAt9;
                    cCharAt9 = cCharAt10;
                    cCharAt5 = cCharAt5;
                    cCharAt11 = cCharAt11;
                    i16 = i15;
                    cCharAt11 = '0';
                } else {
                    if (charAt(this.bp + 10) != 26085 && charAt(this.bp + 10) != 51068) {
                        return false;
                    }
                    cCharAt4 = cCharAt4;
                    cCharAt6 = cCharAt6;
                    cCharAt7 = cCharAt7;
                    c17 = cCharAt9;
                    cCharAt11 = cCharAt15;
                    cCharAt9 = cCharAt10;
                    cCharAt5 = cCharAt5;
                    cCharAt11 = cCharAt11;
                    i16 = 11;
                }
            }
            char c23 = cCharAt4;
            char c24 = cCharAt5;
            char c25 = cCharAt6;
            char c26 = cCharAt7;
            char c27 = c17;
            char c28 = cCharAt9;
            char c29 = cCharAt11;
            char c30 = cCharAt11;
            if (!checkDate(cCharAt4, cCharAt5, cCharAt6, cCharAt7, c17, cCharAt9, cCharAt11, cCharAt11)) {
                return false;
            }
            setCalendar(c23, c24, c25, c26, c27, c28, c29, c30);
            char cCharAt16 = charAt(this.bp + i16);
            if (cCharAt16 == 'T' && i3 == 16 && i16 == 8 && charAt(this.bp + 15) == 'Z') {
                char cB4 = d.b(this.bp, i16, z11 ? 1 : 0, this);
                char cB5 = d.b(this.bp, i16, i10, this);
                char cB6 = d.b(this.bp, i16, 3, this);
                char cB7 = d.b(this.bp, i16, 4, this);
                char cB8 = d.b(this.bp, i16, 5, this);
                char cB9 = d.b(this.bp, i16, 6, this);
                if (!checkTime(cB4, cB5, cB6, cB7, cB8, cB9)) {
                    return false;
                }
                setTime(cB4, cB5, cB6, cB7, cB8, cB9);
                this.calendar.set(14, 0);
                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs = TimeZone.getAvailableIDs(0);
                    if (availableIDs.length > 0) {
                        this.calendar.setTimeZone(DesugarTimeZone.getTimeZone(availableIDs[0]));
                    }
                }
                this.token = 5;
                return true;
            }
            if (cCharAt16 != 'T' && (cCharAt16 != ' ' || z10)) {
                if (cCharAt16 != '\"' && cCharAt16 != 26 && cCharAt16 != 26085 && cCharAt16 != 51068) {
                    if ((cCharAt16 != '+' && cCharAt16 != '-') || this.len != i16 + 6 || d.b(this.bp, i16, 3, this) != ':' || d.b(this.bp, i16, 4, this) != '0' || d.b(this.bp, i16, 5, this) != '0') {
                        return false;
                    }
                    setTime('0', '0', '0', '0', '0', '0');
                    this.calendar.set(14, 0);
                    setTimeZone(cCharAt16, d.b(this.bp, i16, 1, this), d.b(this.bp, i16, 2, this));
                    return true;
                }
                this.calendar.set(11, 0);
                this.calendar.set(12, 0);
                this.calendar.set(13, 0);
                this.calendar.set(14, 0);
                int i25 = this.bp + i16;
                this.bp = i25;
                this.ch = charAt(i25);
                this.token = 5;
                return true;
            }
            if (i3 < i16 + 9 || d.b(this.bp, i16, 3, this) != ':' || d.b(this.bp, i16, 6, this) != ':') {
                return false;
            }
            char cB10 = d.b(this.bp, i16, 1, this);
            char cB11 = d.b(this.bp, i16, 2, this);
            char cB12 = d.b(this.bp, i16, 4, this);
            char cB13 = d.b(this.bp, i16, 5, this);
            char cB14 = d.b(this.bp, i16, 7, this);
            char cB15 = d.b(this.bp, i16, 8, this);
            if (!checkTime(cB10, cB11, cB12, cB13, cB14, cB15)) {
                return false;
            }
            setTime(cB10, cB11, cB12, cB13, cB14, cB15);
            if (d.b(this.bp, i16, 9, this) == '.') {
                int i26 = i16 + 11;
                if (i3 < i26 || (cB = d.b(this.bp, i16, i15, this)) < '0' || cB > '9') {
                    return false;
                }
                int i27 = cB - '0';
                if (i3 <= i26 || (cB3 = d.b(this.bp, i16, 11, this)) < '0' || cB3 > '9') {
                    i18 = i27;
                    i20 = 1;
                } else {
                    i18 = (cB3 - '0') + (i27 * 10);
                    i20 = 2;
                }
                if (i20 != 2 || (cB2 = d.b(this.bp, i16, 12, this)) < '0' || cB2 > '9') {
                    i17 = i20;
                } else {
                    i18 = (i18 * 10) + (cB2 - '0');
                    i17 = 3;
                }
            } else {
                i17 = -1;
                i18 = 0;
            }
            this.calendar.set(14, i18);
            char cCharAt17 = charAt(this.bp + i16 + 10 + i17);
            if (cCharAt17 == ' ') {
                i17++;
                cCharAt17 = charAt(this.bp + i16 + 10 + i17);
            }
            int i28 = i17;
            if (cCharAt17 == '+' || cCharAt17 == '-') {
                char cCharAt18 = charAt(this.bp + i16 + 10 + i28 + 1);
                if (cCharAt18 < '0' || cCharAt18 > '1' || (cCharAt2 = charAt(this.bp + i16 + 10 + i28 + 2)) < '0' || cCharAt2 > '9') {
                    return false;
                }
                int i29 = 3;
                char cCharAt19 = charAt(this.bp + i16 + 10 + i28 + 3);
                if (cCharAt19 == ':') {
                    char cCharAt20 = charAt(this.bp + i16 + 10 + i28 + 4);
                    char cCharAt21 = charAt(this.bp + i16 + 10 + i28 + 5);
                    if (cCharAt20 == '4' && cCharAt21 == '5') {
                        if (cCharAt18 != '1' || (cCharAt2 != '2' && cCharAt2 != '3')) {
                            if (cCharAt18 != '0') {
                                return false;
                            }
                            if (cCharAt2 != '5' && cCharAt2 != '8') {
                                return false;
                            }
                        }
                    } else if ((cCharAt20 != '0' && cCharAt20 != '3') || cCharAt21 != '0') {
                        return false;
                    }
                    c20 = cCharAt20;
                    c19 = cCharAt2;
                    i29 = 6;
                    c21 = cCharAt21;
                } else if (cCharAt19 == '0') {
                    char cCharAt22 = charAt(this.bp + i16 + 10 + i28 + 4);
                    if (cCharAt22 != '0' && cCharAt22 != '3') {
                        return false;
                    }
                    c20 = cCharAt22;
                    c19 = cCharAt2;
                    i29 = 5;
                    c21 = '0';
                } else {
                    if (cCharAt19 == '3') {
                        c18 = '0';
                        if (charAt(this.bp + i16 + 10 + i28 + 4) == '0') {
                            c19 = cCharAt2;
                            c20 = '3';
                            c21 = '0';
                        }
                        i29 = 5;
                    } else {
                        c18 = '0';
                    }
                    if (cCharAt19 == '4' && charAt(this.bp + i16 + 10 + i28 + 4) == '5') {
                        c21 = '5';
                        c20 = '4';
                        c19 = cCharAt2;
                        i29 = 5;
                    } else {
                        c19 = cCharAt2;
                        c20 = c18;
                        c21 = c20;
                    }
                }
                setTimeZone(cCharAt17, cCharAt18, c19, c20, c21);
                i19 = i29;
            } else if (cCharAt17 == 'Z') {
                if (this.calendar.getTimeZone().getRawOffset() != 0) {
                    String[] availableIDs2 = TimeZone.getAvailableIDs(0);
                    if (availableIDs2.length > 0) {
                        this.calendar.setTimeZone(DesugarTimeZone.getTimeZone(availableIDs2[0]));
                    }
                }
                i19 = 1;
            } else {
                i19 = 0;
            }
            int i30 = this.bp;
            int iA2 = c.a(i16, 10, i28, i19);
            char cCharAt23 = charAt(i30 + iA2);
            if (cCharAt23 != 26 && cCharAt23 != '\"') {
                return false;
            }
            int i31 = this.bp + iA2;
            this.bp = i31;
            this.ch = charAt(i31);
            this.token = 5;
            return true;
        }
        int i32 = 11;
        if (z10) {
            return false;
        }
        char cCharAt24 = charAt(this.bp + 8);
        boolean z12 = (cCharAt8 == '-' && cCharAt11 == '-') ? z11 : false;
        boolean z13 = (z12 && i3 == 16) ? z11 : false;
        boolean z14 = (z12 && i3 == 17) ? z11 : false;
        if (z14 || z13) {
            cCharAt4 = cCharAt4;
            cCharAt11 = charAt(this.bp + 9);
            c = cCharAt9;
            cCharAt9 = cCharAt10;
            i32 = 11;
            c22 = 'T';
            c10 = cCharAt24;
            c11 = '0';
        } else if (cCharAt8 == '-' && cCharAt10 == '-') {
            c11 = '0';
            c = '0';
            c10 = '0';
        } else {
            c = cCharAt8;
            c10 = cCharAt10;
            c11 = '0';
        }
        char c31 = c;
        char c32 = cCharAt9;
        char c33 = c10;
        char c34 = cCharAt11;
        if (!checkDate(cCharAt4, cCharAt5, cCharAt6, cCharAt7, c, cCharAt9, c10, cCharAt11)) {
            return false;
        }
        int i33 = i32;
        char c35 = c22;
        setCalendar(cCharAt4, cCharAt5, cCharAt6, cCharAt7, c31, c32, c33, c34);
        if (i3 != 8) {
            char cCharAt25 = charAt(this.bp + 9);
            char cCharAt26 = charAt(this.bp + 10);
            char cCharAt27 = charAt(this.bp + i33);
            char cCharAt28 = charAt(this.bp + 12);
            char cCharAt29 = charAt(this.bp + 13);
            if ((z14 && cCharAt26 == c35 && cCharAt29 == ':' && charAt(this.bp + 16) == 'Z') || (z13 && ((cCharAt26 == ' ' || cCharAt26 == c35) && cCharAt29 == ':'))) {
                char cCharAt30 = charAt(this.bp + 14);
                cCharAt = charAt(this.bp + 15);
                c16 = cCharAt27;
                c14 = cCharAt30;
                c15 = cCharAt28;
                c13 = c11;
                c12 = c13;
            } else {
                c12 = cCharAt29;
                c13 = cCharAt28;
                cCharAt = cCharAt27;
                c14 = cCharAt26;
                c15 = cCharAt25;
                c16 = cCharAt24;
            }
            boolean zCheckTime = checkTime(c16, c15, c14, cCharAt, c13, c12);
            char c36 = c14;
            char c37 = c16;
            char c38 = c15;
            if (!zCheckTime) {
                return false;
            }
            if (i3 != 17 || z14) {
                iA = 0;
            } else {
                char cCharAt31 = charAt(this.bp + 14);
                char cCharAt32 = charAt(this.bp + 15);
                char cCharAt33 = charAt(this.bp + 16);
                if (cCharAt31 < c11 || cCharAt31 > '9' || cCharAt32 < c11 || cCharAt32 > '9' || cCharAt33 < c11 || cCharAt33 > '9') {
                    return false;
                }
                iA = (cCharAt33 - c11) + AbstractC1141j.a(cCharAt32, c11, 10, (cCharAt31 - c11) * 100);
            }
            int i34 = (c38 - c11) + ((c37 - c11) * 10);
            i12 = (cCharAt - c11) + ((c36 - '0') * 10);
            i13 = (c12 - c11) + ((c13 - c11) * 10);
            int i35 = iA;
            i14 = i34;
            i11 = i35;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        this.calendar.set(i33, i14);
        this.calendar.set(12, i12);
        this.calendar.set(13, i13);
        this.calendar.set(14, i11);
        this.token = 5;
        return z11;
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] cArr) {
        return charArrayCompare(this.text, this.bp, cArr);
    }

    public JSONScanner(char[] cArr, int i3) {
        this(cArr, i3, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] cArr, int i3, int i10) {
        this(new String(cArr, 0, i3), i10);
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] cArr, int i3, SymbolTable symbolTable) {
        int i10;
        char cCharAt;
        int i11 = this.bp;
        char c = this.ch;
        while (JSONLexerBase.isWhitespace(this.ch)) {
            next();
        }
        if (cArr != null) {
            this.matchStat = 0;
            if (!charArrayCompare(cArr)) {
                this.matchStat = -2;
                return null;
            }
            int length = this.bp + cArr.length;
            int i12 = length + 1;
            char cCharAt2 = this.text.charAt(length);
            while (JSONLexerBase.isWhitespace(cCharAt2)) {
                cCharAt2 = this.text.charAt(i12);
                i12++;
            }
            if (cCharAt2 == ':') {
                i10 = i12 + 1;
                cCharAt = this.text.charAt(i12);
                while (JSONLexerBase.isWhitespace(cCharAt)) {
                    cCharAt = this.text.charAt(i10);
                    i10++;
                }
            } else {
                this.matchStat = -1;
                return null;
            }
        } else {
            i10 = this.bp + 1;
            cCharAt = this.ch;
        }
        if (cCharAt == '[') {
            this.bp = i10;
            this.ch = this.text.charAt(i10);
            String[] strArr = i3 >= 0 ? new String[i3] : new String[4];
            int i13 = 0;
            while (true) {
                if (JSONLexerBase.isWhitespace(this.ch)) {
                    next();
                } else {
                    if (this.ch != '\"') {
                        this.bp = i11;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                    String strScanSymbol = scanSymbol(symbolTable, StringUtil.DOUBLE_QUOTE);
                    if (i13 == strArr.length) {
                        String[] strArr2 = new String[strArr.length + (strArr.length >> 1) + 1];
                        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                        strArr = strArr2;
                    }
                    int i14 = i13 + 1;
                    strArr[i13] = strScanSymbol;
                    while (JSONLexerBase.isWhitespace(this.ch)) {
                        next();
                    }
                    if (this.ch == ',') {
                        next();
                        i13 = i14;
                    } else {
                        if (strArr.length != i14) {
                            String[] strArr3 = new String[i14];
                            System.arraycopy(strArr, 0, strArr3, 0, i14);
                            strArr = strArr3;
                        }
                        while (JSONLexerBase.isWhitespace(this.ch)) {
                            next();
                        }
                        if (this.ch == ']') {
                            next();
                            return strArr;
                        }
                        this.bp = i11;
                        this.ch = c;
                        this.matchStat = -1;
                        return null;
                    }
                }
            }
        } else {
            if (cCharAt == 'n' && this.text.startsWith("ull", this.bp + 1)) {
                int i15 = this.bp + 4;
                this.bp = i15;
                this.ch = this.text.charAt(i15);
                return null;
            }
            this.matchStat = -1;
            return null;
        }
    }

    @Override // com.alibaba.fastjson.parser.JSONLexerBase
    public int seekObjectToField(long[] jArr) {
        char c;
        int i3 = this.token;
        if (i3 != 12 && i3 != 16) {
            throw new UnsupportedOperationException();
        }
        while (true) {
            char c10 = this.ch;
            if (c10 == '}') {
                next();
                nextToken();
                this.matchStat = -1;
                return -1;
            }
            char cCharAt = JSONLexer.EOI;
            if (c10 == 26) {
                this.matchStat = -1;
                return -1;
            }
            if (c10 != '\"') {
                skipWhitespace();
            }
            if (this.ch == '\"') {
                int i10 = this.bp + 1;
                long j = TypeUtils.fnv1a_64_magic_hashcode;
                while (i10 < this.text.length()) {
                    char cCharAt2 = this.text.charAt(i10);
                    if (cCharAt2 == '\\') {
                        i10++;
                        if (i10 != this.text.length()) {
                            cCharAt2 = this.text.charAt(i10);
                        } else {
                            throw new JSONException("unclosed str, " + info());
                        }
                    }
                    if (cCharAt2 == '\"') {
                        int i11 = i10 + 1;
                        this.bp = i11;
                        this.ch = i11 >= this.text.length() ? (char) 26 : this.text.charAt(this.bp);
                        break;
                    }
                    j = (j ^ ((long) cCharAt2)) * TypeUtils.fnv1a_64_magic_prime;
                    i10++;
                }
                int i12 = 0;
                while (true) {
                    if (i12 >= jArr.length) {
                        i12 = -1;
                        break;
                    }
                    if (j == jArr[i12]) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1) {
                    if (this.ch != ':') {
                        skipWhitespace();
                    }
                    if (this.ch == ':') {
                        int i13 = this.bp + 1;
                        this.bp = i13;
                        char cCharAt3 = i13 >= this.text.length() ? (char) 26 : this.text.charAt(i13);
                        this.ch = cCharAt3;
                        if (cCharAt3 == ',') {
                            int i14 = this.bp + 1;
                            this.bp = i14;
                            if (i14 < this.text.length()) {
                                cCharAt = this.text.charAt(i14);
                            }
                            this.ch = cCharAt;
                            this.token = 16;
                        } else if (cCharAt3 == ']') {
                            int i15 = this.bp + 1;
                            this.bp = i15;
                            if (i15 < this.text.length()) {
                                cCharAt = this.text.charAt(i15);
                            }
                            this.ch = cCharAt;
                            this.token = 15;
                        } else if (cCharAt3 == '}') {
                            int i16 = this.bp + 1;
                            this.bp = i16;
                            if (i16 < this.text.length()) {
                                cCharAt = this.text.charAt(i16);
                            }
                            this.ch = cCharAt;
                            this.token = 13;
                        } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                            this.sp = 0;
                            this.pos = this.bp;
                            scanNumber();
                        } else {
                            nextToken(2);
                        }
                    }
                    this.matchStat = 3;
                    return i12;
                }
                if (this.ch != ':') {
                    skipWhitespace();
                }
                if (this.ch == ':') {
                    int i17 = this.bp + 1;
                    this.bp = i17;
                    char cCharAt4 = i17 >= this.text.length() ? (char) 26 : this.text.charAt(i17);
                    this.ch = cCharAt4;
                    if (cCharAt4 != '\"' && cCharAt4 != '\'' && cCharAt4 != '{' && cCharAt4 != '[' && cCharAt4 != '0' && cCharAt4 != '1' && cCharAt4 != '2' && cCharAt4 != '3' && cCharAt4 != '4' && cCharAt4 != '5' && cCharAt4 != '6' && cCharAt4 != '7' && cCharAt4 != '8' && cCharAt4 != '9' && cCharAt4 != '+' && cCharAt4 != '-') {
                        skipWhitespace();
                    }
                    char c11 = this.ch;
                    if (c11 == '-' || c11 == '+' || (c11 >= '0' && c11 <= '9')) {
                        next();
                        while (true) {
                            c = this.ch;
                            if (c < '0' || c > '9') {
                                break;
                            }
                            next();
                        }
                        if (c == '.') {
                            next();
                            while (true) {
                                char c12 = this.ch;
                                if (c12 < '0' || c12 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        char c13 = this.ch;
                        if (c13 == 'E' || c13 == 'e') {
                            next();
                            char c14 = this.ch;
                            if (c14 == '-' || c14 == '+') {
                                next();
                            }
                            while (true) {
                                char c15 = this.ch;
                                if (c15 < '0' || c15 > '9') {
                                    break;
                                }
                                next();
                            }
                        }
                        if (this.ch != ',') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == '\"') {
                        skipString();
                        char c16 = this.ch;
                        if (c16 != ',' && c16 != '}') {
                            skipWhitespace();
                        }
                        if (this.ch == ',') {
                            next();
                        }
                    } else if (c11 == '{') {
                        int i18 = this.bp + 1;
                        this.bp = i18;
                        if (i18 < this.text.length()) {
                            cCharAt = this.text.charAt(i18);
                        }
                        this.ch = cCharAt;
                        skipObject(false);
                    } else if (c11 == '[') {
                        next();
                        skipArray(false);
                    } else {
                        throw new UnsupportedOperationException();
                    }
                } else {
                    throw new JSONException("illegal json, " + info());
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }
}
