package io.mimi.sdk.core.model;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute;", "", "()V", "Anonymously", "DeviceAuthorization", "Login", "LoginAnonymously", "SignUp", "Lio/mimi/sdk/core/model/MimiAuthRoute$Anonymously;", "Lio/mimi/sdk/core/model/MimiAuthRoute$DeviceAuthorization;", "Lio/mimi/sdk/core/model/MimiAuthRoute$Login;", "Lio/mimi/sdk/core/model/MimiAuthRoute$LoginAnonymously;", "Lio/mimi/sdk/core/model/MimiAuthRoute$SignUp;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MimiAuthRoute {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute$Anonymously;", "Lio/mimi/sdk/core/model/MimiAuthRoute;", "()V", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Anonymously extends MimiAuthRoute {
        public static final Anonymously INSTANCE = new Anonymously();

        private Anonymously() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute$DeviceAuthorization;", "Lio/mimi/sdk/core/model/MimiAuthRoute;", "deviceAuthRequest", "Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "(Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;)V", "getDeviceAuthRequest", "()Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DeviceAuthorization extends MimiAuthRoute {
        private final DeviceAuthorizationRequest deviceAuthRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceAuthorization(DeviceAuthorizationRequest deviceAuthRequest) {
            super(null);
            h.g(deviceAuthRequest, "deviceAuthRequest");
            this.deviceAuthRequest = deviceAuthRequest;
        }

        public static /* synthetic */ DeviceAuthorization copy$default(DeviceAuthorization deviceAuthorization, DeviceAuthorizationRequest deviceAuthorizationRequest, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                deviceAuthorizationRequest = deviceAuthorization.deviceAuthRequest;
            }
            return deviceAuthorization.copy(deviceAuthorizationRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeviceAuthorizationRequest getDeviceAuthRequest() {
            return this.deviceAuthRequest;
        }

        public final DeviceAuthorization copy(DeviceAuthorizationRequest deviceAuthRequest) {
            h.g(deviceAuthRequest, "deviceAuthRequest");
            return new DeviceAuthorization(deviceAuthRequest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeviceAuthorization) && h.b(this.deviceAuthRequest, ((DeviceAuthorization) other).deviceAuthRequest);
        }

        public final DeviceAuthorizationRequest getDeviceAuthRequest() {
            return this.deviceAuthRequest;
        }

        public int hashCode() {
            return this.deviceAuthRequest.hashCode();
        }

        public String toString() {
            return "DeviceAuthorization(deviceAuthRequest=" + this.deviceAuthRequest + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute$Login;", "Lio/mimi/sdk/core/model/MimiAuthRoute;", "email", "", "password", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Login extends MimiAuthRoute {
        private final String email;
        private final String password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Login(String email, String password) {
            super(null);
            h.g(email, "email");
            h.g(password, "password");
            this.email = email;
            this.password = password;
        }

        public static /* synthetic */ Login copy$default(Login login, String str, String str2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = login.email;
            }
            if ((i3 & 2) != 0) {
                str2 = login.password;
            }
            return login.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final Login copy(String email, String password) {
            h.g(email, "email");
            h.g(password, "password");
            return new Login(email, password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Login)) {
                return false;
            }
            Login login = (Login) other;
            return h.b(this.email, login.email) && h.b(this.password, login.password);
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return this.password.hashCode() + (this.email.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Login(email=");
            sb2.append(this.email);
            sb2.append(", password=");
            return o.t(sb2, this.password, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute$LoginAnonymously;", "Lio/mimi/sdk/core/model/MimiAuthRoute;", "anonymousId", "", "(Ljava/lang/String;)V", "getAnonymousId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class LoginAnonymously extends MimiAuthRoute {
        private final String anonymousId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoginAnonymously(String anonymousId) {
            super(null);
            h.g(anonymousId, "anonymousId");
            this.anonymousId = anonymousId;
        }

        public static /* synthetic */ LoginAnonymously copy$default(LoginAnonymously loginAnonymously, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = loginAnonymously.anonymousId;
            }
            return loginAnonymously.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public final LoginAnonymously copy(String anonymousId) {
            h.g(anonymousId, "anonymousId");
            return new LoginAnonymously(anonymousId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoginAnonymously) && h.b(this.anonymousId, ((LoginAnonymously) other).anonymousId);
        }

        public final String getAnonymousId() {
            return this.anonymousId;
        }

        public int hashCode() {
            return this.anonymousId.hashCode();
        }

        public String toString() {
            return o.t(new StringBuilder("LoginAnonymously(anonymousId="), this.anonymousId, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/model/MimiAuthRoute$SignUp;", "Lio/mimi/sdk/core/model/MimiAuthRoute;", "name", "", "email", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getName", "getPassword", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class SignUp extends MimiAuthRoute {
        private final String email;
        private final String name;
        private final String password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SignUp(String str, String email, String password) {
            super(null);
            h.g(email, "email");
            h.g(password, "password");
            this.name = str;
            this.email = email;
            this.password = password;
        }

        public static /* synthetic */ SignUp copy$default(SignUp signUp, String str, String str2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = signUp.name;
            }
            if ((i3 & 2) != 0) {
                str2 = signUp.email;
            }
            if ((i3 & 4) != 0) {
                str3 = signUp.password;
            }
            return signUp.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public final SignUp copy(String name, String email, String password) {
            h.g(email, "email");
            h.g(password, "password");
            return new SignUp(name, email, password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignUp)) {
                return false;
            }
            SignUp signUp = (SignUp) other;
            return h.b(this.name, signUp.name) && h.b(this.email, signUp.email) && h.b(this.password, signUp.password);
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            String str = this.name;
            return this.password.hashCode() + o.d((str == null ? 0 : str.hashCode()) * 31, 31, this.email);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SignUp(name=");
            sb2.append(this.name);
            sb2.append(", email=");
            sb2.append(this.email);
            sb2.append(", password=");
            return o.t(sb2, this.password, ')');
        }

        public /* synthetic */ SignUp(String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str, str2, str3);
        }
    }

    public /* synthetic */ MimiAuthRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MimiAuthRoute() {
    }
}
