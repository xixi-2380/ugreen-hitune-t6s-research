package io.mimi.sdk.profile.repository;

import android.content.Context;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.j;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR5\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8V@VX\u0097\u008e\u0002¢\u0006\u0018\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u0011\u0010\b\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R5\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u00138V@VX\u0097\u008e\u0002¢\u0006\u0018\n\u0004\b\u0014\u0010\f\u0012\u0004\b\u0019\u0010\b\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/profile/repository/ProfilePreferencesStoreImpl;", "Lio/mimi/sdk/profile/repository/c;", "Landroid/content/Context;", j.al, "<init>", "(Landroid/content/Context;)V", "Lkotlin/m;", "clear", "()V", "", "<set-?>", "lastHiddenTestResultIssuesTimestamp$delegate", "Lio/mimi/sdk/core/util/c;", "getLastHiddenTestResultIssuesTimestamp", "()Ljava/lang/Long;", "setLastHiddenTestResultIssuesTimestamp", "(Ljava/lang/Long;)V", "getLastHiddenTestResultIssuesTimestamp$annotations", "lastHiddenTestResultIssuesTimestamp", "", "isMimiUserOnboarded$delegate", "isMimiUserOnboarded", "()Ljava/lang/Boolean;", "setMimiUserOnboarded", "(Ljava/lang/Boolean;)V", "isMimiUserOnboarded$annotations", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProfilePreferencesStoreImpl implements c {
    static final /* synthetic */ y[] $$delegatedProperties;

    /* JADX INFO: renamed from: isMimiUserOnboarded$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c isMimiUserOnboarded;

    /* JADX INFO: renamed from: lastHiddenTestResultIssuesTimestamp$delegate, reason: from kotlin metadata */
    private final io.mimi.sdk.core.util.c lastHiddenTestResultIssuesTimestamp;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ProfilePreferencesStoreImpl.class, "lastHiddenTestResultIssuesTimestamp", "getLastHiddenTestResultIssuesTimestamp()Ljava/lang/Long;", 0);
        l lVar = k.f33897a;
        $$delegatedProperties = new y[]{lVar.e(mutablePropertyReference1Impl), o.y(ProfilePreferencesStoreImpl.class, "isMimiUserOnboarded", "isMimiUserOnboarded()Ljava/lang/Boolean;", 0, lVar)};
    }

    public ProfilePreferencesStoreImpl(Context context) {
        h.g(context, "context");
        this.lastHiddenTestResultIssuesTimestamp = new io.mimi.sdk.core.util.c(context, (Boolean) null);
        this.isMimiUserOnboarded = new io.mimi.sdk.core.util.c(context, Boolean.FALSE);
    }

    @Override // io.mimi.sdk.profile.repository.c
    public void clear() {
        setLastHiddenTestResultIssuesTimestamp(null);
        setMimiUserOnboarded(null);
    }

    @Override // io.mimi.sdk.profile.repository.c
    public Long getLastHiddenTestResultIssuesTimestamp() {
        return (Long) this.lastHiddenTestResultIssuesTimestamp.a($$delegatedProperties[0]);
    }

    @Override // io.mimi.sdk.profile.repository.c
    public Boolean isMimiUserOnboarded() {
        return (Boolean) this.isMimiUserOnboarded.a($$delegatedProperties[1]);
    }

    @Override // io.mimi.sdk.profile.repository.c
    public void setLastHiddenTestResultIssuesTimestamp(Long l3) {
        this.lastHiddenTestResultIssuesTimestamp.b(l3, $$delegatedProperties[0]);
    }

    @Override // io.mimi.sdk.profile.repository.c
    public void setMimiUserOnboarded(Boolean bool) {
        this.isMimiUserOnboarded.b(bool, $$delegatedProperties[1]);
    }

    @io.mimi.sdk.core.util.b(name = "last_hidden_test_result_issues_timestamp")
    public static /* synthetic */ void getLastHiddenTestResultIssuesTimestamp$annotations() {
    }

    @io.mimi.sdk.core.util.b(name = "mimi_user_is_onboarded_state")
    public static /* synthetic */ void isMimiUserOnboarded$annotations() {
    }
}
