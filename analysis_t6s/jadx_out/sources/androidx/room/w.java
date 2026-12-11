package androidx.room;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends Ac.c {
    public final /* synthetic */ AtomicBoolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.p f13647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String[] strArr, AtomicBoolean atomicBoolean, kotlinx.coroutines.channels.p pVar) {
        super(strArr);
        this.c = atomicBoolean;
        this.f13647d = pVar;
    }

    @Override // Ac.c
    public final void w1(Set set) {
        if (this.c.get()) {
            return;
        }
        this.f13647d.g(set);
    }
}
