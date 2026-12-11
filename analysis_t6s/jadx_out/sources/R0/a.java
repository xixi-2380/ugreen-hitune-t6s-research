package R0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final int endVersion;
    public final int startVersion;

    public a(int i3, int i10) {
        this.startVersion = i3;
        this.endVersion = i10;
    }

    public abstract void migrate(T0.a aVar);
}
