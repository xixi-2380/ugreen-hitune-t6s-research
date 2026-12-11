package kotlinx.coroutines.flow;

import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class S0 implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35192a;

    public S0(long j) {
        this.f35192a = j;
        if (j < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.j(j, "stopTimeout(", " ms) cannot be negative").toString());
        }
    }

    @Override // kotlinx.coroutines.flow.P0
    public final InterfaceC2082i a(kotlinx.coroutines.flow.internal.w wVar) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this, null);
        int i3 = X.f35200a;
        return AbstractC2086k.j(new C2114y0(new kotlinx.coroutines.flow.internal.i(startedWhileSubscribed$command$1, wVar, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new StartedWhileSubscribed$command$2(null), 1));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof S0) {
            return this.f35192a == ((S0) obj).f35192a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(Long.MAX_VALUE) + (Long.hashCode(this.f35192a) * 31);
    }

    public final String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        long j = this.f35192a;
        if (j > 0) {
            listBuilder.add("stopTimeout=" + j + "ms");
        }
        return androidx.compose.foundation.text.o.t(new StringBuilder("SharingStarted.WhileSubscribed("), kotlin.collections.s.I0(listBuilder.build(), null, null, null, null, 63), ')');
    }
}
