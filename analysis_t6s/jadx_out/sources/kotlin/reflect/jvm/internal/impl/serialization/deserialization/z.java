package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z {
    public static Modality a(ProtoBuf$Modality protoBuf$Modality) {
        int i3 = protoBuf$Modality == null ? -1 : y.f34798a[protoBuf$Modality.ordinal()];
        if (i3 == 1) {
            return Modality.FINAL;
        }
        if (i3 == 2) {
            return Modality.OPEN;
        }
        if (i3 != 3) {
            return i3 != 4 ? Modality.FINAL : Modality.SEALED;
        }
        return Modality.ABSTRACT;
    }
}
