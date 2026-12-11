package io.mimi.sdk.core.model.auth;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\bJ\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/model/auth/UserPart;", "", "anonymousId", "", "(Ljava/lang/String;)V", "getAnonymousId$libcore_release", "()Ljava/lang/String;", "component1", "component1$libcore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UserPart {
    private final String anonymousId;

    public UserPart(String anonymousId) {
        h.g(anonymousId, "anonymousId");
        this.anonymousId = anonymousId;
    }

    public static /* synthetic */ UserPart copy$default(UserPart userPart, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = userPart.anonymousId;
        }
        return userPart.copy(str);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    public final UserPart copy(String anonymousId) {
        h.g(anonymousId, "anonymousId");
        return new UserPart(anonymousId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserPart) && h.b(this.anonymousId, ((UserPart) other).anonymousId);
    }

    public final String getAnonymousId$libcore_release() {
        return this.anonymousId;
    }

    public int hashCode() {
        return this.anonymousId.hashCode();
    }

    public String toString() {
        return o.t(new StringBuilder("UserPart(anonymousId="), this.anonymousId, ')');
    }
}
