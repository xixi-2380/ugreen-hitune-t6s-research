package io.mimi.sdk.core.api.group;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/api/group/MimiGroupMemberTypeDto;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "MIMI_USER", "ALIAS_USER", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum MimiGroupMemberTypeDto {
    MIMI_USER("mimi_user"),
    ALIAS_USER("alias_user");

    private final String type;

    MimiGroupMemberTypeDto(String str) {
        this.type = str;
    }
}
