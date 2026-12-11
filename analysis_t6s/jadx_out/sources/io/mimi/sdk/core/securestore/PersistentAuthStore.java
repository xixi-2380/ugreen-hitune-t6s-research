package io.mimi.sdk.core.securestore;

import androidx.compose.foundation.text.o;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR5\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8V@VX\u0097\u008e\u0002¢\u0006\u0018\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R5\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u00138V@VX\u0097\u008e\u0002¢\u0006\u0018\n\u0004\b\u0014\u0010\f\u0012\u0004\b\u0019\u0010\b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, d2 = {"Lio/mimi/sdk/core/securestore/PersistentAuthStore;", "Lio/mimi/sdk/core/securestore/a;", "Lio/mimi/sdk/core/securestore/c;", "store", "<init>", "(Lio/mimi/sdk/core/securestore/c;)V", "Lkotlin/m;", "clear", "()V", "Lio/mimi/sdk/core/securestore/Tokens;", "<set-?>", "tokens$delegate", "Lio/mimi/sdk/core/util/c;", "getTokens", "()Lio/mimi/sdk/core/securestore/Tokens;", "setTokens", "(Lio/mimi/sdk/core/securestore/Tokens;)V", "getTokens$annotations", "tokens", "Lio/mimi/sdk/core/model/MimiUser;", "userProfile$delegate", "getUserProfile", "()Lio/mimi/sdk/core/model/MimiUser;", "setUserProfile", "(Lio/mimi/sdk/core/model/MimiUser;)V", "getUserProfile$annotations", "userProfile", "Companion", "io/mimi/sdk/core/securestore/d", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentAuthStore implements a {
    static final /* synthetic */ y[] $$delegatedProperties;
    public static final d Companion;
    public static final String KEY_PROFILE = "PROFILE";
    public static final String KEY_TOKENS = "TOKENS";

    /* JADX INFO: renamed from: tokens$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c tokens;

    /* JADX INFO: renamed from: userProfile$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c userProfile;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PersistentAuthStore.class, "tokens", "getTokens()Lio/mimi/sdk/core/securestore/Tokens;", 0);
        l lVar = k.f33897a;
        $$delegatedProperties = new y[]{lVar.e(mutablePropertyReference1Impl), o.y(PersistentAuthStore.class, "userProfile", "getUserProfile()Lio/mimi/sdk/core/model/MimiUser;", 0, lVar)};
        Companion = new d();
    }

    public PersistentAuthStore(c store) {
        h.g(store, "store");
        this.tokens = new io.mimi.sdk.core.util.c(store);
        this.userProfile = new io.mimi.sdk.core.util.c(store);
    }

    @Override // io.mimi.sdk.core.securestore.a
    public void clear() {
        setTokens(null);
        setUserProfile(null);
    }

    @Override // io.mimi.sdk.core.securestore.a
    public Tokens getTokens() {
        return (Tokens) this.tokens.a($$delegatedProperties[0]);
    }

    @Override // io.mimi.sdk.core.securestore.a
    public MimiUser getUserProfile() {
        return (MimiUser) this.userProfile.a($$delegatedProperties[1]);
    }

    @Override // io.mimi.sdk.core.securestore.a
    public void setTokens(Tokens tokens) {
        this.tokens.b(tokens, $$delegatedProperties[0]);
    }

    @Override // io.mimi.sdk.core.securestore.a
    public void setUserProfile(MimiUser mimiUser) {
        this.userProfile.b(mimiUser, $$delegatedProperties[1]);
    }

    @io.mimi.sdk.core.util.b(name = KEY_TOKENS)
    public static /* synthetic */ void getTokens$annotations() {
    }

    @io.mimi.sdk.core.util.b(name = KEY_PROFILE)
    public static /* synthetic */ void getUserProfile$annotations() {
    }
}
