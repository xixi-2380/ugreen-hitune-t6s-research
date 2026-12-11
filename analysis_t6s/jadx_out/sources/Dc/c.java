package Dc;

import kotlin.reflect.jvm.internal.impl.protobuf.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q[] f1056d;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(int i3, q[] qVarArr) {
        if (qVarArr == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
        }
        int i10 = 1;
        int length = qVarArr.length - 1;
        if (length != 0) {
            for (int i11 = 31; i11 >= 0; i11--) {
                if (((1 << i11) & length) != 0) {
                    i10 = 1 + i11;
                }
            }
            throw new IllegalStateException("Empty enum: " + qVarArr.getClass());
        }
        super(i3, i10, 0);
        this.f1056d = qVarArr;
    }

    public final Object g(int i3) {
        int i10 = (1 << this.c) - 1;
        int i11 = this.f1058b;
        int i12 = (i3 & (i10 << i11)) >> i11;
        for (q qVar : this.f1056d) {
            if (qVar.getNumber() == i12) {
                return qVar;
            }
        }
        return null;
    }
}
