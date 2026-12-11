package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$18 extends Diff<Object[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ Object[] val$lhs;
    final /* synthetic */ Object[] val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$18(a aVar, String str, Object[] objArr, Object[] objArr2) {
        super(str);
        this.val$lhs = objArr;
        this.val$rhs = objArr2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Object[] getLeft() {
        return this.val$lhs;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Object[] getRight() {
        return this.val$rhs;
    }
}
