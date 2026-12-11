package kotlinx.coroutines.flow.internal;

import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.B;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterable f35236d;

    public j(Iterable iterable, kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        super(hVar, i3, bufferOverflow);
        this.f35236d = iterable;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final Object f(kotlinx.coroutines.channels.p pVar, Continuation continuation) {
        u uVar = new u(pVar);
        Iterator it = this.f35236d.iterator();
        while (it.hasNext()) {
            D.A(pVar, null, null, new ChannelLimitedFlowMerge$collectTo$2$1((InterfaceC2082i) it.next(), uVar, null), 3);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        return new j(this.f35236d, hVar, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    public final kotlinx.coroutines.channels.r i(B b10) {
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        kotlinx.coroutines.channels.o oVar = new kotlinx.coroutines.channels.o(D.C(b10, this.f35229a), kotlinx.coroutines.channels.l.a(this.f35230b, 4, bufferOverflow));
        coroutineStart.invoke(channelFlow$collectToFun$1, oVar, oVar);
        return oVar;
    }
}
