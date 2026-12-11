package org.apache.commons.lang3.builder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class DiffBuilder$4 extends Diff<Byte[]> {
    private static final long serialVersionUID = 1;
    final /* synthetic */ a this$0;
    final /* synthetic */ byte[] val$lhs;
    final /* synthetic */ byte[] val$rhs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffBuilder$4(a aVar, String str, byte[] bArr, byte[] bArr2) {
        super(str);
        this.val$lhs = bArr;
        this.val$rhs = bArr2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Byte[] getLeft() {
        return org.apache.commons.lang3.b.c(this.val$lhs);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public Byte[] getRight() {
        return org.apache.commons.lang3.b.c(this.val$rhs);
    }
}
