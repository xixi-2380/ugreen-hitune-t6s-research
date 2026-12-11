package io.mimi.sdk.core.securestore;

import io.mimi.sdk.core.model.auth.AuthToken;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static Tokens a(AuthToken authToken) {
        h.g(authToken, "authToken");
        return new Tokens(authToken.getAccessToken$libcore_release(), authToken.getAccessTokenExpiresAt$libcore_release(), authToken.getRefreshToken$libcore_release(), authToken.getRefreshTokenExpiresAt$libcore_release());
    }
}
