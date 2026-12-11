package io.mimi.sdk.core.model;

import io.mimi.sdk.common.internal.crypto.Algorithm;
import io.mimi.sdk.common.internal.crypto.a;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"USER_ID_HEX_CHARS_LENGTH", "", "anonymousIdToMimiUserId", "", "libcore_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MimiUserKt {
    private static final int USER_ID_HEX_CHARS_LENGTH = 32;

    public static final String anonymousIdToMimiUserId(String str) {
        h.g(str, "<this>");
        String strSubstring = a.a(str, Algorithm.SHA256).substring(0, 32);
        h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
