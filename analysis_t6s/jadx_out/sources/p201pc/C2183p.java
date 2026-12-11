package p201pc;

import Hc.d;
import Lc.f;
import Lc.o;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g;
import kotlin.reflect.jvm.internal.impl.storage.e;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.jvm.internal.impl.storage.k;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2022g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import tc.b;

/* JADX INFO: renamed from: pc.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2183p extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f37252b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f37253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2184q f37254e;

    public C2183p(C2184q c2184q, n nVar) {
        if (nVar == null) {
            h(0);
            throw null;
        }
        this.f37254e = c2184q;
        k kVar = (k) nVar;
        this.f37252b = kVar.c(new C2182o(this, 0));
        this.c = kVar.c(new C2182o(this, 1));
        this.f37253d = new i(kVar, new d(this, 24));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public static /* synthetic */ void h(int i3) {
        String str;
        int i10;
        if (i3 != 3 && i3 != 7 && i3 != 9 && i3 != 12) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 3 && i3 != 7 && i3 != 9 && i3 != 12) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 4:
            case 5:
            case 8:
            case 10:
                objArr[0] = "name";
                break;
            case 2:
            case 6:
                objArr[0] = "location";
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                break;
            case 11:
                objArr[0] = "fromSupertypes";
                break;
            case 13:
                objArr[0] = "kindFilter";
                break;
            case 14:
                objArr[0] = "nameFilter";
                break;
            case 20:
                objArr[0] = "p";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i3 == 3) {
            objArr[1] = "getContributedVariables";
        } else if (i3 == 7) {
            objArr[1] = "getContributedFunctions";
        } else if (i3 == 9) {
            objArr[1] = "getSupertypeScope";
        } else if (i3 != 12) {
            switch (i3) {
                case 15:
                    objArr[1] = "getContributedDescriptors";
                    break;
                case 16:
                    objArr[1] = "computeAllDeclarations";
                    break;
                case 17:
                    objArr[1] = "getFunctionNames";
                    break;
                case 18:
                    objArr[1] = "getClassifierNames";
                    break;
                case 19:
                    objArr[1] = "getVariableNames";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                    break;
            }
        } else {
            objArr[1] = "resolveFakeOverrides";
        }
        switch (i3) {
            case 1:
            case 2:
                objArr[2] = "getContributedVariables";
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 4:
                objArr[2] = "computeProperties";
                break;
            case 5:
            case 6:
                objArr[2] = "getContributedFunctions";
                break;
            case 8:
                objArr[2] = "computeFunctions";
                break;
            case 10:
            case 11:
                objArr[2] = "resolveFakeOverrides";
                break;
            case 13:
            case 14:
                objArr[2] = "getContributedDescriptors";
                break;
            case 20:
                objArr[2] = "printScopeStructure";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 3 && i3 != 7 && i3 != 9 && i3 != 12) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // Lc.o, Lc.p
    public final Collection a(f fVar, Function1 function1) {
        if (fVar == null) {
            h(13);
            throw null;
        }
        Collection collection = (Collection) this.f37253d.invoke();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // Lc.o, Lc.n
    public final Set b() {
        Set set = (Set) this.f37254e.f37257i.invoke();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // Lc.o, Lc.n
    public final Collection c(h hVar, b bVar) {
        if (hVar == null) {
            h(1);
            throw null;
        }
        if (bVar != null) {
            return (Collection) this.c.invoke(hVar);
        }
        h(2);
        throw null;
    }

    @Override // Lc.o, Lc.n
    public final Collection e(h hVar, b bVar) {
        if (hVar == null) {
            h(5);
            throw null;
        }
        if (bVar != null) {
            return (Collection) this.f37252b.invoke(hVar);
        }
        h(6);
        throw null;
    }

    @Override // Lc.o, Lc.n
    public final Set f() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        h(18);
        throw null;
    }

    @Override // Lc.o, Lc.n
    public final Set g() {
        Set set = (Set) this.f37254e.f37257i.invoke();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    public final Lc.n i() {
        Lc.n nVarM = ((AbstractC2037w) ((AbstractC2022g) this.f37254e.x()).r().iterator().next()).M();
        if (nVarM != null) {
            return nVarM;
        }
        h(9);
        throw null;
    }

    public final LinkedHashSet j(h hVar, Collection collection) {
        if (hVar == null) {
            h(10);
            throw null;
        }
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Gc.n.c.h(hVar, collection, Collections.EMPTY_SET, this.f37254e, new g(linkedHashSet, 1));
        return linkedHashSet;
    }
}
