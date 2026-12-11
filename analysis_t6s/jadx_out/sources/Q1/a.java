package Q1;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4151a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Runnable runnable) {
        super(runnable);
        this.f4151a = 0;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.f4151a) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                super.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Runnable runnable, String str, int i3) {
        super(runnable, str);
        this.f4151a = i3;
    }
}
