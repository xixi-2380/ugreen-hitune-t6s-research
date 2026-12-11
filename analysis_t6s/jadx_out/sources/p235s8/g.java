package p235s8;

import L8.c;
import Ne.b;
import Ne.d;
import io.reactivex.rxjava3.internal.operators.completable.a;
import io.reactivex.rxjava3.subjects.f;
import io.reactivex.rxjava3.subjects.j;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.h;
import kotlin.m;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final UUID f37654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final UUID f37655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final UUID f37656h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f37657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f37658b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f37659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedBlockingQueue f37660e;

    static {
        UUID uuidFromString = UUID.fromString("0000aa55-3c17-d293-8e48-14fe2e4da212");
        h.f(uuidFromString, "fromString(\"0000aa55-3c17-d293-8e48-14fe2e4da212\")");
        f37654f = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("0000ab02-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString2, "fromString(\"0000ab02-0000-1000-8000-00805f9b34fb\")");
        f37655g = uuidFromString2;
        UUID uuidFromString3 = UUID.fromString("0000aa02-0000-1000-8000-00805f9b34fb");
        h.f(uuidFromString3, "fromString(\"0000aa02-0000-1000-8000-00805f9b34fb\")");
        f37656h = uuidFromString3;
    }

    public g(M8.j connector) {
        h.g(connector, "connector");
        this.f37657a = connector;
        this.c = new f();
        this.f37659d = new f();
        this.f37660e = new LinkedBlockingQueue();
        new LinkedBlockingQueue();
    }

    public final a a(byte b10) {
        byte[] bArr = {b10};
        x xVar = this.f37658b;
        h.d(xVar);
        return new a(new io.reactivex.rxjava3.internal.operators.completable.c(xVar.d(bArr, f37655g), 5).d(d.f37638b), io.reactivex.rxjava3.internal.functions.c.f32735f, 3);
    }

    public final void b() {
        try {
            a((byte) 2).f();
            this.c.onNext(m.f33901a);
        } catch (Exception e10) {
            b bVar = d.f3853a;
            bVar.o("Fc#OpusFeature");
            bVar.n(e10, "stopOpusTransfer error", new Object[0]);
        }
    }
}
