package Mb;

import Nb.w;
import android.os.Handler;
import android.os.Message;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f3475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f3476b;

    public c(Handler handler) {
        this.f3475a = handler;
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        if (this.f3476b) {
            return EmptyDisposable.INSTANCE;
        }
        Handler handler = this.f3475a;
        d dVar = new d(handler, runnable);
        Message messageObtain = Message.obtain(handler, dVar);
        messageObtain.obj = this;
        messageObtain.setAsynchronous(true);
        this.f3475a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        if (!this.f3476b) {
            return dVar;
        }
        this.f3475a.removeCallbacks(dVar);
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f3476b = true;
        this.f3475a.removeCallbacksAndMessages(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f3476b;
    }
}
