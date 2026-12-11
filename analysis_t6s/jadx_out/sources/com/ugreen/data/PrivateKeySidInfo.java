package com.ugreen.data;

import androidx.media3.common.d;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/ugreen/data/PrivateKeySidInfo;", "", "privateKey", "", az.bq, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPrivateKey", "()Ljava/lang/String;", "getSid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "net_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PrivateKeySidInfo {
    private final String privateKey;
    private final String sid;

    public PrivateKeySidInfo(String privateKey, String sid) {
        h.g(privateKey, "privateKey");
        h.g(sid, "sid");
        this.privateKey = privateKey;
        this.sid = sid;
    }

    public static /* synthetic */ PrivateKeySidInfo copy$default(PrivateKeySidInfo privateKeySidInfo, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = privateKeySidInfo.privateKey;
        }
        if ((i3 & 2) != 0) {
            str2 = privateKeySidInfo.sid;
        }
        return privateKeySidInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrivateKey() {
        return this.privateKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSid() {
        return this.sid;
    }

    public final PrivateKeySidInfo copy(String privateKey, String sid) {
        h.g(privateKey, "privateKey");
        h.g(sid, "sid");
        return new PrivateKeySidInfo(privateKey, sid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivateKeySidInfo)) {
            return false;
        }
        PrivateKeySidInfo privateKeySidInfo = (PrivateKeySidInfo) other;
        return h.b(this.privateKey, privateKeySidInfo.privateKey) && h.b(this.sid, privateKeySidInfo.sid);
    }

    public final String getPrivateKey() {
        return this.privateKey;
    }

    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        return this.sid.hashCode() + (this.privateKey.hashCode() * 31);
    }

    public String toString() {
        return d.i("PrivateKeySidInfo(privateKey=", this.privateKey, ", sid=", this.sid, ")");
    }
}
