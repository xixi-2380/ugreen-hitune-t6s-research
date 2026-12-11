package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20419a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f20420b = new HashMap();
    public final HashSet c;

    public c(Context context) {
        HashSet hashSet = new HashSet();
        String strH = h(context.getApplicationInfo().sourceDir);
        if (strH != null) {
            hashSet.add(strH);
        }
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String str : context.getApplicationInfo().splitSourceDirs) {
                String strH2 = h(str);
                if (strH2 != null) {
                    hashSet.add(strH2);
                }
            }
        }
        this.c = hashSet;
    }

    public static String h(String str) {
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        if (str == null || str.isEmpty()) {
            Log.w("SoLoader", "Cannot compute fallback path, apk path is ".concat(str == null ? TmpConstant.GROUP_ROLE_UNKNOWN : "empty"));
            return null;
        }
        if (supportedAbis == null || supportedAbis.length == 0) {
            Log.w("SoLoader", "Cannot compute fallback path, supportedAbis is ".concat(supportedAbis == null ? TmpConstant.GROUP_ROLE_UNKNOWN : "empty"));
            return null;
        }
        StringBuilder sbR = D0.c.r(str, "!/lib/");
        sbR.append(supportedAbis[0]);
        return sbR.toString();
    }

    @Override // com.facebook.soloader.t
    public final u a(Context context) {
        c cVar = new c(context);
        try {
            cVar.i();
            return cVar;
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.soloader.u
    public final String b() {
        return "DirectApkSoSource";
    }

    @Override // com.facebook.soloader.u
    public final int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f20404b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                return 0;
            }
            String str2 = (String) it.next();
            Set set = (Set) this.f20419a.get(str2);
            if (TextUtils.isEmpty(str2) || set == null || !set.contains(str)) {
                r.h("SoLoader", str + " not found on " + str2);
            } else {
                Set setG = g(str2, str);
                if (setG == null) {
                    String strSubstring = str2.substring(0, str2.indexOf(33));
                    ZipFile zipFile = new ZipFile(strSubstring);
                    try {
                        String str3 = str2.substring(str2.indexOf(33) + 2) + File.separator + str;
                        ZipEntry entry = zipFile.getEntry(str3);
                        if (entry == null) {
                            Log.e("SoLoader", str3 + " not found in " + strSubstring);
                        } else {
                            i iVar = new i(zipFile, entry);
                            try {
                                for (String str4 : s.a(str, iVar)) {
                                    if (!str4.startsWith("/")) {
                                        e(str2, str, str4);
                                    }
                                }
                                iVar.close();
                            } catch (Throwable th) {
                                try {
                                    iVar.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                        zipFile.close();
                        setG = g(str2, str);
                    } catch (Throwable th3) {
                        try {
                            zipFile.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (setG != null) {
                    Iterator it2 = setG.iterator();
                    while (it2.hasNext()) {
                        SoLoader.l((String) it2.next(), i3, threadPolicy);
                    }
                }
                try {
                    i3 |= 4;
                    SoLoader.f20404b.s(i3, str2 + File.separator + str);
                    r.b(str + " found on " + str2);
                    return 1;
                } catch (UnsatisfiedLinkError e10) {
                    Log.w("SoLoader", str + " not found on " + str2 + " flag: " + i3, e10);
                }
            }
        }
    }

    @Override // com.facebook.soloader.u
    public final void d(int i3) throws IOException {
        i();
    }

    public final void e(String str, String str2, String str3) {
        synchronized (this.f20420b) {
            try {
                String str4 = str + str2;
                if (!this.f20420b.containsKey(str4)) {
                    this.f20420b.put(str4, new HashSet());
                }
                ((Set) this.f20420b.get(str4)).add(str3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(String str, String str2) {
        synchronized (this.f20419a) {
            try {
                if (!this.f20419a.containsKey(str)) {
                    this.f20419a.put(str, new HashSet());
                }
                ((Set) this.f20419a.get(str)).add(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Set g(String str, String str2) {
        Set set;
        synchronized (this.f20420b) {
            set = (Set) this.f20420b.get(str + str2);
        }
        return set;
    }

    public final void i() throws IOException {
        int iIndexOf;
        int i3;
        for (String str : this.c) {
            String strSubstring = (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(33)) < 0 || (i3 = iIndexOf + 2) >= str.length()) ? null : str.substring(i3);
            if (!TextUtils.isEmpty(strSubstring)) {
                ZipFile zipFile = new ZipFile(str.substring(0, str.indexOf(33)));
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (zipEntryNextElement != null && zipEntryNextElement.getMethod() == 0 && zipEntryNextElement.getName().startsWith(strSubstring) && zipEntryNextElement.getName().endsWith(".so")) {
                            f(str, zipEntryNextElement.getName().substring(strSubstring.length() + 1));
                        }
                    }
                    zipFile.close();
                } catch (Throwable th) {
                    try {
                        zipFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // com.facebook.soloader.u
    public final String toString() {
        return "DirectApkSoSource[root = " + this.c.toString() + ']';
    }
}
