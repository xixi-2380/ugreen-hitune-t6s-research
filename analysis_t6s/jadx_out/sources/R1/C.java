package R1;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C f4380b = new C(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4381a;

    public /* synthetic */ C(int i3) {
        this.f4381a = i3;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        switch (this.f4381a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        switch (this.f4381a) {
            case 0:
                return new q(new p057e2.b(obj), new C0247d(obj, 1));
            case 1:
                File file = (File) obj;
                return new q(new p057e2.b(file), new C0247d(file, 0));
            default:
                return null;
        }
    }
}
