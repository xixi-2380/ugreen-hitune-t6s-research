package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum SpecialGenericSignatures$TypeSafeBarrierDescription {
    NULL(null),
    INDEX(-1),
    FALSE(Boolean.FALSE),
    MAP_GET_OR_DEFAULT { // from class: kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures$TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final Object defaultValue;

    /* synthetic */ SpecialGenericSignatures$TypeSafeBarrierDescription(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    SpecialGenericSignatures$TypeSafeBarrierDescription(Object obj) {
        this.defaultValue = obj;
    }
}
