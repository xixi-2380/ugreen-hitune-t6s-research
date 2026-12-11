package N7;

import B4.RunnableC0163c;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3774b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3775d;

    public k() {
        this.f3773a = true;
        this.f3775d = new ArrayDeque();
    }

    public void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f3775d;
        if (this.c) {
            return;
        }
        try {
            this.c = true;
            while (!arrayDeque.isEmpty()) {
                if (!(this.f3774b || !this.f3773a)) {
                    break;
                }
                Runnable runnable = (Runnable) arrayDeque.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.c = false;
        }
    }

    public void b() {
        this.f3774b = true;
        this.c = true;
    }

    public void c() {
        if (this.f3773a) {
            return;
        }
        this.f3773a = true;
        ((m) this.f3775d).post(new RunnableC0163c(this, 15));
    }

    public k(m mVar) {
        this.f3775d = mVar;
    }
}
