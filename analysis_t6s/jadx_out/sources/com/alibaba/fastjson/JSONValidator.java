package com.alibaba.fastjson;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class JSONValidator implements Cloneable, Closeable {
    protected char ch;
    protected boolean eof;
    protected Type type;
    private Boolean validateResult;
    protected int pos = -1;
    protected int count = 0;
    protected boolean supportMultiValue = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReaderValidator extends JSONValidator {
        private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
        private char[] buf;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Reader f14774r;
        private int end = -1;
        private int readCount = 0;

        public ReaderValidator(Reader reader) {
            this.f14774r = reader;
            ThreadLocal<char[]> threadLocal = bufLocal;
            char[] cArr = threadLocal.get();
            this.buf = cArr;
            if (cArr != null) {
                threadLocal.set(null);
            } else {
                this.buf = new char[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.f14774r.close();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i3 = this.pos;
            if (i3 < this.end) {
                char[] cArr = this.buf;
                int i10 = i3 + 1;
                this.pos = i10;
                this.ch = cArr[i10];
                return;
            }
            if (this.eof) {
                return;
            }
            try {
                Reader reader = this.f14774r;
                char[] cArr2 = this.buf;
                int i11 = reader.read(cArr2, 0, cArr2.length);
                this.readCount++;
                if (i11 > 0) {
                    this.ch = this.buf[0];
                    this.pos = 0;
                    this.end = i11 - 1;
                } else {
                    if (i11 == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.ch = (char) 0;
                        this.eof = true;
                        return;
                    }
                    this.pos = 0;
                    this.end = 0;
                    this.buf = null;
                    this.ch = (char) 0;
                    this.eof = true;
                    throw new JSONException("read error");
                }
            } catch (IOException unused) {
                throw new JSONException("read error");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Type {
        Object,
        Array,
        Value
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UTF16Validator extends JSONValidator {
        private final String str;

        public UTF16Validator(String str) {
            this.str = str;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public final void fieldName() {
            char cCharAt;
            int i3 = this.pos;
            do {
                i3++;
                if (i3 >= this.str.length() || (cCharAt = this.str.charAt(i3)) == '\\') {
                    next();
                    while (true) {
                        char c = this.ch;
                        if (c == '\\') {
                            next();
                            if (this.ch == 'u') {
                                next();
                                next();
                                next();
                                next();
                                next();
                            } else {
                                next();
                            }
                        } else if (c == '\"') {
                            next();
                            return;
                        } else if (this.eof) {
                            return;
                        } else {
                            next();
                        }
                    }
                }
            } while (cCharAt != '\"');
            int i10 = i3 + 1;
            this.ch = this.str.charAt(i10);
            this.pos = i10;
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i3 = this.pos + 1;
            this.pos = i3;
            if (i3 < this.str.length()) {
                this.ch = this.str.charAt(this.pos);
            } else {
                this.ch = (char) 0;
                this.eof = true;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UTF8InputStreamValidator extends JSONValidator {
        private static final ThreadLocal<byte[]> bufLocal = new ThreadLocal<>();
        private byte[] buf;
        private final InputStream is;
        private int end = -1;
        private int readCount = 0;

        public UTF8InputStreamValidator(InputStream inputStream) {
            this.is = inputStream;
            ThreadLocal<byte[]> threadLocal = bufLocal;
            byte[] bArr = threadLocal.get();
            this.buf = bArr;
            if (bArr != null) {
                threadLocal.set(null);
            } else {
                this.buf = new byte[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.is.close();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i3 = this.pos;
            if (i3 < this.end) {
                byte[] bArr = this.buf;
                int i10 = i3 + 1;
                this.pos = i10;
                this.ch = (char) bArr[i10];
                return;
            }
            if (this.eof) {
                return;
            }
            try {
                InputStream inputStream = this.is;
                byte[] bArr2 = this.buf;
                int i11 = inputStream.read(bArr2, 0, bArr2.length);
                this.readCount++;
                if (i11 > 0) {
                    this.ch = (char) this.buf[0];
                    this.pos = 0;
                    this.end = i11 - 1;
                } else {
                    if (i11 == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.ch = (char) 0;
                        this.eof = true;
                        return;
                    }
                    this.pos = 0;
                    this.end = 0;
                    this.buf = null;
                    this.ch = (char) 0;
                    this.eof = true;
                    throw new JSONException("read error");
                }
            } catch (IOException unused) {
                throw new JSONException("read error");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UTF8Validator extends JSONValidator {
        private final byte[] bytes;

        public UTF8Validator(byte[] bArr) {
            this.bytes = bArr;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i3 = this.pos + 1;
            this.pos = i3;
            byte[] bArr = this.bytes;
            if (i3 < bArr.length) {
                this.ch = (char) bArr[i3];
            } else {
                this.ch = (char) 0;
                this.eof = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0183  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x019c  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01bf A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean any() {
        char c;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18 = this.ch;
        if (c18 == '\"') {
            next();
            while (!this.eof) {
                char c19 = this.ch;
                if (c19 == '\\') {
                    next();
                    if (this.ch == 'u') {
                        next();
                        next();
                        next();
                        next();
                        next();
                    } else {
                        next();
                    }
                } else {
                    if (c19 == '\"') {
                        next();
                        this.type = Type.Value;
                        return true;
                    }
                    next();
                }
            }
            return false;
        }
        if (c18 != '+' && c18 != '-') {
            if (c18 == '[') {
                next();
                skipWhiteSpace();
                if (this.ch == ']') {
                    next();
                    this.type = Type.Array;
                    return true;
                }
                while (any()) {
                    skipWhiteSpace();
                    char c20 = this.ch;
                    if (c20 != ',') {
                        if (c20 != ']') {
                            return false;
                        }
                        next();
                        this.type = Type.Array;
                        return true;
                    }
                    next();
                    skipWhiteSpace();
                }
                return false;
            }
            if (c18 == 'f') {
                next();
                if (this.ch != 'a') {
                    return false;
                }
                next();
                if (this.ch != 'l') {
                    return false;
                }
                next();
                if (this.ch != 's') {
                    return false;
                }
                next();
                if (this.ch != 'e') {
                    return false;
                }
                next();
                if (!isWhiteSpace(this.ch) && (c15 = this.ch) != ',' && c15 != ']' && c15 != '}' && c15 != 0) {
                    return false;
                }
                this.type = Type.Value;
                return true;
            }
            if (c18 == 'n') {
                next();
                if (this.ch != 'u') {
                    return false;
                }
                next();
                if (this.ch != 'l') {
                    return false;
                }
                next();
                if (this.ch != 'l') {
                    return false;
                }
                next();
                if (!isWhiteSpace(this.ch) && (c16 = this.ch) != ',' && c16 != ']' && c16 != '}' && c16 != 0) {
                    return false;
                }
                this.type = Type.Value;
                return true;
            }
            if (c18 == 't') {
                next();
                if (this.ch != 'r') {
                    return false;
                }
                next();
                if (this.ch != 'u') {
                    return false;
                }
                next();
                if (this.ch != 'e') {
                    return false;
                }
                next();
                if (!isWhiteSpace(this.ch) && (c17 = this.ch) != ',' && c17 != ']' && c17 != '}' && c17 != 0) {
                    return false;
                }
                this.type = Type.Value;
                return true;
            }
            if (c18 == '{') {
                next();
                while (isWhiteSpace(this.ch)) {
                    next();
                }
                if (this.ch == '}') {
                    next();
                    this.type = Type.Object;
                    return true;
                }
                while (this.ch == '\"') {
                    fieldName();
                    skipWhiteSpace();
                    if (this.ch != ':') {
                        break;
                    }
                    next();
                    skipWhiteSpace();
                    if (!any()) {
                        return false;
                    }
                    skipWhiteSpace();
                    char c21 = this.ch;
                    if (c21 != ',') {
                        if (c21 != '}') {
                            break;
                        }
                        next();
                        this.type = Type.Object;
                        return true;
                    }
                    next();
                    skipWhiteSpace();
                }
                return false;
            }
            switch (c18) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    break;
                default:
                    return false;
            }
        }
        if (c18 == '-' || c18 == '+') {
            next();
            skipWhiteSpace();
            char c22 = this.ch;
            if (c22 >= '0' && c22 <= '9') {
                do {
                    next();
                    c = this.ch;
                    if (c >= '0') {
                    }
                    if (c == '.') {
                        next();
                        c14 = this.ch;
                        if (c14 >= '0' || c14 > '9') {
                            return false;
                        }
                        while (true) {
                            char c23 = this.ch;
                            if (c23 >= '0' && c23 <= '9') {
                                next();
                            }
                        }
                    }
                    c10 = this.ch;
                    if (c10 != 'e' || c10 == 'E') {
                        next();
                        c11 = this.ch;
                        if (c11 != '-' || c11 == '+') {
                            next();
                        }
                        c12 = this.ch;
                        if (c12 >= '0' && c12 <= '9') {
                            next();
                            while (true) {
                                c13 = this.ch;
                                if (c13 < '0' && c13 <= '9') {
                                    next();
                                }
                            }
                        }
                    }
                    this.type = Type.Value;
                    return true;
                } while (c <= '9');
                if (c == '.') {
                    next();
                    c14 = this.ch;
                    if (c14 >= '0') {
                    }
                    return false;
                }
                c10 = this.ch;
                if (c10 != 'e') {
                }
                next();
                c11 = this.ch;
                if (c11 != '-') {
                    next();
                } else {
                    next();
                }
                c12 = this.ch;
                if (c12 >= '0') {
                    next();
                    while (true) {
                        c13 = this.ch;
                        if (c13 < '0') {
                        }
                        this.type = Type.Value;
                        return true;
                        next();
                    }
                }
            }
        } else {
            do {
                next();
                c = this.ch;
                if (c >= '0') {
                }
                if (c == '.') {
                    next();
                    c14 = this.ch;
                    if (c14 >= '0') {
                    }
                    return false;
                }
                c10 = this.ch;
                if (c10 != 'e') {
                }
                next();
                c11 = this.ch;
                if (c11 != '-') {
                    next();
                } else {
                    next();
                }
                c12 = this.ch;
                if (c12 >= '0') {
                    next();
                    while (true) {
                        c13 = this.ch;
                        if (c13 < '0') {
                        }
                        this.type = Type.Value;
                        return true;
                        next();
                    }
                }
            } while (c <= '9');
            if (c == '.') {
                next();
                c14 = this.ch;
                if (c14 >= '0') {
                }
                return false;
            }
            c10 = this.ch;
            if (c10 != 'e') {
            }
            next();
            c11 = this.ch;
            if (c11 != '-') {
                next();
            } else {
                next();
            }
            c12 = this.ch;
            if (c12 >= '0') {
                next();
                while (true) {
                    c13 = this.ch;
                    if (c13 < '0') {
                    }
                    this.type = Type.Value;
                    return true;
                    next();
                }
            }
        }
        return false;
    }

    public static JSONValidator from(String str) {
        return new UTF16Validator(str);
    }

    public static JSONValidator fromUtf8(byte[] bArr) {
        return new UTF8Validator(bArr);
    }

    public static final boolean isWhiteSpace(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n' || c == '\f' || c == '\b';
    }

    public void fieldName() {
        next();
        while (true) {
            char c = this.ch;
            if (c == '\\') {
                next();
                if (this.ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else {
                if (c == '\"') {
                    next();
                    return;
                }
                next();
            }
        }
    }

    public Type getType() {
        if (this.type == null) {
            validate();
        }
        return this.type;
    }

    public boolean isSupportMultiValue() {
        return this.supportMultiValue;
    }

    public abstract void next();

    public JSONValidator setSupportMultiValue(boolean z10) {
        this.supportMultiValue = z10;
        return this;
    }

    public void skipWhiteSpace() {
        while (isWhiteSpace(this.ch)) {
            next();
        }
    }

    public boolean string() {
        next();
        while (!this.eof) {
            char c = this.ch;
            if (c == '\\') {
                next();
                if (this.ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else {
                if (c == '\"') {
                    next();
                    return true;
                }
                next();
            }
        }
        return false;
    }

    public boolean validate() {
        Boolean bool = this.validateResult;
        if (bool != null) {
            return bool.booleanValue();
        }
        while (any()) {
            skipWhiteSpace();
            this.count++;
            if (this.eof) {
                this.validateResult = Boolean.TRUE;
                return true;
            }
            if (!this.supportMultiValue) {
                this.validateResult = Boolean.FALSE;
                return false;
            }
            skipWhiteSpace();
            if (this.eof) {
                this.validateResult = Boolean.TRUE;
                return true;
            }
        }
        this.validateResult = Boolean.FALSE;
        return false;
    }

    public static JSONValidator from(Reader reader) {
        return new ReaderValidator(reader);
    }

    public static JSONValidator fromUtf8(InputStream inputStream) {
        return new UTF8InputStreamValidator(inputStream);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
