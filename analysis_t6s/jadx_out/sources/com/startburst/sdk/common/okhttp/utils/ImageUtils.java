package com.startburst.sdk.common.okhttp.utils;

import D0.c;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.io.InputStream;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ImageUtils {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ImageSize {
        int height;
        int width;

        public ImageSize() {
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ImageSize{width=");
            sb2.append(this.width);
            sb2.append(", height=");
            return c.m(sb2, this.height, '}');
        }

        public ImageSize(int i3, int i10) {
            this.width = i3;
            this.height = i10;
        }
    }

    public static int calculateInSampleSize(ImageSize imageSize, ImageSize imageSize2) {
        int i3 = imageSize.width;
        int i10 = imageSize.height;
        int i11 = imageSize2.width;
        int i12 = imageSize2.height;
        if (i3 <= i11 || i10 <= i12) {
            return 1;
        }
        return Math.max(Math.round(i3 / i11), Math.round(i10 / i12));
    }

    private static int getExpectHeight(View view) {
        int imageViewFieldValue = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.height != -2) {
            imageViewFieldValue = view.getWidth();
        }
        if (imageViewFieldValue <= 0 && layoutParams != null) {
            imageViewFieldValue = layoutParams.height;
        }
        if (imageViewFieldValue <= 0) {
            imageViewFieldValue = getImageViewFieldValue(view, "mMaxHeight");
        }
        return imageViewFieldValue <= 0 ? view.getContext().getResources().getDisplayMetrics().heightPixels : imageViewFieldValue;
    }

    private static int getExpectWidth(View view) {
        int imageViewFieldValue = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && layoutParams.width != -2) {
            imageViewFieldValue = view.getWidth();
        }
        if (imageViewFieldValue <= 0 && layoutParams != null) {
            imageViewFieldValue = layoutParams.width;
        }
        if (imageViewFieldValue <= 0) {
            imageViewFieldValue = getImageViewFieldValue(view, "mMaxWidth");
        }
        return imageViewFieldValue <= 0 ? view.getContext().getResources().getDisplayMetrics().widthPixels : imageViewFieldValue;
    }

    public static ImageSize getImageSize(InputStream inputStream) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        return new ImageSize(options.outWidth, options.outHeight);
    }

    private static int getImageViewFieldValue(Object obj, String str) {
        try {
            Field declaredField = ImageView.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            int i3 = declaredField.getInt(obj);
            if (i3 <= 0 || i3 >= Integer.MAX_VALUE) {
                return 0;
            }
            return i3;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static ImageSize getImageViewSize(View view) {
        ImageSize imageSize = new ImageSize();
        imageSize.width = getExpectWidth(view);
        imageSize.height = getExpectHeight(view);
        return imageSize;
    }
}
