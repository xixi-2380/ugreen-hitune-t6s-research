package com.ugreen.data;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/ugreen/data/PostSignature;", "", "host", "", "policy", "securityToken", "signature", "ossCredential", "ossDate", "ossSignatureVersion", "fileKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHost", "()Ljava/lang/String;", "getPolicy", "getSecurityToken", "getSignature", "getOssCredential", "getOssDate", "getOssSignatureVersion", "getFileKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PostSignature {
    private final String fileKey;
    private final String host;
    private final String ossCredential;
    private final String ossDate;
    private final String ossSignatureVersion;
    private final String policy;
    private final String securityToken;
    private final String signature;

    public PostSignature(String str, String policy, String securityToken, String signature, String ossCredential, String ossDate, String ossSignatureVersion, String str2) {
        h.g(policy, "policy");
        h.g(securityToken, "securityToken");
        h.g(signature, "signature");
        h.g(ossCredential, "ossCredential");
        h.g(ossDate, "ossDate");
        h.g(ossSignatureVersion, "ossSignatureVersion");
        this.host = str;
        this.policy = policy;
        this.securityToken = securityToken;
        this.signature = signature;
        this.ossCredential = ossCredential;
        this.ossDate = ossDate;
        this.ossSignatureVersion = ossSignatureVersion;
        this.fileKey = str2;
    }

    public static /* synthetic */ PostSignature copy$default(PostSignature postSignature, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = postSignature.host;
        }
        if ((i3 & 2) != 0) {
            str2 = postSignature.policy;
        }
        if ((i3 & 4) != 0) {
            str3 = postSignature.securityToken;
        }
        if ((i3 & 8) != 0) {
            str4 = postSignature.signature;
        }
        if ((i3 & 16) != 0) {
            str5 = postSignature.ossCredential;
        }
        if ((i3 & 32) != 0) {
            str6 = postSignature.ossDate;
        }
        if ((i3 & 64) != 0) {
            str7 = postSignature.ossSignatureVersion;
        }
        if ((i3 & 128) != 0) {
            str8 = postSignature.fileKey;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return postSignature.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPolicy() {
        return this.policy;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSecurityToken() {
        return this.securityToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSignature() {
        return this.signature;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOssCredential() {
        return this.ossCredential;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOssDate() {
        return this.ossDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOssSignatureVersion() {
        return this.ossSignatureVersion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFileKey() {
        return this.fileKey;
    }

    public final PostSignature copy(String host, String policy, String securityToken, String signature, String ossCredential, String ossDate, String ossSignatureVersion, String fileKey) {
        h.g(policy, "policy");
        h.g(securityToken, "securityToken");
        h.g(signature, "signature");
        h.g(ossCredential, "ossCredential");
        h.g(ossDate, "ossDate");
        h.g(ossSignatureVersion, "ossSignatureVersion");
        return new PostSignature(host, policy, securityToken, signature, ossCredential, ossDate, ossSignatureVersion, fileKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostSignature)) {
            return false;
        }
        PostSignature postSignature = (PostSignature) other;
        return h.b(this.host, postSignature.host) && h.b(this.policy, postSignature.policy) && h.b(this.securityToken, postSignature.securityToken) && h.b(this.signature, postSignature.signature) && h.b(this.ossCredential, postSignature.ossCredential) && h.b(this.ossDate, postSignature.ossDate) && h.b(this.ossSignatureVersion, postSignature.ossSignatureVersion) && h.b(this.fileKey, postSignature.fileKey);
    }

    public final String getFileKey() {
        return this.fileKey;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getOssCredential() {
        return this.ossCredential;
    }

    public final String getOssDate() {
        return this.ossDate;
    }

    public final String getOssSignatureVersion() {
        return this.ossSignatureVersion;
    }

    public final String getPolicy() {
        return this.policy;
    }

    public final String getSecurityToken() {
        return this.securityToken;
    }

    public final String getSignature() {
        return this.signature;
    }

    public int hashCode() {
        String str = this.host;
        int iD = o.d(o.d(o.d(o.d(o.d(o.d((str == null ? 0 : str.hashCode()) * 31, 31, this.policy), 31, this.securityToken), 31, this.signature), 31, this.ossCredential), 31, this.ossDate), 31, this.ossSignatureVersion);
        String str2 = this.fileKey;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.host;
        String str2 = this.policy;
        String str3 = this.securityToken;
        String str4 = this.signature;
        String str5 = this.ossCredential;
        String str6 = this.ossDate;
        String str7 = this.ossSignatureVersion;
        String str8 = this.fileKey;
        StringBuilder sbO = d.o("PostSignature(host=", str, ", policy=", str2, ", securityToken=");
        c.C(sbO, str3, ", signature=", str4, ", ossCredential=");
        c.C(sbO, str5, ", ossDate=", str6, ", ossSignatureVersion=");
        return d.k(sbO, str7, ", fileKey=", str8, ")");
    }
}
