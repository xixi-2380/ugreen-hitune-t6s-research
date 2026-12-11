package com.ugreen.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013¨\u0006'"}, d2 = {"Lcom/ugreen/data/BatchResources;", "", "id", "", "title", "", "contentVersionId", "status", "resources", "Ljava/util/ArrayList;", "Lcom/ugreen/data/BatchResInfo;", "Lkotlin/collections/ArrayList;", "contentType", "serialNo", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/util/ArrayList;ILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getContentVersionId", "getStatus", "getResources", "()Ljava/util/ArrayList;", "getContentType", "getSerialNo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BatchResources {
    private final int contentType;
    private final int contentVersionId;
    private final int id;
    private final ArrayList<BatchResInfo> resources;
    private final String serialNo;
    private final String status;
    private final String title;

    public BatchResources(int i3, String title, int i10, String status, ArrayList<BatchResInfo> resources, int i11, String serialNo) {
        h.g(title, "title");
        h.g(status, "status");
        h.g(resources, "resources");
        h.g(serialNo, "serialNo");
        this.id = i3;
        this.title = title;
        this.contentVersionId = i10;
        this.status = status;
        this.resources = resources;
        this.contentType = i11;
        this.serialNo = serialNo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatchResources copy$default(BatchResources batchResources, int i3, String str, int i10, String str2, ArrayList arrayList, int i11, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i3 = batchResources.id;
        }
        if ((i12 & 2) != 0) {
            str = batchResources.title;
        }
        if ((i12 & 4) != 0) {
            i10 = batchResources.contentVersionId;
        }
        if ((i12 & 8) != 0) {
            str2 = batchResources.status;
        }
        if ((i12 & 16) != 0) {
            arrayList = batchResources.resources;
        }
        if ((i12 & 32) != 0) {
            i11 = batchResources.contentType;
        }
        if ((i12 & 64) != 0) {
            str3 = batchResources.serialNo;
        }
        int i13 = i11;
        String str4 = str3;
        ArrayList arrayList2 = arrayList;
        int i14 = i10;
        return batchResources.copy(i3, str, i14, str2, arrayList2, i13, str4);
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

    public final ArrayList<BatchResInfo> component5() {
        return this.resources;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSerialNo() {
        return this.serialNo;
    }

    public final BatchResources copy(int id2, String title, int contentVersionId, String status, ArrayList<BatchResInfo> resources, int contentType, String serialNo) {
        h.g(title, "title");
        h.g(status, "status");
        h.g(resources, "resources");
        h.g(serialNo, "serialNo");
        return new BatchResources(id2, title, contentVersionId, status, resources, contentType, serialNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatchResources)) {
            return false;
        }
        BatchResources batchResources = (BatchResources) other;
        return this.id == batchResources.id && h.b(this.title, batchResources.title) && this.contentVersionId == batchResources.contentVersionId && h.b(this.status, batchResources.status) && h.b(this.resources, batchResources.resources) && this.contentType == batchResources.contentType && h.b(this.serialNo, batchResources.serialNo);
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

    public final ArrayList<BatchResInfo> getResources() {
        return this.resources;
    }

    public final String getSerialNo() {
        return this.serialNo;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.serialNo.hashCode() + o.c(this.contentType, (this.resources.hashCode() + o.d(o.c(this.contentVersionId, o.d(Integer.hashCode(this.id) * 31, 31, this.title), 31), 31, this.status)) * 31, 31);
    }

    public String toString() {
        int i3 = this.id;
        String str = this.title;
        int i10 = this.contentVersionId;
        String str2 = this.status;
        ArrayList<BatchResInfo> arrayList = this.resources;
        int i11 = this.contentType;
        String str3 = this.serialNo;
        StringBuilder sbN = d.n("BatchResources(id=", i3, ", title=", str, ", contentVersionId=");
        o.z(i10, ", status=", str2, ", resources=", sbN);
        sbN.append(arrayList);
        sbN.append(", contentType=");
        sbN.append(i11);
        sbN.append(", serialNo=");
        return d1.p(str3, ")", sbN);
    }
}
