package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.horcrux.svg.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1356n extends AbstractC1360r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f22436e = Pattern.compile("[0-9.-]+");
    public ReadableArray c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f22437d;

    @Override // com.horcrux.svg.AbstractC1360r
    public final Bitmap b(HashMap map, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(129);
        paint.setStyle(Paint.Style.FILL);
        float f10 = this.f22437d;
        ReadableArray readableArray = this.c;
        if (readableArray.getInt(0) == 0) {
            if (readableArray.size() == 2) {
                int iIntValue = readableArray.getType(1) == ReadableType.Map ? ColorPropConverter.getColor(readableArray.getMap(1), getContext()).intValue() : readableArray.getInt(1);
                paint.setColor((Math.round((iIntValue >>> 24) * f10) << 24) | (iIntValue & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND));
            } else {
                paint.setARGB((int) (readableArray.size() > 4 ? readableArray.getDouble(4) * ((double) f10) * 255.0d : f10 * 255.0f), (int) (readableArray.getDouble(1) * 255.0d), (int) (readableArray.getDouble(2) * 255.0d), (int) (readableArray.getDouble(3) * 255.0d));
            }
        }
        canvas.drawPaint(paint);
        return bitmapCreateBitmap;
    }

    public final void d(ReadableMap readableMap) {
        if (readableMap == null) {
            this.c = null;
            invalidate();
            return;
        }
        int i3 = readableMap.getInt("type");
        if (i3 == 0) {
            ReadableType type = readableMap.getType("payload");
            if (type.equals(ReadableType.Number)) {
                this.c = JavaOnlyArray.of(0, Integer.valueOf(readableMap.getInt("payload")));
            } else if (type.equals(ReadableType.Map)) {
                this.c = JavaOnlyArray.of(0, readableMap.getMap("payload"));
            }
        } else if (i3 == 1) {
            this.c = JavaOnlyArray.of(1, readableMap.getString("brushRef"));
        } else {
            this.c = JavaOnlyArray.of(Integer.valueOf(i3));
        }
        invalidate();
    }
}
