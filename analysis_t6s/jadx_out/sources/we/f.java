package we;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import org.greenrobot.eventbus.EventBusException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f38326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38327b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38328d;

    public f(d dVar, Looper looper) {
        super(looper);
        this.c = dVar;
        this.f38327b = 10;
        this.f38326a = new z(25, false);
    }

    public final void a(n nVar, Object obj) {
        i iVarA = i.a(nVar, obj);
        synchronized (this) {
            try {
                this.f38326a.U(iVarA);
                if (!this.f38328d) {
                    this.f38328d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                i iVarK0 = this.f38326a.k0();
                if (iVarK0 == null) {
                    synchronized (this) {
                        iVarK0 = this.f38326a.k0();
                        if (iVarK0 == null) {
                            this.f38328d = false;
                            return;
                        }
                    }
                }
                this.c.c(iVarK0);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f38327b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f38328d = true;
        } catch (Throwable th) {
            this.f38328d = false;
            throw th;
        }
    }
}
