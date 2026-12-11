package org.joda.time.format;

import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.util.internal.StringUtil;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f36836a = Math.log(10.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f36837b = 0;

    public static void a(StringBuffer stringBuffer, int i3, int i10) {
        int iLog;
        if (i3 < 0) {
            stringBuffer.append(Soundex.SILENT_MARKER);
            if (i3 == Integer.MIN_VALUE) {
                while (i10 > 10) {
                    stringBuffer.append('0');
                    i10--;
                }
                stringBuffer.append("2147483648");
                return;
            }
            i3 = -i3;
        }
        if (i3 < 10) {
            while (i10 > 1) {
                stringBuffer.append('0');
                i10--;
            }
            stringBuffer.append((char) (i3 + 48));
            return;
        }
        if (i3 < 100) {
            while (i10 > 2) {
                stringBuffer.append('0');
                i10--;
            }
            int i11 = ((i3 + 1) * 13421772) >> 27;
            stringBuffer.append((char) (i11 + 48));
            stringBuffer.append((char) (((i3 - (i11 << 3)) - (i11 << 1)) + 48));
            return;
        }
        if (i3 < 1000) {
            iLog = 3;
        } else {
            iLog = i3 < 10000 ? 4 : ((int) (Math.log(i3) / f36836a)) + 1;
        }
        while (i10 > iLog) {
            stringBuffer.append('0');
            i10--;
        }
        stringBuffer.append(Integer.toString(i3));
    }

    public static void b(StringBuffer stringBuffer, int i3) {
        if (i3 < 0) {
            stringBuffer.append(Soundex.SILENT_MARKER);
            if (i3 == Integer.MIN_VALUE) {
                stringBuffer.append("2147483648");
                return;
            }
            i3 = -i3;
        }
        if (i3 < 10) {
            stringBuffer.append((char) (i3 + 48));
        } else {
            if (i3 >= 100) {
                stringBuffer.append(Integer.toString(i3));
                return;
            }
            int i10 = ((i3 + 1) * 13421772) >> 27;
            stringBuffer.append((char) (i10 + 48));
            stringBuffer.append((char) (((i3 - (i10 << 3)) - (i10 << 1)) + 48));
        }
    }

    public static int c(long j) {
        int iLog;
        if (j < 0) {
            if (j == Long.MIN_VALUE) {
                return 20;
            }
            iLog = c(-j);
        } else {
            if (j < 10) {
                return 1;
            }
            if (j < 100) {
                return 2;
            }
            if (j < 1000) {
                return 3;
            }
            if (j < OkHttpUtils.DEFAULT_MILLISECONDS) {
                return 4;
            }
            iLog = (int) (Math.log(j) / f36836a);
        }
        return iLog + 1;
    }

    public static String d(int i3, String str) {
        String strConcat = str.length() <= i3 + 35 ? str : str.substring(0, i3 + 32).concat("...");
        if (i3 <= 0) {
            return D0.c.h(StringUtil.DOUBLE_QUOTE, "Invalid format: \"", strConcat);
        }
        if (i3 >= str.length()) {
            return androidx.compose.foundation.text.o.C("Invalid format: \"", strConcat, "\" is too short");
        }
        StringBuilder sbS = D0.c.s("Invalid format: \"", strConcat, "\" is malformed at \"");
        sbS.append(strConcat.substring(i3));
        sbS.append(StringUtil.DOUBLE_QUOTE);
        return sbS.toString();
    }

    public static int e(int i3, String str) {
        int iCharAt = str.charAt(i3) - '0';
        return (str.charAt(i3 + 1) + ((iCharAt << 3) + (iCharAt << 1))) - 48;
    }
}
