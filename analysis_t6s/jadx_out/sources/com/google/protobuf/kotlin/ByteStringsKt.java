package com.google.protobuf.kotlin;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\u0002\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\u0015\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0086\u0002\u001a\n\u0010\t\u001a\u00020\u0002*\u00020\n\u001a\n\u0010\t\u001a\u00020\u0002*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u0002*\u00020\r¨\u0006\u000e"}, d2 = {TmpConstant.PROPERTY_IDENTIFIER_GET, "", "Lcom/google/protobuf/ByteString;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "", "isNotEmpty", "", "plus", "other", "toByteString", "Ljava/nio/ByteBuffer;", "", "toByteStringUtf8", "", "java_kotlin-bytestring_lib"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ByteStringsKt {
    public static final byte get(ByteString byteString, int i3) {
        h.g(byteString, "<this>");
        return byteString.byteAt(i3);
    }

    public static final boolean isNotEmpty(ByteString byteString) {
        h.g(byteString, "<this>");
        return !byteString.isEmpty();
    }

    public static final ByteString plus(ByteString byteString, ByteString other) {
        h.g(byteString, "<this>");
        h.g(other, "other");
        ByteString byteStringConcat = byteString.concat(other);
        h.f(byteStringConcat, "concat(...)");
        return byteStringConcat;
    }

    public static final ByteString toByteString(byte[] bArr) {
        h.g(bArr, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(bArr);
        h.f(byteStringCopyFrom, "copyFrom(...)");
        return byteStringCopyFrom;
    }

    public static final ByteString toByteStringUtf8(String str) {
        h.g(str, "<this>");
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8(str);
        h.f(byteStringCopyFromUtf8, "copyFromUtf8(...)");
        return byteStringCopyFromUtf8;
    }

    public static final ByteString toByteString(ByteBuffer byteBuffer) {
        h.g(byteBuffer, "<this>");
        ByteString byteStringCopyFrom = ByteString.copyFrom(byteBuffer);
        h.f(byteStringCopyFrom, "copyFrom(...)");
        return byteStringCopyFrom;
    }
}
