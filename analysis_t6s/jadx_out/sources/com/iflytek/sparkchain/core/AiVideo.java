package com.iflytek.sparkchain.core;

import com.luck.picture.lib.config.PictureMimeType;
import java.security.InvalidParameterException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiVideo extends a {
    public static String ENCODING_DEFAULT = "h264";
    public static String ENCODING_H264 = "h264";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder extends AiDataHolder<Holder, AiVideo> {
        private String encoding;
        private int frameRate;
        private int height;
        private int width;

        public Holder(String str) {
            super(new AiVideo(), str);
            this.encoding = AiVideo.ENCODING_DEFAULT;
            this.frameRate = -1;
            this.width = -1;
            this.height = -1;
        }

        public Holder encoding(String str) {
            this.encoding = (String) update(this.encoding, str);
            return this;
        }

        public Holder frameRate(int i3) {
            this.frameRate = ((Integer) update(Integer.valueOf(this.frameRate), Integer.valueOf(i3))).intValue();
            return this;
        }

        public Holder height(int i3) {
            this.height = ((Integer) update(Integer.valueOf(this.height), Integer.valueOf(i3))).intValue();
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public void paramSync(int i3) {
            sync(i3, "encoding", this.encoding.getBytes());
            sync(i3, "frame_rate", Integer.valueOf(this.frameRate));
            sync(i3, "width", Integer.valueOf(this.width));
            sync(i3, "height", Integer.valueOf(this.height));
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public c type() {
            return c.VIDEO;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public AiVideo valid() {
            super.valid();
            if (this.frameRate == -1 || this.width == -1 || this.height == -1) {
                throw new InvalidParameterException();
            }
            return (AiVideo) this.object;
        }

        public Holder width(int i3) {
            this.width = ((Integer) update(Integer.valueOf(this.width), Integer.valueOf(i3))).intValue();
            return this;
        }
    }

    public static Holder get(String str) {
        return new Holder(str);
    }

    public static void main(String[] strArr) {
        get(PictureMimeType.MIME_TYPE_PREFIX_VIDEO).data("").frameRate(1).valid();
    }
}
