package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j4 extends AbstractC1209f {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Cut f21897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L1 f21898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f21899f;

    public /* synthetic */ j4(k4 k4Var, Cut cut, L1 l3, int i3) {
        this.c = i3;
        this.f21898e = l3;
        this.f21899f = k4Var;
        this.f21897d = cut;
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
    @Override // com.google.common.collect.AbstractC1209f
    public final Object a() {
        Range rangeCreate;
        switch (this.c) {
            case 0:
                if (this.f21899f.c.upperBound.isLessThan(this.f21897d) || this.f21897d == Cut.aboveAll()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                L1 l3 = this.f21898e;
                if (l3.hasNext()) {
                    Range range = (Range) l3.next();
                    rangeCreate = Range.create(this.f21897d, range.lowerBound);
                    this.f21897d = range.upperBound;
                } else {
                    rangeCreate = Range.create(this.f21897d, Cut.aboveAll());
                    this.f21897d = Cut.aboveAll();
                }
                return new ImmutableEntry(rangeCreate.lowerBound, rangeCreate);
            default:
                Range range2 = this.f21899f.c;
                if (this.f21897d == Cut.belowAll()) {
                    this.f21834a = AbstractIterator$State.DONE;
                    return null;
                }
                L1 l10 = this.f21898e;
                if (l10.hasNext()) {
                    Range range3 = (Range) l10.next();
                    Range rangeCreate2 = Range.create(range3.upperBound, this.f21897d);
                    this.f21897d = range3.lowerBound;
                    if (range2.lowerBound.isLessThan(rangeCreate2.lowerBound)) {
                        return new ImmutableEntry(rangeCreate2.lowerBound, rangeCreate2);
                    }
                } else if (range2.lowerBound.isLessThan(Cut.belowAll())) {
                    Range rangeCreate3 = Range.create(Cut.belowAll(), this.f21897d);
                    this.f21897d = Cut.belowAll();
                    return new ImmutableEntry(Cut.belowAll(), rangeCreate3);
                }
                this.f21834a = AbstractIterator$State.DONE;
                return null;
        }
    }
}
