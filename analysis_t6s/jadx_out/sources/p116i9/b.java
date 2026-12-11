package p116i9;

import com.ugreen.common.aiutils.AiLicenseInfo;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AiLicenseInfo f31136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f31137b;

    public b(AiLicenseInfo aiLicenseInfo, a aVar, int i3) {
        aiLicenseInfo = (i3 & 1) != 0 ? null : aiLicenseInfo;
        aVar = (i3 & 2) != 0 ? new a(true, 0, "") : aVar;
        this.f31136a = aiLicenseInfo;
        this.f31137b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return h.b(this.f31136a, bVar.f31136a) && h.b(this.f31137b, bVar.f31137b);
    }

    public final int hashCode() {
        AiLicenseInfo aiLicenseInfo = this.f31136a;
        return this.f31137b.hashCode() + ((aiLicenseInfo == null ? 0 : aiLicenseInfo.hashCode()) * 31);
    }

    public final String toString() {
        return "AiLicenseFetchResult(license=" + this.f31136a + ", authResult=" + this.f31137b + ")";
    }
}
