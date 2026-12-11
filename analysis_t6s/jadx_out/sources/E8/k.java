package E8;

import Nb.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p100h8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1342a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1343b;
    public Object c;

    public /* synthetic */ k() {
    }

    @Override // j8.a
    public j8.b a() {
        switch (this.f1342a) {
            case 1:
                return (j8.b) this.c;
            default:
                return super.a();
        }
    }

    @Override // p100h8.a
    public final p149l8.a d() {
        switch (this.f1342a) {
            case 0:
                if (((p292y8.a) this.f1343b).c(552)) {
                    return new p149l8.a((byte) 2, (byte) -24, null);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p100h8.a
    public s e() {
        switch (this.f1342a) {
            case 0:
                return (D4.k) this.c;
            default:
                return super.e();
        }
    }

    @Override // p100h8.a
    public final p149l8.a f() {
        switch (this.f1342a) {
            case 0:
                return new p149l8.a((byte) 2, (byte) -25, null);
            default:
                return (p149l8.a) this.f1343b;
        }
    }

    public k(p149l8.a send) {
        kotlin.jvm.internal.h.g(send, "send");
        this.f1343b = send;
        this.c = j8.b.f33501a;
    }
}
