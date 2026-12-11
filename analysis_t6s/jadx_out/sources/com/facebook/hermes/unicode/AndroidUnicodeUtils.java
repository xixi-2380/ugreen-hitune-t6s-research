package com.facebook.hermes.unicode;

import java.text.Collator;
import java.text.DateFormat;
import java.text.Normalizer;
import java.util.Locale;
import p133k3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@a
public class AndroidUnicodeUtils {
    @a
    public static String convertToCase(String str, int i3, boolean z10) {
        Locale locale = z10 ? Locale.getDefault() : Locale.ENGLISH;
        if (i3 == 0) {
            return str.toUpperCase(locale);
        }
        if (i3 == 1) {
            return str.toLowerCase(locale);
        }
        throw new RuntimeException("Invalid target case");
    }

    @a
    public static String dateFormat(double d10, boolean z10, boolean z11) {
        DateFormat timeInstance;
        if (z10 && z11) {
            timeInstance = DateFormat.getDateTimeInstance(2, 2);
        } else if (z10) {
            timeInstance = DateFormat.getDateInstance(2);
        } else {
            if (!z11) {
                throw new RuntimeException("Bad dateFormat configuration");
            }
            timeInstance = DateFormat.getTimeInstance(2);
        }
        return timeInstance.format(Long.valueOf((long) d10)).toString();
    }

    @a
    public static int localeCompare(String str, String str2) {
        return Collator.getInstance().compare(str, str2);
    }

    @a
    public static String normalize(String str, int i3) {
        if (i3 == 0) {
            return Normalizer.normalize(str, Normalizer.Form.NFC);
        }
        if (i3 == 1) {
            return Normalizer.normalize(str, Normalizer.Form.NFD);
        }
        if (i3 == 2) {
            return Normalizer.normalize(str, Normalizer.Form.NFKC);
        }
        if (i3 == 3) {
            return Normalizer.normalize(str, Normalizer.Form.NFKD);
        }
        throw new RuntimeException("Invalid form");
    }
}
