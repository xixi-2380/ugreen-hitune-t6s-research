package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SpecialGenericSignatures$SpecialSignatureInfo {
    ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
    OBJECT_PARAMETER_NON_GENERIC(null, true),
    OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final boolean isObjectReplacedWithTypeParameter;
    private final String valueParametersSignature;

    SpecialGenericSignatures$SpecialSignatureInfo(String str, boolean z10) {
        this.valueParametersSignature = str;
        this.isObjectReplacedWithTypeParameter = z10;
    }
}
