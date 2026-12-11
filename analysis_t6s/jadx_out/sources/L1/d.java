package L1;

import B4.C0165e;
import android.os.Build;
import android.os.StrictMode;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f3154b;
    public final File c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f3155d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3157f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f3160i;
    public int k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3159h = 0;
    public final LinkedHashMap j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3161l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f3162m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f3163n = new a(this, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3156e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3158g = 1;

    public d(File file, long j) {
        this.f3153a = file;
        this.f3154b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.f3155d = new File(file, "journal.bkp");
        this.f3157f = j;
    }

    public static void J(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            d(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(d dVar, E4.c cVar, boolean z10) {
        synchronized (dVar) {
            c cVar2 = (c) cVar.f1246b;
            if (cVar2.f3151f != cVar) {
                throw new IllegalStateException();
            }
            if (z10 && !cVar2.f3150e) {
                for (int i3 = 0; i3 < dVar.f3158g; i3++) {
                    if (!((boolean[]) cVar.c)[i3]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i3);
                    }
                    if (!cVar2.f3149d[i3].exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i10 = 0; i10 < dVar.f3158g; i10++) {
                File file = cVar2.f3149d[i10];
                if (!z10) {
                    d(file);
                } else if (file.exists()) {
                    File file2 = cVar2.c[i10];
                    file.renameTo(file2);
                    long j = cVar2.f3148b[i10];
                    long length = file2.length();
                    cVar2.f3148b[i10] = length;
                    dVar.f3159h = (dVar.f3159h - j) + length;
                }
            }
            dVar.k++;
            cVar2.f3151f = null;
            if (cVar2.f3150e || z10) {
                cVar2.f3150e = true;
                dVar.f3160i.append((CharSequence) "CLEAN");
                dVar.f3160i.append(' ');
                dVar.f3160i.append((CharSequence) cVar2.f3147a);
                dVar.f3160i.append((CharSequence) cVar2.a());
                dVar.f3160i.append('\n');
                if (z10) {
                    dVar.f3161l++;
                }
            } else {
                dVar.j.remove(cVar2.f3147a);
                dVar.f3160i.append((CharSequence) "REMOVE");
                dVar.f3160i.append(' ');
                dVar.f3160i.append((CharSequence) cVar2.f3147a);
                dVar.f3160i.append('\n');
            }
            m(dVar.f3160i);
            if (dVar.f3159h > dVar.f3157f || dVar.r()) {
                dVar.f3162m.submit(dVar.f3163n);
            }
        }
    }

    public static void c(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void d(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void m(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static d v(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                J(file2, file3, false);
            }
        }
        d dVar = new d(file, j);
        if (dVar.f3154b.exists()) {
            try {
                dVar.B();
                dVar.w();
                return dVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                dVar.close();
                g.a(dVar.f3153a);
            }
        }
        file.mkdirs();
        d dVar2 = new d(file, j);
        dVar2.F();
        return dVar2;
    }

    public final void B() {
        File file = this.f3154b;
        f fVar = new f(new FileInputStream(file), g.f3169a);
        try {
            String strA = fVar.a();
            String strA2 = fVar.a();
            String strA3 = fVar.a();
            String strA4 = fVar.a();
            String strA5 = fVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f3156e).equals(strA3) || !Integer.toString(this.f3158g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i3 = 0;
            while (true) {
                try {
                    C(fVar.a());
                    i3++;
                } catch (EOFException unused) {
                    this.k = i3 - this.j.size();
                    if (fVar.f3168e == -1) {
                        F();
                    } else {
                        this.f3160i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), g.f3169a));
                    }
                    try {
                        fVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                fVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void C(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i3 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i3);
        LinkedHashMap linkedHashMap = this.j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i3);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i3, iIndexOf2);
        }
        c cVar = (c) linkedHashMap.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            linkedHashMap.put(strSubstring, cVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f3151f = new E4.c(this, cVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        cVar.f3150e = true;
        cVar.f3151f = null;
        if (strArrSplit.length != cVar.f3152g.f3158g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                cVar.f3148b[i10] = Long.parseLong(strArrSplit[i10]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void F() {
        try {
            BufferedWriter bufferedWriter = this.f3160i;
            if (bufferedWriter != null) {
                c(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), g.f3169a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter2.write("1");
                bufferedWriter2.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter2.write(Integer.toString(this.f3156e));
                bufferedWriter2.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter2.write(Integer.toString(this.f3158g));
                bufferedWriter2.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                bufferedWriter2.write(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                for (c cVar : this.j.values()) {
                    if (cVar.f3151f != null) {
                        bufferedWriter2.write("DIRTY " + cVar.f3147a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + cVar.f3147a + cVar.a() + '\n');
                    }
                }
                c(bufferedWriter2);
                if (this.f3154b.exists()) {
                    J(this.f3154b, this.f3155d, true);
                }
                J(this.c, this.f3154b, false);
                this.f3155d.delete();
                this.f3160i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f3154b, true), g.f3169a));
            } catch (Throwable th) {
                c(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void b0() {
        while (this.f3159h > this.f3157f) {
            String str = (String) ((Map.Entry) this.j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f3160i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    c cVar = (c) this.j.get(str);
                    if (cVar != null && cVar.f3151f == null) {
                        for (int i3 = 0; i3 < this.f3158g; i3++) {
                            File file = cVar.c[i3];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.f3159h;
                            long[] jArr = cVar.f3148b;
                            this.f3159h = j - jArr[i3];
                            jArr[i3] = 0;
                        }
                        this.k++;
                        this.f3160i.append((CharSequence) "REMOVE");
                        this.f3160i.append(' ');
                        this.f3160i.append((CharSequence) str);
                        this.f3160i.append('\n');
                        this.j.remove(str);
                        if (r()) {
                            this.f3162m.submit(this.f3163n);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f3160i == null) {
                return;
            }
            Iterator it = new ArrayList(this.j.values()).iterator();
            while (it.hasNext()) {
                E4.c cVar = ((c) it.next()).f3151f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            b0();
            c(this.f3160i);
            this.f3160i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final E4.c l(String str) {
        synchronized (this) {
            try {
                if (this.f3160i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                c cVar = (c) this.j.get(str);
                if (cVar == null) {
                    cVar = new c(this, str);
                    this.j.put(str, cVar);
                } else if (cVar.f3151f != null) {
                    return null;
                }
                E4.c cVar2 = new E4.c(this, cVar);
                cVar.f3151f = cVar2;
                this.f3160i.append((CharSequence) "DIRTY");
                this.f3160i.append(' ');
                this.f3160i.append((CharSequence) str);
                this.f3160i.append('\n');
                m(this.f3160i);
                return cVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized C0165e n(String str) {
        if (this.f3160i == null) {
            throw new IllegalStateException("cache is closed");
        }
        c cVar = (c) this.j.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f3150e) {
            return null;
        }
        for (File file : cVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.k++;
        this.f3160i.append((CharSequence) "READ");
        this.f3160i.append(' ');
        this.f3160i.append((CharSequence) str);
        this.f3160i.append('\n');
        if (r()) {
            this.f3162m.submit(this.f3163n);
        }
        return new C0165e(cVar.c, 5);
    }

    public final boolean r() {
        int i3 = this.k;
        return i3 >= 2000 && i3 >= this.j.size();
    }

    public final void w() throws IOException {
        d(this.c);
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            E4.c cVar2 = cVar.f3151f;
            int i3 = this.f3158g;
            int i10 = 0;
            if (cVar2 == null) {
                while (i10 < i3) {
                    this.f3159h += cVar.f3148b[i10];
                    i10++;
                }
            } else {
                cVar.f3151f = null;
                while (i10 < i3) {
                    d(cVar.c[i10]);
                    d(cVar.f3149d[i10]);
                    i10++;
                }
                it.remove();
            }
        }
    }
}
