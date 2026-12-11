package com.ugreen.data;

import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006$"}, d2 = {"Lcom/ugreen/data/Resources;", "", "id", "", "title", "", "contentVersionId", "status", "resources", "Ljava/util/ArrayList;", "Lcom/ugreen/data/ResInfo;", "Lkotlin/collections/ArrayList;", "contentType", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/util/ArrayList;I)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getContentVersionId", "getStatus", "getResources", "()Ljava/util/ArrayList;", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Resources {
    private final int contentType;
    private final int contentVersionId;
    private final int id;
    private final ArrayList<ResInfo> resources;
    private final String status;
    private final String title;

    public Resources(int i3, String title, int i10, String status, ArrayList<ResInfo> resources, int i11) {
        h.g(title, "title");
        h.g(status, "status");
        h.g(resources, "resources");
        this.id = i3;
        this.title = title;
        this.contentVersionId = i10;
        this.status = status;
        this.resources = resources;
        this.contentType = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Resources copy$default(Resources resources, int i3, String str, int i10, String str2, ArrayList arrayList, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i3 = resources.id;
        }
        if ((i12 & 2) != 0) {
            str = resources.title;
        }
        if ((i12 & 4) != 0) {
            i10 = resources.contentVersionId;
        }
        if ((i12 & 8) != 0) {
            str2 = resources.status;
        }
        if ((i12 & 16) != 0) {
            arrayList = resources.resources;
        }
        if ((i12 & 32) != 0) {
            i11 = resources.contentType;
        }
        ArrayList arrayList2 = arrayList;
        int i13 = i11;
        return resources.copy(i3, str, i10, str2, arrayList2, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getContentVersionId() {
        return this.contentVersionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final ArrayList<ResInfo> component5() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getContentType() {
        return this.contentType;
    }

    public final Resources copy(int id2, String title, int contentVersionId, String status, ArrayList<ResInfo> resources, int contentType) {
        h.g(title, "title");
        h.g(status, "status");
        h.g(resources, "resources");
        return new Resources(id2, title, contentVersionId, status, resources, contentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resources)) {
            return false;
        }
        Resources resources = (Resources) other;
        return this.id == resources.id && h.b(this.title, resources.title) && this.contentVersionId == resources.contentVersionId && h.b(this.status, resources.status) && h.b(this.resources, resources.resources) && this.contentType == resources.contentType;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final int getContentVersionId() {
        return this.contentVersionId;
    }

    public final int getId() {
        return this.id;
    }

    public final ArrayList<ResInfo> getResources() {
        return this.resources;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.contentType) + ((this.resources.hashCode() + o.d(o.c(this.contentVersionId, o.d(Integer.hashCode(this.id) * 31, 31, this.title), 31), 31, this.status)) * 31);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.title;
        int i10 = this.contentVersionId;
        String str2 = this.status;
        ArrayList<ResInfo> arrayList = this.resources;
        int i11 = this.contentType;
        StringBuilder sbN = d.n("Resources(id=", i3, ", title=", str, ", contentVersionId=");
        o.z(i10, ", status=", str2, ", resources=", sbN);
        sbN.append(arrayList);
        sbN.append(", contentType=");
        sbN.append(i11);
        sbN.append(")");
        return sbN.toString();
    }
}
