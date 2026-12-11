package com.airbnb.lottie.parser.moshi;

import com.squareup.moshi.q;
import java.io.IOException;
import okio.Buffer;
import okio.ByteString;
import okio.Options;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f14632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Options f14633b;

    public /* synthetic */ a(String[] strArr, Options options) {
        this.f14632a = strArr;
        this.f14633b = options;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: IOException -> 0x0069, TryCatch #0 {IOException -> 0x0069, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:21:0x0042, B:19:0x003a, B:20:0x003d, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    public static a a(String... strArr) {
        String str;
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            Buffer buffer = new Buffer();
            for (int i3 = 0; i3 < strArr.length; i3++) {
                String str2 = strArr[i3];
                String[] strArr2 = b.f14634e;
                buffer.writeByte(34);
                int length = str2.length();
                int i10 = 0;
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = str2.charAt(i11);
                    if (cCharAt < 128) {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i10 < i11) {
                                buffer.writeUtf8(str2, i10, i11);
                            }
                            buffer.writeUtf8(str);
                            i10 = i11 + 1;
                        }
                    } else {
                        if (cCharAt == 8232) {
                            str = "\\u2028";
                        } else if (cCharAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i10 < i11) {
                            buffer.writeUtf8(str2, i10, i11);
                        }
                        buffer.writeUtf8(str);
                        i10 = i11 + 1;
                    }
                }
                if (i10 < length) {
                    buffer.writeUtf8(str2, i10, length);
                }
                buffer.writeByte(34);
                buffer.readByte();
                byteStringArr[i3] = buffer.readByteString();
            }
            return new a((String[]) strArr.clone(), Options.of(byteStringArr));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public static a b(String... strArr) {
        try {
            ByteString[] byteStringArr = new ByteString[strArr.length];
            Buffer buffer = new Buffer();
            for (int i3 = 0; i3 < strArr.length; i3++) {
                q.F(buffer, strArr[i3]);
                buffer.readByte();
                byteStringArr[i3] = buffer.readByteString();
            }
            return new a((String[]) strArr.clone(), Options.of(byteStringArr));
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }
}
