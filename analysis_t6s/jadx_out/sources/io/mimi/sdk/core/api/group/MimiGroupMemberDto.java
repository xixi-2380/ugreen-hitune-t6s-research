package io.mimi.sdk.core.api.group;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000e\u0010\u0013\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0014J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0010J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lio/mimi/sdk/core/api/group/MimiGroupMemberDto;", "", "id", "", "type", "Lio/mimi/sdk/core/api/group/MimiGroupMemberTypeDto;", "name", "yearOfBirth", "", "(Ljava/lang/String;Lio/mimi/sdk/core/api/group/MimiGroupMemberTypeDto;Ljava/lang/String;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/String;", "getName", "getType$libcore_release", "()Lio/mimi/sdk/core/api/group/MimiGroupMemberTypeDto;", "getYearOfBirth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component2$libcore_release", "component3", "component4", "copy", "(Ljava/lang/String;Lio/mimi/sdk/core/api/group/MimiGroupMemberTypeDto;Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/api/group/MimiGroupMemberDto;", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiGroupMemberDto {
    private final String id;
    private final String name;
    private final MimiGroupMemberTypeDto type;
    private final Integer yearOfBirth;

    public MimiGroupMemberDto(String id2, MimiGroupMemberTypeDto type, String str, Integer num) {
        h.g(id2, "id");
        h.g(type, "type");
        this.id = id2;
        this.type = type;
        this.name = str;
        this.yearOfBirth = num;
    }

    public static /* synthetic */ MimiGroupMemberDto copy$default(MimiGroupMemberDto mimiGroupMemberDto, String str, MimiGroupMemberTypeDto mimiGroupMemberTypeDto, String str2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiGroupMemberDto.id;
        }
        if ((i3 & 2) != 0) {
            mimiGroupMemberTypeDto = mimiGroupMemberDto.type;
        }
        if ((i3 & 4) != 0) {
            str2 = mimiGroupMemberDto.name;
        }
        if ((i3 & 8) != 0) {
            num = mimiGroupMemberDto.yearOfBirth;
        }
        return mimiGroupMemberDto.copy(str, mimiGroupMemberTypeDto, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final MimiGroupMemberTypeDto getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    public final MimiGroupMemberDto copy(String id2, MimiGroupMemberTypeDto type, String name, Integer yearOfBirth) {
        h.g(id2, "id");
        h.g(type, "type");
        return new MimiGroupMemberDto(id2, type, name, yearOfBirth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiGroupMemberDto)) {
            return false;
        }
        MimiGroupMemberDto mimiGroupMemberDto = (MimiGroupMemberDto) other;
        return h.b(this.id, mimiGroupMemberDto.id) && this.type == mimiGroupMemberDto.type && h.b(this.name, mimiGroupMemberDto.name) && h.b(this.yearOfBirth, mimiGroupMemberDto.yearOfBirth);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final MimiGroupMemberTypeDto getType$libcore_release() {
        return this.type;
    }

    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + (this.id.hashCode() * 31)) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.yearOfBirth;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "MimiGroupMemberDto(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", yearOfBirth=" + this.yearOfBirth + ')';
    }
}
