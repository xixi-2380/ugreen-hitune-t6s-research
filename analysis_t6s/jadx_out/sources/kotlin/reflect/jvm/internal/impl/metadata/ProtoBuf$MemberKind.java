package kotlin.reflect.jvm.internal.impl.metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum ProtoBuf$MemberKind implements kotlin.reflect.jvm.internal.impl.protobuf.q {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);

    private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new p192p2.d(1);
    private final int value;

    ProtoBuf$MemberKind(int i3, int i10) {
        this.value = i10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
    public final int getNumber() {
        return this.value;
    }

    public static ProtoBuf$MemberKind valueOf(int i3) {
        if (i3 == 0) {
            return DECLARATION;
        }
        if (i3 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i3 == 2) {
            return DELEGATION;
        }
        if (i3 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }
}
