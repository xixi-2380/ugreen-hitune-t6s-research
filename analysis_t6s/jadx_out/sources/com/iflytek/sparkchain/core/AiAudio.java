package com.iflytek.sparkchain.core;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AiAudio extends a {
    public static String ENCODING_DEFAULT = "speex-wb";
    public static String ENCODING_ICO = "ico";
    public static String ENCODING_LAME = "lame";
    public static String ENCODING_OPUS = "opus";
    public static String ENCODING_OPUS_WB = "opus-wb";
    public static String ENCODING_PCM = "pcm";
    public static String ENCODING_RAW = "raw";
    public static String ENCODING_SPEEX = "speex";
    public static String ENCODING_SPEEX_WB = "speex-wb";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Holder extends AiDataHolder<Holder, AiAudio> {
        private int bitDepth;
        private int channels;
        private String encoding;
        private int sampleRate;

        public Holder(String str) {
            super(new AiAudio(), str);
            this.encoding = AiAudio.ENCODING_DEFAULT;
            this.sampleRate = 16000;
            this.channels = 1;
            this.bitDepth = 16;
        }

        public Holder bitDepth(int i3) {
            this.bitDepth = ((Integer) update(Integer.valueOf(this.bitDepth), Integer.valueOf(i3))).intValue();
            return this;
        }

        public Holder channels(int i3) {
            this.channels = ((Integer) update(Integer.valueOf(this.channels), Integer.valueOf(i3))).intValue();
            return this;
        }

        public Holder encoding(String str) {
            this.encoding = (String) update(this.encoding, str);
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public void paramSync(int i3) {
            sync(i3, "encoding", this.encoding.getBytes());
            sync(i3, "sample_rate", Integer.valueOf(this.sampleRate));
            sync(i3, "channels", Integer.valueOf(this.channels));
            sync(i3, "bit_depth", Integer.valueOf(this.bitDepth));
            ByteBuffer byteBuffer = this.buffer;
            sync(i3, "frame_size", Integer.valueOf(byteBuffer != null ? byteBuffer.capacity() : 0));
        }

        public Holder sampleRate(int i3) {
            this.sampleRate = ((Integer) update(Integer.valueOf(this.sampleRate), Integer.valueOf(i3))).intValue();
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AiDataHolder
        public c type() {
            return c.AUDIO;
        }
    }

    public static Holder get(String str) {
        return new Holder(str);
    }

    public static void main(String[] strArr) {
        get("haha").data("111").status(AiStatus.BEGIN).bitDepth(1).valid().syncCtrl(1);
    }
}
