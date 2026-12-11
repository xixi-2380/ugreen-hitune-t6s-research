package Zc;

import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends i {
    public final Runnable c;

    public j(Runnable runnable, long j, A3.e eVar) {
        super(j, eVar);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.run();
        } finally {
            this.f6824b.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.c;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(D.r(runnable));
        sb2.append(", ");
        sb2.append(this.f6823a);
        sb2.append(", ");
        sb2.append(this.f6824b);
        sb2.append(']');
        return sb2.toString();
    }
}
