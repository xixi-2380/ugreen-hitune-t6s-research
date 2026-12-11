package coil.disk;

import coil.util.k;
import io.netty.util.internal.StringUtil;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.m;
import kotlin.text.Regex;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.D;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Closeable, Flushable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Regex f14263q = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f14264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14265b;
    public final Path c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f14266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f14267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f14268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f14269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14271i;
    public BufferedSink j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f14272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f14273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f14274n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14275o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f14276p;

    public f(long j, AbstractC2133w abstractC2133w, FileSystem fileSystem, Path path) {
        this.f14264a = path;
        this.f14265b = j;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = path.resolve("journal");
        this.f14266d = path.resolve("journal.tmp");
        this.f14267e = path.resolve("journal.bkp");
        this.f14268f = new LinkedHashMap(0, 0.75f, true);
        this.f14269g = D.c(G2.a.H(abstractC2133w.f0(1), D.e()));
        this.f14276p = new e(fileSystem);
    }

    public static void C(String str) {
        if (!f14263q.matches(str)) {
            throw new IllegalArgumentException(D0.c.h(StringUtil.DOUBLE_QUOTE, "keys must match regex [a-z0-9_-]{1,120}: \"", str).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x011c A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0020, B:15:0x0030, B:23:0x003e, B:25:0x0056, B:29:0x0073, B:31:0x0083, B:33:0x008a, B:26:0x005c, B:28:0x006c, B:37:0x00aa, B:39:0x00b1, B:42:0x00b6, B:44:0x00c7, B:47:0x00cc, B:52:0x0108, B:54:0x0113, B:58:0x011c, B:48:0x00e4, B:50:0x00f9, B:51:0x0105, B:36:0x009a, B:61:0x0121, B:62:0x0128), top: B:65:0x0001 }] */
    public static final void a(f fVar, E4.c cVar, boolean z10) {
        synchronized (fVar) {
            c cVar2 = (c) cVar.f1246b;
            if (!kotlin.jvm.internal.h.b(cVar2.f14258g, cVar)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || cVar2.f14257f) {
                for (int i3 = 0; i3 < 2; i3++) {
                    fVar.f14276p.delete((Path) cVar2.f14255d.get(i3));
                }
            } else {
                for (int i10 = 0; i10 < 2; i10++) {
                    if (((boolean[]) cVar.c)[i10] && !fVar.f14276p.exists((Path) cVar2.f14255d.get(i10))) {
                        cVar.c(false);
                        return;
                    }
                }
                for (int i11 = 0; i11 < 2; i11++) {
                    Path path = (Path) cVar2.f14255d.get(i11);
                    Path path2 = (Path) cVar2.c.get(i11);
                    if (fVar.f14276p.exists(path)) {
                        fVar.f14276p.atomicMove(path, path2);
                    } else {
                        e eVar = fVar.f14276p;
                        Path path3 = (Path) cVar2.c.get(i11);
                        if (!eVar.exists(path3)) {
                            k.a(eVar.sink(path3));
                        }
                    }
                    long j = cVar2.f14254b[i11];
                    Long size = fVar.f14276p.metadata(path2).getSize();
                    long jLongValue = size != null ? size.longValue() : 0L;
                    cVar2.f14254b[i11] = jLongValue;
                    fVar.f14270h = (fVar.f14270h - j) + jLongValue;
                }
            }
            cVar2.f14258g = null;
            if (cVar2.f14257f) {
                fVar.w(cVar2);
                return;
            }
            fVar.f14271i++;
            BufferedSink bufferedSink = fVar.j;
            kotlin.jvm.internal.h.d(bufferedSink);
            if (z10 || cVar2.f14256e) {
                cVar2.f14256e = true;
                bufferedSink.writeUtf8("CLEAN");
                bufferedSink.writeByte(32);
                bufferedSink.writeUtf8(cVar2.f14253a);
                for (long j2 : cVar2.f14254b) {
                    bufferedSink.writeByte(32).writeDecimalLong(j2);
                }
                bufferedSink.writeByte(10);
            } else {
                fVar.f14268f.remove(cVar2.f14253a);
                bufferedSink.writeUtf8("REMOVE");
                bufferedSink.writeByte(32);
                bufferedSink.writeUtf8(cVar2.f14253a);
                bufferedSink.writeByte(10);
            }
            bufferedSink.flush();
            if (fVar.f14270h > fVar.f14265b) {
                fVar.m();
            } else if (fVar.f14271i >= 2000) {
                fVar.m();
            }
        }
    }

    public final void B() {
        while (this.f14270h > this.f14265b) {
            for (c cVar : this.f14268f.values()) {
                if (!cVar.f14257f) {
                    w(cVar);
                }
            }
            return;
        }
        this.f14274n = false;
    }

    public final synchronized void F() {
        m mVar;
        try {
            BufferedSink bufferedSink = this.j;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink bufferedSinkBuffer = Okio.buffer(this.f14276p.sink(this.f14266d, false));
            Throwable th = null;
            try {
                bufferedSinkBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
                bufferedSinkBuffer.writeUtf8("1").writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(1).writeByte(10);
                bufferedSinkBuffer.writeDecimalLong(2).writeByte(10);
                bufferedSinkBuffer.writeByte(10);
                for (c cVar : this.f14268f.values()) {
                    if (cVar.f14258g != null) {
                        bufferedSinkBuffer.writeUtf8("DIRTY");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(cVar.f14253a);
                        bufferedSinkBuffer.writeByte(10);
                    } else {
                        bufferedSinkBuffer.writeUtf8("CLEAN");
                        bufferedSinkBuffer.writeByte(32);
                        bufferedSinkBuffer.writeUtf8(cVar.f14253a);
                        for (long j : cVar.f14254b) {
                            bufferedSinkBuffer.writeByte(32).writeDecimalLong(j);
                        }
                        bufferedSinkBuffer.writeByte(10);
                    }
                }
                mVar = m.f33901a;
                try {
                    bufferedSinkBuffer.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                if (bufferedSinkBuffer != null) {
                    try {
                        bufferedSinkBuffer.close();
                    } catch (Throwable th4) {
                        kotlin.d.a(th3, th4);
                    }
                }
                mVar = null;
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            kotlin.jvm.internal.h.d(mVar);
            if (this.f14276p.exists(this.c)) {
                this.f14276p.atomicMove(this.c, this.f14267e);
                this.f14276p.atomicMove(this.f14266d, this.c);
                this.f14276p.delete(this.f14267e);
            } else {
                this.f14276p.atomicMove(this.f14266d, this.c);
            }
            this.j = Okio.buffer(new g(this.f14276p.appendingSink(this.c), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
            this.f14271i = 0;
            this.k = false;
            this.f14275o = false;
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final synchronized E4.c c(String str) {
        if (this.f14273m) {
            throw new IllegalStateException("cache is closed");
        }
        C(str);
        l();
        c cVar = (c) this.f14268f.get(str);
        if ((cVar != null ? cVar.f14258g : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f14259h != 0) {
            return null;
        }
        if (!this.f14274n && !this.f14275o) {
            BufferedSink bufferedSink = this.j;
            kotlin.jvm.internal.h.d(bufferedSink);
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(str);
            bufferedSink.writeByte(10);
            bufferedSink.flush();
            if (this.k) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, str);
                this.f14268f.put(str, cVar);
            }
            E4.c cVar2 = new E4.c(this, cVar);
            cVar.f14258g = cVar2;
            return cVar2;
        }
        m();
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f14272l && !this.f14273m) {
                for (c cVar : (c[]) this.f14268f.values().toArray(new c[0])) {
                    E4.c cVar2 = cVar.f14258g;
                    if (cVar2 != null) {
                        c cVar3 = (c) cVar2.f1246b;
                        if (kotlin.jvm.internal.h.b(cVar3.f14258g, cVar2)) {
                            cVar3.f14257f = true;
                        }
                    }
                }
                B();
                D.i(this.f14269g, null);
                BufferedSink bufferedSink = this.j;
                kotlin.jvm.internal.h.d(bufferedSink);
                bufferedSink.close();
                this.j = null;
                this.f14273m = true;
                return;
            }
            this.f14273m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized d d(String str) {
        d dVarA;
        if (this.f14273m) {
            throw new IllegalStateException("cache is closed");
        }
        C(str);
        l();
        c cVar = (c) this.f14268f.get(str);
        if (cVar != null && (dVarA = cVar.a()) != null) {
            boolean z10 = true;
            this.f14271i++;
            BufferedSink bufferedSink = this.j;
            kotlin.jvm.internal.h.d(bufferedSink);
            bufferedSink.writeUtf8("READ");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(str);
            bufferedSink.writeByte(10);
            if (this.f14271i < 2000) {
                z10 = false;
            }
            if (z10) {
                m();
            }
            return dVarA;
        }
        return null;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f14272l) {
            if (this.f14273m) {
                throw new IllegalStateException("cache is closed");
            }
            B();
            BufferedSink bufferedSink = this.j;
            kotlin.jvm.internal.h.d(bufferedSink);
            bufferedSink.flush();
        }
    }

    public final synchronized void l() {
        try {
            if (this.f14272l) {
                return;
            }
            this.f14276p.delete(this.f14266d);
            if (this.f14276p.exists(this.f14267e)) {
                if (this.f14276p.exists(this.c)) {
                    this.f14276p.delete(this.f14267e);
                } else {
                    this.f14276p.atomicMove(this.f14267e, this.c);
                }
            }
            if (this.f14276p.exists(this.c)) {
                try {
                    r();
                    n();
                    this.f14272l = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        coil.util.f.c(this.f14276p, this.f14264a);
                        this.f14273m = false;
                        F();
                        this.f14272l = true;
                    } catch (Throwable th) {
                        this.f14273m = false;
                        throw th;
                    }
                }
            }
            F();
            this.f14272l = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void m() {
        D.A(this.f14269g, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final void n() throws IOException {
        Iterator it = this.f14268f.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i3 = 0;
            if (cVar.f14258g == null) {
                while (i3 < 2) {
                    j += cVar.f14254b[i3];
                    i3++;
                }
            } else {
                cVar.f14258g = null;
                while (i3 < 2) {
                    Path path = (Path) cVar.c.get(i3);
                    e eVar = this.f14276p;
                    eVar.delete(path);
                    eVar.delete((Path) cVar.f14255d.get(i3));
                    i3++;
                }
                it.remove();
            }
        }
        this.f14270h = j;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    public final void r() throws Throwable {
        m mVar;
        e eVar = this.f14276p;
        Path path = this.c;
        BufferedSource bufferedSourceBuffer = Okio.buffer(eVar.source(path));
        Throwable th = null;
        try {
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = bufferedSourceBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = bufferedSourceBuffer.readUtf8LineStrict();
            if (!"libcore.io.DiskLruCache".equals(utf8LineStrict) || !"1".equals(utf8LineStrict2) || !kotlin.jvm.internal.h.b(String.valueOf(1), utf8LineStrict3) || !kotlin.jvm.internal.h.b(String.valueOf(2), utf8LineStrict4) || utf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict3 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + ']');
            }
            int i3 = 0;
            while (true) {
                try {
                    v(bufferedSourceBuffer.readUtf8LineStrict());
                    i3++;
                } catch (EOFException unused) {
                    this.f14271i = i3 - this.f14268f.size();
                    if (bufferedSourceBuffer.exhausted()) {
                        this.j = Okio.buffer(new g(eVar.appendingSink(path), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
                    } else {
                        F();
                    }
                    mVar = m.f33901a;
                    try {
                        bufferedSourceBuffer.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    kotlin.jvm.internal.h.d(mVar);
                }
            }
        } catch (Throwable th3) {
            if (bufferedSourceBuffer != null) {
                try {
                    bufferedSourceBuffer.close();
                } catch (Throwable th4) {
                    kotlin.d.a(th3, th4);
                }
            }
            th = th3;
            mVar = null;
            if (th == null) {
                throw th;
            }
            kotlin.jvm.internal.h.d(mVar);
        }
    }

    public final void v(String str) throws IOException {
        String strSubstring;
        int iK0 = q.K0(str, ' ', 0, 6);
        if (iK0 == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i3 = iK0 + 1;
        int iK1 = q.K0(str, ' ', i3, 4);
        LinkedHashMap linkedHashMap = this.f14268f;
        if (iK1 == -1) {
            strSubstring = str.substring(i3);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            if (iK0 == 6 && x.v0(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i3, iK1);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
        }
        Object cVar = linkedHashMap.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            linkedHashMap.put(strSubstring, cVar);
        }
        c cVar2 = (c) cVar;
        if (iK1 == -1 || iK0 != 5 || !x.v0(str, "CLEAN", false)) {
            if (iK1 == -1 && iK0 == 5 && x.v0(str, "DIRTY", false)) {
                cVar2.f14258g = new E4.c(this, cVar2);
                return;
            } else {
                if (iK1 != -1 || iK0 != 4 || !x.v0(str, "READ", false)) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String strSubstring2 = str.substring(iK1 + 1);
        kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
        List listZ0 = q.Z0(strSubstring2, 6, new char[]{' '});
        cVar2.f14256e = true;
        cVar2.f14258g = null;
        if (listZ0.size() != 2) {
            throw new IOException("unexpected journal line: " + listZ0);
        }
        try {
            int size = listZ0.size();
            for (int i10 = 0; i10 < size; i10++) {
                cVar2.f14254b[i10] = Long.parseLong((String) listZ0.get(i10));
            }
        } catch (NumberFormatException unused) {
            throw new IOException("unexpected journal line: " + listZ0);
        }
    }

    public final void w(c cVar) {
        BufferedSink bufferedSink;
        int i3 = cVar.f14259h;
        String str = cVar.f14253a;
        if (i3 > 0 && (bufferedSink = this.j) != null) {
            bufferedSink.writeUtf8("DIRTY");
            bufferedSink.writeByte(32);
            bufferedSink.writeUtf8(str);
            bufferedSink.writeByte(10);
            bufferedSink.flush();
        }
        if (cVar.f14259h > 0 || cVar.f14258g != null) {
            cVar.f14257f = true;
            return;
        }
        for (int i10 = 0; i10 < 2; i10++) {
            this.f14276p.delete((Path) cVar.c.get(i10));
            long j = this.f14270h;
            long[] jArr = cVar.f14254b;
            this.f14270h = j - jArr[i10];
            jArr[i10] = 0;
        }
        this.f14271i++;
        BufferedSink bufferedSink2 = this.j;
        if (bufferedSink2 != null) {
            bufferedSink2.writeUtf8("REMOVE");
            bufferedSink2.writeByte(32);
            bufferedSink2.writeUtf8(str);
            bufferedSink2.writeByte(10);
        }
        this.f14268f.remove(str);
        if (this.f14271i >= 2000) {
            m();
        }
    }
}
