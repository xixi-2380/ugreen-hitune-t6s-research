package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$7 extends Diff<Double> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ double val$lhs;
    final /* synthetic */ double val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$7(a aVar, String str, double d10, double d11) {
        super(str);
        this.val$lhs = d10;
        this.val$rhs = d11;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double getLeft() {
        return Double.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Double getRight() {
        return Double.valueOf(this.val$rhs);
    }
}
