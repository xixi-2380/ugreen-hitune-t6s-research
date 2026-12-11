package io.mimi.sdk.core.securestore;

import io.mimi.sdk.core.model.MimiUser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public interface a {
    void clear();

    Tokens getTokens();

    MimiUser getUserProfile();

    void setTokens(Tokens tokens);

    void setUserProfile(MimiUser mimiUser);
}
