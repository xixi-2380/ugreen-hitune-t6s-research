package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m4 extends G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Range f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Range f21924b;
    public final NavigableMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l4 f21925d;

    public m4(Range range, Range range2, NavigableMap navigableMap) {
        range.getClass();
        this.f21923a = range;
        range2.getClass();
        this.f21924b = range2;
        navigableMap.getClass();
        this.c = navigableMap;
        this.f21925d = new l4(navigableMap);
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
    @Override // com.google.common.collect.L2
    public final Iterator a() {
        Iterator it;
        Range range = this.f21924b;
        if (range.isEmpty()) {
            return J1.f21684d;
        }
        Range range2 = this.f21923a;
        if (range2.upperBound.isLessThan(range.lowerBound)) {
            return J1.f21684d;
        }
        if (range2.lowerBound.isLessThan(range.lowerBound)) {
            it = this.f21925d.tailMap(range.lowerBound, false).values().iterator();
        } else {
            it = this.c.tailMap((Cut) range2.lowerBound.endpoint(), range2.lowerBoundType() == BoundType.CLOSED).values().iterator();
        }
        return new J3(this, it, (Cut) AbstractC1253n3.natural().min(range2.upperBound, Cut.belowValue(range.upperBound)));
    }

    @Override // com.google.common.collect.G
    public final Iterator b() {
        Range range = this.f21924b;
        if (range.isEmpty()) {
            return J1.f21684d;
        }
        Cut cut = (Cut) AbstractC1253n3.natural().min(this.f21923a.upperBound, Cut.belowValue(range.upperBound));
        return new I1(this, this.c.headMap((Cut) cut.endpoint(), cut.typeAsUpperBound() == BoundType.CLOSED).descendingMap().values().iterator(), 5);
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
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Range get(Object obj) {
        Range range = this.f21924b;
        if (obj instanceof Cut) {
            try {
                Cut cut = (Cut) obj;
                if (this.f21923a.contains(cut) && cut.compareTo((Cut) range.lowerBound) >= 0 && cut.compareTo((Cut) range.upperBound) < 0) {
                    boolean zEquals = cut.equals(range.lowerBound);
                    NavigableMap navigableMap = this.c;
                    if (zEquals) {
                        Map.Entry entryFloorEntry = navigableMap.floorEntry(cut);
                        Range range2 = (Range) (entryFloorEntry == null ? null : entryFloorEntry.getValue());
                        if (range2 != null && range2.upperBound.compareTo((Cut) range.lowerBound) > 0) {
                            return range2.intersection(range);
                        }
                    } else {
                        Range range3 = (Range) navigableMap.get(cut);
                        if (range3 != null) {
                            return range3.intersection(range);
                        }
                    }
                }
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return AbstractC1253n3.natural();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public final NavigableMap d(Range range) {
        Range range2 = this.f21923a;
        return !range.isConnected(range2) ? ImmutableSortedMap.of() : new m4(range2.intersection(range), this.f21924b, this.c);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object obj, boolean z10) {
        return d(Range.upTo((Cut) obj, BoundType.forBoolean(z10)));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return AbstractC1187a2.c0(a());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object obj, boolean z10, Object obj2, boolean z11) {
        return d(Range.range((Cut) obj, BoundType.forBoolean(z10), (Cut) obj2, BoundType.forBoolean(z11)));
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object obj, boolean z10) {
        return d(Range.downTo((Cut) obj, BoundType.forBoolean(z10)));
    }
}
