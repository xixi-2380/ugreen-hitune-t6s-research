package io.mimi.sdk.core.api.group;

import D0.c;
import com.squareup.moshi.h;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/group/MimiGroupDto;", "", "id", "", "members", "", "Lio/mimi/sdk/core/api/group/MimiGroupMemberDto;", "(Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getMembers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiGroupDto {
    private final String id;
    private final List<MimiGroupMemberDto> members;

    public MimiGroupDto(@h(name = "id") String id2, @h(name = "members") List<MimiGroupMemberDto> members) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(members, "members");
        this.id = id2;
        this.members = members;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiGroupDto copy$default(MimiGroupDto mimiGroupDto, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiGroupDto.id;
        }
        if ((i3 & 2) != 0) {
            list = mimiGroupDto.members;
        }
        return mimiGroupDto.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<MimiGroupMemberDto> component2() {
        return this.members;
    }

    public final MimiGroupDto copy(@h(name = "id") String id2, @h(name = "members") List<MimiGroupMemberDto> members) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(members, "members");
        return new MimiGroupDto(id2, members);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiGroupDto)) {
            return false;
        }
        MimiGroupDto mimiGroupDto = (MimiGroupDto) other;
        return kotlin.jvm.internal.h.b(this.id, mimiGroupDto.id) && kotlin.jvm.internal.h.b(this.members, mimiGroupDto.members);
    }

    public final String getId() {
        return this.id;
    }

    public final List<MimiGroupMemberDto> getMembers() {
        return this.members;
    }

    public int hashCode() {
        return this.members.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiGroupDto(id=");
        sb2.append(this.id);
        sb2.append(", members=");
        return c.o(sb2, this.members, ')');
    }
}
