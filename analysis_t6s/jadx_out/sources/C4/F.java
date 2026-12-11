package C4;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f574b;

    public /* synthetic */ F(String str, int i3) {
        this.f573a = i3;
        this.f574b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f573a) {
            case 0:
                return new Thread(runnable, this.f574b);
            default:
                Thread thread = new Thread(runnable, this.f574b);
                thread.setPriority(10);
                return thread;
        }
    }
}
