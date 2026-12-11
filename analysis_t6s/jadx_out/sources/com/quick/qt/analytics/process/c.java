package com.quick.qt.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.n;
import com.quick.qt.commonsdk.UMConfigure;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
class c extends SQLiteOpenHelper {
    public c(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i3) {
        super(context, str, cursorFactory, i3);
    }

    public static c a(Context context, String str) {
        String strM;
        if (a.j.equals(str)) {
            strM = String.format(a.f24593g, str);
        } else if (UMUtils.isMainProgress(context)) {
            DBPathAdapter dBPathAdapter = UMConfigure.getDBPathAdapter();
            String prefix4DBPath = dBPathAdapter.getPrefix4DBPath();
            if (TextUtils.isEmpty(prefix4DBPath)) {
                strM = String.format(a.f24592f, str);
            } else {
                String businessName4DBPath = dBPathAdapter.getBusinessName4DBPath();
                if (TextUtils.isEmpty(businessName4DBPath)) {
                    businessName4DBPath = a(UMProcessDBHelper.getInstance(context).getCurrentSubProcessDbFileName(), prefix4DBPath);
                }
                strM = !TextUtils.isEmpty(businessName4DBPath) ? o.m(o.o(prefix4DBPath, businessName4DBPath, "_"), String.format(a.f24592f, str)) : String.format(a.f24592f, str);
            }
        } else {
            strM = String.format(a.f24592f, str);
        }
        a.j.equals(str);
        return new c(context, strM, null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase);
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)");
        } catch (SQLException unused) {
        }
    }

    public static String a(Context context) {
        return n.b(context) + "";
    }

    private static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        if (str.startsWith(str2)) {
                            str = str.replace(str2, "");
                        }
                        int iIndexOf = str.indexOf(a.c);
                        return iIndexOf >= 1 ? str.substring(0, iIndexOf - 1) : str;
                    } catch (Throwable unused) {
                        return str;
                    }
                }
            } catch (Throwable unused2) {
                return "";
            }
        }
        return "";
    }

    public static String a(Context context, String str, String str2) {
        boolean z10;
        if (TextUtils.isEmpty(str)) {
            str = a.j;
        }
        String strB = n.b(context) + "";
        if (a.j.equals(str)) {
            strB = n.b(context);
            z10 = true;
        } else {
            z10 = false;
        }
        File file = new File(strB);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (z10) {
            StringBuilder sbW = o.w(strB);
            sbW.append(a.f24593g);
            return String.format(sbW.toString(), str);
        }
        DBPathAdapter dBPathAdapter = UMConfigure.getDBPathAdapter();
        String prefix4DBPath = dBPathAdapter.getPrefix4DBPath();
        String businessName4DBPath = dBPathAdapter.getBusinessName4DBPath();
        if (!TextUtils.isEmpty(prefix4DBPath)) {
            if (TextUtils.isEmpty(businessName4DBPath) && !TextUtils.isEmpty(str2)) {
                businessName4DBPath = a(str2, prefix4DBPath);
            }
            if (!TextUtils.isEmpty(businessName4DBPath)) {
                StringBuilder sbR = D0.c.r(strB, o.o(prefix4DBPath, businessName4DBPath, "_"));
                sbR.append(a.f24592f);
                return String.format(sbR.toString(), str);
            }
            StringBuilder sbW2 = o.w(strB);
            sbW2.append(a.f24592f);
            return String.format(sbW2.toString(), str);
        }
        StringBuilder sbW3 = o.w(strB);
        sbW3.append(a.f24592f);
        return String.format(sbW3.toString(), str);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
    }
}
