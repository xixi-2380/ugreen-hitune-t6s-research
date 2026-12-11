package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.B;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f35229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35230b;
    public final BufferOverflow c;

    public d(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        this.f35229a = hVar;
        this.f35230b = i3;
        this.c = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // kotlinx.coroutines.flow.internal.p
    public final InterfaceC2082i b(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow) {
        kotlin.coroutines.h hVar2 = this.f35229a;
        kotlin.coroutines.h hVarPlus = hVar.plus(hVar2);
        BufferOverflow bufferOverflow2 = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow3 = this.c;
        int i10 = this.f35230b;
        if (bufferOverflow == bufferOverflow2) {
            if (i10 != -3) {
                if (i3 == -3) {
                    i3 = i10;
                } else if (i10 != -2) {
                    if (i3 == -2) {
                        i3 = i10;
                    } else {
                        i3 += i10;
                        if (i3 < 0) {
                            i3 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            bufferOverflow = bufferOverflow3;
        }
        return (kotlin.jvm.internal.h.b(hVarPlus, hVar2) && i3 == i10 && bufferOverflow == bufferOverflow3) ? this : g(hVarPlus, i3, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        Object objL = D.l(new ChannelFlow$collect$2(interfaceC2084j, this, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    public String e() {
        return null;
    }

    public abstract Object f(kotlinx.coroutines.channels.p pVar, Continuation continuation);

    public abstract d g(kotlin.coroutines.h hVar, int i3, BufferOverflow bufferOverflow);

    public InterfaceC2082i h() {
        return null;
    }

    public kotlinx.coroutines.channels.r i(B b10) {
        int i3 = this.f35230b;
        if (i3 == -3) {
            i3 = -2;
        }
        CoroutineStart coroutineStart = CoroutineStart.ATOMIC;
        ChannelFlow$collectToFun$1 channelFlow$collectToFun$1 = new ChannelFlow$collectToFun$1(this, null);
        kotlinx.coroutines.channels.o oVar = new kotlinx.coroutines.channels.o(D.C(b10, this.f35229a), kotlinx.coroutines.channels.l.a(i3, 4, this.c));
        coroutineStart.invoke(channelFlow$collectToFun$1, oVar, oVar);
        return oVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        kotlin.coroutines.h hVar = this.f35229a;
        if (hVar != emptyCoroutineContext) {
            arrayList.add("context=" + hVar);
        }
        int i3 = this.f35230b;
        if (i3 != -3) {
            arrayList.add("capacity=" + i3);
        }
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        BufferOverflow bufferOverflow2 = this.c;
        if (bufferOverflow2 != bufferOverflow) {
            arrayList.add("onBufferOverflow=" + bufferOverflow2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return androidx.compose.foundation.text.o.t(sb2, kotlin.collections.s.I0(arrayList, ", ", null, null, null, 62), ']');
    }
}
