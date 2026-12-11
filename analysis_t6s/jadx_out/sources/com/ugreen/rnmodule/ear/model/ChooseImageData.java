package com.ugreen.rnmodule.ear.model;

import D0.c;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b \u0010\f¨\u0006!"}, d2 = {"Lcom/ugreen/rnmodule/ear/model/ChooseImageData;", "", "", "imageData", "", "width", "height", "fileSize", "filePath", "<init>", "(Ljava/lang/String;IIILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "copy", "(Ljava/lang/String;IIILjava/lang/String;)Lcom/ugreen/rnmodule/ear/model/ChooseImageData;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImageData", "I", "getWidth", "getHeight", "getFileSize", "getFilePath", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChooseImageData {
    private final String filePath;
    private final int fileSize;
    private final int height;
    private final String imageData;
    private final int width;

    public ChooseImageData(String imageData, int i3, int i10, int i11, String filePath) {
        h.g(imageData, "imageData");
        h.g(filePath, "filePath");
        this.imageData = imageData;
        this.width = i3;
        this.height = i10;
        this.fileSize = i11;
        this.filePath = filePath;
    }

    public static /* synthetic */ ChooseImageData copy$default(ChooseImageData chooseImageData, String str, int i3, int i10, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = chooseImageData.imageData;
        }
        if ((i12 & 2) != 0) {
            i3 = chooseImageData.width;
        }
        if ((i12 & 4) != 0) {
            i10 = chooseImageData.height;
        }
        if ((i12 & 8) != 0) {
            i11 = chooseImageData.fileSize;
        }
        if ((i12 & 16) != 0) {
            str2 = chooseImageData.filePath;
        }
        String str3 = str2;
        int i13 = i10;
        return chooseImageData.copy(str, i3, i13, i11, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageData() {
        return this.imageData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    public final ChooseImageData copy(String imageData, int width, int height, int fileSize, String filePath) {
        h.g(imageData, "imageData");
        h.g(filePath, "filePath");
        return new ChooseImageData(imageData, width, height, fileSize, filePath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChooseImageData)) {
            return false;
        }
        ChooseImageData chooseImageData = (ChooseImageData) other;
        return h.b(this.imageData, chooseImageData.imageData) && this.width == chooseImageData.width && this.height == chooseImageData.height && this.fileSize == chooseImageData.fileSize && h.b(this.filePath, chooseImageData.filePath);
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final int getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageData() {
        return this.imageData;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return this.filePath.hashCode() + o.c(this.fileSize, o.c(this.height, o.c(this.width, this.imageData.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        String str = this.imageData;
        int i3 = this.width;
        int i10 = this.height;
        int i11 = this.fileSize;
        String str2 = this.filePath;
        StringBuilder sbQ = c.q("ChooseImageData(imageData=", i3, str, ", width=", ", height=");
        d.B(sbQ, i10, ", fileSize=", i11, ", filePath=");
        return d1.p(str2, ")", sbQ);
    }
}
