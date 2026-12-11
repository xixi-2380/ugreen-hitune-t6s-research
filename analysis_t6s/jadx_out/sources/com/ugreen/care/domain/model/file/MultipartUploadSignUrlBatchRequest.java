package com.ugreen.care.domain.model.file;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/ugreen/care/domain/model/file/MultipartUploadSignUrlBatchRequest;", "", "", RequestParameters.UPLOAD_ID, "", "", "partNumberList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/ugreen/care/domain/model/file/MultipartUploadSignUrlBatchRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUploadId", "Ljava/util/List;", "getPartNumberList", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MultipartUploadSignUrlBatchRequest {
    private final List<Integer> partNumberList;
    private final String uploadId;

    public MultipartUploadSignUrlBatchRequest(String uploadId, List<Integer> partNumberList) {
        h.g(uploadId, "uploadId");
        h.g(partNumberList, "partNumberList");
        this.uploadId = uploadId;
        this.partNumberList = partNumberList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultipartUploadSignUrlBatchRequest copy$default(MultipartUploadSignUrlBatchRequest multipartUploadSignUrlBatchRequest, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = multipartUploadSignUrlBatchRequest.uploadId;
        }
        if ((i3 & 2) != 0) {
            list = multipartUploadSignUrlBatchRequest.partNumberList;
        }
        return multipartUploadSignUrlBatchRequest.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUploadId() {
        return this.uploadId;
    }

    public final List<Integer> component2() {
        return this.partNumberList;
    }

    public final MultipartUploadSignUrlBatchRequest copy(String uploadId, List<Integer> partNumberList) {
        h.g(uploadId, "uploadId");
        h.g(partNumberList, "partNumberList");
        return new MultipartUploadSignUrlBatchRequest(uploadId, partNumberList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultipartUploadSignUrlBatchRequest)) {
            return false;
        }
        MultipartUploadSignUrlBatchRequest multipartUploadSignUrlBatchRequest = (MultipartUploadSignUrlBatchRequest) other;
        return h.b(this.uploadId, multipartUploadSignUrlBatchRequest.uploadId) && h.b(this.partNumberList, multipartUploadSignUrlBatchRequest.partNumberList);
    }

    public final List<Integer> getPartNumberList() {
        return this.partNumberList;
    }

    public final String getUploadId() {
        return this.uploadId;
    }

    public int hashCode() {
        return this.partNumberList.hashCode() + (this.uploadId.hashCode() * 31);
    }

    public String toString() {
        return "MultipartUploadSignUrlBatchRequest(uploadId=" + this.uploadId + ", partNumberList=" + this.partNumberList + ")";
    }
}
