package androidx.compose.material3;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.r f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f9851b;
    public final /* synthetic */ M c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p119ic.i f9852d;

    public E0(androidx.compose.foundation.lazy.r rVar, Function1 function1, M m2, p119ic.i iVar) {
        this.f9850a = rVar;
        this.f9851b = function1;
        this.c = m2;
        this.f9852d = iVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        ((Number) obj).intValue();
        androidx.compose.foundation.lazy.r rVar = this.f9850a;
        int iG = rVar.g() / 12;
        int iG2 = (rVar.g() % 12) + 1;
        this.f9851b.invoke(new Long(this.c.e(this.f9852d.f31153a + iG, iG2).f9953e));
        return kotlin.m.f33901a;
    }
}
