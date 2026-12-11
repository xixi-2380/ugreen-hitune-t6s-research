package io.mimi.sdk.core.api.group;

import com.squareup.moshi.h;
import io.mimi.sdk.core.model.group.MimiGroupMemberType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\nJ\t\u0010\u000b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/mimi/sdk/core/api/group/AddMimiUserGroupMemberRequestDto;", "", "id", "", "type", "Lio/mimi/sdk/core/model/group/MimiGroupMemberType;", "(Ljava/lang/String;Lio/mimi/sdk/core/model/group/MimiGroupMemberType;)V", "getId$libcore_release", "()Ljava/lang/String;", "component1", "component1$libcore_release", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AddMimiUserGroupMemberRequestDto {
    private final String id;
    private final MimiGroupMemberType type;

    public AddMimiUserGroupMemberRequestDto(@h(name = "id") String id2, @h(name = "type") MimiGroupMemberType type) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(type, "type");
        this.id = id2;
        this.type = type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final MimiGroupMemberType getType() {
        return this.type;
    }

    public static /* synthetic */ AddMimiUserGroupMemberRequestDto copy$default(AddMimiUserGroupMemberRequestDto addMimiUserGroupMemberRequestDto, String str, MimiGroupMemberType mimiGroupMemberType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = addMimiUserGroupMemberRequestDto.id;
        }
        if ((i3 & 2) != 0) {
            mimiGroupMemberType = addMimiUserGroupMemberRequestDto.type;
        }
        return addMimiUserGroupMemberRequestDto.copy(str, mimiGroupMemberType);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final AddMimiUserGroupMemberRequestDto copy(@h(name = "id") String id2, @h(name = "type") MimiGroupMemberType type) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(type, "type");
        return new AddMimiUserGroupMemberRequestDto(id2, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddMimiUserGroupMemberRequestDto)) {
            return false;
        }
        AddMimiUserGroupMemberRequestDto addMimiUserGroupMemberRequestDto = (AddMimiUserGroupMemberRequestDto) other;
        return kotlin.jvm.internal.h.b(this.id, addMimiUserGroupMemberRequestDto.id) && this.type == addMimiUserGroupMemberRequestDto.type;
    }

    public final String getId$libcore_release() {
        return this.id;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "AddMimiUserGroupMemberRequestDto(id=" + this.id + ", type=" + this.type + ')';
    }

    public /* synthetic */ AddMimiUserGroupMemberRequestDto(String str, MimiGroupMemberType mimiGroupMemberType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? MimiGroupMemberType.MIMI_USER : mimiGroupMemberType);
    }
}
