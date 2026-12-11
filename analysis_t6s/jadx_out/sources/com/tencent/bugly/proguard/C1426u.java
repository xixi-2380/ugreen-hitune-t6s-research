package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1426u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f26760a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C1426u f26761b;
    private Context c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SharedPreferences f26764f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<Integer, Map<String, C1425t>> f26763e = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26762d = aa.b().f26395d;

    private C1426u(Context context) {
        this.c = context;
        this.f26764f = context.getSharedPreferences("crashrecord", 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[Catch: all -> 0x0031, Exception -> 0x0057, PHI: r6
  0x0042: PHI (r6v10 java.io.ObjectInputStream) = (r6v9 java.io.ObjectInputStream), (r6v11 java.io.ObjectInputStream) binds: [B:21:0x0040, B:26:0x004e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0057, blocks: (B:4:0x0003, B:10:0x002c, B:29:0x0053, B:30:0x0056, B:22:0x0042), top: B:38:0x0003, outer: #0 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r6v6 */
    public synchronized <T extends List<?>> T d(int i3) {
        ObjectInputStream objectInputStream;
        try {
            File file = new File(this.c.getDir("crashrecord", 0), String.valueOf(i3));
            ?? Exists = file.exists();
            try {
                if (Exists == 0) {
                    return null;
                }
                try {
                    objectInputStream = new ObjectInputStream(new FileInputStream(file));
                    try {
                        T t3 = (T) objectInputStream.readObject();
                        objectInputStream.close();
                        return t3;
                    } catch (IOException unused) {
                        al.a("open record file error", new Object[0]);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        return null;
                    } catch (ClassNotFoundException unused2) {
                        al.a("get object error", new Object[0]);
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        return null;
                    }
                } catch (IOException unused3) {
                    objectInputStream = null;
                } catch (ClassNotFoundException unused4) {
                    objectInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    Exists = 0;
                    if (Exists != 0) {
                        Exists.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused5) {
            al.e("readCrashRecord error", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean c(int i3) {
        try {
            try {
                List<C1425t> listD = d(i3);
                if (listD == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (C1425t c1425t : listD) {
                    String str = c1425t.f26755b;
                    if (str != null && str.equalsIgnoreCase(this.f26762d) && c1425t.f26756d > 0) {
                        arrayList.add(c1425t);
                    }
                    if (c1425t.c + 86400000 < jCurrentTimeMillis) {
                        arrayList2.add(c1425t);
                    }
                }
                Collections.sort(arrayList);
                if (arrayList.size() < 2) {
                    listD.removeAll(arrayList2);
                    a(i3, listD);
                    return false;
                }
                if (arrayList.size() <= 0 || ((C1425t) arrayList.get(arrayList.size() - 1)).c + 86400000 >= jCurrentTimeMillis) {
                    return true;
                }
                listD.clear();
                a(i3, listD);
                return false;
            } catch (Exception unused) {
                al.e("isFrequentCrash failed", new Object[0]);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean b(int i3) {
        boolean z10;
        z10 = true;
        try {
            z10 = this.f26764f.getBoolean(i3 + "_" + this.f26762d, true);
            ak.a().a(new g0(this, i3, 1));
        } catch (Exception unused) {
            al.e("canInit error", new Object[0]);
            return z10;
        }
        return z10;
    }

    public static synchronized C1426u a(Context context) {
        try {
            if (f26761b == null) {
                f26761b = new C1426u(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26761b;
    }

    public static synchronized C1426u a() {
        return f26761b;
    }

    public static /* synthetic */ boolean b(C1425t c1425t, C1425t c1425t2) {
        String str = c1425t.f26757e;
        if (str != null && !str.equalsIgnoreCase(c1425t2.f26757e)) {
            return true;
        }
        String str2 = c1425t.f26758f;
        return !(str2 == null || str2.equalsIgnoreCase(c1425t2.f26758f)) || c1425t.f26756d <= 0;
    }

    public final void a(int i3) {
        ak.a().a(new g0(this, i3, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x004c A[Catch: all -> 0x002a, Exception -> 0x0050, TRY_ENTER, TryCatch #1 {Exception -> 0x0050, blocks: (B:7:0x0006, B:11:0x0025, B:32:0x004c, B:33:0x004f, B:26:0x0043), top: B:39:0x0006, outer: #3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.ObjectOutputStream] */
    public synchronized <T extends List<?>> void a(int i3, T t3) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        IOException e10;
        if (t3 == null) {
            return;
        }
        try {
            ?? dir = this.c.getDir("crashrecord", 0);
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File((File) dir, String.valueOf(i3))));
                    try {
                        objectOutputStream.writeObject(t3);
                        objectOutputStream.close();
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        al.a("open record file error", new Object[0]);
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dir != 0) {
                        dir.close();
                    }
                    throw th;
                }
            } catch (IOException e12) {
                objectOutputStream = null;
                e10 = e12;
            } catch (Throwable th3) {
                dir = 0;
                th = th3;
                if (dir != 0) {
                    dir.close();
                }
                throw th;
            }
        } catch (Exception unused) {
            al.e("writeCrashRecord error", new Object[0]);
        }
    }

    public static /* synthetic */ boolean a(C1425t c1425t, C1425t c1425t2) {
        String str;
        return c1425t.f26759g == c1425t2.f26759g && (str = c1425t.f26755b) != null && str.equalsIgnoreCase(c1425t2.f26755b);
    }
}
