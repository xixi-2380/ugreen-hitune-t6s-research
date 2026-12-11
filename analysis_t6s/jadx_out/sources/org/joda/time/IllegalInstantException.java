package org.joda.time;

import androidx.compose.foundation.text.o;
import org.joda.time.format.AbstractC2162a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class IllegalInstantException extends IllegalArgumentException {
    private static final long serialVersionUID = 2858712538216L;

    public IllegalInstantException(String str) {
        super(str);
    }

    private static String createMessage(long j, String str) {
        return o.C("Illegal instant due to time zone offset transition (daylight savings time 'gap'): ", AbstractC2162a.a("yyyy-MM-dd'T'HH:mm:ss.SSS").e(new Instant(j)), str != null ? o.C(" (", str, ")") : "");
    }

    public static boolean isIllegalInstant(Throwable th) {
        if (th instanceof IllegalInstantException) {
            return true;
        }
        if (th.getCause() == null || th.getCause() == th) {
            return false;
        }
        return isIllegalInstant(th.getCause());
    }

    public IllegalInstantException(long j, String str) {
        super(createMessage(j, str));
    }
}
