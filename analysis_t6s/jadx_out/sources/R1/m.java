package R1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f4406d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4408b;
    public final Object c;

    public /* synthetic */ m(int i3, Object obj, Object obj2) {
        this.f4407a = i3;
        this.f4408b = obj;
        this.c = obj2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        int i3 = this.f4407a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f4407a) {
            case 0:
                return File.class;
            default:
                return ((B) this.c).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i3 = this.f4407a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final DataSource d() {
        switch (this.f4407a) {
            case 0:
                break;
        }
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(Priority priority, com.bumptech.glide.load.data.d dVar) {
        Object objWrap;
        switch (this.f4407a) {
            case 0:
                Cursor cursorQuery = ((Context) this.f4408b).getContentResolver().query((Uri) this.c, f4406d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    dVar.f(new File(string));
                    return;
                }
                dVar.c(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.c)));
                return;
            default:
                B b10 = (B) this.c;
                byte[] bArr = (byte[]) this.f4408b;
                switch (b10.f4379a) {
                    case 1:
                        objWrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        objWrap = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.f(objWrap);
                return;
        }
    }

    private final void c() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }
}
