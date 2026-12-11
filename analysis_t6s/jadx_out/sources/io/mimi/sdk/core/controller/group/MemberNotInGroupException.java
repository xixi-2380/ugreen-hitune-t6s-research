package io.mimi.sdk.core.controller.group;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lio/mimi/sdk/core/controller/group/MemberNotInGroupException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "groupId", "", "memberId", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getMemberId", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MemberNotInGroupException extends Exception {
    private final String groupId;
    private final String memberId;

    public MemberNotInGroupException(String groupId, String memberId) {
        h.g(groupId, "groupId");
        h.g(memberId, "memberId");
        this.groupId = groupId;
        this.memberId = memberId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getMemberId() {
        return this.memberId;
    }
}
