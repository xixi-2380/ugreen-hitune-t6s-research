package p081g0;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f30442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f30443b;

    public i(Resources resources, Resources.Theme theme) {
        this.f30442a = resources;
        this.f30443b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f30442a.equals(iVar.f30442a) && Objects.equals(this.f30443b, iVar.f30443b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f30442a, this.f30443b);
    }
}
