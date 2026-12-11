package B4;

import C4.AbstractC0166a;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.AbstractC1137f;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import p146l4.C2144h;
import p146l4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class x extends Handler implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p146l4.x f305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f306b;
    public p146l4.A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IOException f307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Thread f309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A f312i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(A a2, Looper looper, p146l4.x xVar, p146l4.A a10, int i3, long j) {
        super(looper);
        this.f312i = a2;
        this.f305a = xVar;
        this.c = a10;
        this.f306b = j;
    }

    public final void a(boolean z10) {
        this.f311h = z10;
        this.f307d = null;
        if (hasMessages(0)) {
            this.f310g = true;
            removeMessages(0);
            if (!z10) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.f310g = true;
                    this.f305a.f35625g = true;
                    Thread thread = this.f309f;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z10) {
            this.f312i.f205b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            p146l4.A a2 = this.c;
            a2.getClass();
            a2.y(this.f305a, jElapsedRealtime, jElapsedRealtime - this.f306b, true);
            this.c = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        w wVar;
        R3.s sVar;
        if (this.f311h) {
            return;
        }
        int i3 = message.what;
        if (i3 == 0) {
            this.f307d = null;
            A a2 = this.f312i;
            ExecutorService executorService = a2.f204a;
            x xVar = a2.f205b;
            xVar.getClass();
            executorService.execute(xVar);
            return;
        }
        if (i3 == 3) {
            throw ((Error) message.obj);
        }
        this.f312i.f205b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f306b;
        p146l4.A a10 = this.c;
        a10.getClass();
        if (this.f310g) {
            a10.y(this.f305a, jElapsedRealtime, j, false);
            return;
        }
        int i10 = message.what;
        if (i10 == 1) {
            try {
                a10.z(this.f305a, jElapsedRealtime, j);
                return;
            } catch (RuntimeException e10) {
                AbstractC0166a.l("LoadTask", "Unexpected exception handling load completed", e10);
                this.f312i.c = new Loader$UnexpectedLoaderException(e10);
                return;
            }
        }
        if (i10 != 2) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f307d = iOException;
        int i11 = this.f308e;
        this.f308e = i11 + 1;
        p146l4.x xVar2 = this.f305a;
        if (a10.f35477E == -1) {
            a10.f35477E = xVar2.k;
        }
        C c = xVar2.f35621b;
        Uri uri = c.c;
        C2144h c2144h = new C2144h(c.f213d);
        UUID uuid = AbstractC1137f.f20783a;
        a10.f35486d.getClass();
        long jMin = ((iOException instanceof ParserException) || (iOException instanceof FileNotFoundException) || (iOException instanceof HttpDataSource$CleartextNotPermittedException) || (iOException instanceof Loader$UnexpectedLoaderException)) ? -9223372036854775807L : Math.min(i11 * 1000, 5000);
        if (jMin == -9223372036854775807L) {
            wVar = A.f203e;
        } else {
            int iR = a10.r();
            int i12 = iR > a10.f35481I ? 1 : 0;
            if (a10.f35477E != -1 || ((sVar = a10.x) != null && sVar.i() != -9223372036854775807L)) {
                xVar2 = xVar2;
                a10.f35481I = iR;
            } else if (!a10.f35501u || a10.C()) {
                a10.f35475C = a10.f35501u;
                a10.f35478F = 0L;
                a10.f35481I = 0;
                for (G g3 : a10.f35498r) {
                    g3.l(false);
                }
                xVar2 = xVar2;
                xVar2.f35624f.f4469a = 0L;
                xVar2.f35627i = 0L;
                xVar2.f35626h = true;
                xVar2.f35629m = false;
            } else {
                a10.f35480H = true;
                wVar = A.f202d;
                xVar2 = xVar2;
            }
            wVar = new w(i12, jMin);
        }
        int i13 = wVar.f303a;
        boolean z10 = i13 == 0 || i13 == 1;
        Q3.f fVar = a10.f35487e;
        fVar.e(c2144h, new p146l4.m(-1, null, fVar.a(xVar2.f35627i), fVar.a(a10.f35503y)), iOException, !z10);
        int i14 = wVar.f303a;
        if (i14 == 3) {
            this.f312i.c = this.f307d;
            return;
        }
        if (i14 != 2) {
            if (i14 == 1) {
                this.f308e = 1;
            }
            long jMin2 = wVar.f304b;
            if (jMin2 == -9223372036854775807L) {
                jMin2 = Math.min((this.f308e - 1) * 1000, 5000);
            }
            A a11 = this.f312i;
            AbstractC0166a.i(a11.f205b == null);
            a11.f205b = this;
            if (jMin2 > 0) {
                sendEmptyMessageDelayed(0, jMin2);
            } else {
                this.f307d = null;
                a11.f204a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        try {
            synchronized (this) {
                z10 = this.f310g;
                this.f309f = Thread.currentThread();
            }
            if (!z10) {
                String simpleName = this.f305a.getClass().getSimpleName();
                AbstractC0166a.c(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                try {
                    this.f305a.b();
                    AbstractC0166a.m();
                } catch (Throwable th) {
                    AbstractC0166a.m();
                    throw th;
                }
            }
            synchronized (this) {
                this.f309f = null;
                Thread.interrupted();
            }
            if (this.f311h) {
                return;
            }
            sendEmptyMessage(1);
        } catch (IOException e10) {
            if (this.f311h) {
                return;
            }
            obtainMessage(2, e10).sendToTarget();
        } catch (Error e11) {
            if (!this.f311h) {
                AbstractC0166a.l("LoadTask", "Unexpected error loading stream", e11);
                obtainMessage(3, e11).sendToTarget();
            }
            throw e11;
        } catch (Exception e12) {
            if (this.f311h) {
                return;
            }
            AbstractC0166a.l("LoadTask", "Unexpected exception loading stream", e12);
            obtainMessage(2, new Loader$UnexpectedLoaderException(e12)).sendToTarget();
        } catch (OutOfMemoryError e13) {
            if (this.f311h) {
                return;
            }
            AbstractC0166a.l("LoadTask", "OutOfMemory error loading stream", e13);
            obtainMessage(2, new Loader$UnexpectedLoaderException(e13)).sendToTarget();
        }
    }
}
