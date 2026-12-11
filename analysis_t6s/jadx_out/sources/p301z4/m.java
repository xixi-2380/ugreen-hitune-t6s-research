package p301z4;

import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f39562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39563b;

    public m(b... bVarArr) {
        this.f39562a = bVarArr;
        int length = bVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f39562a, ((m) obj).f39562a);
    }

    public final int hashCode() {
        if (this.f39563b == 0) {
            this.f39563b = BuildConfig.VERSION_CODE + Arrays.hashCode(this.f39562a);
        }
        return this.f39563b;
    }
}
