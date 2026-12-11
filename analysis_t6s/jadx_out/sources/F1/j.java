package F1;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends Paint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1647a;

    @Override // android.graphics.Paint
    public void setAlpha(int i3) {
        switch (this.f1647a) {
            case 2:
                if (Build.VERSION.SDK_INT >= 30) {
                    super.setAlpha(I1.h.c(i3));
                } else {
                    setColor((I1.h.c(i3) << 24) | (getColor() & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND));
                }
                break;
            default:
                super.setAlpha(i3);
                break;
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f1647a) {
            case 2:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i3, int i10) {
        super(i3);
        this.f1647a = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(PorterDuff.Mode mode) {
        super(1);
        this.f1647a = 2;
        setXfermode(new PorterDuffXfermode(mode));
    }

    private final void a(LocaleList localeList) {
    }
}
