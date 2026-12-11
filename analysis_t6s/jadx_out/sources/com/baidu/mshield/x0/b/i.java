package com.baidu.mshield.x0.b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f18475a = "";

    public static String a(Context context) {
        if (TextUtils.isEmpty(f18475a)) {
            f18475a = new i().f(context);
        }
        return f18475a;
    }

    public String b(Context context) {
        String strB = g.b(context);
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(strB)) {
            return "1|" + com.baidu.mshield.b.f.e.a(UUID.randomUUID().toString());
        }
        return "0|" + com.baidu.mshield.b.f.e.a("" + strB);
    }

    public String c(Context context) {
        try {
            com.baidu.mshield.x0.j.c cVar = new com.baidu.mshield.x0.j.c(context);
            String strF = cVar.f();
            if (!TextUtils.isEmpty(strF)) {
                return strF;
            }
            String strE = cVar.e();
            if (TextUtils.isEmpty(strE)) {
                return "";
            }
            cVar.e(strE);
            return strE;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public String d(Context context) {
        try {
            return a(context, "com.q.zi.i");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public String e(Context context) {
        try {
            if (!b(context, PermissionConfig.READ_EXTERNAL_STORAGE)) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.getExternalStorageDirectory());
            String str = File.separator;
            sb2.append(str);
            sb2.append(".zp");
            sb2.append(str);
            sb2.append(".icosc");
            File fileA = com.baidu.mshield.b.e.a.a(context, sb2.toString());
            if (fileA.exists()) {
                return a(fileA);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    public final String f(Context context) {
        boolean z10;
        String strC = c(context);
        boolean z11 = false;
        if (TextUtils.isEmpty(strC)) {
            strC = d(context);
            z10 = true;
            if (TextUtils.isEmpty(strC)) {
                strC = e(context);
                if (TextUtils.isEmpty(strC)) {
                    strC = b(context);
                    z11 = true;
                    z11 = true;
                } else {
                    z11 = false;
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            if (z11 || TextUtils.isEmpty(c(context))) {
                new com.baidu.mshield.x0.j.c(context).d(strC);
            }
            if (z10 || TextUtils.isEmpty(d(context))) {
                a(context, "com.q.zi.i", strC);
            }
            if (b(context, PermissionConfig.WRITE_EXTERNAL_STORAGE) && (z11 || TextUtils.isEmpty(e(context)))) {
                c(context, strC);
            }
            return strC;
        }
        z10 = z11;
        if (z11) {
            new com.baidu.mshield.x0.j.c(context).d(strC);
        } else {
            new com.baidu.mshield.x0.j.c(context).d(strC);
        }
        if (z10) {
            a(context, "com.q.zi.i", strC);
        } else {
            a(context, "com.q.zi.i", strC);
        }
        if (b(context, PermissionConfig.WRITE_EXTERNAL_STORAGE)) {
            c(context, strC);
        }
        return strC;
    }

    public final String a(Context context, String str) {
        try {
            return com.baidu.mshield.b.e.a.d(context, str);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public final boolean b(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public final String a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
            try {
                char[] cArr = new char[8192];
                CharArrayWriter charArrayWriter = new CharArrayWriter();
                while (true) {
                    int i3 = fileReader.read(cArr);
                    if (i3 > 0) {
                        charArrayWriter.write(cArr, 0, i3);
                    } else {
                        String string = charArrayWriter.toString();
                        try {
                            fileReader.close();
                            return string;
                        } catch (Throwable th) {
                            d.a(th);
                            return string;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    d.a(th);
                    return null;
                } finally {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable th3) {
                            d.a(th3);
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
        }
    }

    public final void c(Context context, String str) {
        Throwable th;
        FileWriter fileWriter;
        try {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    return;
                }
                File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory() + File.separator + ".zp");
                File file = new File(fileA, ".icosc");
                if (fileA.exists()) {
                    if (!fileA.isDirectory()) {
                        fileA.delete();
                        fileA.mkdirs();
                    }
                } else {
                    fileA.mkdirs();
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    fileWriter.close();
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                d.a(th3);
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            fileWriter = null;
        }
        try {
            d.a(th);
            if (fileWriter != null) {
                fileWriter.close();
            }
        } catch (Throwable th5) {
            if (fileWriter != null) {
                try {
                    fileWriter.close();
                } catch (Throwable th6) {
                    d.a(th6);
                }
            }
            throw th5;
        }
    }

    public final boolean a(Context context, String str, String str2) {
        try {
            com.baidu.mshield.b.e.a.a(context, str, str2);
            return true;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }
}
