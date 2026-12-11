package okhttp3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okhttp3.Challenge;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0002¨\u0006\t"}, d2 = {"commonEquals", "", "Lokhttp3/Challenge;", "other", "", "commonHashCode", "", "commonToString", "", "okhttp"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _ChallengeCommonKt {
    public static final boolean commonEquals(Challenge challenge, Object obj) {
        h.g(challenge, "<this>");
        if (!(obj instanceof Challenge)) {
            return false;
        }
        Challenge challenge2 = (Challenge) obj;
        return h.b(challenge2.scheme(), challenge.scheme()) && h.b(challenge2.authParams(), challenge.authParams());
    }

    public static final int commonHashCode(Challenge challenge) {
        h.g(challenge, "<this>");
        return challenge.authParams().hashCode() + ((challenge.scheme().hashCode() + 899) * 31);
    }

    public static final String commonToString(Challenge challenge) {
        h.g(challenge, "<this>");
        return challenge.scheme() + " authParams=" + challenge.authParams();
    }
}
