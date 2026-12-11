package Gc;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo$Result;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public static final m c = new m(OverridingUtil$OverrideCompatibilityInfo$Result.OVERRIDABLE, "SUCCESS");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OverridingUtil$OverrideCompatibilityInfo$Result f2338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2339b;

    public m(OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$Result, String str) {
        if (overridingUtil$OverrideCompatibilityInfo$Result == null) {
            a(3);
            throw null;
        }
        this.f2338a = overridingUtil$OverrideCompatibilityInfo$Result;
        this.f2339b = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? 3 : 2];
        if (i3 == 1 || i3 == 2) {
            objArr[0] = "debugMessage";
        } else if (i3 == 3) {
            objArr[0] = "success";
        } else if (i3 != 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
        } else {
            objArr[0] = "debugMessage";
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                break;
            case 5:
                objArr[1] = "getResult";
                break;
            case 6:
                objArr[1] = "getDebugMessage";
                break;
            default:
                objArr[1] = "success";
                break;
        }
        if (i3 == 1) {
            objArr[2] = "incompatible";
        } else if (i3 == 2) {
            objArr[2] = "conflict";
        } else if (i3 == 3 || i3 == 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    public static m c(String str) {
        return new m(OverridingUtil$OverrideCompatibilityInfo$Result.INCOMPATIBLE, str);
    }

    public final OverridingUtil$OverrideCompatibilityInfo$Result b() {
        OverridingUtil$OverrideCompatibilityInfo$Result overridingUtil$OverrideCompatibilityInfo$Result = this.f2338a;
        if (overridingUtil$OverrideCompatibilityInfo$Result != null) {
            return overridingUtil$OverrideCompatibilityInfo$Result;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.f2338a + ": " + this.f2339b;
    }
}
