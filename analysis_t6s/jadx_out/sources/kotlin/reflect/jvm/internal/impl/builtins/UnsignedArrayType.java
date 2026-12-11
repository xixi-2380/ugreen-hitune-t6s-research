package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.g;
import kotlin.reflect.jvm.internal.impl.name.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum UnsignedArrayType {
    UBYTEARRAY(g.g("kotlin/UByteArray", false)),
    USHORTARRAY(g.g("kotlin/UShortArray", false)),
    UINTARRAY(g.g("kotlin/UIntArray", false)),
    ULONGARRAY(g.g("kotlin/ULongArray", false));

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final b classId;
    private final h typeName;

    UnsignedArrayType(b bVar) {
        this.classId = bVar;
        this.typeName = bVar.f();
    }

    public final h getTypeName() {
        return this.typeName;
    }
}
