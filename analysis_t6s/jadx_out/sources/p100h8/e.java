package p100h8;

import Nb.p;
import j8.a;
import j8.b;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p161m8.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f30819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f30820b;

    public e(d fcProtocolQueue, b fcProtocolOperation) {
        h.g(fcProtocolQueue, "fcProtocolQueue");
        h.g(fcProtocolOperation, "fcProtocolOperation");
        this.f30819a = fcProtocolQueue;
        this.f30820b = fcProtocolOperation;
    }

    @Override // j8.a
    public final b a() {
        return this.f30820b.a();
    }

    @Override // j8.a
    public final void b(p pVar, z zVar) {
        this.f30820b.c(pVar, zVar, this.f30819a);
    }
}
