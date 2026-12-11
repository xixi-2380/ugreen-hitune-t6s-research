package kotlin.reflect.jvm.internal.impl.types;

import com.jieli.lib.gif.GifError;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2017b extends AbstractC2022g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2017b(kotlin.reflect.jvm.internal.impl.storage.n nVar) {
        super(nVar);
        if (nVar != null) {
        } else {
            j(0);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public static /* synthetic */ void j(int i3) {
        String str = (i3 == 1 || i3 == 3 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 3 || i3 == 4) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i3 == 2) {
            objArr[0] = "classifier";
        } else if (i3 == 3 || i3 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i3 == 3 || i3 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i3 != 1) {
            if (i3 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i3 != 3 && i3 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 3 && i3 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final AbstractC2037w d() {
        InterfaceC1964e interfaceC1964eA = a();
        if (interfaceC1964eA == null) {
            p152lc.i.a(GifError.ERR_D_DATA_TOO_BIG);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
        if (p152lc.i.b(interfaceC1964eA, p152lc.n.f35724a) || p152lc.i.b(interfaceC1964eA, p152lc.n.f35726b)) {
            return null;
        }
        return f().e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final p152lc.i f() {
        p152lc.i iVarE = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(a());
        if (iVarE != null) {
            return iVarE;
        }
        j(1);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final boolean h(InterfaceC1966g interfaceC1966g) {
        boolean z10;
        if (interfaceC1966g instanceof InterfaceC1964e) {
            InterfaceC1964e first = a();
            kotlin.jvm.internal.h.g(first, "first");
            if (!kotlin.jvm.internal.h.b(first.getName(), interfaceC1966g.getName())) {
                z10 = false;
                break;
            }
            InterfaceC1969j interfaceC1969jG = first.g();
            InterfaceC1969j interfaceC1969jG2 = interfaceC1966g.g();
            while (true) {
                if (interfaceC1969jG != null && interfaceC1969jG2 != null) {
                    if (!(interfaceC1969jG instanceof InterfaceC1982x)) {
                        if (!(interfaceC1969jG2 instanceof InterfaceC1982x)) {
                            if (interfaceC1969jG instanceof kotlin.reflect.jvm.internal.impl.descriptors.C) {
                                if (!(interfaceC1969jG2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.C) || !kotlin.jvm.internal.h.b(((p201pc.B) ((kotlin.reflect.jvm.internal.impl.descriptors.C) interfaceC1969jG)).f37178f, ((p201pc.B) ((kotlin.reflect.jvm.internal.impl.descriptors.C) interfaceC1969jG2)).f37178f)) {
                                    break;
                                }
                            } else if (!(interfaceC1969jG2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.C) && kotlin.jvm.internal.h.b(interfaceC1969jG.getName(), interfaceC1969jG2.getName())) {
                                interfaceC1969jG = interfaceC1969jG.g();
                                interfaceC1969jG2 = interfaceC1969jG2.g();
                            }
                        }
                        z10 = false;
                        break;
                    }
                    z10 = interfaceC1969jG2 instanceof InterfaceC1982x;
                    break;
                }
                z10 = true;
                break;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC1964e a();
}
