package Z8;

import B4.RunnableC0163c;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.h;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6798a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        h.g(r3, "r");
        RunnableC0163c runnableC0163c = new RunnableC0163c(r3, 20);
        this.f6798a++;
        return new Thread(runnableC0163c, B.b(this.f6798a, "GaiaClient-"));
    }
}
