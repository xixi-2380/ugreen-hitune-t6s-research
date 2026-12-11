package kotlin.reflect.jvm.internal.impl.types;

import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class F extends N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34823a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34824b;
    public final Object c;

    public F(kotlin.reflect.jvm.internal.impl.descriptors.Q typeParameter) {
        kotlin.jvm.internal.h.g(typeParameter, "typeParameter");
        this.f34824b = typeParameter;
        this.c = kotlin.d.c(LazyThreadSafetyMode.PUBLICATION, new Hc.d(this, 18));
    }

    public static /* synthetic */ void e(int i3) {
        String str = (i3 == 4 || i3 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5) ? 2 : 3];
        switch (i3) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i3 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i3 == 3) {
            objArr[2] = "replaceType";
        } else if (i3 != 4 && i3 != 5) {
            if (i3 != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final Variance a() {
        switch (this.f34823a) {
            case 0:
                return Variance.OUT_VARIANCE;
            default:
                Variance variance = (Variance) this.f34824b;
                if (variance != null) {
                    return variance;
                }
                e(4);
                throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final AbstractC2037w b() {
        switch (this.f34823a) {
            case 0:
                return (AbstractC2037w) this.c.getValue();
            default:
                AbstractC2037w abstractC2037w = (AbstractC2037w) this.c;
                if (abstractC2037w != null) {
                    return abstractC2037w;
                }
                e(5);
                throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final boolean c() {
        switch (this.f34823a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.N
    public final N d(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        switch (this.f34823a) {
            case 0:
                kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                return this;
            default:
                if (kotlinTypeRefiner == null) {
                    e(6);
                    throw null;
                }
                Variance variance = (Variance) this.f34824b;
                AbstractC2037w type = (AbstractC2037w) this.c;
                ((kotlin.reflect.jvm.internal.impl.types.checker.f) kotlinTypeRefiner).getClass();
                kotlin.jvm.internal.h.g(type, "type");
                return new F(type, variance);
        }
    }

    public F(AbstractC2037w abstractC2037w, Variance variance) {
        if (variance == null) {
            e(0);
            throw null;
        }
        if (abstractC2037w != null) {
            this.f34824b = variance;
            this.c = abstractC2037w;
        } else {
            e(1);
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(AbstractC2037w abstractC2037w) {
        this(abstractC2037w, Variance.INVARIANT);
        if (abstractC2037w != null) {
        } else {
            e(2);
            throw null;
        }
    }
}
