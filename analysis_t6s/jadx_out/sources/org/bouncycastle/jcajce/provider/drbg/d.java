package org.bouncycastle.jcajce.provider.drbg;

import java.io.IOException;
import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f36560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36561b;
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DRBG$URLSeededSecureRandom f36562d;

    public d(DRBG$URLSeededSecureRandom dRBG$URLSeededSecureRandom, byte[] bArr, int i3, int i10) {
        this.f36562d = dRBG$URLSeededSecureRandom;
        this.f36560a = bArr;
        this.f36561b = i3;
        this.c = i10;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        try {
            return Integer.valueOf(this.f36562d.seedStream.read(this.f36560a, this.f36561b, this.c));
        } catch (IOException unused) {
            throw new InternalError("unable to read random source");
        }
    }
}
