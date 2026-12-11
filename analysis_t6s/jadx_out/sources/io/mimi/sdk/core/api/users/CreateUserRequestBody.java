package io.mimi.sdk.core.api.users;

import androidx.appcompat.widget.d1;
import com.squareup.moshi.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0010J\u000e\u0010\u0011\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0012J+\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0019"}, d2 = {"Lio/mimi/sdk/core/api/users/CreateUserRequestBody;", "", "email", "", "password", "anonymous", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAnonymous$libcore_release", "()Z", "getEmail$libcore_release", "()Ljava/lang/String;", "getPassword$libcore_release", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "component3", "component3$libcore_release", "copy", "equals", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CreateUserRequestBody {
    private final boolean anonymous;
    private final String email;
    private final String password;

    public CreateUserRequestBody(@h(name = "email") String str, @h(name = "password") String str2, @h(name = "anonymous") boolean z10) {
        this.email = str;
        this.password = str2;
        this.anonymous = z10;
    }

    public static /* synthetic */ CreateUserRequestBody copy$default(CreateUserRequestBody createUserRequestBody, String str, String str2, boolean z10, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = createUserRequestBody.email;
        }
        if ((i3 & 2) != 0) {
            str2 = createUserRequestBody.password;
        }
        if ((i3 & 4) != 0) {
            z10 = createUserRequestBody.anonymous;
        }
        return createUserRequestBody.copy(str, str2, z10);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component3$libcore_release, reason: from getter */
    public final boolean getAnonymous() {
        return this.anonymous;
    }

    public final CreateUserRequestBody copy(@h(name = "email") String email, @h(name = "password") String password, @h(name = "anonymous") boolean anonymous) {
        return new CreateUserRequestBody(email, password, anonymous);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateUserRequestBody)) {
            return false;
        }
        CreateUserRequestBody createUserRequestBody = (CreateUserRequestBody) other;
        return kotlin.jvm.internal.h.b(this.email, createUserRequestBody.email) && kotlin.jvm.internal.h.b(this.password, createUserRequestBody.password) && this.anonymous == createUserRequestBody.anonymous;
    }

    public final boolean getAnonymous$libcore_release() {
        return this.anonymous;
    }

    public final String getEmail$libcore_release() {
        return this.email;
    }

    public final String getPassword$libcore_release() {
        return this.password;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.password;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z10 = this.anonymous;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        return iHashCode2 + r3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CreateUserRequestBody(email=");
        sb2.append(this.email);
        sb2.append(", password=");
        sb2.append(this.password);
        sb2.append(", anonymous=");
        return d1.u(sb2, this.anonymous, ')');
    }

    public /* synthetic */ CreateUserRequestBody(String str, String str2, boolean z10, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, z10);
    }
}
