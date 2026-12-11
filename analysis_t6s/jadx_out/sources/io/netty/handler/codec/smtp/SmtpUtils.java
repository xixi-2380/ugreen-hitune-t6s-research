package io.netty.handler.codec.smtp;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SmtpUtils {
    private SmtpUtils() {
    }

    public static List<CharSequence> toUnmodifiableList(CharSequence... charSequenceArr) {
        return (charSequenceArr == null || charSequenceArr.length == 0) ? Collections.EMPTY_LIST : Collections.unmodifiableList(Arrays.asList(charSequenceArr));
    }
}
