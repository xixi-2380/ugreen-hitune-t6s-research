package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends z implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f20417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20418f;

    public b(Context context, String str, boolean z10) {
        super(context, str, z10);
        ArrayList arrayList = new ArrayList();
        this.f20417e = arrayList;
        this.f20418f = false;
        arrayList.add(new p(context, str, new File(context.getApplicationInfo().sourceDir)));
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                p pVar = new p(context, str, new File(str2));
                o oVar = new o(pVar, pVar);
                try {
                    boolean z11 = oVar.l().length != 0;
                    oVar.close();
                    if (z11) {
                        Log.w("BackupSoSource", "adding backup source from split: " + pVar.toString());
                        this.f20417e.add(pVar);
                    }
                } catch (Throwable th) {
                    try {
                        oVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException e10) {
            Log.w("BackupSoSource", "failed to read split apks", e10);
        }
    }

    @Override // com.facebook.soloader.t
    public final u a(Context context) {
        b bVar = new b(context, this.f20423a.getName(), true);
        try {
            bVar.d(0);
            return bVar;
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String b() {
        return "BackupSoSource";
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final int c(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f20418f) {
            return super.c(str, i3, threadPolicy);
        }
        return 0;
    }

    @Override // com.facebook.soloader.z, com.facebook.soloader.u
    public final void d(int i3) {
        if ((i3 & 8) != 0) {
            return;
        }
        super.d(i3);
        this.f20418f = true;
    }

    @Override // com.facebook.soloader.z
    public final byte[] e() {
        ArrayList arrayList = this.f20417e;
        Context context = this.f20445d;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            PackageManager packageManager = context.getPackageManager();
            int i3 = 0;
            if (packageManager != null) {
                try {
                    i3 = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                }
            }
            parcelObtain.writeInt(i3);
            parcelObtain.writeInt(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcelObtain.writeByteArray(((p) it.next()).e());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.facebook.soloader.z
    public final x[] f() throws IOException {
        p pVar = (p) this.f20417e.get(0);
        pVar.getClass();
        o oVar = new o(pVar, pVar);
        try {
            n[] nVarArrL = oVar.f20435a;
            if (nVarArrL == null) {
                nVarArrL = oVar.l();
                oVar.f20435a = nVarArrL;
            }
            oVar.close();
            return nVarArrL;
        } catch (Throwable th) {
            try {
                oVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.z
    public final y g() {
        return new j(this);
    }

    public final boolean j(String str) {
        for (x xVar : new j(this).c()) {
            if (xVar.f20443a.equals(str)) {
                Log.e("SoLoader", "Found " + str + " in BackupSoSource");
                Log.e("SoLoader", "Preparing BackupSoSource");
                d(0);
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String toString() {
        String name;
        File file = this.f20423a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sbS = D0.c.s("BackupSoSource[root = ", name, " flags = ");
        sbS.append(this.f20424b);
        sbS.append(" apks = ");
        sbS.append(this.f20417e.toString());
        sbS.append("]");
        return sbS.toString();
    }
}
