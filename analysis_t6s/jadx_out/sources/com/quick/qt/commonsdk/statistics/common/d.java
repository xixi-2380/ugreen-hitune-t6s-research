package com.quick.qt.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.commonsdk.framework.UMFrUtils;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f24870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f24871b;
    private static String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24872e = ak.b().b(ak.f23986n);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f24873d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f24875b;
        private FilenameFilter c;

        public a(Context context) {
            this(context, ".um");
        }

        public boolean a() {
            File[] fileArrListFiles = this.f24875b.listFiles();
            return fileArrListFiles != null && fileArrListFiles.length > 0;
        }

        public void b() {
            File[] fileArrListFiles = this.f24875b.listFiles(this.c);
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }

        public int c() {
            File[] fileArrListFiles = this.f24875b.listFiles(this.c);
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return 0;
            }
            return fileArrListFiles.length;
        }

        public a(Context context, String str) {
            this.f24874a = 10;
            this.c = new FilenameFilter() { // from class: com.quick.qt.commonsdk.statistics.common.d.a.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return str2.startsWith("um");
                }
            };
            File file = new File(context.getFilesDir(), str);
            this.f24875b = file;
            if (file.exists() && this.f24875b.isDirectory()) {
                return;
            }
            this.f24875b.mkdir();
        }

        public void a(b bVar) {
            File file;
            File[] fileArrListFiles = this.f24875b.listFiles(this.c);
            if (fileArrListFiles != null && fileArrListFiles.length >= 10) {
                Arrays.sort(fileArrListFiles);
                int length = fileArrListFiles.length - 10;
                for (int i3 = 0; i3 < length; i3++) {
                    fileArrListFiles[i3].delete();
                }
            }
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            bVar.a(this.f24875b);
            int length2 = fileArrListFiles.length;
            for (int i10 = 0; i10 < length2; i10++) {
                try {
                    if (bVar.b(fileArrListFiles[i10])) {
                        file = fileArrListFiles[i10];
                        file.delete();
                    }
                } catch (Throwable unused) {
                    file = fileArrListFiles[i10];
                }
            }
            bVar.c(this.f24875b);
        }

        public void a(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return;
            }
            Locale locale = Locale.US;
            try {
                HelperUtils.writeFile(new File(this.f24875b, o.j(System.currentTimeMillis(), "um_cache_", ".env")), bArr);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface b {
        void a(File file);

        boolean b(File file);

        void c(File file);
    }

    public d(Context context) {
        this.f24873d = new a(context);
    }

    public static synchronized d a(Context context) {
        try {
            f24871b = context.getApplicationContext();
            c = context.getPackageName();
            if (f24870a == null) {
                f24870a = new d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24870a;
    }

    private SharedPreferences f() {
        return f24871b.getSharedPreferences(f24872e + c, 0);
    }

    public String b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24871b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    public boolean c() {
        return UMFrUtils.envelopeFileNumber(f24871b) > 0;
    }

    public String[] d() {
        try {
            SharedPreferences sharedPreferencesF = f();
            String string = sharedPreferencesF.getString("au_p", null);
            String string2 = sharedPreferencesF.getString("au_u", null);
            if (string == null || string2 == null) {
                return null;
            }
            return new String[]{string, string2};
        } catch (Exception unused) {
            return null;
        }
    }

    public void e() {
        f().edit().remove("au_p").remove("au_u").commit();
    }

    public void a(int i3) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24871b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i3).commit();
        }
    }

    public int a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24871b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    public void a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f24871b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = f().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }
}
