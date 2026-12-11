package io.mimi.sdk.common.internal.crypto;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final String a(String str, Algorithm algorithm) throws NoSuchAlgorithmException {
        h.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.getAlgorithmName());
        byte[] bytes = str.getBytes(c.f35000a);
        h.f(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        h.f(bArrDigest, "md.digest(toByteArray())");
        return p.D0(bArrDigest, "", new Function1() { // from class: io.mimi.sdk.common.internal.crypto.CryptoUtilsKt$toHexString$1
            public final CharSequence invoke(byte b10) {
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        });
    }
}
