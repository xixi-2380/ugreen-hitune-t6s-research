package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$10 extends Diff<Float[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ float[] val$lhs;
    final /* synthetic */ float[] val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$10(a aVar, String str, float[] fArr, float[] fArr2) {
        super(str);
        this.val$lhs = fArr;
        this.val$rhs = fArr2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Float[] getLeft() {
        return org.apache.commons.lang3.b.f(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Float[] getRight() {
        return org.apache.commons.lang3.b.f(this.val$rhs);
    }
}
