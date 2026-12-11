package P1;

import B4.C0165e;
import android.util.Log;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.V;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3994b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Closeable f3996e;

    public c(File file, int i3) throws IOException {
        switch (i3) {
            case 1:
                this.f3993a = file;
                this.c = new AtomicBoolean(false);
                this.f3995d = new AtomicBoolean(false);
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.setLength(0L);
                randomAccessFile.write(new byte[44]);
                this.f3996e = randomAccessFile;
                break;
            default:
                this.f3995d = new A3.a(20);
                this.f3993a = file;
                this.f3994b = 262144000L;
                this.c = new A3.a(21);
                break;
        }
    }

    public synchronized G a() {
        Object objM708constructorimpl;
        G e10;
        if (((AtomicBoolean) this.c).get()) {
            return new F(m.f33901a);
        }
        if (!((AtomicBoolean) this.f3995d).compareAndSet(false, true)) {
            return new F(m.f33901a);
        }
        try {
            ((RandomAccessFile) this.f3996e).close();
            if (this.f3993a.exists() && !this.f3993a.delete()) {
                throw new IllegalStateException(("Unable to delete cancelled WAV: " + this.f3993a.getPath()).toString());
            }
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            e10 = new F(m.f33901a);
        } else {
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "Unable to cancel WAV";
            }
            e10 = new E(new C1456m(message));
        }
        return e10;
    }

    public V b() {
        String absolutePath = this.f3993a.getAbsolutePath();
        h.f(absolutePath, "getAbsolutePath(...)");
        long j = this.f3994b;
        return new V(absolutePath, ((long) 44) + j, (j * 1000) / ((long) 32000), 0);
    }

    public synchronized L1.d c() {
        try {
            if (((L1.d) this.f3996e) == null) {
                this.f3996e = L1.d.v(this.f3993a, this.f3994b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (L1.d) this.f3996e;
    }

    @Override // P1.a
    public File k(N1.d dVar) {
        String strE0 = ((A3.a) this.c).E0(dVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strE0 + " for for Key: " + dVar);
        }
        try {
            C0165e c0165eN = c().n(strE0);
            if (c0165eN != null) {
                return ((File[]) c0165eN.f234b)[0];
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // P1.a
    public void o(N1.d dVar, com.ugreen.unisdk.h6magic.jl.operate.c cVar) {
        b bVar;
        String strE0 = ((A3.a) this.c).E0(dVar);
        A3.a aVar = (A3.a) this.f3995d;
        synchronized (aVar) {
            bVar = (b) ((HashMap) aVar.f49b).get(strE0);
            if (bVar == null) {
                Ac.e eVar = (Ac.e) aVar.c;
                synchronized (((ArrayDeque) eVar.f161b)) {
                    bVar = (b) ((ArrayDeque) eVar.f161b).poll();
                }
                if (bVar == null) {
                    bVar = new b();
                }
                ((HashMap) aVar.f49b).put(strE0, bVar);
            }
            bVar.f3992b++;
        }
        bVar.f3991a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strE0 + " for for Key: " + dVar);
            }
            try {
                L1.d dVarC = c();
                if (dVarC.n(strE0) == null) {
                    E4.c cVarL = dVarC.l(strE0);
                    if (cVarL == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strE0));
                    }
                    try {
                        if (((N1.a) cVar.f29910b).k(cVar.c, cVarL.f(), (N1.g) cVar.f29911d)) {
                            L1.d.a((L1.d) cVarL.f1247d, cVarL, true);
                            cVarL.f1245a = true;
                        }
                        if (!cVarL.f1245a) {
                            try {
                                cVarL.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!cVarL.f1245a) {
                            try {
                                cVarL.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
            ((A3.a) this.f3995d).P0(strE0);
        } catch (Throwable th2) {
            ((A3.a) this.f3995d).P0(strE0);
            throw th2;
        }
    }
}
