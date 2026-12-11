package com.facebook.soloader;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f20438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20439f;

    public p(Context context, String str, File file) {
        super(context, str, true);
        this.f20438e = file;
        this.f20439f = "^lib/([^/]+)/([^/]+\\.so)$";
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String b() {
        return "ExtractFromZipSoSource";
    }

    @Override // com.facebook.soloader.z
    public final y g() {
        return new o(this, this);
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String toString() {
        File file = this.f20438e;
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return file.getName();
        }
    }
}
