package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.ScalarSubscription;
import java.util.Objects;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1864k extends AbstractC1854a {
    public final Ob.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32810e;

    public C1864k(Nb.g gVar, Ob.h hVar, int i3, int i10) {
        super(gVar);
        this.c = hVar;
        this.f32809d = i3;
        this.f32810e = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.g
    public final void c(Nb.i iVar) {
        Nb.g gVar = this.f32800b;
        boolean z10 = gVar instanceof Ob.j;
        Ob.h hVar = this.c;
        if (!z10) {
            gVar.b(new FlowableFlatMap$MergeSubscriber(iVar, hVar, false, this.f32809d, this.f32810e));
            return;
        }
        try {
            Object obj = ((Ob.j) gVar).get();
            if (obj == null) {
                EmptySubscription.complete(iVar);
                return;
            }
            try {
                Object objApply = hVar.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null Publisher");
                Ae.b bVar = (Ae.b) objApply;
                if (!(bVar instanceof Ob.j)) {
                    bVar.subscribe(iVar);
                    return;
                }
                try {
                    Object obj2 = ((Ob.j) bVar).get();
                    if (obj2 == null) {
                        EmptySubscription.complete(iVar);
                    } else {
                        iVar.onSubscribe(new ScalarSubscription(iVar, obj2));
                    }
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    EmptySubscription.error(th, iVar);
                }
            } catch (Throwable th2) {
                com.facebook.imagepipeline.nativecode.b.j0(th2);
                EmptySubscription.error(th2, iVar);
            }
        } catch (Throwable th3) {
            com.facebook.imagepipeline.nativecode.b.j0(th3);
            EmptySubscription.error(th3, iVar);
        }
    }
}
