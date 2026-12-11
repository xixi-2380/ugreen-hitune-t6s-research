package androidx.room;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends Ac.c {
    public final /* synthetic */ kotlinx.coroutines.channels.c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String[] strArr, kotlinx.coroutines.channels.c cVar) {
        super(strArr);
        this.c = cVar;
    }

    @Override // Ac.c
    public final void w1(Set set) {
        this.c.g(kotlin.m.f33901a);
    }
}
