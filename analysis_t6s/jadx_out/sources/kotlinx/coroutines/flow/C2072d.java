package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2072d extends kotlinx.coroutines.flow.internal.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35210f = AtomicIntegerFieldUpdater.newUpdater(C2072d.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.channels.r f35211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35212e;

    public /* synthetic */ C2072d(kotlinx.coroutines.channels.r rVar, boolean z10) {
        this(rVar, z10, EmptyCoroutineContext.INSTANCE, -3, BufferOverflow.SUSPEND);
    }

    @Override // kotlinx.coroutines.flow.internal.d, kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) throws Throwable {
        if (this.f35230b == -3) {
            boolean z10 = this.f35212e;
            if (z10 && f35210f.getAndSet(this, 1) != 0) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
            }
            Object objL = AbstractC2086k.l(interfaceC2084j, this.f35211d, z10, continuation);
            if (objL == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objL;
            }
        } else {
            Object objC = super.c(interfaceC2084j, continuation);
            if (objC == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objC;
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final String e() {
        return "channel=" + this.f35211d;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.p pVar, Continuation continuation) throws Throwable {
        Object objL = AbstractC2086k.l(new kotlinx.coroutines.flow.internal.u(pVar), this.f35211d, this.f35212e, continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.flow.internal.d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return new C2072d(this.f35211d, this.f35212e, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final InterfaceC2082i h() {
        return new C2072d(this.f35211d, this.f35212e);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.channels.r i(kotlinx.coroutines.B b10) {
        if (!this.f35212e || f35210f.getAndSet(this, 1) == 0) {
            return this.f35230b == -3 ? this.f35211d : super.i(b10);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
    }

    public C2072d(kotlinx.coroutines.channels.r rVar, boolean z10, kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        super(hVar, i3, bufferOverflow);
        this.f35211d = rVar;
        this.f35212e = z10;
        this.consumed$volatile = 0;
    }
}
