package org.bouncycastle.crypto.util;

import Qd.h;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import p130jd.C1922q;
import p274wd.f;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f36537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f36538b = Collections.unmodifiableMap(new HashMap<String, C1922q>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves$1
        {
            put("nistp256", f.f38280G);
            put("nistp384", f.f38301z);
            put("nistp521", f.f38274A);
            put("nistk163", f.f38281a);
            put("nistp192", f.f38279F);
            put("nistp224", f.f38300y);
            put("nistk233", f.f38295r);
            put("nistb233", f.f38296s);
            put("nistk283", f.f38289l);
            put("nistk409", f.f38275B);
            put("nistb409", f.f38276C);
            put("nistt571", f.f38277D);
        }
    });
    public static final Map c = Collections.unmodifiableMap(new HashMap<String, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves$2
        {
            String[][] strArr = {new String[]{"secp256r1", "nistp256"}, new String[]{"secp384r1", "nistp384"}, new String[]{"secp521r1", "nistp521"}, new String[]{"sect163k1", "nistk163"}, new String[]{"secp192r1", "nistp192"}, new String[]{"secp224r1", "nistp224"}, new String[]{"sect233k1", "nistk233"}, new String[]{"sect233r1", "nistb233"}, new String[]{"sect283k1", "nistk283"}, new String[]{"sect409k1", "nistk409"}, new String[]{"sect409r1", "nistb409"}, new String[]{"sect571k1", "nistt571"}};
            for (int i3 = 0; i3 != 12; i3++) {
                String[] strArr2 = strArr[i3];
                put(strArr2[0], strArr2[1]);
            }
        }
    });

    static {
        new HashMap<h, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves$3
            {
                Enumeration enumerationElements = Ed.b.f1427e.elements();
                while (enumerationElements.hasMoreElements()) {
                    String str = (String) enumerationElements.nextElement();
                    put(Ed.b.d(str).f750b, str);
                }
            }
        };
        f36537a = Collections.unmodifiableMap(new HashMap<C1922q, String>() { // from class: org.bouncycastle.crypto.util.SSHNamedCurves$4
            {
                for (String str : d.f36538b.keySet()) {
                    put(d.f36538b.get(str), str);
                }
            }
        });
    }
}
