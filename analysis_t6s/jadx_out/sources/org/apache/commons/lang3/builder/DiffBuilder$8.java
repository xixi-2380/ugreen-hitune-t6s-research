package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$8 extends Diff<Double[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ double[] val$lhs;
    final /* synthetic */ double[] val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$8(a aVar, String str, double[] dArr, double[] dArr2) {
        super(str);
        this.val$lhs = dArr;
        this.val$rhs = dArr2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double[] getLeft() {
        return org.apache.commons.lang3.b.e(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double[] getRight() {
        return org.apache.commons.lang3.b.e(this.val$rhs);
    }
}
