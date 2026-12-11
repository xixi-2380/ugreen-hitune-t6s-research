package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class K extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.x f32868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f32869b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f32870d;

    public K(long j, long j2, TimeUnit timeUnit, Nb.x xVar) {
        this.f32869b = j;
        this.c = j2;
        this.f32870d = timeUnit;
        this.f32868a = xVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableInterval$IntervalObserver observableInterval$IntervalObserver = new ObservableInterval$IntervalObserver(tVar);
        tVar.onSubscribe(observableInterval$IntervalObserver);
        Nb.x xVar = this.f32868a;
        if (!(xVar instanceof io.reactivex.rxjava3.internal.schedulers.y)) {
            observableInterval$IntervalObserver.setResource(xVar.g(observableInterval$IntervalObserver, this.f32869b, this.c, this.f32870d));
        } else {
            io.reactivex.rxjava3.internal.schedulers.x xVar2 = new io.reactivex.rxjava3.internal.schedulers.x();
            observableInterval$IntervalObserver.setResource(xVar2);
            xVar2.c(observableInterval$IntervalObserver, this.f32869b, this.c, this.f32870d);
        }
    }
}
