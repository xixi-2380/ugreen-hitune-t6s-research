package S1;

import N1.g;
import R1.q;
import R1.r;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements com.bumptech.glide.load.data.e {
    public static final String[] k = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f4636b;
    public final r c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f4637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f4640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f4641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4642i;
    public volatile com.bumptech.glide.load.data.e j;

    public e(Context context, r rVar, r rVar2, Uri uri, int i3, int i10, g gVar, Class cls) {
        this.f4635a = context.getApplicationContext();
        this.f4636b = rVar;
        this.c = rVar2;
        this.f4637d = uri;
        this.f4638e = i3;
        this.f4639f = i10;
        this.f4640g = gVar;
        this.f4641h = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        com.bumptech.glide.load.data.e eVar = this.j;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return this.f4641h;
    }

    public final com.bumptech.glide.load.data.e c() throws Throwable {
        q qVarB;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        g gVar = this.f4640g;
        int i3 = this.f4639f;
        int i10 = this.f4638e;
        Context context = this.f4635a;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f4637d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            qVarB = this.f4636b.b(file, i10, i3, gVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            int iCheckSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            Uri requireOriginal = this.f4637d;
            if (iCheckSelfPermission == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            qVarB = this.c.b(requireOriginal, i10, i3, gVar);
        }
        if (qVarB != null) {
            return qVarB.c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f4642i = true;
        com.bumptech.glide.load.data.e eVar = this.j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(Priority priority, com.bumptech.glide.load.data.d dVar) throws Throwable {
        try {
            com.bumptech.glide.load.data.e eVarC = c();
            if (eVarC == null) {
                dVar.c(new IllegalArgumentException("Failed to build fetcher for: " + this.f4637d));
            } else {
                this.j = eVarC;
                if (this.f4642i) {
                    cancel();
                } else {
                    eVarC.e(priority, dVar);
                }
            }
        } catch (FileNotFoundException e10) {
            dVar.c(e10);
        }
    }
}
