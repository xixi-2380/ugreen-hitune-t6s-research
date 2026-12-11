package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I1 extends AbstractC1209f {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f21676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21677e;

    public /* synthetic */ I1(G g3, Iterator it, int i3) {
        this.c = i3;
        this.f21676d = it;
        this.f21677e = g3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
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
    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        Object next;
        Object next2;
        Map.Entry entry;
        switch (this.c) {
            case 0:
                do {
                    Iterator it = this.f21676d;
                    if (!it.hasNext()) {
                        this.f21834a = AbstractIterator$State.DONE;
                        return null;
                    }
                    next = it.next();
                } while (!((com.google.common.base.w) this.f21677e).apply(next));
                return next;
            case 1:
                do {
                    Iterator it2 = this.f21676d;
                    if (!it2.hasNext()) {
                        this.f21834a = AbstractIterator$State.DONE;
                        return null;
                    }
                    next2 = it2.next();
                } while (!((C1307y3) this.f21677e).f21989b.contains(next2));
                return next2;
            case 2:
                do {
                    Iterator it3 = this.f21676d;
                    if (!it3.hasNext()) {
                        this.f21834a = AbstractIterator$State.DONE;
                        return null;
                    }
                    entry = (Map.Entry) it3.next();
                } while (!((Map) entry.getValue()).containsKey(((I3) this.f21677e).f21679d));
                return new G2(this, entry);
            case 3:
                Iterator it4 = this.f21676d;
                if (!it4.hasNext()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range = (Range) it4.next();
                if (!((l4) this.f21677e).f21917b.upperBound.isLessThan(range.upperBound)) {
                    return new ImmutableEntry(range.upperBound, range);
                }
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            case 4:
                L1 l3 = (L1) this.f21676d;
                if (!l3.hasNext()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range2 = (Range) l3.next();
                if (((l4) this.f21677e).f21917b.lowerBound.isLessThan(range2.upperBound)) {
                    return new ImmutableEntry(range2.upperBound, range2);
                }
                this.f21834a = AbstractIterator$State.DONE;
                return null;
            default:
                m4 m4Var = (m4) this.f21677e;
                Range range3 = m4Var.f21924b;
                Iterator it5 = this.f21676d;
                if (!it5.hasNext()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range range4 = (Range) it5.next();
                if (range3.lowerBound.compareTo((Cut) range4.upperBound) >= 0) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                Range rangeIntersection = range4.intersection(range3);
                if (m4Var.f21923a.contains(rangeIntersection.lowerBound)) {
                    return new ImmutableEntry(rangeIntersection.lowerBound, rangeIntersection);
                }
                this.f21834a = AbstractIterator$State.DONE;
                return null;
        }
    }

    public I1(I3 i3) {
        this.c = 2;
        this.f21677e = i3;
        this.f21676d = i3.f21680e.backingMap.entrySet().iterator();
    }

    public I1(Iterator it, com.google.common.base.w wVar) {
        this.c = 0;
        this.f21676d = it;
        this.f21677e = wVar;
    }

    public I1(C1307y3 c1307y3) {
        this.c = 1;
        this.f21677e = c1307y3;
        this.f21676d = c1307y3.f21988a.iterator();
    }
}
