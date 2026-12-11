package com.ugreen.care.domain.model.file;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/ugreen/care/domain/model/file/FileUploadHeader;", "", "", "fieldName", "fieldValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/ugreen/care/domain/model/file/FileUploadHeader;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFieldName", "getFieldValue", "domain_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileUploadHeader {
    private final String fieldName;
    private final String fieldValue;

    /* JADX WARN: Multi-variable type inference failed */
    public FileUploadHeader() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FileUploadHeader copy$default(FileUploadHeader fileUploadHeader, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = fileUploadHeader.fieldName;
        }
        if ((i3 & 2) != 0) {
            str2 = fileUploadHeader.fieldValue;
        }
        return fileUploadHeader.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFieldName() {
        return this.fieldName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFieldValue() {
        return this.fieldValue;
    }

    public final FileUploadHeader copy(String fieldName, String fieldValue) {
        h.g(fieldName, "fieldName");
        h.g(fieldValue, "fieldValue");
        return new FileUploadHeader(fieldName, fieldValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadHeader)) {
            return false;
        }
        FileUploadHeader fileUploadHeader = (FileUploadHeader) other;
        return h.b(this.fieldName, fileUploadHeader.fieldName) && h.b(this.fieldValue, fileUploadHeader.fieldValue);
    }

    public final String getFieldName() {
        return this.fieldName;
    }

    public final String getFieldValue() {
        return this.fieldValue;
    }

    public int hashCode() {
        return this.fieldValue.hashCode() + (this.fieldName.hashCode() * 31);
    }

    public String toString() {
        return d.i("FileUploadHeader(fieldName=", this.fieldName, ", fieldValue=", this.fieldValue, ")");
    }

    public FileUploadHeader(String fieldName, String fieldValue) {
        h.g(fieldName, "fieldName");
        h.g(fieldValue, "fieldValue");
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public /* synthetic */ FileUploadHeader(String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2);
    }
}
