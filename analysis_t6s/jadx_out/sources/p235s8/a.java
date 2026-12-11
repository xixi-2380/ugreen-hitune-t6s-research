package p235s8;

import L8.c;
import M8.j;
import java.util.UUID;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f37637a;

    static {
        h.f(UUID.fromString("00009966-3c17-d293-8e48-14fe2e4da212"), "fromString(\"00009966-3c17-d293-8e48-14fe2e4da212\")");
        h.f(UUID.fromString("0000ffb1-0000-1000-8000-00805f9b34fb"), "fromString(\"0000ffb1-0000-1000-8000-00805f9b34fb\")");
        h.f(UUID.fromString("0000ffb2-0000-1000-8000-00805f9b34fb"), "fromString(\"0000ffb2-0000-1000-8000-00805f9b34fb\")");
    }

    public a(j connector) {
        h.g(connector, "connector");
        this.f37637a = connector;
        io.reactivex.rxjava3.subjects.c.v();
    }
}
