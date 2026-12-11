package com.ugreen.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/ugreen/data/MeetingMinutesTemplateGroupData;", "", "name", "", "type", "", "templates", "", "Lcom/ugreen/data/MeetingMinutesTemplateData;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTemplates", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/ugreen/data/MeetingMinutesTemplateGroupData;", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MeetingMinutesTemplateGroupData {

    @SerializedName("name")
    private final String name;

    @SerializedName("templates")
    private final List<MeetingMinutesTemplateData> templates;

    @SerializedName("type")
    private final Integer type;

    public MeetingMinutesTemplateGroupData(String str, Integer num, List<MeetingMinutesTemplateData> list) {
        this.name = str;
        this.type = num;
        this.templates = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MeetingMinutesTemplateGroupData copy$default(MeetingMinutesTemplateGroupData meetingMinutesTemplateGroupData, String str, Integer num, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = meetingMinutesTemplateGroupData.name;
        }
        if ((i3 & 2) != 0) {
            num = meetingMinutesTemplateGroupData.type;
        }
        if ((i3 & 4) != 0) {
            list = meetingMinutesTemplateGroupData.templates;
        }
        return meetingMinutesTemplateGroupData.copy(str, num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    public final List<MeetingMinutesTemplateData> component3() {
        return this.templates;
    }

    public final MeetingMinutesTemplateGroupData copy(String name, Integer type, List<MeetingMinutesTemplateData> templates) {
        return new MeetingMinutesTemplateGroupData(name, type, templates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeetingMinutesTemplateGroupData)) {
            return false;
        }
        MeetingMinutesTemplateGroupData meetingMinutesTemplateGroupData = (MeetingMinutesTemplateGroupData) other;
        return h.b(this.name, meetingMinutesTemplateGroupData.name) && h.b(this.type, meetingMinutesTemplateGroupData.type) && h.b(this.templates, meetingMinutesTemplateGroupData.templates);
    }

    public final String getName() {
        return this.name;
    }

    public final List<MeetingMinutesTemplateData> getTemplates() {
        return this.templates;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<MeetingMinutesTemplateData> list = this.templates;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MeetingMinutesTemplateGroupData(name=" + this.name + ", type=" + this.type + ", templates=" + this.templates + ")";
    }
}
