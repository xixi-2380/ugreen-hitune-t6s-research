package Bc;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Effect;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Expression;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmFieldSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$JvmPropertySignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$StringTableTypes;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1996b;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC1996b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f406a;

    public /* synthetic */ b(int i3) {
        this.f406a = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.A
    public final Object a(C1999e c1999e, C2002h c2002h) {
        switch (this.f406a) {
            case 0:
                return new ProtoBuf$Annotation(c1999e, c2002h);
            case 1:
                return new ProtoBuf$Class(c1999e, c2002h);
            case 2:
                return new ProtoBuf$Constructor(c1999e, c2002h);
            case 3:
                return new ProtoBuf$Contract(c1999e, c2002h);
            case 4:
                return new ProtoBuf$Effect(c1999e, c2002h);
            case 5:
                return new ProtoBuf$EnumEntry(c1999e, c2002h);
            case 6:
                return new ProtoBuf$Expression(c1999e, c2002h);
            case 7:
                return new ProtoBuf$Function(c1999e, c2002h);
            case 8:
                return new ProtoBuf$Package(c1999e, c2002h);
            case 9:
                return new ProtoBuf$PackageFragment(c1999e, c2002h);
            case 10:
                return new ProtoBuf$Property(c1999e, c2002h);
            case 11:
                return new ProtoBuf$QualifiedNameTable(c1999e, c2002h);
            case 12:
                return new ProtoBuf$StringTable(c1999e, c2002h);
            case 13:
                return new ProtoBuf$Type(c1999e, c2002h);
            case 14:
                return new ProtoBuf$TypeAlias(c1999e, c2002h);
            case 15:
                return new ProtoBuf$TypeParameter(c1999e, c2002h);
            case 16:
                return new ProtoBuf$TypeTable(c1999e, c2002h);
            case 17:
                return new ProtoBuf$ValueParameter(c1999e, c2002h);
            case 18:
                return new ProtoBuf$VersionRequirement(c1999e, c2002h);
            case 19:
                return new ProtoBuf$VersionRequirementTable(c1999e, c2002h);
            case 20:
                return new JvmProtoBuf$JvmFieldSignature(c1999e, c2002h);
            case 21:
                return new JvmProtoBuf$JvmMethodSignature(c1999e, c2002h);
            case 22:
                return new JvmProtoBuf$JvmPropertySignature(c1999e, c2002h);
            default:
                return new JvmProtoBuf$StringTableTypes(c1999e, c2002h);
        }
    }
}
