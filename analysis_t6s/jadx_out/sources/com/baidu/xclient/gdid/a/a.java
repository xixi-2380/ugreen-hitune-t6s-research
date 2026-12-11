package com.baidu.xclient.gdid.a;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.f.e;
import com.baidu.xclient.gdid.e.d;
import com.baidu.xclient.gdid.f;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19195a;

    public static String a(Context context) {
        try {
            if (!TextUtils.isEmpty(f19195a)) {
                return f19195a;
            }
            String strB = b(context);
            f19195a = strB;
            if (TextUtils.isEmpty(strB)) {
                String strC = c(context);
                f19195a = strC;
                if (TextUtils.isEmpty(strC)) {
                    f19195a = f.a().m();
                }
            }
            if (TextUtils.isEmpty(f19195a)) {
                f19195a = e.a(UUID.randomUUID().toString());
                String str = new String(Base64.encode(com.baidu.mshield.b.f.a.c("30212102dicudiab".getBytes(), f19195a.getBytes("UTF-8")), 10), "UTF-8");
                f.a().c(str);
                a(context, str);
                b(context, str);
            } else {
                f19195a = new String(com.baidu.mshield.b.f.a.d("30212102dicudiab".getBytes(), Base64.decode(f19195a, 10)), "UTF-8");
            }
            return f19195a;
        } catch (Throwable th) {
            d.a(th);
            f19195a = "";
        }
    }

    public static String b(Context context) {
        try {
            return com.baidu.mshield.b.e.a.a(context, "setting_gdidv", false);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public static String c(Context context) {
        try {
            if (context.checkPermission(PermissionConfig.READ_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (fileA == null) {
                return null;
            }
            FileReader fileReader = new FileReader(fileA);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    fileReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public static void a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_SETTINGS", Process.myPid(), Process.myUid()) == 0) {
                com.baidu.mshield.b.e.a.a(context, "setting_gdidv", str);
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void b(Context context, String str) {
        Throwable th;
        FileChannel channel;
        FileOutputStream fileOutputStream;
        try {
            if (TextUtils.isEmpty(str) || context.checkPermission(PermissionConfig.WRITE_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) == -1) {
                return;
            }
            FileLock fileLockTryLock = null;
            try {
                try {
                    File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (fileA != null) {
                        File parentFile = fileA.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!fileA.exists()) {
                            fileA.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(fileA);
                        try {
                            channel = fileOutputStream.getChannel();
                            try {
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    d.a(th);
                                    if (fileLockTryLock != null) {
                                        fileLockTryLock.release();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th3) {
                                    if (fileLockTryLock != null) {
                                        try {
                                            fileLockTryLock.release();
                                        } catch (Throwable th4) {
                                            d.a(th4);
                                            throw th3;
                                        }
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            channel = null;
                        }
                    } else {
                        channel = null;
                        fileOutputStream = null;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th6) {
                    d.a(th6);
                }
            } catch (Throwable th7) {
                th = th7;
                channel = null;
                fileOutputStream = null;
            }
        } catch (Throwable th8) {
            d.a(th8);
        }
    }
}
