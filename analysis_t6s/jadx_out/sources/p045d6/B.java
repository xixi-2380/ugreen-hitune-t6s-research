package p045d6;

import Ob.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f30033b;

    public /* synthetic */ B(C c, int i3) {
        this.f30032a = i3;
        this.f30033b = c;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f30032a) {
            case 0:
                this.f30033b.f30038f = true;
                break;
            default:
                this.f30033b.a();
                break;
        }
    }
}
