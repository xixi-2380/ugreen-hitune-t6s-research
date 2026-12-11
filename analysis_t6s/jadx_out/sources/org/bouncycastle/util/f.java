package org.bouncycastle.util;

import java.security.AccessControlException;
import java.security.AccessController;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f36693a = new ThreadLocal();

    public static String a(String str) {
        String str2;
        String str3 = (String) AccessController.doPrivileged(new p121ie.b(str, 3));
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) f36693a.get();
        return (map == null || (str2 = (String) map.get(str)) == null) ? (String) AccessController.doPrivileged(new p121ie.b(str, 4)) : str2;
    }

    public static boolean b(String str) {
        try {
            String strA = a(str);
            return strA != null && strA.length() == 4 && (strA.charAt(0) == 't' || strA.charAt(0) == 'T') && ((strA.charAt(1) == 'r' || strA.charAt(1) == 'R') && ((strA.charAt(2) == 'u' || strA.charAt(2) == 'U') && (strA.charAt(3) == 'e' || strA.charAt(3) == 'E')));
        } catch (AccessControlException unused) {
        }
    }
}
