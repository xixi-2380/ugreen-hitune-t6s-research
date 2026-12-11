package com.ugreen.data;

import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/data/SignedUrl;", "", "objectKey", "", "signedUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getObjectKey", "()Ljava/lang/String;", "getSignedUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SignedUrl {
    private final String objectKey;
    private final String signedUrl;

    public SignedUrl(String objectKey, String signedUrl) {
        h.g(objectKey, "objectKey");
        h.g(signedUrl, "signedUrl");
        this.objectKey = objectKey;
        this.signedUrl = signedUrl;
    }

    public static /* synthetic */ SignedUrl copy$default(SignedUrl signedUrl, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = signedUrl.objectKey;
        }
        if ((i3 & 2) != 0) {
            str2 = signedUrl.signedUrl;
        }
        return signedUrl.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getObjectKey() {
        return this.objectKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSignedUrl() {
        return this.signedUrl;
    }

    public final SignedUrl copy(String objectKey, String signedUrl) {
        h.g(objectKey, "objectKey");
        h.g(signedUrl, "signedUrl");
        return new SignedUrl(objectKey, signedUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignedUrl)) {
            return false;
        }
        SignedUrl signedUrl = (SignedUrl) other;
        return h.b(this.objectKey, signedUrl.objectKey) && h.b(this.signedUrl, signedUrl.signedUrl);
    }

    public final String getObjectKey() {
        return this.objectKey;
    }

    public final String getSignedUrl() {
        return this.signedUrl;
    }

    public int hashCode() {
        return this.signedUrl.hashCode() + (this.objectKey.hashCode() * 31);
    }

    public String toString() {
        return d.i("SignedUrl(objectKey=", this.objectKey, ", signedUrl=", this.signedUrl, ")");
    }
}
