package O1;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public static final String[] c = {"_data"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f3856d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f3858b;

    public /* synthetic */ a(ContentResolver contentResolver, int i3) {
        this.f3857a = i3;
        this.f3858b = contentResolver;
    }

    @Override // O1.c
    public final Cursor a(Uri uri) {
        switch (this.f3857a) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f3858b.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, c, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f3858b.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f3856d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
