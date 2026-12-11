package p258ub;

import androidx.appcompat.widget.d1;
import java.util.Set;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f37837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f37838b;

    public a(Set issueReasons, long j) {
        h.g(issueReasons, "issueReasons");
        this.f37837a = issueReasons;
        this.f37838b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return h.b(this.f37837a, aVar.f37837a) && this.f37838b == aVar.f37838b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f37838b) + (this.f37837a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TestResultIssuesReasonsData(issueReasons=");
        sb2.append(this.f37837a);
        sb2.append(", mostRecentTestWithIssuesTimestamp=");
        return d1.s(sb2, this.f37838b, ')');
    }
}
