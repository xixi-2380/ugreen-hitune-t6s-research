package com.baidu.bbalbscesium;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f15887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f15888b;

    public g(Context context, c cVar) {
        this.f15887a = context;
        this.f15888b = cVar;
    }

    private f a() {
        File file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid2");
        if (file.exists()) {
            return f.b(com.baidu.bbalbscesium.g.c.a(file));
        }
        return null;
    }

    private f b() {
        return f.a(c("com.baidu.deviceid"), c("bd_setting_i"));
    }

    private String c(String str) {
        try {
            return Settings.System.getString(this.f15887a.getContentResolver(), str);
        } catch (Exception e10) {
            com.baidu.bbalbscesium.g.c.a(e10);
            return null;
        }
    }

    private String d(String str) {
        return "0";
    }

    private f e(String str) {
        String str2;
        String str3 = "";
        File file = new File(Environment.getExternalStorageDirectory(), "baidu/.cuid");
        if (!file.exists()) {
            file = new File(Environment.getExternalStorageDirectory(), "backups/.SystemConfig/.cuid");
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\r\n");
            }
            bufferedReader.close();
            byte[] bArrA = com.baidu.bbalbscesium.c.a.g.a();
            String[] strArrSplit = new String(com.baidu.bbalbscesium.c.a.c.a(bArrA, bArrA, com.baidu.bbalbscesium.e.a.a(sb2.toString().getBytes()))).split("=");
            if (strArrSplit == null || strArrSplit.length != 2) {
                str2 = "";
            } else {
                str2 = strArrSplit[0];
                try {
                    str3 = strArrSplit[1];
                } catch (FileNotFoundException | IOException | Exception unused) {
                }
            }
        } catch (FileNotFoundException | IOException | Exception unused2) {
        }
        return f.a(str3, str2);
    }

    private f a(Context context) {
        List<b> listB = this.f15888b.b(context);
        f fVar = null;
        if (listB != null) {
            File filesDir = context.getFilesDir();
            String name = "files";
            if (!"files".equals(filesDir.getName())) {
                Log.e("CuidV266Manager", "fetal error:: app files dir name is unexpectedly :: " + filesDir.getAbsolutePath());
                name = filesDir.getName();
            }
            for (b bVar : listB) {
                if (!bVar.f15762d) {
                    File file = new File(new File(bVar.f15760a.dataDir, name), "libcuid.so");
                    if (file.exists()) {
                        f fVarB = f.b(com.baidu.bbalbscesium.g.c.a(file));
                        if (fVarB != null) {
                            return fVarB;
                        }
                        fVar = fVarB;
                    } else {
                        continue;
                    }
                }
            }
        }
        return fVar;
    }

    private boolean b(String str) {
        return this.f15887a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public f a(String str) {
        boolean z10;
        f fVarA = a(this.f15887a);
        if (fVarA == null) {
            fVarA = f.b(c("com.baidu.deviceid.v2"));
        }
        boolean zB = b(PermissionConfig.READ_EXTERNAL_STORAGE);
        if (fVarA == null && zB) {
            fVarA = a();
        }
        if (fVarA == null) {
            fVarA = b();
        }
        if (fVarA == null && zB) {
            fVarA = e(d(""));
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            d("");
        }
        if (fVarA != null) {
            fVarA.c();
        }
        return fVarA;
    }
}
