package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$12 extends Diff<Integer[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ int[] val$lhs;
    final /* synthetic */ int[] val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$12(a aVar, String str, int[] iArr, int[] iArr2) {
        super(str);
        this.val$lhs = iArr;
        this.val$rhs = iArr2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Integer[] getLeft() {
        return org.apache.commons.lang3.b.g(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Integer[] getRight() {
        return org.apache.commons.lang3.b.g(this.val$rhs);
    }
}
