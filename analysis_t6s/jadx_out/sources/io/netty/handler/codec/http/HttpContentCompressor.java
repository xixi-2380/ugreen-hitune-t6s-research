package io.netty.handler.codec.http;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class HttpContentCompressor extends HttpContentEncoder {
    private final int compressionLevel;
    private final int contentSizeThreshold;
    private ChannelHandlerContext ctx;
    private final int memLevel;
    private final int windowBits;

    /* JADX INFO: renamed from: io.netty.handler.codec.http.HttpContentCompressor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

        static {
            int[] iArr = new int[ZlibWrapper.values().length];
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr;
            try {
                iArr[ZlibWrapper.GZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public HttpContentCompressor() {
        this(6);
    }

    @Override // io.netty.handler.codec.http.HttpContentEncoder
    public HttpContentEncoder.Result beginEncode(HttpResponse httpResponse, String str) throws Exception {
        ZlibWrapper zlibWrapperDetermineWrapper;
        String str2;
        if ((this.contentSizeThreshold > 0 && (httpResponse instanceof HttpContent) && ((HttpContent) httpResponse).content().readableBytes() < this.contentSizeThreshold) || httpResponse.headers().get(HttpHeaderNames.CONTENT_ENCODING) != null || (zlibWrapperDetermineWrapper = determineWrapper(str)) == null) {
            return null;
        }
        int i3 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapperDetermineWrapper.ordinal()];
        if (i3 == 1) {
            str2 = "gzip";
        } else {
            if (i3 != 2) {
                throw new Error();
            }
            str2 = "deflate";
        }
        return new HttpContentEncoder.Result(str2, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), ZlibCodecFactory.newZlibEncoder(zlibWrapperDetermineWrapper, this.compressionLevel, this.windowBits, this.memLevel)));
    }

    public ZlibWrapper determineWrapper(String str) {
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int i3 = 0;
        float f10 = -1.0f;
        float f11 = -1.0f;
        float f12 = -1.0f;
        while (true) {
            float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (i3 >= length) {
                break;
            }
            String str2 = strArrSplit[i3];
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf != -1) {
                try {
                    f13 = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f13 = 1.0f;
            }
            if (str2.contains(WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)) {
                f12 = f13;
            } else if (str2.contains("gzip") && f13 > f10) {
                f10 = f13;
            } else if (str2.contains("deflate") && f13 > f11) {
                f11 = f13;
            }
            i3++;
        }
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO || f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
            return f10 >= f11 ? ZlibWrapper.GZIP : ZlibWrapper.ZLIB;
        }
        if (f12 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return null;
        }
        if (f10 == -1.0f) {
            return ZlibWrapper.GZIP;
        }
        if (f11 == -1.0f) {
            return ZlibWrapper.ZLIB;
        }
        return null;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    public HttpContentCompressor(int i3) {
        this(i3, 15, 8, 0);
    }

    public HttpContentCompressor(int i3, int i10, int i11) {
        this(i3, i10, i11, 0);
    }

    public HttpContentCompressor(int i3, int i10, int i11, int i12) {
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        if (i10 < 9 || i10 > 15) {
            throw new IllegalArgumentException(d1.m(i10, "windowBits: ", " (expected: 9-15)"));
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException(d1.m(i11, "memLevel: ", " (expected: 1-9)"));
        }
        if (i12 >= 0) {
            this.compressionLevel = i3;
            this.windowBits = i10;
            this.memLevel = i11;
            this.contentSizeThreshold = i12;
            return;
        }
        throw new IllegalArgumentException(d1.m(i12, "contentSizeThreshold: ", " (expected: non negative number)"));
    }
}
