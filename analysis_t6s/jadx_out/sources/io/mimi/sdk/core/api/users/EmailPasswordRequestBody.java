package io.mimi.sdk.core.api.users;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\t\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u000e\u0010\u000b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\fJ\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/api/users/EmailPasswordRequestBody;", "", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail$libcore_release", "()Ljava/lang/String;", "getPassword$libcore_release", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class EmailPasswordRequestBody {
    private final String email;
    private final String password;

    public EmailPasswordRequestBody(@h(name = "email") String email, @h(name = "password") String password) {
        kotlin.jvm.internal.h.g(email, "email");
        kotlin.jvm.internal.h.g(password, "password");
        this.email = email;
        this.password = password;
    }

    public static /* synthetic */ EmailPasswordRequestBody copy$default(EmailPasswordRequestBody emailPasswordRequestBody, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = emailPasswordRequestBody.email;
        }
        if ((i3 & 2) != 0) {
            str2 = emailPasswordRequestBody.password;
        }
        return emailPasswordRequestBody.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    public final EmailPasswordRequestBody copy(@h(name = "email") String email, @h(name = "password") String password) {
        kotlin.jvm.internal.h.g(email, "email");
        kotlin.jvm.internal.h.g(password, "password");
        return new EmailPasswordRequestBody(email, password);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailPasswordRequestBody)) {
            return false;
        }
        EmailPasswordRequestBody emailPasswordRequestBody = (EmailPasswordRequestBody) other;
        return kotlin.jvm.internal.h.b(this.email, emailPasswordRequestBody.email) && kotlin.jvm.internal.h.b(this.password, emailPasswordRequestBody.password);
    }

    public final String getEmail$libcore_release() {
        return this.email;
    }

    public final String getPassword$libcore_release() {
        return this.password;
    }

    public int hashCode() {
        return this.password.hashCode() + (this.email.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EmailPasswordRequestBody(email=");
        sb2.append(this.email);
        sb2.append(", password=");
        return o.t(sb2, this.password, ')');
    }
}
