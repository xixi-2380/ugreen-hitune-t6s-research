package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2025j extends AbstractC2017b {
    public final p201pc.y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f34884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Collection f34885e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2025j(p201pc.y yVar, List list, Collection collection, kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        super(nVar);
        if (list == null) {
            j(1);
            throw null;
        }
        if (collection == null) {
            j(2);
            throw null;
        }
        if (nVar == null) {
            j(3);
            throw null;
        }
        this.c = yVar;
        this.f34884d = Collections.unmodifiableList(new ArrayList(list));
        this.f34885e = Collections.unmodifiableCollection(collection);
    }

    public static /* synthetic */ void j(int i3) {
        String str = (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "getParameters";
        } else if (i3 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i3 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i3 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final Collection c() {
        Collection collection = this.f34885e;
        if (collection != null) {
            return collection;
        }
        j(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final kotlin.reflect.jvm.internal.impl.descriptors.N e() {
        return kotlin.reflect.jvm.internal.impl.descriptors.N.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        List list = this.f34884d;
        if (list != null) {
            return list;
        }
        j(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2017b
    /* JADX INFO: renamed from: k */
    public final InterfaceC1964e a() {
        p201pc.y yVar = this.c;
        if (yVar != null) {
            return yVar;
        }
        j(5);
        throw null;
    }

    public final String toString() {
        String str = Gc.e.g(this.c).f34448a;
        if (str != null) {
            return str;
        }
        kotlin.reflect.jvm.internal.impl.name.e.a(4);
        throw null;
    }
}
