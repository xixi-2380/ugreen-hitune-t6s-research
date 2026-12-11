package io.mimi.sdk.core.model.auth;

import D0.c;
import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b\u0014JE\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/mimi/sdk/core/model/auth/AuthData;", "", "id", "", "grants", "", "scopes", "Lio/mimi/sdk/core/model/auth/AuthScope;", "redirectUris", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getGrants", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "getRedirectUris$libcore_release", "getScopes", "component1", "component2", "component3", "component4", "component4$libcore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AuthData {
    private final List<String> grants;
    private final String id;
    private final List<String> redirectUris;
    private final List<AuthScope> scopes;

    /* JADX WARN: Multi-variable type inference failed */
    public AuthData(@h(name = "id") String id2, @h(name = "grants") List<String> grants, @h(name = "scopes") List<? extends AuthScope> scopes, @h(name = "redirect_uris") List<String> redirectUris) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(grants, "grants");
        kotlin.jvm.internal.h.g(scopes, "scopes");
        kotlin.jvm.internal.h.g(redirectUris, "redirectUris");
        this.id = id2;
        this.grants = grants;
        this.scopes = scopes;
        this.redirectUris = redirectUris;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthData copy$default(AuthData authData, String str, List list, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = authData.id;
        }
        if ((i3 & 2) != 0) {
            list = authData.grants;
        }
        if ((i3 & 4) != 0) {
            list2 = authData.scopes;
        }
        if ((i3 & 8) != 0) {
            list3 = authData.redirectUris;
        }
        return authData.copy(str, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<String> component2() {
        return this.grants;
    }

    public final List<AuthScope> component3() {
        return this.scopes;
    }

    public final List<String> component4$libcore_release() {
        return this.redirectUris;
    }

    public final AuthData copy(@h(name = "id") String id2, @h(name = "grants") List<String> grants, @h(name = "scopes") List<? extends AuthScope> scopes, @h(name = "redirect_uris") List<String> redirectUris) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(grants, "grants");
        kotlin.jvm.internal.h.g(scopes, "scopes");
        kotlin.jvm.internal.h.g(redirectUris, "redirectUris");
        return new AuthData(id2, grants, scopes, redirectUris);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthData)) {
            return false;
        }
        AuthData authData = (AuthData) other;
        return kotlin.jvm.internal.h.b(this.id, authData.id) && kotlin.jvm.internal.h.b(this.grants, authData.grants) && kotlin.jvm.internal.h.b(this.scopes, authData.scopes) && kotlin.jvm.internal.h.b(this.redirectUris, authData.redirectUris);
    }

    public final List<String> getGrants() {
        return this.grants;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getRedirectUris$libcore_release() {
        return this.redirectUris;
    }

    public final List<AuthScope> getScopes() {
        return this.scopes;
    }

    public int hashCode() {
        return this.redirectUris.hashCode() + o.e(this.scopes, o.e(this.grants, this.id.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AuthData(id=");
        sb2.append(this.id);
        sb2.append(", grants=");
        sb2.append(this.grants);
        sb2.append(", scopes=");
        sb2.append(this.scopes);
        sb2.append(", redirectUris=");
        return c.o(sb2, this.redirectUris, ')');
    }

    public AuthData(String str, List list, List list2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? EmptyList.INSTANCE : list, (i3 & 4) != 0 ? EmptyList.INSTANCE : list2, (i3 & 8) != 0 ? EmptyList.INSTANCE : list3);
    }
}
