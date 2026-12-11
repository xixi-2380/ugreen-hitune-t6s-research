package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class e extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f20423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20424b;
    public final List c = Arrays.asList(new String[0]);

    public e(File file, int i3) {
        this.f20423a = file;
        this.f20424b = i3;
    }

    @Override // com.facebook.soloader.u
    public String b() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.u
    public int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f20404b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        boolean zContains = this.c.contains(str);
        File file = this.f20423a;
        if (zContains) {
            StringBuilder sbR = D0.c.r(str, " is on the denyList, skip loading from ");
            sbR.append(file.getCanonicalPath());
            r.b(sbR.toString());
            return 0;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null) {
            StringBuilder sbR2 = D0.c.r(str, " file not found on ");
            sbR2.append(file.getCanonicalPath());
            r.h("SoLoader", sbR2.toString());
            return 0;
        }
        String canonicalPath = file2.getCanonicalPath();
        r.b(str + " file found at " + canonicalPath);
        if ((i3 & 1) != 0 && (this.f20424b & 2) != 0) {
            r.b(str + " loaded implicitly");
            return 2;
        }
        if ((this.f20424b & 1) != 0) {
            h hVar = new h();
            hVar.f20425a = file2;
            FileInputStream fileInputStream = new FileInputStream(file2);
            hVar.f20426b = fileInputStream;
            hVar.c = fileInputStream.getChannel();
            try {
                s.b(str, hVar, i3, threadPolicy);
                hVar.close();
            } catch (Throwable th) {
                try {
                    hVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            r.b("Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f20404b.s(i3, canonicalPath);
            return 1;
        } catch (UnsatisfiedLinkError e10) {
            throw r.a(str, e10);
        }
    }

    @Override // com.facebook.soloader.u
    public String toString() {
        String name;
        File file = this.f20423a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        sb2.append("[root = ");
        sb2.append(name);
        sb2.append(" flags = ");
        return D0.c.m(sb2, this.f20424b, ']');
    }
}
