package R1;

import java.io.File;

/* JADX INFO: renamed from: R1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0246c implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4389b;

    public /* synthetic */ C0246c(Object obj, int i3) {
        this.f4388a = i3;
        this.f4389b = obj;
    }

    @Override // R1.r
    public final boolean a(Object obj) {
        switch (this.f4388a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // R1.r
    public final q b(Object obj, int i3, int i10, N1.g gVar) {
        switch (this.f4388a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new q(new p057e2.b(bArr), new m(1, bArr, (B) this.f4389b));
            case 1:
                return new q(new p057e2.b(obj), new O1.b(1, obj.toString(), (B) this.f4389b));
            default:
                File file = (File) obj;
                return new q(new p057e2.b(file), new O1.b(2, file, (B) this.f4389b));
        }
    }
}
