package io.mimi.sdk.core.model.group;

import com.squareup.moshi.h;
import io.mimi.sdk.core.model.MimiUserKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0017J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J:\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lio/mimi/sdk/core/model/group/MimiGroupMember;", "", "anonymousId", "", "type", "Lio/mimi/sdk/core/model/group/MimiGroupMemberType;", "name", "yearOfBirth", "", "(Ljava/lang/String;Lio/mimi/sdk/core/model/group/MimiGroupMemberType;Ljava/lang/String;Ljava/lang/Integer;)V", "getAnonymousId$libcore_release", "()Ljava/lang/String;", "id", "getId", "getName", "getType$libcore_release", "()Lio/mimi/sdk/core/model/group/MimiGroupMemberType;", "getYearOfBirth", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component1$libcore_release", "component2", "component2$libcore_release", "component3", "component4", "copy", "(Ljava/lang/String;Lio/mimi/sdk/core/model/group/MimiGroupMemberType;Ljava/lang/String;Ljava/lang/Integer;)Lio/mimi/sdk/core/model/group/MimiGroupMember;", "equals", "", "other", "hashCode", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiGroupMember {
    private final String anonymousId;
    private final String id;
    private final String name;
    private final MimiGroupMemberType type;
    private final Integer yearOfBirth;

    public MimiGroupMember(@h(name = "id") String anonymousId, @h(name = "type") MimiGroupMemberType type, @h(name = "name") String str, @h(name = "yearOfBirth") Integer num) {
        kotlin.jvm.internal.h.g(anonymousId, "anonymousId");
        kotlin.jvm.internal.h.g(type, "type");
        this.anonymousId = anonymousId;
        this.type = type;
        this.name = str;
        this.yearOfBirth = num;
        this.id = MimiUserKt.anonymousIdToMimiUserId(anonymousId);
    }

    public static /* synthetic */ MimiGroupMember copy$default(MimiGroupMember mimiGroupMember, String str, MimiGroupMemberType mimiGroupMemberType, String str2, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiGroupMember.anonymousId;
        }
        if ((i3 & 2) != 0) {
            mimiGroupMemberType = mimiGroupMember.type;
        }
        if ((i3 & 4) != 0) {
            str2 = mimiGroupMember.name;
        }
        if ((i3 & 8) != 0) {
            num = mimiGroupMember.yearOfBirth;
        }
        return mimiGroupMember.copy(str, mimiGroupMemberType, str2, num);
    }

    /* JADX INFO: renamed from: component1$libcore_release, reason: from getter */
    public final String getAnonymousId() {
        return this.anonymousId;
    }

    /* JADX INFO: renamed from: component2$libcore_release, reason: from getter */
    public final MimiGroupMemberType getType() {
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

    public final MimiGroupMember copy(@h(name = "id") String anonymousId, @h(name = "type") MimiGroupMemberType type, @h(name = "name") String name, @h(name = "yearOfBirth") Integer yearOfBirth) {
        kotlin.jvm.internal.h.g(anonymousId, "anonymousId");
        kotlin.jvm.internal.h.g(type, "type");
        return new MimiGroupMember(anonymousId, type, name, yearOfBirth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiGroupMember)) {
            return false;
        }
        MimiGroupMember mimiGroupMember = (MimiGroupMember) other;
        return kotlin.jvm.internal.h.b(this.anonymousId, mimiGroupMember.anonymousId) && this.type == mimiGroupMember.type && kotlin.jvm.internal.h.b(this.name, mimiGroupMember.name) && kotlin.jvm.internal.h.b(this.yearOfBirth, mimiGroupMember.yearOfBirth);
    }

    public final String getAnonymousId$libcore_release() {
        return this.anonymousId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final MimiGroupMemberType getType$libcore_release() {
        return this.type;
    }

    public final Integer getYearOfBirth() {
        return this.yearOfBirth;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + (this.anonymousId.hashCode() * 31)) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.yearOfBirth;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "MimiGroupMember(anonymousId=" + this.anonymousId + ", type=" + this.type + ", name=" + this.name + ", yearOfBirth=" + this.yearOfBirth + ')';
    }
}
