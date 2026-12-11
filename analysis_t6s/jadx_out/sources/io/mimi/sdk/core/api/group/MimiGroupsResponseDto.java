package io.mimi.sdk.core.api.group;

import D0.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lio/mimi/sdk/core/api/group/MimiGroupsResponseDto;", "", "groups", "", "Lio/mimi/sdk/core/api/group/MimiGroupDto;", "(Ljava/util/List;)V", "getGroups", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiGroupsResponseDto {
    private final List<MimiGroupDto> groups;

    public MimiGroupsResponseDto(List<MimiGroupDto> groups) {
        h.g(groups, "groups");
        this.groups = groups;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiGroupsResponseDto copy$default(MimiGroupsResponseDto mimiGroupsResponseDto, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = mimiGroupsResponseDto.groups;
        }
        return mimiGroupsResponseDto.copy(list);
    }

    public final List<MimiGroupDto> component1() {
        return this.groups;
    }

    public final MimiGroupsResponseDto copy(List<MimiGroupDto> groups) {
        h.g(groups, "groups");
        return new MimiGroupsResponseDto(groups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MimiGroupsResponseDto) && h.b(this.groups, ((MimiGroupsResponseDto) other).groups);
    }

    public final List<MimiGroupDto> getGroups() {
        return this.groups;
    }

    public int hashCode() {
        return this.groups.hashCode();
    }

    public String toString() {
        return c.o(new StringBuilder("MimiGroupsResponseDto(groups="), this.groups, ')');
    }
}
