package Cd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f754a;

    public abstract i a();

    public final synchronized i b() {
        try {
            if (this.f754a == null) {
                this.f754a = a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f754a;
    }
}
