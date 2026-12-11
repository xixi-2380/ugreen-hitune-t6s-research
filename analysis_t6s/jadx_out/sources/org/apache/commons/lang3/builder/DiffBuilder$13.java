package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$13 extends Diff<Long> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ long val$lhs;
    final /* synthetic */ long val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$13(a aVar, String str, long j, long j2) {
        super(str);
        this.val$lhs = j;
        this.val$rhs = j2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Long getLeft() {
        return Long.valueOf(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Long getRight() {
        return Long.valueOf(this.val$rhs);
    }
}
