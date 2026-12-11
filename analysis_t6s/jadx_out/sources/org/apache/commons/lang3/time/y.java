package org.apache.commons.lang3.time;

import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f36499a = Pattern.compile("^(?:(?i)GMT)?([+-])?(\\d\\d?)?(:?(\\d\\d?))?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TimeZone f36500b = new GmtTimeZone(false, 0, 0);

    public static TimeZone a(String str) {
        if (!"Z".equals(str) && !"UTC".equals(str)) {
            Matcher matcher = f36499a.matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            String strGroup = matcher.group(2);
            boolean z10 = false;
            int i3 = strGroup != null ? Integer.parseInt(strGroup) : 0;
            String strGroup2 = matcher.group(4);
            int i10 = strGroup2 != null ? Integer.parseInt(strGroup2) : 0;
            if (i3 != 0 || i10 != 0) {
                String strGroup3 = matcher.group(1);
                if (strGroup3 != null && strGroup3.charAt(0) == '-') {
                    z10 = true;
                }
                return new GmtTimeZone(z10, i3, i10);
            }
        }
        return f36500b;
    }
}
