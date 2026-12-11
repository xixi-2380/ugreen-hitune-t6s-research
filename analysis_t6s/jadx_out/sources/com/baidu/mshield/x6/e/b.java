package com.baidu.mshield.x6.e;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static String a(Context context) {
        try {
            String strC = com.baidu.mshield.x6.b.b.a() ? new com.baidu.mshield.x6.a.b(context).c() : new com.baidu.mshield.x6.a.b(context).b();
            if (TextUtils.isEmpty(strC)) {
                strC = com.baidu.mshield.x6.b.b.a() ? d(context, "x_o_b_d") : d(context, "x_b_d");
            }
            if (TextUtils.isEmpty(strC)) {
                return com.baidu.mshield.x6.b.b.a() ? c(context, ".x_o_b_d") : c(context, ".x_b_d");
            }
            return strC;
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public static void b(Context context) {
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            String strA = a(context);
            if (!TextUtils.isEmpty(strA) && !bVar.f()) {
                if (!a(strA)) {
                    return;
                }
                a(context, 1);
                a(context, 2);
                a(context, 3);
            }
            bVar.b(true);
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static String c(Context context, String str) {
        try {
            File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory() + File.separator + str);
            if (fileA == null || !fileA.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileA));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb2.toString().trim();
                }
                sb2.append(line);
            }
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public static String d(Context context, String str) {
        try {
            return com.baidu.mshield.b.e.a.d(context, str);
        } catch (Throwable th) {
            f.a(th);
            return "";
        }
    }

    public static void e(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.baidu.mshield.x6.b.b.a()) {
                new com.baidu.mshield.x6.a.b(context).h(str);
                b(context, str, "g_m_o_bs");
                a(context, str, ".g_m_o_bs");
            } else {
                new com.baidu.mshield.x6.a.b(context).i(str);
                b(context, str, "g_m_b_s");
                a(context, str, ".g_m_b_s");
            }
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static void b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new com.baidu.mshield.x6.a.b(context).f(str);
            b(context, str, "g_b_d_v");
            a(context, str, ".g_b_d_v");
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static String c(Context context) {
        String strB;
        String strD;
        String strC;
        try {
            if (com.baidu.mshield.x6.b.b.a()) {
                strB = new com.baidu.mshield.x6.a.b(context).c();
                strD = d(context, "x_o_b_d");
                strC = c(context, ".x_o_b_d");
            } else {
                strB = new com.baidu.mshield.x6.a.b(context).b();
                strD = d(context, "x_b_d");
                strC = c(context, ".x_b_d");
            }
            boolean zA = k.a(context, new String[]{PermissionConfig.WRITE_EXTERNAL_STORAGE});
            boolean zA2 = k.a(context, new String[]{"android.permission.WRITE_SETTINGS"});
            if (zA && zA2) {
                if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strD) && TextUtils.isEmpty(strC)) {
                    return "1";
                }
                if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD) || TextUtils.isEmpty(strC)) {
                    return (!TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD) || TextUtils.isEmpty(strC)) ? "4" : "3";
                }
                return "2";
            }
            if (zA && !zA2) {
                if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strC)) {
                    return "1";
                }
                if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strC)) {
                    return (!TextUtils.isEmpty(strB) || TextUtils.isEmpty(strC)) ? "4" : "3";
                }
                return "2";
            }
            if (zA || !zA2) {
                return !TextUtils.isEmpty(strB) ? "2" : "4";
            }
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strD)) {
                return "1";
            }
            if (TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) {
                return (!TextUtils.isEmpty(strB) || TextUtils.isEmpty(strD)) ? "4" : "3";
            }
            return "2";
        } catch (Throwable th) {
            f.a(th);
            return "4";
        }
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (com.baidu.mshield.x6.b.b.a()) {
                new com.baidu.mshield.x6.a.b(context).c(str);
                b(context, str, "x_o_b_d");
                a(context, str, ".x_o_b_d");
            } else {
                new com.baidu.mshield.x6.a.b(context).b(str);
                b(context, str, "x_b_d");
                a(context, str, ".x_b_d");
            }
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static void b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !k.a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
            return;
        }
        try {
            com.baidu.mshield.b.e.a.a(context, str2, str);
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static void a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28 && k.a(context, new String[]{PermissionConfig.WRITE_EXTERNAL_STORAGE})) {
                com.baidu.mshield.b.c.a.a("write Ext id");
                File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                new File(fileA.getParent()).mkdirs();
                FileWriter fileWriter = new FileWriter(fileA, false);
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            }
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static boolean a(String str) {
        try {
            return !TextUtils.isEmpty(str) && str.length() > 70;
        } catch (Throwable th) {
            f.a(th);
        }
    }

    public static void a(Context context, int i3) {
        String str;
        String str2;
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
            if (i3 == 1) {
                if (com.baidu.mshield.x6.b.b.a()) {
                    bVar.c("");
                    str = "x_o_b_d";
                    str2 = ".x_o_b_d";
                } else {
                    bVar.b("");
                    str = "x_b_d";
                    str2 = ".x_b_d";
                }
            } else if (i3 == 2) {
                bVar.f("");
                str = "g_b_d_v";
                str2 = ".g_b_d_v";
            } else if (i3 == 3) {
                bVar.g("");
                str = "g_c_o_m";
                str2 = ".g_c_o_m";
            } else {
                str = "";
                str2 = str;
            }
            try {
                if (!TextUtils.isEmpty(str) && k.a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
                    com.baidu.mshield.b.e.a.a(context, str, "");
                }
            } catch (Throwable th) {
                f.a(th);
            }
            try {
                if (TextUtils.isEmpty(str2) || !k.a(context, new String[]{PermissionConfig.WRITE_EXTERNAL_STORAGE})) {
                    return;
                }
                File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                if (fileA == null || !fileA.exists()) {
                    return;
                }
                fileA.delete();
            } catch (Throwable th2) {
                f.a(th2);
            }
        } catch (Throwable th3) {
            f.a(th3);
        }
    }
}
