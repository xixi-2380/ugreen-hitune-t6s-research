package com.baidu.bbalbscesium.f;

import android.content.Context;
import com.baidu.bbalbscesium.c.b.c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f15881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0082a f15882b;

    /* JADX INFO: renamed from: com.baidu.bbalbscesium.f.a$a, reason: collision with other inner class name */
    public final class C0082a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f15884b;
        private String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C0082a f15885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f15886e = true;

        public C0082a(File file) {
            this.f15884b = file;
            this.c = file.getName();
        }

        public C0082a a(File file) {
            if (this.f15886e) {
                throw new IllegalStateException("isolate session is not support");
            }
            ArrayList arrayList = new ArrayList();
            C0082a c0082aD = this;
            do {
                arrayList.add(c0082aD.c());
                c0082aD = c0082aD.d();
            } while (c0082aD != null);
            int size = arrayList.size() - 1;
            while (size >= 0) {
                File file2 = new File(file, (String) arrayList.get(size));
                size--;
                file = file2;
            }
            return a.this.new C0082a(file);
        }

        public File b() {
            File file = this.f15884b;
            if (file != null) {
                return file;
            }
            File file2 = this.f15885d == null ? new File(a.this.a(), this.c) : new File(this.f15885d.b(), this.c);
            this.f15884b = file2;
            return file2;
        }

        public String c() {
            return this.c;
        }

        public C0082a d() {
            return this.f15885d;
        }

        public C0082a(String str, C0082a c0082a) {
            this.c = str;
            this.f15885d = c0082a;
        }

        public C0082a a(String str) {
            return a.this.new C0082a(str, this);
        }

        public String a(String str, boolean z10) {
            return a.a(b(), str, "UTF-8", z10);
        }

        public void a() {
            b().mkdirs();
        }

        public boolean a(String str, String str2, boolean z10) {
            return a.a(b(), str, str2, "UTF-8", z10);
        }
    }

    public a(Context context) {
        this.f15881a = context;
        c().mkdirs();
    }

    private File c() {
        return new File(a(), ".cesium");
    }

    public File a() {
        return new File(this.f15881a.getApplicationInfo().dataDir);
    }

    public synchronized C0082a b() {
        try {
            if (this.f15882b == null) {
                this.f15882b = new C0082a(".cesium", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f15882b;
    }

    public static String a(File file, String str, String str2, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        a(file);
        File file2 = new File(file, str);
        FileInputStream fileInputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i3);
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (z10) {
                        byteArray = new c().b(byteArray);
                    }
                    String str3 = new String(byteArray, str2);
                    com.baidu.bbalbscesium.g.c.a(fileInputStream);
                    com.baidu.bbalbscesium.g.c.a(byteArrayOutputStream);
                    return str3;
                } catch (Exception unused) {
                    fileInputStream2 = fileInputStream;
                    com.baidu.bbalbscesium.g.c.a(fileInputStream2);
                    com.baidu.bbalbscesium.g.c.a(byteArrayOutputStream);
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    com.baidu.bbalbscesium.g.c.a(fileInputStream);
                    com.baidu.bbalbscesium.g.c.a(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
            }
        } catch (Exception unused3) {
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    public static void a(File file) {
        file.mkdirs();
    }

    public static boolean a(File file, String str, String str2, String str3, boolean z10) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        a(file);
        File file2 = new File(file, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file2);
            try {
                if (z10) {
                    fileOutputStream.write(new c().a(str2.getBytes()));
                } else {
                    fileOutputStream.write(str2.getBytes(str3));
                }
                com.baidu.bbalbscesium.g.c.a(fileOutputStream);
                return true;
            } catch (Exception unused) {
                fileOutputStream2 = fileOutputStream;
                com.baidu.bbalbscesium.g.c.a(fileOutputStream2);
                return false;
            } catch (Throwable th2) {
                th = th2;
                com.baidu.bbalbscesium.g.c.a(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
        }
    }
}
