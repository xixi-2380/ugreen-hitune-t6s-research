package com.facebook.soloader;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n[] f20435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZipFile f20436b;
    public final p c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f20437d;

    public o(p pVar, p pVar2) {
        this.f20437d = pVar;
        this.f20436b = new ZipFile(pVar.f20438e);
        this.c = pVar2;
    }

    @Override // com.facebook.soloader.y
    public final x[] c() {
        n[] nVarArr = this.f20435a;
        if (nVarArr != null) {
            return nVarArr;
        }
        n[] nVarArrL = l();
        this.f20435a = nVarArrL;
        return nVarArrL;
    }

    @Override // com.facebook.soloader.y, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f20436b.close();
    }

    @Override // com.facebook.soloader.y
    public final void d(File file) throws IOException {
        n[] nVarArrL = this.f20435a;
        if (nVarArrL == null) {
            nVarArrL = l();
            this.f20435a = nVarArrL;
        }
        byte[] bArr = new byte[32768];
        for (n nVar : nVarArrL) {
            InputStream inputStream = this.f20436b.getInputStream(nVar.c);
            try {
                q qVar = new q(nVar, inputStream);
                inputStream = null;
                try {
                    y.a(qVar, bArr, file);
                    qVar.close();
                } catch (Throwable th) {
                    try {
                        qVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th3;
            }
        }
    }

    public final n[] l() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile(this.f20437d.f20439f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> enumerationEntries = this.f20436b.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            Matcher matcher = patternCompile.matcher(zipEntryNextElement.getName());
            if (matcher.matches()) {
                int iGroupCount = matcher.groupCount();
                String strGroup = matcher.group(iGroupCount - 1);
                String strGroup2 = matcher.group(iGroupCount);
                int i3 = 0;
                while (true) {
                    if (i3 >= supportedAbis.length) {
                        i3 = -1;
                        break;
                    }
                    String str = supportedAbis[i3];
                    if (str != null && strGroup.equals(str)) {
                        break;
                    }
                    i3++;
                }
                if (i3 >= 0) {
                    linkedHashSet.add(strGroup);
                    n nVar = (n) map.get(strGroup2);
                    if (nVar == null || i3 < nVar.f20434d) {
                        map.put(strGroup2, new n(strGroup2, zipEntryNextElement, i3));
                    }
                }
            }
        }
        this.c.getClass();
        n[] nVarArr = (n[]) map.values().toArray(new n[map.size()]);
        Arrays.sort(nVarArr);
        return nVarArr;
    }
}
