package io.mimi.sdk.core;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lio/mimi/sdk/core/OAuth2Error;", "", com.quick.qt.analytics.pro.j.ai, "", "error_description", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getError_description", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class OAuth2Error {
    private final String error;
    private final String error_description;

    public OAuth2Error(String error, String error_description) {
        kotlin.jvm.internal.h.g(error, "error");
        kotlin.jvm.internal.h.g(error_description, "error_description");
        this.error = error;
        this.error_description = error_description;
    }

    public static /* synthetic */ OAuth2Error copy$default(OAuth2Error oAuth2Error, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = oAuth2Error.error;
        }
        if ((i3 & 2) != 0) {
            str2 = oAuth2Error.error_description;
        }
        return oAuth2Error.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getError_description() {
        return this.error_description;
    }

    public final OAuth2Error copy(String error, String error_description) {
        kotlin.jvm.internal.h.g(error, "error");
        kotlin.jvm.internal.h.g(error_description, "error_description");
        return new OAuth2Error(error, error_description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuth2Error)) {
            return false;
        }
        OAuth2Error oAuth2Error = (OAuth2Error) other;
        return kotlin.jvm.internal.h.b(this.error, oAuth2Error.error) && kotlin.jvm.internal.h.b(this.error_description, oAuth2Error.error_description);
    }

    public final String getError() {
        return this.error;
    }

    public final String getError_description() {
        return this.error_description;
    }

    public int hashCode() {
        return this.error_description.hashCode() + (this.error.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OAuth2Error(error=");
        sb2.append(this.error);
        sb2.append(", error_description=");
        return o.t(sb2, this.error_description, ')');
    }
}
