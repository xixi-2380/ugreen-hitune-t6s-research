package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class T extends AbstractC2029n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34844b;

    public T(String str) {
        this.f34844b = str;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    public static /* synthetic */ void e0(int i3) {
        String str = (i3 == 1 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 4) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else if (i3 == 2) {
            objArr[0] = "delegate";
        } else if (i3 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i3 != 4) {
            objArr[0] = "newAttributes";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        }
        if (i3 == 1) {
            objArr[1] = "toString";
        } else if (i3 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
        } else {
            objArr[1] = "refine";
        }
        if (i3 != 1) {
            if (i3 == 2) {
                objArr[2] = "replaceDelegate";
            } else if (i3 == 3) {
                objArr[2] = "refine";
            } else if (i3 != 4) {
                objArr[2] = "replaceAttributes";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.W
    public final W A(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar != null) {
            return this;
        }
        e0(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final /* bridge */ /* synthetic */ W B(H h10) {
        B(h10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        throw new IllegalStateException(this.f34844b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H h10) {
        if (h10 != null) {
            throw new IllegalStateException(this.f34844b);
        }
        e0(0);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        throw new IllegalStateException(this.f34844b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    /* JADX INFO: renamed from: T */
    public final A A(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar != null) {
            return this;
        }
        e0(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        throw new IllegalStateException(this.f34844b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    public final String toString() {
        String str = this.f34844b;
        if (str != null) {
            return str;
        }
        e0(1);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final AbstractC2037w u(kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        if (gVar != null) {
            return this;
        }
        e0(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final /* bridge */ /* synthetic */ W y(boolean z10) {
        y(z10);
        throw null;
    }
}
