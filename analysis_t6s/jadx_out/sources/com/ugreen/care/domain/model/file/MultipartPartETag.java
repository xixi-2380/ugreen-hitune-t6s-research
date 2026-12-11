package com.ugreen.care.domain.model.file;

import androidx.media3.common.d;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/ugreen/care/domain/model/file/MultipartPartETag;", "", "", RequestParameters.PART_NUMBER, "", "eTag", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/ugreen/care/domain/model/file/MultipartPartETag;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getPartNumber", "Ljava/lang/String;", "getETag", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MultipartPartETag {
    private final String eTag;
    private final int partNumber;

    public MultipartPartETag(int i3, String eTag) {
        h.g(eTag, "eTag");
        this.partNumber = i3;
        this.eTag = eTag;
    }

    public static /* synthetic */ MultipartPartETag copy$default(MultipartPartETag multipartPartETag, int i3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i3 = multipartPartETag.partNumber;
        }
        if ((i10 & 2) != 0) {
            str = multipartPartETag.eTag;
        }
        return multipartPartETag.copy(i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    public final MultipartPartETag copy(int partNumber, String eTag) {
        h.g(eTag, "eTag");
        return new MultipartPartETag(partNumber, eTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultipartPartETag)) {
            return false;
        }
        MultipartPartETag multipartPartETag = (MultipartPartETag) other;
        return this.partNumber == multipartPartETag.partNumber && h.b(this.eTag, multipartPartETag.eTag);
    }

    public final String getETag() {
        return this.eTag;
    }

    public final int getPartNumber() {
        return this.partNumber;
    }

    public int hashCode() {
        return this.eTag.hashCode() + (Integer.hashCode(this.partNumber) * 31);
    }

    public String toString() {
        return d.g("MultipartPartETag(partNumber=", this.partNumber, ", eTag=", this.eTag, ")");
    }
}
