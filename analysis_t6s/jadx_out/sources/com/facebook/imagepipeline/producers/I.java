package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.quick.qt.analytics.pro.bd;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class I extends M implements h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f20093d = {bd.f24126d, "_data"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f20094e = {"_data"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Rect f20095f = new Rect(0, 0, 512, 384);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Rect f20096g = new Rect(0, 0, 96, 96);
    public final ContentResolver c;

    public I(Executor executor, X1.b bVar, ContentResolver contentResolver) {
        super(executor, bVar);
        this.c = contentResolver;
    }

    @Override // com.facebook.imagepipeline.producers.h0
    public final boolean a(T2.d dVar) {
        Rect rect = f20095f;
        return com.ugreen.unisdk.h6magic.custom.ota.a.O(rect.width(), rect.height(), dVar);
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final Z2.g d(com.facebook.imagepipeline.request.b bVar) {
        T2.d resizeOptions;
        Cursor cursorQuery;
        Z2.g gVarF;
        int iW;
        Uri sourceUri = bVar.getSourceUri();
        Uri uri = B2.b.f201a;
        String string = sourceUri.toString();
        if ((!string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (resizeOptions = bVar.getResizeOptions()) == null || (cursorQuery = this.c.query(sourceUri, f20093d, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (gVarF = f(resizeOptions, cursorQuery.getLong(cursorQuery.getColumnIndex(bd.f24126d)))) == null) {
                cursorQuery.close();
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string2 = cursorQuery.getString(columnIndex);
                if (string2 != null) {
                    try {
                        iW = p078fc.b.w(new ExifInterface(string2).getAttributeInt("Orientation", 1));
                    } catch (IOException e10) {
                        if (p252u2.a.f37781a.a(6)) {
                            p252u2.b.c(6, I.class.getSimpleName(), "Unable to retrieve thumbnail rotation for ".concat(string2), e10);
                        }
                        iW = 0;
                    }
                    gVarF.c = iW;
                } else {
                    iW = 0;
                    gVarF.c = iW;
                }
            }
            cursorQuery.close();
            return gVarF;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public final Z2.g f(T2.d dVar, long j) {
        int i3;
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        Rect rect = f20096g;
        if (com.ugreen.unisdk.h6magic.custom.ota.a.O(rect.width(), rect.height(), dVar)) {
            i3 = 3;
        } else {
            Rect rect2 = f20095f;
            i3 = com.ugreen.unisdk.h6magic.custom.ota.a.O(rect2.width(), rect2.height(), dVar) ? 1 : 0;
        }
        if (i3 == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, i3, f20094e)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = cursorQueryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return c(new FileInputStream(string), (int) new File(string).length());
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }
}
