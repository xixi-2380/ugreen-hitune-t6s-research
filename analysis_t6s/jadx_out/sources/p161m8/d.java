package p161m8;

import Nb.g;
import Nb.o;
import Nb.x;
import Ne.b;
import Y6.a;
import com.swmansion.rnscreens.Y;
import com.topstep.fitcloud.sdk.exception.FcAckException;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.observable.P;
import io.reactivex.rxjava3.internal.operators.observable.r;
import io.reactivex.rxjava3.subjects.c;
import io.reactivex.rxjava3.subjects.f;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlinx.coroutines.rx3.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f35900b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f35901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f35903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f35904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p149l8.d f35906i;
    public final ReentrantLock j;
    public final Condition k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f35907l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicInteger f35908m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayBlockingQueue f35909n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f35910o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Future f35911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LambdaObserver f35912q;

    public d(String str, a aVar, ExecutorService receiveQueueExecutor, x receiveCallbackScheduler, f fVar, int i3) {
        h.g(receiveQueueExecutor, "receiveQueueExecutor");
        h.g(receiveCallbackScheduler, "receiveCallbackScheduler");
        this.f35899a = str;
        this.f35900b = aVar;
        this.c = receiveCallbackScheduler;
        this.f35901d = fVar;
        this.f35902e = i3;
        this.f35903f = true;
        this.f35904g = c.v();
        this.f35906i = new p149l8.d();
        ReentrantLock reentrantLock = new ReentrantLock(true);
        this.j = reentrantLock;
        this.k = reentrantLock.newCondition();
        this.f35908m = new AtomicInteger(1);
        this.f35909n = new ArrayBlockingQueue(64, true);
        this.f35910o = kotlin.d.b(new p051dc.a() { // from class: com.topstep.fitcloud.sdk.internal.protocol.serialization.a$f
            public final f a() {
                return new f();
            }

            @Override // p051dc.a
            public Object invoke() {
                return new f();
            }
        });
        this.f35911p = receiveQueueExecutor.submit(new j(this, 3));
        o oVar = (o) aVar.f6289e;
        p115i8.a aVar2 = p115i8.a.f31126a;
        p183o6.a aVar3 = io.reactivex.rxjava3.internal.functions.c.f32733d;
        io.reactivex.rxjava3.internal.functions.a aVar4 = io.reactivex.rxjava3.internal.functions.c.c;
        oVar.getClass();
        this.f35912q = new r(oVar, aVar2, aVar3, aVar4).n(new Y(this, 21), b.f35897a, new a(0));
    }

    public final void a(boolean z10, int i3) {
        if (!this.f35903f) {
            b bVar = Ne.d.f3853a;
            bVar.o("Fc#ProtocolQueue");
            bVar.j("sendAckPacket abort sequenceId=%d err=%b abort", Integer.valueOf(i3), Boolean.valueOf(z10));
        } else {
            try {
                this.f35900b.d(p149l8.d.b(null, i3, this.f35902e, z10, true));
            } catch (Exception e10) {
                b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#ProtocolQueue");
                bVar2.k(e10, "sendAckPacket error", new Object[0]);
            }
        }
    }

    public final boolean b(z zVar) throws Throwable {
        boolean z10;
        if (this.f35903f) {
            synchronized (zVar.f34331b) {
                z10 = ((AtomicBoolean) zVar.c).get();
            }
            return z10;
        }
        c cVar = this.f35904g;
        cVar.getClass();
        io.reactivex.rxjava3.internal.observers.c cVar2 = new io.reactivex.rxjava3.internal.observers.c(1);
        cVar.subscribe(cVar2);
        if (cVar2.getCount() != 0) {
            try {
                cVar2.await();
            } catch (InterruptedException e10) {
                cVar2.dispose();
                throw io.reactivex.rxjava3.internal.util.d.f(e10);
            }
        }
        Throwable th = cVar2.f32742b;
        if (th != null) {
            throw io.reactivex.rxjava3.internal.util.d.f(th);
        }
        Object obj = cVar2.f32741a;
        if (obj != null) {
            throw ((Throwable) obj);
        }
        throw new NoSuchElementException();
    }

    public final byte[] c(p149l8.a aVar, int i3) {
        byte[] bArr;
        byte b10 = aVar.f35644a;
        byte b11 = aVar.f35645b;
        byte[] bArr2 = aVar.c;
        if (bArr2 != null) {
            bArr = new byte[bArr2.length + 3];
            System.arraycopy(bArr2, 0, bArr, 3, bArr2.length);
            bArr[0] = b11;
            bArr[1] = (byte) (bArr2.length >> 8);
            bArr[2] = (byte) (bArr2.length & 255);
        } else {
            bArr = new byte[]{b11, 0, 0};
        }
        byte[] bArr3 = new byte[bArr.length + 2];
        bArr3[0] = b10;
        bArr3[1] = 0;
        System.arraycopy(bArr, 0, bArr3, 2, bArr.length);
        return p149l8.d.b(bArr3, i3, this.f35902e, false, false);
    }

    public final P d() {
        o oVarL = o.l(this.f35901d, this.f35904g.g(c.f35898a, Integer.MAX_VALUE));
        int i3 = g.f3826a;
        x xVar = this.c;
        Objects.requireNonNull(xVar, "scheduler is null");
        io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
        return new P(oVarL, xVar, true, i3);
    }

    public final void e(p149l8.a packet, z zVar) {
        Condition condition;
        AtomicInteger atomicInteger = this.f35908m;
        h.g(packet, "packet");
        ReentrantLock reentrantLock = this.j;
        reentrantLock.lock();
        try {
            b bVar = Ne.d.f3853a;
            bVar.o("Fc#ProtocolQueue");
            bVar.j("sendProtocolPacket lock start", new Object[0]);
            while (true) {
                boolean z10 = this.f35905h;
                condition = this.k;
                if (!z10 && !this.f35906i.f35651a) {
                    break;
                }
                if (b(zVar)) {
                    break;
                }
                b bVar2 = Ne.d.f3853a;
                bVar2.o("Fc#ProtocolQueue");
                bVar2.j("sendProtocolPacket wait stateCanSend", new Object[0]);
                condition.await(500L, TimeUnit.MILLISECONDS);
            }
            if (b(zVar)) {
                b bVar3 = Ne.d.f3853a;
                bVar3.o("Fc#ProtocolQueue");
                bVar3.j("sendProtocolPacket lock end", new Object[0]);
                reentrantLock.unlock();
                return;
            }
            int i3 = atomicInteger.get();
            this.f35905h = true;
            byte[] bArrC = c(packet, i3);
            this.f35907l = false;
            Exception e10 = null;
            int i10 = 0;
            do {
                try {
                    this.f35900b.d(bArrC);
                    condition.await(5000L, TimeUnit.MILLISECONDS);
                } catch (Exception e11) {
                    e10 = e11;
                    i10 = 3;
                }
                i10++;
                if (this.f35907l || i10 >= 3) {
                    break;
                }
            } while (!b(zVar));
            this.f35905h = false;
            atomicInteger.incrementAndGet();
            if (e10 != null) {
                b bVar4 = Ne.d.f3853a;
                bVar4.o("Fc#ProtocolQueue");
                bVar4.k(e10, "sendProtocolPacket error", new Object[0]);
                throw e10;
            }
            if (!this.f35907l) {
                throw new FcAckException(bArrC);
            }
            b bVar5 = Ne.d.f3853a;
            bVar5.o("Fc#ProtocolQueue");
            bVar5.j("sendProtocolPacket lock end", new Object[0]);
            reentrantLock.unlock();
        } catch (Throwable th) {
            b bVar6 = Ne.d.f3853a;
            bVar6.o("Fc#ProtocolQueue");
            bVar6.j("sendProtocolPacket lock end", new Object[0]);
            reentrantLock.unlock();
            throw th;
        }
    }
}
