package io.mimi.sdk.common.internal.crypto;

import kotlin.Metadata;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lio/mimi/sdk/common/internal/crypto/Algorithm;", "", "algorithmName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAlgorithmName$libcommon_release", "()Ljava/lang/String;", "SHA256", MessageDigestAlgorithms.MD5, "SHA1", "libcommon_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum Algorithm {
    SHA256(MessageDigestAlgorithms.SHA_256),
    MD5(MessageDigestAlgorithms.MD5),
    SHA1(MessageDigestAlgorithms.SHA_1);

    private final String algorithmName;

    Algorithm(String str) {
        this.algorithmName = str;
    }

    /* JADX INFO: renamed from: getAlgorithmName$libcommon_release, reason: from getter */
    public final String getAlgorithmName() {
        return this.algorithmName;
    }
}
