package io.mimi.sdk.core.model.group;

import D0.c;
import androidx.compose.foundation.text.o;
import com.squareup.moshi.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/core/model/group/MimiGroup;", "", "id", "", "members", "", "Lio/mimi/sdk/core/model/group/MimiGroupMember;", "inactiveMembers", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "activeMembers", "getActiveMembers", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "getInactiveMembers", "getMembers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiGroup {
    private final String id;
    private final List<MimiGroupMember> inactiveMembers;
    private final List<MimiGroupMember> members;

    public MimiGroup(@h(name = "id") String id2, @h(name = "members") List<MimiGroupMember> members, @h(name = "inactiveMembers") List<MimiGroupMember> inactiveMembers) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(members, "members");
        kotlin.jvm.internal.h.g(inactiveMembers, "inactiveMembers");
        this.id = id2;
        this.members = members;
        this.inactiveMembers = inactiveMembers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MimiGroup copy$default(MimiGroup mimiGroup, String str, List list, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiGroup.id;
        }
        if ((i3 & 2) != 0) {
            list = mimiGroup.members;
        }
        if ((i3 & 4) != 0) {
            list2 = mimiGroup.inactiveMembers;
        }
        return mimiGroup.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<MimiGroupMember> component2() {
        return this.members;
    }

    public final List<MimiGroupMember> component3() {
        return this.inactiveMembers;
    }

    public final MimiGroup copy(@h(name = "id") String id2, @h(name = "members") List<MimiGroupMember> members, @h(name = "inactiveMembers") List<MimiGroupMember> inactiveMembers) {
        kotlin.jvm.internal.h.g(id2, "id");
        kotlin.jvm.internal.h.g(members, "members");
        kotlin.jvm.internal.h.g(inactiveMembers, "inactiveMembers");
        return new MimiGroup(id2, members, inactiveMembers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiGroup)) {
            return false;
        }
        MimiGroup mimiGroup = (MimiGroup) other;
        return kotlin.jvm.internal.h.b(this.id, mimiGroup.id) && kotlin.jvm.internal.h.b(this.members, mimiGroup.members) && kotlin.jvm.internal.h.b(this.inactiveMembers, mimiGroup.inactiveMembers);
    }

    public final List<MimiGroupMember> getActiveMembers() {
        List<MimiGroupMember> list = this.members;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.inactiveMembers.contains((MimiGroupMember) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getId() {
        return this.id;
    }

    public final List<MimiGroupMember> getInactiveMembers() {
        return this.inactiveMembers;
    }

    public final List<MimiGroupMember> getMembers() {
        return this.members;
    }

    public int hashCode() {
        return this.inactiveMembers.hashCode() + o.e(this.members, this.id.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MimiGroup(id=");
        sb2.append(this.id);
        sb2.append(", members=");
        sb2.append(this.members);
        sb2.append(", inactiveMembers=");
        return c.o(sb2, this.inactiveMembers, ')');
    }

    public MimiGroup(String str, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i3 & 4) != 0 ? EmptyList.INSTANCE : list2);
    }
}
