package io.mimi.hte;

import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    public static TestStatusType a(int i3) throws Exception {
        for (TestStatusType testStatusType : TestStatusType.values()) {
            if (testStatusType.getValue() == i3) {
                if (testStatusType != null) {
                    return testStatusType;
                }
                throw new Exception(B.b(i3, "Unknown TestStatusType for: "));
            }
        }
        testStatusType = null;
        if (testStatusType != null) {
            return testStatusType;
        }
        throw new Exception(B.b(i3, "Unknown TestStatusType for: "));
    }
}
