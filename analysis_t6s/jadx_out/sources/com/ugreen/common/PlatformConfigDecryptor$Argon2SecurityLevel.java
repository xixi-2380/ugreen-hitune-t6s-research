package com.ugreen.common;

import Id.C0229a;
import com.iflytek.sparkchain.utils.DataUtil;
import org.bouncycastle.crypto.PasswordConverter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum PlatformConfigDecryptor$Argon2SecurityLevel {
    LOW(2, 19456, 1),
    MEDIUM(3, DataUtil.SIZE_64K, 4),
    HIGH(4, 131072, 8),
    PARANOID(6, 262144, 16);

    public final int iterations;
    public final int memoryAsKB;
    public final int parallelism;

    PlatformConfigDecryptor$Argon2SecurityLevel(int i3, int i10, int i11) {
        this.iterations = i3;
        this.memoryAsKB = i10;
        this.parallelism = i11;
    }

    public C0229a buildParameters(byte[] bArr) {
        return new C0229a(org.bouncycastle.util.d.b(bArr), this.iterations, this.memoryAsKB, this.parallelism, PasswordConverter.UTF8);
    }
}
