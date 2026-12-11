package com.ugreen.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ugreen/data/TextSummaryInfo;", "", "summary", "", "highlights", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSummary", "()Ljava/lang/String;", "getHighlights", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TextSummaryInfo {
    private final List<String> highlights;
    private final String summary;

    /* JADX WARN: Multi-variable type inference failed */
    public TextSummaryInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextSummaryInfo copy$default(TextSummaryInfo textSummaryInfo, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = textSummaryInfo.summary;
        }
        if ((i3 & 2) != 0) {
            list = textSummaryInfo.highlights;
        }
        return textSummaryInfo.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    public final List<String> component2() {
        return this.highlights;
    }

    public final TextSummaryInfo copy(String summary, List<String> highlights) {
        return new TextSummaryInfo(summary, highlights);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextSummaryInfo)) {
            return false;
        }
        TextSummaryInfo textSummaryInfo = (TextSummaryInfo) other;
        return h.b(this.summary, textSummaryInfo.summary) && h.b(this.highlights, textSummaryInfo.highlights);
    }

    public final List<String> getHighlights() {
        return this.highlights;
    }

    public final String getSummary() {
        return this.summary;
    }

    public int hashCode() {
        String str = this.summary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.highlights;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TextSummaryInfo(summary=" + this.summary + ", highlights=" + this.highlights + ")";
    }

    public TextSummaryInfo(String str, List<String> list) {
        this.summary = str;
        this.highlights = list;
    }

    public /* synthetic */ TextSummaryInfo(String str, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : list);
    }
}
