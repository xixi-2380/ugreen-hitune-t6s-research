package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import androidx.appcompat.widget.d1;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class H extends M {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ContentResolver f20092d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(Executor executor, X1.b pooledByteBufferFactory, ContentResolver contentResolver, int i3) {
        super(executor, pooledByteBufferFactory);
        this.c = i3;
        switch (i3) {
            case 1:
                kotlin.jvm.internal.h.g(executor, "executor");
                kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                kotlin.jvm.internal.h.g(contentResolver, "contentResolver");
                super(executor, pooledByteBufferFactory);
                this.f20092d = contentResolver;
                break;
            default:
                kotlin.jvm.internal.h.g(executor, "executor");
                kotlin.jvm.internal.h.g(pooledByteBufferFactory, "pooledByteBufferFactory");
                kotlin.jvm.internal.h.g(contentResolver, "contentResolver");
                this.f20092d = contentResolver;
                break;
        }
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final Z2.g d(com.facebook.imagepipeline.request.b imageRequest) throws IOException {
        Z2.g gVar;
        InputStream inputStreamCreateInputStream;
        int i3 = this.c;
        ContentResolver contentResolver = this.f20092d;
        kotlin.jvm.internal.h.g(imageRequest, "imageRequest");
        switch (i3) {
            case 0:
                Uri sourceUri = imageRequest.getSourceUri();
                kotlin.jvm.internal.h.f(sourceUri, "getSourceUri(...)");
                Uri uri = B2.b.f201a;
                if (sourceUri.getPath() == null || !"content".equals(B2.b.b(sourceUri)) || !"com.android.contacts".equals(sourceUri.getAuthority()) || sourceUri.getPath().startsWith(B2.b.f201a.getPath())) {
                    String string = sourceUri.toString();
                    if (string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(sourceUri, "r");
                            if (parcelFileDescriptorOpenFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            Z2.g gVarC = c(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()), (int) parcelFileDescriptorOpenFileDescriptor.getStatSize());
                            parcelFileDescriptorOpenFileDescriptor.close();
                            gVar = gVarC;
                            if (gVar != null) {
                                return gVar;
                            }
                        } catch (FileNotFoundException unused) {
                            gVar = null;
                        }
                    }
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(sourceUri);
                    if (inputStreamOpenInputStream != null) {
                        return c(inputStreamOpenInputStream, -1);
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                String string2 = sourceUri.toString();
                kotlin.jvm.internal.h.f(string2, "toString(...)");
                if (kotlin.text.x.m0(string2, "/photo", false)) {
                    inputStreamCreateInputStream = contentResolver.openInputStream(sourceUri);
                } else {
                    String string3 = sourceUri.toString();
                    kotlin.jvm.internal.h.f(string3, "toString(...)");
                    if (kotlin.text.x.m0(string3, "/display_photo", false)) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(sourceUri, "r");
                            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            inputStreamCreateInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
                        } catch (IOException unused2) {
                            throw new IOException(d1.n(sourceUri, "Contact photo does not exist: "));
                        }
                    } else {
                        InputStream inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, sourceUri);
                        if (inputStreamOpenContactPhotoInputStream == null) {
                            throw new IOException(d1.n(sourceUri, "Contact photo does not exist: "));
                        }
                        inputStreamCreateInputStream = inputStreamOpenContactPhotoInputStream;
                    }
                }
                if (inputStreamCreateInputStream != null) {
                    return c(inputStreamCreateInputStream, -1);
                }
                throw new IllegalStateException("Required value was null.");
            default:
                InputStream inputStreamOpenInputStream2 = contentResolver.openInputStream(imageRequest.getSourceUri());
                if (inputStreamOpenInputStream2 != null) {
                    return c(inputStreamOpenInputStream2, -1);
                }
                throw new IllegalStateException("ContentResolver returned null InputStream");
        }
    }

    @Override // com.facebook.imagepipeline.producers.M
    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalContentUriFetchProducer";
            default:
                return "QualifiedResourceFetchProducer";
        }
    }
}
