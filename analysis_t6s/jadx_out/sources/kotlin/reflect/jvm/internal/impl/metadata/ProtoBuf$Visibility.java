package kotlin.reflect.jvm.internal.impl.metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum ProtoBuf$Visibility implements kotlin.reflect.jvm.internal.impl.protobuf.q {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);

    private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new w2.c(1);
    private final int value;

    ProtoBuf$Visibility(int i3, int i10) {
        this.value = i10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$Visibility valueOf(int i3) {
        if (i3 == 0) {
            return INTERNAL;
        }
        if (i3 == 1) {
            return PRIVATE;
        }
        if (i3 == 2) {
            return PROTECTED;
        }
        if (i3 == 3) {
            return PUBLIC;
        }
        if (i3 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i3 != 5) {
            return null;
        }
        return LOCAL;
    }
}
