package coil.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import coil.decode.DataSource;
import coil.decode.w;
import coil.request.m;
import com.luck.picture.lib.config.SelectMimeType;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import okio.Okio;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f14295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f14296b;

    public d(Uri uri, m mVar) {
        this.f14295a = uri;
        this.f14296b = mVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    @Override // coil.fetch.h
    public final Object a(Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        m mVar = this.f14296b;
        ContentResolver contentResolver = mVar.f14414a.getContentResolver();
        Uri uri = this.f14295a;
        if (kotlin.jvm.internal.h.b(uri.getAuthority(), "com.android.contacts") && kotlin.jvm.internal.h.b(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT >= 29 && kotlin.jvm.internal.h.b(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && kotlin.jvm.internal.h.b(pathSegments.get(size - 3), "audio") && kotlin.jvm.internal.h.b(pathSegments.get(size - 2), "albums")) {
            coil.p039size.f fVar = mVar.f14416d;
            p000a.a aVar = fVar.f14449a;
            coil.p039size.a aVar2 = aVar instanceof coil.p039size.a ? (coil.p039size.a) aVar : null;
            if (aVar2 != null) {
                int i3 = aVar2.f14444e;
                p000a.a aVar3 = fVar.f14450b;
                coil.p039size.a aVar4 = aVar3 instanceof coil.p039size.a ? (coil.p039size.a) aVar3 : null;
                if (aVar4 != null) {
                    int i10 = aVar4.f14444e;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i3, i10));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, SelectMimeType.SYSTEM_IMAGE, bundle, null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
            }
        }
        return new l(w.c(Okio.buffer(Okio.source(inputStreamOpenInputStream)), mVar.f14414a, new coil.decode.e(uri)), contentResolver.getType(uri), DataSource.DISK);
    }
}
