package io.mimi.sdk.core.api.users;

import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b\u001b\u0010\fJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b\u001d\u0010\fJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0004\b\u001f\u0010\fJR\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006'"}, d2 = {"Lio/mimi/sdk/core/api/users/SignUpRequestBody;", "", "name", "", "email", "password", "acceptedPrivacyPolicy", "", "acceptedTOS", "acceptedContactUsage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAcceptedContactUsage$libcore_release", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAcceptedPrivacyPolicy$libcore_release", "getAcceptedTOS$libcore_release", "getEmail$libcore_release", "()Ljava/lang/String;", "getName$libcore_release", "getPassword$libcore_release", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "component3", "component3$libcore_release", "component4", "component4$libcore_release", "component5", "component5$libcore_release", "component6", "component6$libcore_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lio/mimi/sdk/core/api/users/SignUpRequestBody;", "equals", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SignUpRequestBody {
    private final Boolean acceptedContactUsage;
    private final Boolean acceptedPrivacyPolicy;
    private final Boolean acceptedTOS;
    private final String email;
    private final String name;
    private final String password;

    public SignUpRequestBody(@h(name = "nickname") String str, @h(name = "email") String email, @h(name = "password") String password, @h(name = "acceptedPrivacyPolicy") Boolean bool, @h(name = "acceptedTermsOfService") Boolean bool2, @h(name = "acceptedContactUsage") Boolean bool3) {
        kotlin.jvm.internal.h.g(email, "email");
        kotlin.jvm.internal.h.g(password, "password");
        this.name = str;
        this.email = email;
        this.password = password;
        this.acceptedPrivacyPolicy = bool;
        this.acceptedTOS = bool2;
        this.acceptedContactUsage = bool3;
    }

    public static /* synthetic */ SignUpRequestBody copy$default(SignUpRequestBody signUpRequestBody, String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = signUpRequestBody.name;
        }
        if ((i3 & 2) != 0) {
            str2 = signUpRequestBody.email;
        }
        if ((i3 & 4) != 0) {
            str3 = signUpRequestBody.password;
        }
        if ((i3 & 8) != 0) {
            bool = signUpRequestBody.acceptedPrivacyPolicy;
        }
        if ((i3 & 16) != 0) {
            bool2 = signUpRequestBody.acceptedTOS;
        }
        if ((i3 & 32) != 0) {
            bool3 = signUpRequestBody.acceptedContactUsage;
        }
        Boolean bool4 = bool2;
        Boolean bool5 = bool3;
        return signUpRequestBody.copy(str, str2, str3, bool, bool4, bool5);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component3$libcore_release, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component4$libcore_release, reason: from getter */
    public final Boolean getAcceptedPrivacyPolicy() {
        return this.acceptedPrivacyPolicy;
    }

    /* JADX INFO: renamed from: component5$libcore_release, reason: from getter */
    public final Boolean getAcceptedTOS() {
        return this.acceptedTOS;
    }

    /* JADX INFO: renamed from: component6$libcore_release, reason: from getter */
    public final Boolean getAcceptedContactUsage() {
        return this.acceptedContactUsage;
    }

    public final SignUpRequestBody copy(@h(name = "nickname") String name, @h(name = "email") String email, @h(name = "password") String password, @h(name = "acceptedPrivacyPolicy") Boolean acceptedPrivacyPolicy, @h(name = "acceptedTermsOfService") Boolean acceptedTOS, @h(name = "acceptedContactUsage") Boolean acceptedContactUsage) {
        kotlin.jvm.internal.h.g(email, "email");
        kotlin.jvm.internal.h.g(password, "password");
        return new SignUpRequestBody(name, email, password, acceptedPrivacyPolicy, acceptedTOS, acceptedContactUsage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignUpRequestBody)) {
            return false;
        }
        SignUpRequestBody signUpRequestBody = (SignUpRequestBody) other;
        return kotlin.jvm.internal.h.b(this.name, signUpRequestBody.name) && kotlin.jvm.internal.h.b(this.email, signUpRequestBody.email) && kotlin.jvm.internal.h.b(this.password, signUpRequestBody.password) && kotlin.jvm.internal.h.b(this.acceptedPrivacyPolicy, signUpRequestBody.acceptedPrivacyPolicy) && kotlin.jvm.internal.h.b(this.acceptedTOS, signUpRequestBody.acceptedTOS) && kotlin.jvm.internal.h.b(this.acceptedContactUsage, signUpRequestBody.acceptedContactUsage);
    }

    public final Boolean getAcceptedContactUsage$libcore_release() {
        return this.acceptedContactUsage;
    }

    public final Boolean getAcceptedPrivacyPolicy$libcore_release() {
        return this.acceptedPrivacyPolicy;
    }

    public final Boolean getAcceptedTOS$libcore_release() {
        return this.acceptedTOS;
    }

    public final String getEmail$libcore_release() {
        return this.email;
    }

    public final String getName$libcore_release() {
        return this.name;
    }

    public final String getPassword$libcore_release() {
        return this.password;
    }

    public int hashCode() {
        String str = this.name;
        int iD = o.d(o.d((str == null ? 0 : str.hashCode()) * 31, 31, this.email), 31, this.password);
        Boolean bool = this.acceptedPrivacyPolicy;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.acceptedTOS;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.acceptedContactUsage;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public String toString() {
        return "SignUpRequestBody(name=" + this.name + ", email=" + this.email + ", password=" + this.password + ", acceptedPrivacyPolicy=" + this.acceptedPrivacyPolicy + ", acceptedTOS=" + this.acceptedTOS + ", acceptedContactUsage=" + this.acceptedContactUsage + ')';
    }

    public /* synthetic */ SignUpRequestBody(String str, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, str2, str3, (i3 & 8) != 0 ? null : bool, (i3 & 16) != 0 ? null : bool2, (i3 & 32) != 0 ? null : bool3);
    }
}
