package com.facebook.imagepipeline.request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public enum ImageRequest$RequestLevel {
    FULL_FETCH(1),
    DISK_CACHE(2),
    ENCODED_MEMORY_CACHE(3),
    BITMAP_MEMORY_CACHE(4);

    private int mValue;

    ImageRequest$RequestLevel(int i3) {
        this.mValue = i3;
    }

    public static ImageRequest$RequestLevel getMax(ImageRequest$RequestLevel imageRequest$RequestLevel, ImageRequest$RequestLevel imageRequest$RequestLevel2) {
        return imageRequest$RequestLevel.getValue() > imageRequest$RequestLevel2.getValue() ? imageRequest$RequestLevel : imageRequest$RequestLevel2;
    }

    public int getValue() {
        return this.mValue;
    }
}
