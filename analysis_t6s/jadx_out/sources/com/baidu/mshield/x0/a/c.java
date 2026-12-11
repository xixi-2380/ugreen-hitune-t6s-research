package com.baidu.mshield.x0.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int a(Context context, String str, List<String> list) {
        try {
            if (b(context, str)) {
                return 0;
            }
            if (list != null && list.size() != 0) {
                boolean z10 = false;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    String str2 = list.get(i3);
                    if (!TextUtils.isEmpty(str2)) {
                        File file = new File(str2);
                        if (file.exists()) {
                            PackageInfo packageInfoA = a(context, str);
                            if (packageInfoA != null && packageInfoA.firstInstallTime >= file.lastModified()) {
                                return 0;
                            }
                            z10 = true;
                        } else {
                            continue;
                        }
                    }
                }
                if (!z10) {
                    return 2;
                }
            }
            return 1;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
        }
        return 1;
    }

    public static boolean b(Context context, String str) {
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            sb2.append(File.separator);
            sb2.append(str);
            return new File(sb2.toString()).exists();
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return false;
        }
    }

    public static String[] c(Context context, String str) {
        String[] strArr = {"", "", ""};
        try {
            String parent = context.getExternalFilesDir(null).getParentFile().getParent();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(parent);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append(str);
            File file = new File(sb2.toString());
            if (file.exists()) {
                strArr[0] = file.getAbsolutePath();
            }
            File file2 = new File(parent + str2 + str + str2 + "files");
            if (file2.exists()) {
                strArr[1] = file2.getAbsolutePath();
            }
            File file3 = new File(parent + str2 + str + str2 + "cache");
            if (file3.exists()) {
                strArr[2] = file3.getAbsolutePath();
            }
            return strArr;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return strArr;
        }
    }

    public static PackageInfo a(Context context, String str) {
        try {
            return com.baidu.mshield.b.e.c.a(context, str, 0);
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return null;
        }
    }
}
