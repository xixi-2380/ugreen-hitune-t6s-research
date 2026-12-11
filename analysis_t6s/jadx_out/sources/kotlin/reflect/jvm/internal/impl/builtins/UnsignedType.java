package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.reflect.jvm.internal.impl.name.b;
import kotlin.reflect.jvm.internal.impl.name.g;
import kotlin.reflect.jvm.internal.impl.name.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum UnsignedType {
    UBYTE(g.g("kotlin/UByte", false)),
    USHORT(g.g("kotlin/UShort", false)),
    UINT(g.g("kotlin/UInt", false)),
    ULONG(g.g("kotlin/ULong", false));

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final b arrayClassId;
    private final b classId;
    private final h typeName;

    UnsignedType(b bVar) {
        this.classId = bVar;
        h hVarF = bVar.f();
        this.typeName = hVarF;
        this.arrayClassId = new b(bVar.f34441a, h.e(hVarF.b() + "Array"));
    }

    public final b getArrayClassId() {
        return this.arrayClassId;
    }

    public final b getClassId() {
        return this.classId;
    }

    public final h getTypeName() {
        return this.typeName;
    }
}
