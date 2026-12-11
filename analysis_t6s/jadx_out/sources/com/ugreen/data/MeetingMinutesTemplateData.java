package com.ugreen.data;

import com.facebook.hermes.intl.Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016Jh\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\bHÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0016¨\u0006*"}, d2 = {"Lcom/ugreen/data/MeetingMinutesTemplateData;", "", "id", "", "title", "", "content", "type", "", Constants.SORT, "keywords", "", "categoryId", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTitle", "()Ljava/lang/String;", "getContent", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSort", "getKeywords", "()Ljava/util/List;", "getCategoryId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;)Lcom/ugreen/data/MeetingMinutesTemplateData;", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MeetingMinutesTemplateData {

    @SerializedName("categoryId")
    private final Integer categoryId;

    @SerializedName("content")
    private final String content;

    @SerializedName("id")
    private final Long id;

    @SerializedName("keywords")
    private final List<String> keywords;

    @SerializedName(Constants.SORT)
    private final Integer sort;

    @SerializedName("title")
    private final String title;

    @SerializedName("type")
    private final Integer type;

    public MeetingMinutesTemplateData(Long l3, String str, String str2, Integer num, Integer num2, List<String> list, Integer num3) {
        this.id = l3;
        this.title = str;
        this.content = str2;
        this.type = num;
        this.sort = num2;
        this.keywords = list;
        this.categoryId = num3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MeetingMinutesTemplateData copy$default(MeetingMinutesTemplateData meetingMinutesTemplateData, Long l3, String str, String str2, Integer num, Integer num2, List list, Integer num3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            l3 = meetingMinutesTemplateData.id;
        }
        if ((i3 & 2) != 0) {
            str = meetingMinutesTemplateData.title;
        }
        if ((i3 & 4) != 0) {
            str2 = meetingMinutesTemplateData.content;
        }
        if ((i3 & 8) != 0) {
            num = meetingMinutesTemplateData.type;
        }
        if ((i3 & 16) != 0) {
            num2 = meetingMinutesTemplateData.sort;
        }
        if ((i3 & 32) != 0) {
            list = meetingMinutesTemplateData.keywords;
        }
        if ((i3 & 64) != 0) {
            num3 = meetingMinutesTemplateData.categoryId;
        }
        List list2 = list;
        Integer num4 = num3;
        Integer num5 = num2;
        String str3 = str2;
        return meetingMinutesTemplateData.copy(l3, str, str3, num, num5, list2, num4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSort() {
        return this.sort;
    }

    public final List<String> component6() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getCategoryId() {
        return this.categoryId;
    }

    public final MeetingMinutesTemplateData copy(Long id2, String title, String content, Integer type, Integer sort, List<String> keywords, Integer categoryId) {
        return new MeetingMinutesTemplateData(id2, title, content, type, sort, keywords, categoryId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeetingMinutesTemplateData)) {
            return false;
        }
        MeetingMinutesTemplateData meetingMinutesTemplateData = (MeetingMinutesTemplateData) other;
        return h.b(this.id, meetingMinutesTemplateData.id) && h.b(this.title, meetingMinutesTemplateData.title) && h.b(this.content, meetingMinutesTemplateData.content) && h.b(this.type, meetingMinutesTemplateData.type) && h.b(this.sort, meetingMinutesTemplateData.sort) && h.b(this.keywords, meetingMinutesTemplateData.keywords) && h.b(this.categoryId, meetingMinutesTemplateData.categoryId);
    }

    public final Integer getCategoryId() {
        return this.categoryId;
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getId() {
        return this.id;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final Integer getSort() {
        return this.sort;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public int hashCode() {
        Long l3 = this.id;
        int iHashCode = (l3 == null ? 0 : l3.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.sort;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.keywords;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.categoryId;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "MeetingMinutesTemplateData(id=" + this.id + ", title=" + this.title + ", content=" + this.content + ", type=" + this.type + ", sort=" + this.sort + ", keywords=" + this.keywords + ", categoryId=" + this.categoryId + ")";
    }
}
