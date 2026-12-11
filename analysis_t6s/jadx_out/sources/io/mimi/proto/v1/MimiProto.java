package io.mimi.proto.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.jieli.lib.gif.GifError;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MimiProto {

    /* JADX INFO: renamed from: io.mimi.proto.v1.MimiProto$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class AFC extends GeneratedMessageLite<AFC, Builder> implements AFCOrBuilder {
        private static final AFC DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<AFC> PARSER;
        private int bitField0_;
        private boolean isEnabled_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<AFC, Builder> implements AFCOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((AFC) this.instance).clearIsEnabled();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.AFCOrBuilder
            public boolean getIsEnabled() {
                return ((AFC) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.AFCOrBuilder
            public boolean hasIsEnabled() {
                return ((AFC) this.instance).hasIsEnabled();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((AFC) this.instance).setIsEnabled(z10);
                return this;
            }

            private Builder() {
                super(AFC.DEFAULT_INSTANCE);
            }
        }

        static {
            AFC afc = new AFC();
            DEFAULT_INSTANCE = afc;
            GeneratedMessageLite.registerDefaultInstance(AFC.class, afc);
        }

        private AFC() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        public static AFC getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AFC parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AFC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AFC parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<AFC> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new AFC();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"bitField0_", "isEnabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AFC> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (AFC.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.AFCOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.AFCOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(AFC afc) {
            return DEFAULT_INSTANCE.createBuilder(afc);
        }

        public static AFC parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AFC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AFC parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static AFC parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static AFC parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static AFC parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AFC parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static AFC parseFrom(InputStream inputStream) throws IOException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AFC parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static AFC parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static AFC parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AFC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface AFCOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        boolean hasIsEnabled();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Beamformer extends GeneratedMessageLite<Beamformer, Builder> implements BeamformerOrBuilder {
        private static final Beamformer DEFAULT_INSTANCE;
        public static final int FREQ_COMP_FIELD_NUMBER = 2;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        public static final int MIC_DISTANCE_MM_FIELD_NUMBER = 3;
        private static volatile Parser<Beamformer> PARSER;
        private int bitField0_;
        private boolean freqComp_;
        private boolean isEnabled_;
        private float micDistanceMm_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Beamformer, Builder> implements BeamformerOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearFreqComp() {
                copyOnWrite();
                ((Beamformer) this.instance).clearFreqComp();
                return this;
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((Beamformer) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearMicDistanceMm() {
                copyOnWrite();
                ((Beamformer) this.instance).clearMicDistanceMm();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public boolean getFreqComp() {
                return ((Beamformer) this.instance).getFreqComp();
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public boolean getIsEnabled() {
                return ((Beamformer) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public float getMicDistanceMm() {
                return ((Beamformer) this.instance).getMicDistanceMm();
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public boolean hasFreqComp() {
                return ((Beamformer) this.instance).hasFreqComp();
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public boolean hasIsEnabled() {
                return ((Beamformer) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
            public boolean hasMicDistanceMm() {
                return ((Beamformer) this.instance).hasMicDistanceMm();
            }

            public Builder setFreqComp(boolean z10) {
                copyOnWrite();
                ((Beamformer) this.instance).setFreqComp(z10);
                return this;
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((Beamformer) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setMicDistanceMm(float f10) {
                copyOnWrite();
                ((Beamformer) this.instance).setMicDistanceMm(f10);
                return this;
            }

            private Builder() {
                super(Beamformer.DEFAULT_INSTANCE);
            }
        }

        static {
            Beamformer beamformer = new Beamformer();
            DEFAULT_INSTANCE = beamformer;
            GeneratedMessageLite.registerDefaultInstance(Beamformer.class, beamformer);
        }

        private Beamformer() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFreqComp() {
            this.bitField0_ &= -3;
            this.freqComp_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMicDistanceMm() {
            this.bitField0_ &= -5;
            this.micDistanceMm_ = CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public static Beamformer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Beamformer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Beamformer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Beamformer> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFreqComp(boolean z10) {
            this.bitField0_ |= 2;
            this.freqComp_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMicDistanceMm(float f10) {
            this.bitField0_ |= 4;
            this.micDistanceMm_ = f10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Beamformer();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ခ\u0002", new Object[]{"bitField0_", "isEnabled_", "freqComp_", "micDistanceMm_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Beamformer> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Beamformer.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public boolean getFreqComp() {
            return this.freqComp_;
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public float getMicDistanceMm() {
            return this.micDistanceMm_;
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public boolean hasFreqComp() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.BeamformerOrBuilder
        public boolean hasMicDistanceMm() {
            return (this.bitField0_ & 4) != 0;
        }

        public static Builder newBuilder(Beamformer beamformer) {
            return DEFAULT_INSTANCE.createBuilder(beamformer);
        }

        public static Beamformer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Beamformer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Beamformer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Beamformer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Beamformer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Beamformer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Beamformer parseFrom(InputStream inputStream) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Beamformer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Beamformer parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Beamformer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Beamformer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface BeamformerOrBuilder extends MessageLiteOrBuilder {
        boolean getFreqComp();

        boolean getIsEnabled();

        float getMicDistanceMm();

        boolean hasFreqComp();

        boolean hasIsEnabled();

        boolean hasMicDistanceMm();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class DRC extends GeneratedMessageLite<DRC, Builder> implements DRCOrBuilder {
        private static final DRC DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<DRC> PARSER = null;
        public static final int PRESET_ID_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean isEnabled_;
        private int presetId_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<DRC, Builder> implements DRCOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((DRC) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearPresetId() {
                copyOnWrite();
                ((DRC) this.instance).clearPresetId();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
            public boolean getIsEnabled() {
                return ((DRC) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
            public int getPresetId() {
                return ((DRC) this.instance).getPresetId();
            }

            @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
            public boolean hasIsEnabled() {
                return ((DRC) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
            public boolean hasPresetId() {
                return ((DRC) this.instance).hasPresetId();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((DRC) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setPresetId(int i3) {
                copyOnWrite();
                ((DRC) this.instance).setPresetId(i3);
                return this;
            }

            private Builder() {
                super(DRC.DEFAULT_INSTANCE);
            }
        }

        static {
            DRC drc = new DRC();
            DEFAULT_INSTANCE = drc;
            GeneratedMessageLite.registerDefaultInstance(DRC.class, drc);
        }

        private DRC() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresetId() {
            this.bitField0_ &= -3;
            this.presetId_ = 0;
        }

        public static DRC getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DRC parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DRC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DRC parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DRC> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresetId(int i3) {
            this.bitField0_ |= 2;
            this.presetId_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new DRC();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"bitField0_", "isEnabled_", "presetId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DRC> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DRC.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
        public int getPresetId() {
            return this.presetId_;
        }

        @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.DRCOrBuilder
        public boolean hasPresetId() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(DRC drc) {
            return DEFAULT_INSTANCE.createBuilder(drc);
        }

        public static DRC parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DRC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DRC parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DRC parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DRC parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DRC parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DRC parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DRC parseFrom(InputStream inputStream) throws IOException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DRC parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DRC parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DRC parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DRC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface DRCOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        int getPresetId();

        boolean hasIsEnabled();

        boolean hasPresetId();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Denoiser extends GeneratedMessageLite<Denoiser, Builder> implements DenoiserOrBuilder {
        private static final Denoiser DEFAULT_INSTANCE;
        public static final int INTENSITY_FIELD_NUMBER = 2;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<Denoiser> PARSER;
        private int bitField0_;
        private double intensity_;
        private boolean isEnabled_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Denoiser, Builder> implements DenoiserOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIntensity() {
                copyOnWrite();
                ((Denoiser) this.instance).clearIntensity();
                return this;
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((Denoiser) this.instance).clearIsEnabled();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
            public double getIntensity() {
                return ((Denoiser) this.instance).getIntensity();
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
            public boolean getIsEnabled() {
                return ((Denoiser) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
            public boolean hasIntensity() {
                return ((Denoiser) this.instance).hasIntensity();
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
            public boolean hasIsEnabled() {
                return ((Denoiser) this.instance).hasIsEnabled();
            }

            public Builder setIntensity(double d10) {
                copyOnWrite();
                ((Denoiser) this.instance).setIntensity(d10);
                return this;
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((Denoiser) this.instance).setIsEnabled(z10);
                return this;
            }

            private Builder() {
                super(Denoiser.DEFAULT_INSTANCE);
            }
        }

        static {
            Denoiser denoiser = new Denoiser();
            DEFAULT_INSTANCE = denoiser;
            GeneratedMessageLite.registerDefaultInstance(Denoiser.class, denoiser);
        }

        private Denoiser() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIntensity() {
            this.bitField0_ &= -3;
            this.intensity_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        public static Denoiser getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Denoiser parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Denoiser parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Denoiser> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntensity(double d10) {
            this.bitField0_ |= 2;
            this.intensity_ = d10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Denoiser();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002က\u0001", new Object[]{"bitField0_", "isEnabled_", "intensity_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Denoiser> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Denoiser.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
        public double getIntensity() {
            return this.intensity_;
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
        public boolean hasIntensity() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(Denoiser denoiser) {
            return DEFAULT_INSTANCE.createBuilder(denoiser);
        }

        public static Denoiser parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Denoiser parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Denoiser parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Denoiser parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Denoiser parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Denoiser parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Denoiser parseFrom(InputStream inputStream) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Denoiser parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Denoiser parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Denoiser parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Denoiser) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class DenoiserMetadata extends GeneratedMessageLite<DenoiserMetadata, Builder> implements DenoiserMetadataOrBuilder {
        public static final int AI_MODEL_VERSION_FIELD_NUMBER = 1;
        private static final DenoiserMetadata DEFAULT_INSTANCE;
        private static volatile Parser<DenoiserMetadata> PARSER;
        private String aiModelVersion_ = "";

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<DenoiserMetadata, Builder> implements DenoiserMetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAiModelVersion() {
                copyOnWrite();
                ((DenoiserMetadata) this.instance).clearAiModelVersion();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserMetadataOrBuilder
            public String getAiModelVersion() {
                return ((DenoiserMetadata) this.instance).getAiModelVersion();
            }

            @Override // io.mimi.proto.v1.MimiProto.DenoiserMetadataOrBuilder
            public ByteString getAiModelVersionBytes() {
                return ((DenoiserMetadata) this.instance).getAiModelVersionBytes();
            }

            public Builder setAiModelVersion(String str) {
                copyOnWrite();
                ((DenoiserMetadata) this.instance).setAiModelVersion(str);
                return this;
            }

            public Builder setAiModelVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((DenoiserMetadata) this.instance).setAiModelVersionBytes(byteString);
                return this;
            }

            private Builder() {
                super(DenoiserMetadata.DEFAULT_INSTANCE);
            }
        }

        static {
            DenoiserMetadata denoiserMetadata = new DenoiserMetadata();
            DEFAULT_INSTANCE = denoiserMetadata;
            GeneratedMessageLite.registerDefaultInstance(DenoiserMetadata.class, denoiserMetadata);
        }

        private DenoiserMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAiModelVersion() {
            this.aiModelVersion_ = getDefaultInstance().getAiModelVersion();
        }

        public static DenoiserMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DenoiserMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DenoiserMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<DenoiserMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAiModelVersion(String str) {
            str.getClass();
            this.aiModelVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAiModelVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.aiModelVersion_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new DenoiserMetadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"aiModelVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DenoiserMetadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (DenoiserMetadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserMetadataOrBuilder
        public String getAiModelVersion() {
            return this.aiModelVersion_;
        }

        @Override // io.mimi.proto.v1.MimiProto.DenoiserMetadataOrBuilder
        public ByteString getAiModelVersionBytes() {
            return ByteString.copyFromUtf8(this.aiModelVersion_);
        }

        public static Builder newBuilder(DenoiserMetadata denoiserMetadata) {
            return DEFAULT_INSTANCE.createBuilder(denoiserMetadata);
        }

        public static DenoiserMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DenoiserMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static DenoiserMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static DenoiserMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static DenoiserMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static DenoiserMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static DenoiserMetadata parseFrom(InputStream inputStream) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static DenoiserMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static DenoiserMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static DenoiserMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DenoiserMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface DenoiserMetadataOrBuilder extends MessageLiteOrBuilder {
        String getAiModelVersion();

        ByteString getAiModelVersionBytes();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface DenoiserOrBuilder extends MessageLiteOrBuilder {
        double getIntensity();

        boolean getIsEnabled();

        boolean hasIntensity();

        boolean hasIsEnabled();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Equalizer extends GeneratedMessageLite<Equalizer, Builder> implements EqualizerOrBuilder {
        private static final Equalizer DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<Equalizer> PARSER = null;
        public static final int PRESET_ID_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean isEnabled_;
        private int presetId_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Equalizer, Builder> implements EqualizerOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((Equalizer) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearPresetId() {
                copyOnWrite();
                ((Equalizer) this.instance).clearPresetId();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
            public boolean getIsEnabled() {
                return ((Equalizer) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
            public int getPresetId() {
                return ((Equalizer) this.instance).getPresetId();
            }

            @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
            public boolean hasIsEnabled() {
                return ((Equalizer) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
            public boolean hasPresetId() {
                return ((Equalizer) this.instance).hasPresetId();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((Equalizer) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setPresetId(int i3) {
                copyOnWrite();
                ((Equalizer) this.instance).setPresetId(i3);
                return this;
            }

            private Builder() {
                super(Equalizer.DEFAULT_INSTANCE);
            }
        }

        static {
            Equalizer equalizer = new Equalizer();
            DEFAULT_INSTANCE = equalizer;
            GeneratedMessageLite.registerDefaultInstance(Equalizer.class, equalizer);
        }

        private Equalizer() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresetId() {
            this.bitField0_ &= -3;
            this.presetId_ = 0;
        }

        public static Equalizer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Equalizer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Equalizer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Equalizer> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresetId(int i3) {
            this.bitField0_ |= 2;
            this.presetId_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Equalizer();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"bitField0_", "isEnabled_", "presetId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Equalizer> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Equalizer.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
        public int getPresetId() {
            return this.presetId_;
        }

        @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.EqualizerOrBuilder
        public boolean hasPresetId() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(Equalizer equalizer) {
            return DEFAULT_INSTANCE.createBuilder(equalizer);
        }

        public static Equalizer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Equalizer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Equalizer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Equalizer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Equalizer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Equalizer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Equalizer parseFrom(InputStream inputStream) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Equalizer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Equalizer parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Equalizer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Equalizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface EqualizerOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        int getPresetId();

        boolean hasIsEnabled();

        boolean hasPresetId();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class FBC extends GeneratedMessageLite<FBC, Builder> implements FBCOrBuilder {
        private static final FBC DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<FBC> PARSER = null;
        public static final int THRESHOLD_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean isEnabled_;
        private float threshold_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<FBC, Builder> implements FBCOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((FBC) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearThreshold() {
                copyOnWrite();
                ((FBC) this.instance).clearThreshold();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
            public boolean getIsEnabled() {
                return ((FBC) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
            public float getThreshold() {
                return ((FBC) this.instance).getThreshold();
            }

            @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
            public boolean hasIsEnabled() {
                return ((FBC) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
            public boolean hasThreshold() {
                return ((FBC) this.instance).hasThreshold();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((FBC) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setThreshold(float f10) {
                copyOnWrite();
                ((FBC) this.instance).setThreshold(f10);
                return this;
            }

            private Builder() {
                super(FBC.DEFAULT_INSTANCE);
            }
        }

        static {
            FBC fbc = new FBC();
            DEFAULT_INSTANCE = fbc;
            GeneratedMessageLite.registerDefaultInstance(FBC.class, fbc);
        }

        private FBC() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearThreshold() {
            this.bitField0_ &= -3;
            this.threshold_ = CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public static FBC getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static FBC parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FBC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FBC parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<FBC> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThreshold(float f10) {
            this.bitField0_ |= 2;
            this.threshold_ = f10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new FBC();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ခ\u0001", new Object[]{"bitField0_", "isEnabled_", "threshold_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FBC> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FBC.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
        public float getThreshold() {
            return this.threshold_;
        }

        @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.FBCOrBuilder
        public boolean hasThreshold() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(FBC fbc) {
            return DEFAULT_INSTANCE.createBuilder(fbc);
        }

        public static FBC parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FBC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FBC parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FBC parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FBC parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FBC parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FBC parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FBC parseFrom(InputStream inputStream) throws IOException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FBC parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FBC parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FBC parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FBC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface FBCOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        float getThreshold();

        boolean hasIsEnabled();

        boolean hasThreshold();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class HowlingDetector extends GeneratedMessageLite<HowlingDetector, Builder> implements HowlingDetectorOrBuilder {
        private static final HowlingDetector DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<HowlingDetector> PARSER;
        private int bitField0_;
        private boolean isEnabled_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<HowlingDetector, Builder> implements HowlingDetectorOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((HowlingDetector) this.instance).clearIsEnabled();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.HowlingDetectorOrBuilder
            public boolean getIsEnabled() {
                return ((HowlingDetector) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.HowlingDetectorOrBuilder
            public boolean hasIsEnabled() {
                return ((HowlingDetector) this.instance).hasIsEnabled();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((HowlingDetector) this.instance).setIsEnabled(z10);
                return this;
            }

            private Builder() {
                super(HowlingDetector.DEFAULT_INSTANCE);
            }
        }

        static {
            HowlingDetector howlingDetector = new HowlingDetector();
            DEFAULT_INSTANCE = howlingDetector;
            GeneratedMessageLite.registerDefaultInstance(HowlingDetector.class, howlingDetector);
        }

        private HowlingDetector() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        public static HowlingDetector getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static HowlingDetector parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HowlingDetector parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<HowlingDetector> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new HowlingDetector();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"bitField0_", "isEnabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HowlingDetector> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (HowlingDetector.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.HowlingDetectorOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.HowlingDetectorOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(HowlingDetector howlingDetector) {
            return DEFAULT_INSTANCE.createBuilder(howlingDetector);
        }

        public static HowlingDetector parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HowlingDetector parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HowlingDetector parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HowlingDetector parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HowlingDetector parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HowlingDetector parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HowlingDetector parseFrom(InputStream inputStream) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HowlingDetector parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HowlingDetector parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HowlingDetector parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HowlingDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface HowlingDetectorOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        boolean hasIsEnabled();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ImpulseAGC extends GeneratedMessageLite<ImpulseAGC, Builder> implements ImpulseAGCOrBuilder {
        private static final ImpulseAGC DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<ImpulseAGC> PARSER = null;
        public static final int THRESHOLD_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean isEnabled_;
        private int threshold_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<ImpulseAGC, Builder> implements ImpulseAGCOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((ImpulseAGC) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearThreshold() {
                copyOnWrite();
                ((ImpulseAGC) this.instance).clearThreshold();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
            public boolean getIsEnabled() {
                return ((ImpulseAGC) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
            public int getThreshold() {
                return ((ImpulseAGC) this.instance).getThreshold();
            }

            @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
            public boolean hasIsEnabled() {
                return ((ImpulseAGC) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
            public boolean hasThreshold() {
                return ((ImpulseAGC) this.instance).hasThreshold();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((ImpulseAGC) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setThreshold(int i3) {
                copyOnWrite();
                ((ImpulseAGC) this.instance).setThreshold(i3);
                return this;
            }

            private Builder() {
                super(ImpulseAGC.DEFAULT_INSTANCE);
            }
        }

        static {
            ImpulseAGC impulseAGC = new ImpulseAGC();
            DEFAULT_INSTANCE = impulseAGC;
            GeneratedMessageLite.registerDefaultInstance(ImpulseAGC.class, impulseAGC);
        }

        private ImpulseAGC() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearThreshold() {
            this.bitField0_ &= -3;
            this.threshold_ = 0;
        }

        public static ImpulseAGC getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ImpulseAGC parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpulseAGC parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ImpulseAGC> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThreshold(int i3) {
            this.bitField0_ |= 2;
            this.threshold_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ImpulseAGC();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဏ\u0001", new Object[]{"bitField0_", "isEnabled_", "threshold_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ImpulseAGC> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ImpulseAGC.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
        public int getThreshold() {
            return this.threshold_;
        }

        @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.ImpulseAGCOrBuilder
        public boolean hasThreshold() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(ImpulseAGC impulseAGC) {
            return DEFAULT_INSTANCE.createBuilder(impulseAGC);
        }

        public static ImpulseAGC parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpulseAGC parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ImpulseAGC parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ImpulseAGC parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ImpulseAGC parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ImpulseAGC parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ImpulseAGC parseFrom(InputStream inputStream) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ImpulseAGC parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ImpulseAGC parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ImpulseAGC parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ImpulseAGC) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ImpulseAGCOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        int getThreshold();

        boolean hasIsEnabled();

        boolean hasThreshold();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Metadata extends GeneratedMessageLite<Metadata, Builder> implements MetadataOrBuilder {
        private static final Metadata DEFAULT_INSTANCE;
        public static final int FIRMWARE_VERSION_FIELD_NUMBER = 1;
        public static final int HEADPHONE_IDENTIFIER_FIELD_NUMBER = 2;
        private static volatile Parser<Metadata> PARSER = null;
        public static final int SOUND_PERSONALIZATION_FIELD_NUMBER = 3;
        public static final int VOICE_CLARITY_FIELD_NUMBER = 4;
        private int bitField0_;
        private String firmwareVersion_ = "";
        private String headphoneIdentifier_ = "";
        private SoundPersonalizationFeatureMetadata soundPersonalization_;
        private VoiceClarityFeatureMetadata voiceClarity_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Metadata, Builder> implements MetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearFirmwareVersion() {
                copyOnWrite();
                ((Metadata) this.instance).clearFirmwareVersion();
                return this;
            }

            public Builder clearHeadphoneIdentifier() {
                copyOnWrite();
                ((Metadata) this.instance).clearHeadphoneIdentifier();
                return this;
            }

            public Builder clearSoundPersonalization() {
                copyOnWrite();
                ((Metadata) this.instance).clearSoundPersonalization();
                return this;
            }

            public Builder clearVoiceClarity() {
                copyOnWrite();
                ((Metadata) this.instance).clearVoiceClarity();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public String getFirmwareVersion() {
                return ((Metadata) this.instance).getFirmwareVersion();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public ByteString getFirmwareVersionBytes() {
                return ((Metadata) this.instance).getFirmwareVersionBytes();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public String getHeadphoneIdentifier() {
                return ((Metadata) this.instance).getHeadphoneIdentifier();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public ByteString getHeadphoneIdentifierBytes() {
                return ((Metadata) this.instance).getHeadphoneIdentifierBytes();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public SoundPersonalizationFeatureMetadata getSoundPersonalization() {
                return ((Metadata) this.instance).getSoundPersonalization();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public VoiceClarityFeatureMetadata getVoiceClarity() {
                return ((Metadata) this.instance).getVoiceClarity();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public boolean hasSoundPersonalization() {
                return ((Metadata) this.instance).hasSoundPersonalization();
            }

            @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
            public boolean hasVoiceClarity() {
                return ((Metadata) this.instance).hasVoiceClarity();
            }

            public Builder mergeSoundPersonalization(SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata) {
                copyOnWrite();
                ((Metadata) this.instance).mergeSoundPersonalization(soundPersonalizationFeatureMetadata);
                return this;
            }

            public Builder mergeVoiceClarity(VoiceClarityFeatureMetadata voiceClarityFeatureMetadata) {
                copyOnWrite();
                ((Metadata) this.instance).mergeVoiceClarity(voiceClarityFeatureMetadata);
                return this;
            }

            public Builder setFirmwareVersion(String str) {
                copyOnWrite();
                ((Metadata) this.instance).setFirmwareVersion(str);
                return this;
            }

            public Builder setFirmwareVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((Metadata) this.instance).setFirmwareVersionBytes(byteString);
                return this;
            }

            public Builder setHeadphoneIdentifier(String str) {
                copyOnWrite();
                ((Metadata) this.instance).setHeadphoneIdentifier(str);
                return this;
            }

            public Builder setHeadphoneIdentifierBytes(ByteString byteString) {
                copyOnWrite();
                ((Metadata) this.instance).setHeadphoneIdentifierBytes(byteString);
                return this;
            }

            public Builder setSoundPersonalization(SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata) {
                copyOnWrite();
                ((Metadata) this.instance).setSoundPersonalization(soundPersonalizationFeatureMetadata);
                return this;
            }

            public Builder setVoiceClarity(VoiceClarityFeatureMetadata voiceClarityFeatureMetadata) {
                copyOnWrite();
                ((Metadata) this.instance).setVoiceClarity(voiceClarityFeatureMetadata);
                return this;
            }

            private Builder() {
                super(Metadata.DEFAULT_INSTANCE);
            }

            public Builder setSoundPersonalization(SoundPersonalizationFeatureMetadata.Builder builder) {
                copyOnWrite();
                ((Metadata) this.instance).setSoundPersonalization(builder.build());
                return this;
            }

            public Builder setVoiceClarity(VoiceClarityFeatureMetadata.Builder builder) {
                copyOnWrite();
                ((Metadata) this.instance).setVoiceClarity(builder.build());
                return this;
            }
        }

        static {
            Metadata metadata = new Metadata();
            DEFAULT_INSTANCE = metadata;
            GeneratedMessageLite.registerDefaultInstance(Metadata.class, metadata);
        }

        private Metadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFirmwareVersion() {
            this.firmwareVersion_ = getDefaultInstance().getFirmwareVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeadphoneIdentifier() {
            this.headphoneIdentifier_ = getDefaultInstance().getHeadphoneIdentifier();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSoundPersonalization() {
            this.soundPersonalization_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVoiceClarity() {
            this.voiceClarity_ = null;
            this.bitField0_ &= -3;
        }

        public static Metadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSoundPersonalization(SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata) {
            soundPersonalizationFeatureMetadata.getClass();
            SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata2 = this.soundPersonalization_;
            if (soundPersonalizationFeatureMetadata2 == null || soundPersonalizationFeatureMetadata2 == SoundPersonalizationFeatureMetadata.getDefaultInstance()) {
                this.soundPersonalization_ = soundPersonalizationFeatureMetadata;
            } else {
                this.soundPersonalization_ = SoundPersonalizationFeatureMetadata.newBuilder(this.soundPersonalization_).mergeFrom(soundPersonalizationFeatureMetadata).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeVoiceClarity(VoiceClarityFeatureMetadata voiceClarityFeatureMetadata) {
            voiceClarityFeatureMetadata.getClass();
            VoiceClarityFeatureMetadata voiceClarityFeatureMetadata2 = this.voiceClarity_;
            if (voiceClarityFeatureMetadata2 == null || voiceClarityFeatureMetadata2 == VoiceClarityFeatureMetadata.getDefaultInstance()) {
                this.voiceClarity_ = voiceClarityFeatureMetadata;
            } else {
                this.voiceClarity_ = VoiceClarityFeatureMetadata.newBuilder(this.voiceClarity_).mergeFrom(voiceClarityFeatureMetadata).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Metadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Metadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Metadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirmwareVersion(String str) {
            str.getClass();
            this.firmwareVersion_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFirmwareVersionBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.firmwareVersion_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeadphoneIdentifier(String str) {
            str.getClass();
            this.headphoneIdentifier_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeadphoneIdentifierBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.headphoneIdentifier_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSoundPersonalization(SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata) {
            soundPersonalizationFeatureMetadata.getClass();
            this.soundPersonalization_ = soundPersonalizationFeatureMetadata;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoiceClarity(VoiceClarityFeatureMetadata voiceClarityFeatureMetadata) {
            voiceClarityFeatureMetadata.getClass();
            this.voiceClarity_ = voiceClarityFeatureMetadata;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Metadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "firmwareVersion_", "headphoneIdentifier_", "soundPersonalization_", "voiceClarity_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Metadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Metadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public String getFirmwareVersion() {
            return this.firmwareVersion_;
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public ByteString getFirmwareVersionBytes() {
            return ByteString.copyFromUtf8(this.firmwareVersion_);
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public String getHeadphoneIdentifier() {
            return this.headphoneIdentifier_;
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public ByteString getHeadphoneIdentifierBytes() {
            return ByteString.copyFromUtf8(this.headphoneIdentifier_);
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public SoundPersonalizationFeatureMetadata getSoundPersonalization() {
            SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata = this.soundPersonalization_;
            return soundPersonalizationFeatureMetadata == null ? SoundPersonalizationFeatureMetadata.getDefaultInstance() : soundPersonalizationFeatureMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public VoiceClarityFeatureMetadata getVoiceClarity() {
            VoiceClarityFeatureMetadata voiceClarityFeatureMetadata = this.voiceClarity_;
            return voiceClarityFeatureMetadata == null ? VoiceClarityFeatureMetadata.getDefaultInstance() : voiceClarityFeatureMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public boolean hasSoundPersonalization() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.MetadataOrBuilder
        public boolean hasVoiceClarity() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(Metadata metadata) {
            return DEFAULT_INSTANCE.createBuilder(metadata);
        }

        public static Metadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Metadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Metadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Metadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Metadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Metadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Metadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Metadata parseFrom(InputStream inputStream) throws IOException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Metadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Metadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Metadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Metadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface MetadataOrBuilder extends MessageLiteOrBuilder {
        String getFirmwareVersion();

        ByteString getFirmwareVersionBytes();

        String getHeadphoneIdentifier();

        ByteString getHeadphoneIdentifierBytes();

        SoundPersonalizationFeatureMetadata getSoundPersonalization();

        VoiceClarityFeatureMetadata getVoiceClarity();

        boolean hasSoundPersonalization();

        boolean hasVoiceClarity();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OutputGain extends GeneratedMessageLite<OutputGain, Builder> implements OutputGainOrBuilder {
        private static final OutputGain DEFAULT_INSTANCE;
        public static final int GAIN_FIELD_NUMBER = 1;
        private static volatile Parser<OutputGain> PARSER;
        private int bitField0_;
        private float gain_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<OutputGain, Builder> implements OutputGainOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearGain() {
                copyOnWrite();
                ((OutputGain) this.instance).clearGain();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.OutputGainOrBuilder
            public float getGain() {
                return ((OutputGain) this.instance).getGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.OutputGainOrBuilder
            public boolean hasGain() {
                return ((OutputGain) this.instance).hasGain();
            }

            public Builder setGain(float f10) {
                copyOnWrite();
                ((OutputGain) this.instance).setGain(f10);
                return this;
            }

            private Builder() {
                super(OutputGain.DEFAULT_INSTANCE);
            }
        }

        static {
            OutputGain outputGain = new OutputGain();
            DEFAULT_INSTANCE = outputGain;
            GeneratedMessageLite.registerDefaultInstance(OutputGain.class, outputGain);
        }

        private OutputGain() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGain() {
            this.bitField0_ &= -2;
            this.gain_ = CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public static OutputGain getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static OutputGain parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutputGain parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OutputGain> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGain(float f10) {
            this.bitField0_ |= 1;
            this.gain_ = f10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new OutputGain();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ခ\u0000", new Object[]{"bitField0_", "gain_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OutputGain> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OutputGain.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.OutputGainOrBuilder
        public float getGain() {
            return this.gain_;
        }

        @Override // io.mimi.proto.v1.MimiProto.OutputGainOrBuilder
        public boolean hasGain() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(OutputGain outputGain) {
            return DEFAULT_INSTANCE.createBuilder(outputGain);
        }

        public static OutputGain parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutputGain parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OutputGain parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OutputGain parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OutputGain parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OutputGain parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OutputGain parseFrom(InputStream inputStream) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutputGain parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OutputGain parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OutputGain parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OutputGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OutputGainOrBuilder extends MessageLiteOrBuilder {
        float getGain();

        boolean hasGain();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OwnVoiceActivityDetector extends GeneratedMessageLite<OwnVoiceActivityDetector, Builder> implements OwnVoiceActivityDetectorOrBuilder {
        public static final int ATTENUATION_FIELD_NUMBER = 2;
        private static final OwnVoiceActivityDetector DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<OwnVoiceActivityDetector> PARSER;
        private int attenuation_;
        private int bitField0_;
        private boolean isEnabled_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<OwnVoiceActivityDetector, Builder> implements OwnVoiceActivityDetectorOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAttenuation() {
                copyOnWrite();
                ((OwnVoiceActivityDetector) this.instance).clearAttenuation();
                return this;
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((OwnVoiceActivityDetector) this.instance).clearIsEnabled();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
            public int getAttenuation() {
                return ((OwnVoiceActivityDetector) this.instance).getAttenuation();
            }

            @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
            public boolean getIsEnabled() {
                return ((OwnVoiceActivityDetector) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
            public boolean hasAttenuation() {
                return ((OwnVoiceActivityDetector) this.instance).hasAttenuation();
            }

            @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
            public boolean hasIsEnabled() {
                return ((OwnVoiceActivityDetector) this.instance).hasIsEnabled();
            }

            public Builder setAttenuation(int i3) {
                copyOnWrite();
                ((OwnVoiceActivityDetector) this.instance).setAttenuation(i3);
                return this;
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((OwnVoiceActivityDetector) this.instance).setIsEnabled(z10);
                return this;
            }

            private Builder() {
                super(OwnVoiceActivityDetector.DEFAULT_INSTANCE);
            }
        }

        static {
            OwnVoiceActivityDetector ownVoiceActivityDetector = new OwnVoiceActivityDetector();
            DEFAULT_INSTANCE = ownVoiceActivityDetector;
            GeneratedMessageLite.registerDefaultInstance(OwnVoiceActivityDetector.class, ownVoiceActivityDetector);
        }

        private OwnVoiceActivityDetector() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAttenuation() {
            this.bitField0_ &= -3;
            this.attenuation_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        public static OwnVoiceActivityDetector getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static OwnVoiceActivityDetector parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OwnVoiceActivityDetector parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OwnVoiceActivityDetector> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAttenuation(int i3) {
            this.bitField0_ |= 2;
            this.attenuation_ = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new OwnVoiceActivityDetector();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဏ\u0001", new Object[]{"bitField0_", "isEnabled_", "attenuation_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OwnVoiceActivityDetector> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OwnVoiceActivityDetector.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
        public int getAttenuation() {
            return this.attenuation_;
        }

        @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
        public boolean hasAttenuation() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.OwnVoiceActivityDetectorOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(OwnVoiceActivityDetector ownVoiceActivityDetector) {
            return DEFAULT_INSTANCE.createBuilder(ownVoiceActivityDetector);
        }

        public static OwnVoiceActivityDetector parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OwnVoiceActivityDetector parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OwnVoiceActivityDetector parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OwnVoiceActivityDetector parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OwnVoiceActivityDetector parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OwnVoiceActivityDetector parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OwnVoiceActivityDetector parseFrom(InputStream inputStream) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OwnVoiceActivityDetector parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OwnVoiceActivityDetector parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OwnVoiceActivityDetector parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OwnVoiceActivityDetector) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OwnVoiceActivityDetectorOrBuilder extends MessageLiteOrBuilder {
        int getAttenuation();

        boolean getIsEnabled();

        boolean hasAttenuation();

        boolean hasIsEnabled();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Personalization extends GeneratedMessageLite<Personalization, Builder> implements PersonalizationOrBuilder {
        private static final Personalization DEFAULT_INSTANCE;
        public static final int INTENSITY_FIELD_NUMBER = 2;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<Personalization> PARSER = null;
        public static final int PRESET_FIELD_NUMBER = 3;
        private int bitField0_;
        private double intensity_;
        private boolean isEnabled_;
        private Preset preset_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Personalization, Builder> implements PersonalizationOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIntensity() {
                copyOnWrite();
                ((Personalization) this.instance).clearIntensity();
                return this;
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((Personalization) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearPreset() {
                copyOnWrite();
                ((Personalization) this.instance).clearPreset();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public double getIntensity() {
                return ((Personalization) this.instance).getIntensity();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public boolean getIsEnabled() {
                return ((Personalization) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public Preset getPreset() {
                return ((Personalization) this.instance).getPreset();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public boolean hasIntensity() {
                return ((Personalization) this.instance).hasIntensity();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public boolean hasIsEnabled() {
                return ((Personalization) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
            public boolean hasPreset() {
                return ((Personalization) this.instance).hasPreset();
            }

            public Builder mergePreset(Preset preset) {
                copyOnWrite();
                ((Personalization) this.instance).mergePreset(preset);
                return this;
            }

            public Builder setIntensity(double d10) {
                copyOnWrite();
                ((Personalization) this.instance).setIntensity(d10);
                return this;
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((Personalization) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setPreset(Preset preset) {
                copyOnWrite();
                ((Personalization) this.instance).setPreset(preset);
                return this;
            }

            private Builder() {
                super(Personalization.DEFAULT_INSTANCE);
            }

            public Builder setPreset(Preset.Builder builder) {
                copyOnWrite();
                ((Personalization) this.instance).setPreset(builder.build());
                return this;
            }
        }

        static {
            Personalization personalization = new Personalization();
            DEFAULT_INSTANCE = personalization;
            GeneratedMessageLite.registerDefaultInstance(Personalization.class, personalization);
        }

        private Personalization() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIntensity() {
            this.bitField0_ &= -3;
            this.intensity_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreset() {
            this.preset_ = null;
            this.bitField0_ &= -5;
        }

        public static Personalization getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePreset(Preset preset) {
            preset.getClass();
            Preset preset2 = this.preset_;
            if (preset2 == null || preset2 == Preset.getDefaultInstance()) {
                this.preset_ = preset;
            } else {
                this.preset_ = Preset.newBuilder(this.preset_).mergeFrom(preset).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Personalization parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Personalization) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Personalization parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Personalization> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIntensity(double d10) {
            this.bitField0_ |= 2;
            this.intensity_ = d10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreset(Preset preset) {
            preset.getClass();
            this.preset_ = preset;
            this.bitField0_ |= 4;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Personalization();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002က\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "isEnabled_", "intensity_", "preset_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Personalization> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Personalization.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public double getIntensity() {
            return this.intensity_;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public Preset getPreset() {
            Preset preset = this.preset_;
            return preset == null ? Preset.getDefaultInstance() : preset;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public boolean hasIntensity() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationOrBuilder
        public boolean hasPreset() {
            return (this.bitField0_ & 4) != 0;
        }

        public static Builder newBuilder(Personalization personalization) {
            return DEFAULT_INSTANCE.createBuilder(personalization);
        }

        public static Personalization parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Personalization) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Personalization parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Personalization parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Personalization parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Personalization parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Personalization parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Personalization parseFrom(InputStream inputStream) throws IOException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Personalization parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Personalization parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Personalization parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Personalization) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class PersonalizationMetadata extends GeneratedMessageLite<PersonalizationMetadata, Builder> implements PersonalizationMetadataOrBuilder {
        private static final PersonalizationMetadata DEFAULT_INSTANCE;
        private static volatile Parser<PersonalizationMetadata> PARSER = null;
        public static final int PURPOSE_FIELD_NUMBER = 1;
        public static final int TECH_LEVEL_FIELD_NUMBER = 2;
        private String purpose_ = "";
        private int techLevel_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<PersonalizationMetadata, Builder> implements PersonalizationMetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearPurpose() {
                copyOnWrite();
                ((PersonalizationMetadata) this.instance).clearPurpose();
                return this;
            }

            public Builder clearTechLevel() {
                copyOnWrite();
                ((PersonalizationMetadata) this.instance).clearTechLevel();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
            public String getPurpose() {
                return ((PersonalizationMetadata) this.instance).getPurpose();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
            public ByteString getPurposeBytes() {
                return ((PersonalizationMetadata) this.instance).getPurposeBytes();
            }

            @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
            public int getTechLevel() {
                return ((PersonalizationMetadata) this.instance).getTechLevel();
            }

            public Builder setPurpose(String str) {
                copyOnWrite();
                ((PersonalizationMetadata) this.instance).setPurpose(str);
                return this;
            }

            public Builder setPurposeBytes(ByteString byteString) {
                copyOnWrite();
                ((PersonalizationMetadata) this.instance).setPurposeBytes(byteString);
                return this;
            }

            public Builder setTechLevel(int i3) {
                copyOnWrite();
                ((PersonalizationMetadata) this.instance).setTechLevel(i3);
                return this;
            }

            private Builder() {
                super(PersonalizationMetadata.DEFAULT_INSTANCE);
            }
        }

        static {
            PersonalizationMetadata personalizationMetadata = new PersonalizationMetadata();
            DEFAULT_INSTANCE = personalizationMetadata;
            GeneratedMessageLite.registerDefaultInstance(PersonalizationMetadata.class, personalizationMetadata);
        }

        private PersonalizationMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPurpose() {
            this.purpose_ = getDefaultInstance().getPurpose();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTechLevel() {
            this.techLevel_ = 0;
        }

        public static PersonalizationMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PersonalizationMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PersonalizationMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PersonalizationMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurpose(String str) {
            str.getClass();
            this.purpose_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPurposeBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.purpose_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTechLevel(int i3) {
            this.techLevel_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PersonalizationMetadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u0004", new Object[]{"purpose_", "techLevel_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PersonalizationMetadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PersonalizationMetadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
        public String getPurpose() {
            return this.purpose_;
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
        public ByteString getPurposeBytes() {
            return ByteString.copyFromUtf8(this.purpose_);
        }

        @Override // io.mimi.proto.v1.MimiProto.PersonalizationMetadataOrBuilder
        public int getTechLevel() {
            return this.techLevel_;
        }

        public static Builder newBuilder(PersonalizationMetadata personalizationMetadata) {
            return DEFAULT_INSTANCE.createBuilder(personalizationMetadata);
        }

        public static PersonalizationMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PersonalizationMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PersonalizationMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PersonalizationMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PersonalizationMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PersonalizationMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PersonalizationMetadata parseFrom(InputStream inputStream) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PersonalizationMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PersonalizationMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PersonalizationMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PersonalizationMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PersonalizationMetadataOrBuilder extends MessageLiteOrBuilder {
        String getPurpose();

        ByteString getPurposeBytes();

        int getTechLevel();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PersonalizationOrBuilder extends MessageLiteOrBuilder {
        double getIntensity();

        boolean getIsEnabled();

        Preset getPreset();

        boolean hasIntensity();

        boolean hasIsEnabled();

        boolean hasPreset();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class PreGain extends GeneratedMessageLite<PreGain, Builder> implements PreGainOrBuilder {
        private static final PreGain DEFAULT_INSTANCE;
        public static final int GAIN_FIELD_NUMBER = 1;
        private static volatile Parser<PreGain> PARSER;
        private int bitField0_;
        private float gain_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<PreGain, Builder> implements PreGainOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearGain() {
                copyOnWrite();
                ((PreGain) this.instance).clearGain();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.PreGainOrBuilder
            public float getGain() {
                return ((PreGain) this.instance).getGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.PreGainOrBuilder
            public boolean hasGain() {
                return ((PreGain) this.instance).hasGain();
            }

            public Builder setGain(float f10) {
                copyOnWrite();
                ((PreGain) this.instance).setGain(f10);
                return this;
            }

            private Builder() {
                super(PreGain.DEFAULT_INSTANCE);
            }
        }

        static {
            PreGain preGain = new PreGain();
            DEFAULT_INSTANCE = preGain;
            GeneratedMessageLite.registerDefaultInstance(PreGain.class, preGain);
        }

        private PreGain() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGain() {
            this.bitField0_ &= -2;
            this.gain_ = CropImageView.DEFAULT_ASPECT_RATIO;
        }

        public static PreGain getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static PreGain parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PreGain) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PreGain parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<PreGain> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGain(float f10) {
            this.bitField0_ |= 1;
            this.gain_ = f10;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PreGain();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ခ\u0000", new Object[]{"bitField0_", "gain_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PreGain> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (PreGain.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.PreGainOrBuilder
        public float getGain() {
            return this.gain_;
        }

        @Override // io.mimi.proto.v1.MimiProto.PreGainOrBuilder
        public boolean hasGain() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(PreGain preGain) {
            return DEFAULT_INSTANCE.createBuilder(preGain);
        }

        public static PreGain parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PreGain) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PreGain parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PreGain parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PreGain parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PreGain parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PreGain parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PreGain parseFrom(InputStream inputStream) throws IOException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PreGain parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PreGain parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PreGain parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PreGain) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PreGainOrBuilder extends MessageLiteOrBuilder {
        float getGain();

        boolean hasGain();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Preset extends GeneratedMessageLite<Preset, Builder> implements PresetOrBuilder {
        private static final Preset DEFAULT_INSTANCE;
        public static final int DEFAULT_PRESET_FIELD_NUMBER = 2;
        public static final int DEFINED_PRESET_FIELD_NUMBER = 1;
        private static volatile Parser<Preset> PARSER;
        private int payloadCase_ = 0;
        private Object payload_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Preset, Builder> implements PresetOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearDefaultPreset() {
                copyOnWrite();
                ((Preset) this.instance).clearDefaultPreset();
                return this;
            }

            public Builder clearDefinedPreset() {
                copyOnWrite();
                ((Preset) this.instance).clearDefinedPreset();
                return this;
            }

            public Builder clearPayload() {
                copyOnWrite();
                ((Preset) this.instance).clearPayload();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public DefaultPreset getDefaultPreset() {
                return ((Preset) this.instance).getDefaultPreset();
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public String getDefinedPreset() {
                return ((Preset) this.instance).getDefinedPreset();
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public ByteString getDefinedPresetBytes() {
                return ((Preset) this.instance).getDefinedPresetBytes();
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public PayloadCase getPayloadCase() {
                return ((Preset) this.instance).getPayloadCase();
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public boolean hasDefaultPreset() {
                return ((Preset) this.instance).hasDefaultPreset();
            }

            @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
            public boolean hasDefinedPreset() {
                return ((Preset) this.instance).hasDefinedPreset();
            }

            public Builder mergeDefaultPreset(DefaultPreset defaultPreset) {
                copyOnWrite();
                ((Preset) this.instance).mergeDefaultPreset(defaultPreset);
                return this;
            }

            public Builder setDefaultPreset(DefaultPreset defaultPreset) {
                copyOnWrite();
                ((Preset) this.instance).setDefaultPreset(defaultPreset);
                return this;
            }

            public Builder setDefinedPreset(String str) {
                copyOnWrite();
                ((Preset) this.instance).setDefinedPreset(str);
                return this;
            }

            public Builder setDefinedPresetBytes(ByteString byteString) {
                copyOnWrite();
                ((Preset) this.instance).setDefinedPresetBytes(byteString);
                return this;
            }

            private Builder() {
                super(Preset.DEFAULT_INSTANCE);
            }

            public Builder setDefaultPreset(DefaultPreset.Builder builder) {
                copyOnWrite();
                ((Preset) this.instance).setDefaultPreset(builder.build());
                return this;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class DefaultPreset extends GeneratedMessageLite<DefaultPreset, Builder> implements DefaultPresetOrBuilder {
            private static final DefaultPreset DEFAULT_INSTANCE;
            private static volatile Parser<DefaultPreset> PARSER;

            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            public static final class Builder extends GeneratedMessageLite.Builder<DefaultPreset, Builder> implements DefaultPresetOrBuilder {
                public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(DefaultPreset.DEFAULT_INSTANCE);
                }
            }

            static {
                DefaultPreset defaultPreset = new DefaultPreset();
                DEFAULT_INSTANCE = defaultPreset;
                GeneratedMessageLite.registerDefaultInstance(DefaultPreset.class, defaultPreset);
            }

            private DefaultPreset() {
            }

            public static DefaultPreset getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static DefaultPreset parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static DefaultPreset parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Parser<DefaultPreset> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
                Parser defaultInstanceBasedParser;
                AnonymousClass1 anonymousClass1 = null;
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                    case 1:
                        return new DefaultPreset();
                    case 2:
                        return new Builder(anonymousClass1);
                    case 3:
                        return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<DefaultPreset> parser = PARSER;
                        if (parser != null) {
                            return parser;
                        }
                        synchronized (DefaultPreset.class) {
                            try {
                                defaultInstanceBasedParser = PARSER;
                                if (defaultInstanceBasedParser == null) {
                                    defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                    PARSER = defaultInstanceBasedParser;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        return defaultInstanceBasedParser;
                    case 6:
                        return (byte) 1;
                    case 7:
                        return null;
                    default:
                        throw new UnsupportedOperationException();
                }
            }

            public static Builder newBuilder(DefaultPreset defaultPreset) {
                return DEFAULT_INSTANCE.createBuilder(defaultPreset);
            }

            public static DefaultPreset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static DefaultPreset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static DefaultPreset parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static DefaultPreset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static DefaultPreset parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static DefaultPreset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static DefaultPreset parseFrom(InputStream inputStream) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static DefaultPreset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static DefaultPreset parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static DefaultPreset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (DefaultPreset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public interface DefaultPresetOrBuilder extends MessageLiteOrBuilder {
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public enum PayloadCase {
            DEFINED_PRESET(1),
            DEFAULT_PRESET(2),
            PAYLOAD_NOT_SET(0);

            private final int value;

            PayloadCase(int i3) {
                this.value = i3;
            }

            public static PayloadCase forNumber(int i3) {
                if (i3 == 0) {
                    return PAYLOAD_NOT_SET;
                }
                if (i3 == 1) {
                    return DEFINED_PRESET;
                }
                if (i3 != 2) {
                    return null;
                }
                return DEFAULT_PRESET;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PayloadCase valueOf(int i3) {
                return forNumber(i3);
            }
        }

        static {
            Preset preset = new Preset();
            DEFAULT_INSTANCE = preset;
            GeneratedMessageLite.registerDefaultInstance(Preset.class, preset);
        }

        private Preset() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaultPreset() {
            if (this.payloadCase_ == 2) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefinedPreset() {
            if (this.payloadCase_ == 1) {
                this.payloadCase_ = 0;
                this.payload_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPayload() {
            this.payloadCase_ = 0;
            this.payload_ = null;
        }

        public static Preset getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDefaultPreset(DefaultPreset defaultPreset) {
            defaultPreset.getClass();
            if (this.payloadCase_ != 2 || this.payload_ == DefaultPreset.getDefaultInstance()) {
                this.payload_ = defaultPreset;
            } else {
                this.payload_ = DefaultPreset.newBuilder((DefaultPreset) this.payload_).mergeFrom(defaultPreset).buildPartial();
            }
            this.payloadCase_ = 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Preset parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Preset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Preset parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Preset> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultPreset(DefaultPreset defaultPreset) {
            defaultPreset.getClass();
            this.payload_ = defaultPreset;
            this.payloadCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefinedPreset(String str) {
            str.getClass();
            this.payloadCase_ = 1;
            this.payload_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefinedPresetBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.payload_ = byteString.toStringUtf8();
            this.payloadCase_ = 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Preset();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȼ\u0000\u0002<\u0000", new Object[]{"payload_", "payloadCase_", DefaultPreset.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Preset> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Preset.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public DefaultPreset getDefaultPreset() {
            return this.payloadCase_ == 2 ? (DefaultPreset) this.payload_ : DefaultPreset.getDefaultInstance();
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public String getDefinedPreset() {
            return this.payloadCase_ == 1 ? (String) this.payload_ : "";
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public ByteString getDefinedPresetBytes() {
            return ByteString.copyFromUtf8(this.payloadCase_ == 1 ? (String) this.payload_ : "");
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public PayloadCase getPayloadCase() {
            return PayloadCase.forNumber(this.payloadCase_);
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public boolean hasDefaultPreset() {
            return this.payloadCase_ == 2;
        }

        @Override // io.mimi.proto.v1.MimiProto.PresetOrBuilder
        public boolean hasDefinedPreset() {
            return this.payloadCase_ == 1;
        }

        public static Builder newBuilder(Preset preset) {
            return DEFAULT_INSTANCE.createBuilder(preset);
        }

        public static Preset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Preset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Preset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Preset parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Preset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Preset parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Preset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Preset parseFrom(InputStream inputStream) throws IOException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Preset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Preset parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Preset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Preset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface PresetOrBuilder extends MessageLiteOrBuilder {
        Preset.DefaultPreset getDefaultPreset();

        String getDefinedPreset();

        ByteString getDefinedPresetBytes();

        Preset.PayloadCase getPayloadCase();

        boolean hasDefaultPreset();

        boolean hasDefinedPreset();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Request extends GeneratedMessageLite<Request, Builder> implements RequestOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        private static final Request DEFAULT_INSTANCE;
        private static volatile Parser<Request> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        private int bitField0_;
        private RequestData data_;
        private int type_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Request, Builder> implements RequestOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearData() {
                copyOnWrite();
                ((Request) this.instance).clearData();
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((Request) this.instance).clearType();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
            public RequestData getData() {
                return ((Request) this.instance).getData();
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
            public RequestType getType() {
                return ((Request) this.instance).getType();
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
            public int getTypeValue() {
                return ((Request) this.instance).getTypeValue();
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
            public boolean hasData() {
                return ((Request) this.instance).hasData();
            }

            public Builder mergeData(RequestData requestData) {
                copyOnWrite();
                ((Request) this.instance).mergeData(requestData);
                return this;
            }

            public Builder setData(RequestData requestData) {
                copyOnWrite();
                ((Request) this.instance).setData(requestData);
                return this;
            }

            public Builder setType(RequestType requestType) {
                copyOnWrite();
                ((Request) this.instance).setType(requestType);
                return this;
            }

            public Builder setTypeValue(int i3) {
                copyOnWrite();
                ((Request) this.instance).setTypeValue(i3);
                return this;
            }

            private Builder() {
                super(Request.DEFAULT_INSTANCE);
            }

            public Builder setData(RequestData.Builder builder) {
                copyOnWrite();
                ((Request) this.instance).setData(builder.build());
                return this;
            }
        }

        static {
            Request request = new Request();
            DEFAULT_INSTANCE = request;
            GeneratedMessageLite.registerDefaultInstance(Request.class, request);
        }

        private Request() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        public static Request getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeData(RequestData requestData) {
            requestData.getClass();
            RequestData requestData2 = this.data_;
            if (requestData2 == null || requestData2 == RequestData.getDefaultInstance()) {
                this.data_ = requestData;
            } else {
                this.data_ = RequestData.newBuilder(this.data_).mergeFrom(requestData).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Request parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Request) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Request parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Request> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(RequestData requestData) {
            requestData.getClass();
            this.data_ = requestData;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(RequestType requestType) {
            this.type_ = requestType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeValue(int i3) {
            this.type_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Request();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000", new Object[]{"bitField0_", "type_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Request> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Request.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
        public RequestData getData() {
            RequestData requestData = this.data_;
            return requestData == null ? RequestData.getDefaultInstance() : requestData;
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
        public RequestType getType() {
            RequestType requestTypeForNumber = RequestType.forNumber(this.type_);
            return requestTypeForNumber == null ? RequestType.UNRECOGNIZED : requestTypeForNumber;
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestOrBuilder
        public boolean hasData() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(Request request) {
            return DEFAULT_INSTANCE.createBuilder(request);
        }

        public static Request parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Request) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Request parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Request parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Request parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Request parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Request parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Request parseFrom(InputStream inputStream) throws IOException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Request parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Request parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Request parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Request) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class RequestData extends GeneratedMessageLite<RequestData, Builder> implements RequestDataOrBuilder {
        private static final RequestData DEFAULT_INSTANCE;
        private static volatile Parser<RequestData> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 1;
        private int bitField0_;
        private State state_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<RequestData, Builder> implements RequestDataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearState() {
                copyOnWrite();
                ((RequestData) this.instance).clearState();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestDataOrBuilder
            public State getState() {
                return ((RequestData) this.instance).getState();
            }

            @Override // io.mimi.proto.v1.MimiProto.RequestDataOrBuilder
            public boolean hasState() {
                return ((RequestData) this.instance).hasState();
            }

            public Builder mergeState(State state) {
                copyOnWrite();
                ((RequestData) this.instance).mergeState(state);
                return this;
            }

            public Builder setState(State state) {
                copyOnWrite();
                ((RequestData) this.instance).setState(state);
                return this;
            }

            private Builder() {
                super(RequestData.DEFAULT_INSTANCE);
            }

            public Builder setState(State.Builder builder) {
                copyOnWrite();
                ((RequestData) this.instance).setState(builder.build());
                return this;
            }
        }

        static {
            RequestData requestData = new RequestData();
            DEFAULT_INSTANCE = requestData;
            GeneratedMessageLite.registerDefaultInstance(RequestData.class, requestData);
        }

        private RequestData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = null;
            this.bitField0_ &= -2;
        }

        public static RequestData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeState(State state) {
            state.getClass();
            State state2 = this.state_;
            if (state2 == null || state2 == State.getDefaultInstance()) {
                this.state_ = state;
            } else {
                this.state_ = State.newBuilder(this.state_).mergeFrom(state).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static RequestData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RequestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<RequestData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(State state) {
            state.getClass();
            this.state_ = state;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new RequestData();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "state_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RequestData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (RequestData.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestDataOrBuilder
        public State getState() {
            State state = this.state_;
            return state == null ? State.getDefaultInstance() : state;
        }

        @Override // io.mimi.proto.v1.MimiProto.RequestDataOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(RequestData requestData) {
            return DEFAULT_INSTANCE.createBuilder(requestData);
        }

        public static RequestData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RequestData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RequestData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RequestData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RequestData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RequestData parseFrom(InputStream inputStream) throws IOException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RequestData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RequestData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RequestData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RequestData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface RequestDataOrBuilder extends MessageLiteOrBuilder {
        State getState();

        boolean hasState();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface RequestOrBuilder extends MessageLiteOrBuilder {
        RequestData getData();

        RequestType getType();

        int getTypeValue();

        boolean hasData();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RequestType implements Internal.EnumLite {
        REQUEST_TYPE_UNSPECIFIED(0),
        REQUEST_TYPE_GET_STATE(1),
        REQUEST_TYPE_UPDATE_STATE(2),
        REQUEST_TYPE_GET_METADATA(3),
        REQUEST_TYPE_RESET(4),
        UNRECOGNIZED(-1);

        public static final int REQUEST_TYPE_GET_METADATA_VALUE = 3;
        public static final int REQUEST_TYPE_GET_STATE_VALUE = 1;
        public static final int REQUEST_TYPE_RESET_VALUE = 4;
        public static final int REQUEST_TYPE_UNSPECIFIED_VALUE = 0;
        public static final int REQUEST_TYPE_UPDATE_STATE_VALUE = 2;
        private static final Internal.EnumLiteMap<RequestType> internalValueMap = new Internal.EnumLiteMap<RequestType>() { // from class: io.mimi.proto.v1.MimiProto.RequestType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public RequestType findValueByNumber(int i3) {
                return RequestType.forNumber(i3);
            }
        };
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class RequestTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new RequestTypeVerifier();

            private RequestTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i3) {
                return RequestType.forNumber(i3) != null;
            }
        }

        RequestType(int i3) {
            this.value = i3;
        }

        public static RequestType forNumber(int i3) {
            if (i3 == 0) {
                return REQUEST_TYPE_UNSPECIFIED;
            }
            if (i3 == 1) {
                return REQUEST_TYPE_GET_STATE;
            }
            if (i3 == 2) {
                return REQUEST_TYPE_UPDATE_STATE;
            }
            if (i3 == 3) {
                return REQUEST_TYPE_GET_METADATA;
            }
            if (i3 != 4) {
                return null;
            }
            return REQUEST_TYPE_RESET;
        }

        public static Internal.EnumLiteMap<RequestType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return RequestTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static RequestType valueOf(int i3) {
            return forNumber(i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Response extends GeneratedMessageLite<Response, Builder> implements ResponseOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final Response DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 2;
        private static volatile Parser<Response> PARSER;
        private int resultCase_ = 0;
        private Object result_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<Response, Builder> implements ResponseOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearData() {
                copyOnWrite();
                ((Response) this.instance).clearData();
                return this;
            }

            public Builder clearError() {
                copyOnWrite();
                ((Response) this.instance).clearError();
                return this;
            }

            public Builder clearResult() {
                copyOnWrite();
                ((Response) this.instance).clearResult();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
            public ResponseData getData() {
                return ((Response) this.instance).getData();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
            public ResponseError getError() {
                return ((Response) this.instance).getError();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
            public ResultCase getResultCase() {
                return ((Response) this.instance).getResultCase();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
            public boolean hasData() {
                return ((Response) this.instance).hasData();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
            public boolean hasError() {
                return ((Response) this.instance).hasError();
            }

            public Builder mergeData(ResponseData responseData) {
                copyOnWrite();
                ((Response) this.instance).mergeData(responseData);
                return this;
            }

            public Builder mergeError(ResponseError responseError) {
                copyOnWrite();
                ((Response) this.instance).mergeError(responseError);
                return this;
            }

            public Builder setData(ResponseData responseData) {
                copyOnWrite();
                ((Response) this.instance).setData(responseData);
                return this;
            }

            public Builder setError(ResponseError responseError) {
                copyOnWrite();
                ((Response) this.instance).setError(responseError);
                return this;
            }

            private Builder() {
                super(Response.DEFAULT_INSTANCE);
            }

            public Builder setData(ResponseData.Builder builder) {
                copyOnWrite();
                ((Response) this.instance).setData(builder.build());
                return this;
            }

            public Builder setError(ResponseError.Builder builder) {
                copyOnWrite();
                ((Response) this.instance).setError(builder.build());
                return this;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public enum ResultCase {
            DATA(1),
            ERROR(2),
            RESULT_NOT_SET(0);

            private final int value;

            ResultCase(int i3) {
                this.value = i3;
            }

            public static ResultCase forNumber(int i3) {
                if (i3 == 0) {
                    return RESULT_NOT_SET;
                }
                if (i3 == 1) {
                    return DATA;
                }
                if (i3 != 2) {
                    return null;
                }
                return ERROR;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ResultCase valueOf(int i3) {
                return forNumber(i3);
            }
        }

        static {
            Response response = new Response();
            DEFAULT_INSTANCE = response;
            GeneratedMessageLite.registerDefaultInstance(Response.class, response);
        }

        private Response() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            if (this.resultCase_ == 1) {
                this.resultCase_ = 0;
                this.result_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearError() {
            if (this.resultCase_ == 2) {
                this.resultCase_ = 0;
                this.result_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResult() {
            this.resultCase_ = 0;
            this.result_ = null;
        }

        public static Response getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeData(ResponseData responseData) {
            responseData.getClass();
            if (this.resultCase_ != 1 || this.result_ == ResponseData.getDefaultInstance()) {
                this.result_ = responseData;
            } else {
                this.result_ = ResponseData.newBuilder((ResponseData) this.result_).mergeFrom(responseData).buildPartial();
            }
            this.resultCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeError(ResponseError responseError) {
            responseError.getClass();
            if (this.resultCase_ != 2 || this.result_ == ResponseError.getDefaultInstance()) {
                this.result_ = responseError;
            } else {
                this.result_ = ResponseError.newBuilder((ResponseError) this.result_).mergeFrom(responseError).buildPartial();
            }
            this.resultCase_ = 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Response parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Response) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Response parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<Response> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ResponseData responseData) {
            responseData.getClass();
            this.result_ = responseData;
            this.resultCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setError(ResponseError responseError) {
            responseError.getClass();
            this.result_ = responseError;
            this.resultCase_ = 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Response();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"result_", "resultCase_", ResponseData.class, ResponseError.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Response> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Response.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
        public ResponseData getData() {
            return this.resultCase_ == 1 ? (ResponseData) this.result_ : ResponseData.getDefaultInstance();
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
        public ResponseError getError() {
            return this.resultCase_ == 2 ? (ResponseError) this.result_ : ResponseError.getDefaultInstance();
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
        public ResultCase getResultCase() {
            return ResultCase.forNumber(this.resultCase_);
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
        public boolean hasData() {
            return this.resultCase_ == 1;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseOrBuilder
        public boolean hasError() {
            return this.resultCase_ == 2;
        }

        public static Builder newBuilder(Response response) {
            return DEFAULT_INSTANCE.createBuilder(response);
        }

        public static Response parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Response parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Response parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Response parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Response parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Response parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Response parseFrom(InputStream inputStream) throws IOException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Response parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Response parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Response parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Response) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ResponseData extends GeneratedMessageLite<ResponseData, Builder> implements ResponseDataOrBuilder {
        private static final ResponseData DEFAULT_INSTANCE;
        public static final int METADATA_FIELD_NUMBER = 2;
        private static volatile Parser<ResponseData> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 1;
        private int bitField0_;
        private Metadata metadata_;
        private State state_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<ResponseData, Builder> implements ResponseDataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearMetadata() {
                copyOnWrite();
                ((ResponseData) this.instance).clearMetadata();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((ResponseData) this.instance).clearState();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
            public Metadata getMetadata() {
                return ((ResponseData) this.instance).getMetadata();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
            public State getState() {
                return ((ResponseData) this.instance).getState();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
            public boolean hasMetadata() {
                return ((ResponseData) this.instance).hasMetadata();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
            public boolean hasState() {
                return ((ResponseData) this.instance).hasState();
            }

            public Builder mergeMetadata(Metadata metadata) {
                copyOnWrite();
                ((ResponseData) this.instance).mergeMetadata(metadata);
                return this;
            }

            public Builder mergeState(State state) {
                copyOnWrite();
                ((ResponseData) this.instance).mergeState(state);
                return this;
            }

            public Builder setMetadata(Metadata metadata) {
                copyOnWrite();
                ((ResponseData) this.instance).setMetadata(metadata);
                return this;
            }

            public Builder setState(State state) {
                copyOnWrite();
                ((ResponseData) this.instance).setState(state);
                return this;
            }

            private Builder() {
                super(ResponseData.DEFAULT_INSTANCE);
            }

            public Builder setMetadata(Metadata.Builder builder) {
                copyOnWrite();
                ((ResponseData) this.instance).setMetadata(builder.build());
                return this;
            }

            public Builder setState(State.Builder builder) {
                copyOnWrite();
                ((ResponseData) this.instance).setState(builder.build());
                return this;
            }
        }

        static {
            ResponseData responseData = new ResponseData();
            DEFAULT_INSTANCE = responseData;
            GeneratedMessageLite.registerDefaultInstance(ResponseData.class, responseData);
        }

        private ResponseData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMetadata() {
            this.metadata_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = null;
            this.bitField0_ &= -2;
        }

        public static ResponseData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMetadata(Metadata metadata) {
            metadata.getClass();
            Metadata metadata2 = this.metadata_;
            if (metadata2 == null || metadata2 == Metadata.getDefaultInstance()) {
                this.metadata_ = metadata;
            } else {
                this.metadata_ = Metadata.newBuilder(this.metadata_).mergeFrom(metadata).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeState(State state) {
            state.getClass();
            State state2 = this.state_;
            if (state2 == null || state2 == State.getDefaultInstance()) {
                this.state_ = state;
            } else {
                this.state_ = State.newBuilder(this.state_).mergeFrom(state).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ResponseData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ResponseData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetadata(Metadata metadata) {
            metadata.getClass();
            this.metadata_ = metadata;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(State state) {
            state.getClass();
            this.state_ = state;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ResponseData();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "state_", "metadata_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResponseData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ResponseData.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
        public Metadata getMetadata() {
            Metadata metadata = this.metadata_;
            return metadata == null ? Metadata.getDefaultInstance() : metadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
        public State getState() {
            State state = this.state_;
            return state == null ? State.getDefaultInstance() : state;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
        public boolean hasMetadata() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseDataOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ResponseData responseData) {
            return DEFAULT_INSTANCE.createBuilder(responseData);
        }

        public static ResponseData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ResponseData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ResponseData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ResponseData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ResponseData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ResponseData parseFrom(InputStream inputStream) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ResponseData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ResponseDataOrBuilder extends MessageLiteOrBuilder {
        Metadata getMetadata();

        State getState();

        boolean hasMetadata();

        boolean hasState();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ResponseError extends GeneratedMessageLite<ResponseError, Builder> implements ResponseErrorOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final ResponseError DEFAULT_INSTANCE;
        public static final int MESSAGE_FIELD_NUMBER = 2;
        private static volatile Parser<ResponseError> PARSER;
        private int bitField0_;
        private int code_;
        private String message_ = "";

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<ResponseError, Builder> implements ResponseErrorOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearCode() {
                copyOnWrite();
                ((ResponseError) this.instance).clearCode();
                return this;
            }

            public Builder clearMessage() {
                copyOnWrite();
                ((ResponseError) this.instance).clearMessage();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
            public ResponseErrorCode getCode() {
                return ((ResponseError) this.instance).getCode();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
            public int getCodeValue() {
                return ((ResponseError) this.instance).getCodeValue();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
            public String getMessage() {
                return ((ResponseError) this.instance).getMessage();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
            public ByteString getMessageBytes() {
                return ((ResponseError) this.instance).getMessageBytes();
            }

            @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
            public boolean hasMessage() {
                return ((ResponseError) this.instance).hasMessage();
            }

            public Builder setCode(ResponseErrorCode responseErrorCode) {
                copyOnWrite();
                ((ResponseError) this.instance).setCode(responseErrorCode);
                return this;
            }

            public Builder setCodeValue(int i3) {
                copyOnWrite();
                ((ResponseError) this.instance).setCodeValue(i3);
                return this;
            }

            public Builder setMessage(String str) {
                copyOnWrite();
                ((ResponseError) this.instance).setMessage(str);
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) {
                copyOnWrite();
                ((ResponseError) this.instance).setMessageBytes(byteString);
                return this;
            }

            private Builder() {
                super(ResponseError.DEFAULT_INSTANCE);
            }
        }

        static {
            ResponseError responseError = new ResponseError();
            DEFAULT_INSTANCE = responseError;
            GeneratedMessageLite.registerDefaultInstance(ResponseError.class, responseError);
        }

        private ResponseError() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.bitField0_ &= -2;
            this.message_ = getDefaultInstance().getMessage();
        }

        public static ResponseError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static ResponseError parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<ResponseError> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(ResponseErrorCode responseErrorCode) {
            this.code_ = responseErrorCode.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCodeValue(int i3) {
            this.code_ = i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.message_ = byteString.toStringUtf8();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ResponseError();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ለ\u0000", new Object[]{"bitField0_", "code_", "message_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResponseError> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ResponseError.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
        public ResponseErrorCode getCode() {
            ResponseErrorCode responseErrorCodeForNumber = ResponseErrorCode.forNumber(this.code_);
            return responseErrorCodeForNumber == null ? ResponseErrorCode.UNRECOGNIZED : responseErrorCodeForNumber;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
        public int getCodeValue() {
            return this.code_;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8(this.message_);
        }

        @Override // io.mimi.proto.v1.MimiProto.ResponseErrorOrBuilder
        public boolean hasMessage() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(ResponseError responseError) {
            return DEFAULT_INSTANCE.createBuilder(responseError);
        }

        public static ResponseError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ResponseError parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ResponseError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ResponseError parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ResponseError parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ResponseError parseFrom(InputStream inputStream) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ResponseError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ResponseError parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ResponseError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ResponseError) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum ResponseErrorCode implements Internal.EnumLite {
        RESPONSE_ERROR_CODE_UNSPECIFIED(0),
        RESPONSE_ERROR_CODE_INVALID_PRESET(1),
        UNRECOGNIZED(-1);

        public static final int RESPONSE_ERROR_CODE_INVALID_PRESET_VALUE = 1;
        public static final int RESPONSE_ERROR_CODE_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<ResponseErrorCode> internalValueMap = new Internal.EnumLiteMap<ResponseErrorCode>() { // from class: io.mimi.proto.v1.MimiProto.ResponseErrorCode.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ResponseErrorCode findValueByNumber(int i3) {
                return ResponseErrorCode.forNumber(i3);
            }
        };
        private final int value;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class ResponseErrorCodeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ResponseErrorCodeVerifier();

            private ResponseErrorCodeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i3) {
                return ResponseErrorCode.forNumber(i3) != null;
            }
        }

        ResponseErrorCode(int i3) {
            this.value = i3;
        }

        public static ResponseErrorCode forNumber(int i3) {
            if (i3 == 0) {
                return RESPONSE_ERROR_CODE_UNSPECIFIED;
            }
            if (i3 != 1) {
                return null;
            }
            return RESPONSE_ERROR_CODE_INVALID_PRESET;
        }

        public static Internal.EnumLiteMap<ResponseErrorCode> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ResponseErrorCodeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ResponseErrorCode valueOf(int i3) {
            return forNumber(i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ResponseErrorOrBuilder extends MessageLiteOrBuilder {
        ResponseErrorCode getCode();

        int getCodeValue();

        String getMessage();

        ByteString getMessageBytes();

        boolean hasMessage();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ResponseOrBuilder extends MessageLiteOrBuilder {
        ResponseData getData();

        ResponseError getError();

        Response.ResultCase getResultCase();

        boolean hasData();

        boolean hasError();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SoundPersonalizationFeature extends GeneratedMessageLite<SoundPersonalizationFeature, Builder> implements SoundPersonalizationFeatureOrBuilder {
        private static final SoundPersonalizationFeature DEFAULT_INSTANCE;
        public static final int MEDIA_FIELD_NUMBER = 1;
        private static volatile Parser<SoundPersonalizationFeature> PARSER = null;
        public static final int VOICE_CALL_FIELD_NUMBER = 2;
        private int bitField0_;
        private Personalization media_;
        private Personalization voiceCall_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<SoundPersonalizationFeature, Builder> implements SoundPersonalizationFeatureOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearMedia() {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).clearMedia();
                return this;
            }

            public Builder clearVoiceCall() {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).clearVoiceCall();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
            public Personalization getMedia() {
                return ((SoundPersonalizationFeature) this.instance).getMedia();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
            public Personalization getVoiceCall() {
                return ((SoundPersonalizationFeature) this.instance).getVoiceCall();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
            public boolean hasMedia() {
                return ((SoundPersonalizationFeature) this.instance).hasMedia();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
            public boolean hasVoiceCall() {
                return ((SoundPersonalizationFeature) this.instance).hasVoiceCall();
            }

            public Builder mergeMedia(Personalization personalization) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).mergeMedia(personalization);
                return this;
            }

            public Builder mergeVoiceCall(Personalization personalization) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).mergeVoiceCall(personalization);
                return this;
            }

            public Builder setMedia(Personalization personalization) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).setMedia(personalization);
                return this;
            }

            public Builder setVoiceCall(Personalization personalization) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).setVoiceCall(personalization);
                return this;
            }

            private Builder() {
                super(SoundPersonalizationFeature.DEFAULT_INSTANCE);
            }

            public Builder setMedia(Personalization.Builder builder) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).setMedia(builder.build());
                return this;
            }

            public Builder setVoiceCall(Personalization.Builder builder) {
                copyOnWrite();
                ((SoundPersonalizationFeature) this.instance).setVoiceCall(builder.build());
                return this;
            }
        }

        static {
            SoundPersonalizationFeature soundPersonalizationFeature = new SoundPersonalizationFeature();
            DEFAULT_INSTANCE = soundPersonalizationFeature;
            GeneratedMessageLite.registerDefaultInstance(SoundPersonalizationFeature.class, soundPersonalizationFeature);
        }

        private SoundPersonalizationFeature() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMedia() {
            this.media_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVoiceCall() {
            this.voiceCall_ = null;
            this.bitField0_ &= -3;
        }

        public static SoundPersonalizationFeature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMedia(Personalization personalization) {
            personalization.getClass();
            Personalization personalization2 = this.media_;
            if (personalization2 == null || personalization2 == Personalization.getDefaultInstance()) {
                this.media_ = personalization;
            } else {
                this.media_ = Personalization.newBuilder(this.media_).mergeFrom(personalization).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeVoiceCall(Personalization personalization) {
            personalization.getClass();
            Personalization personalization2 = this.voiceCall_;
            if (personalization2 == null || personalization2 == Personalization.getDefaultInstance()) {
                this.voiceCall_ = personalization;
            } else {
                this.voiceCall_ = Personalization.newBuilder(this.voiceCall_).mergeFrom(personalization).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SoundPersonalizationFeature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SoundPersonalizationFeature parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SoundPersonalizationFeature> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMedia(Personalization personalization) {
            personalization.getClass();
            this.media_ = personalization;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoiceCall(Personalization personalization) {
            personalization.getClass();
            this.voiceCall_ = personalization;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SoundPersonalizationFeature();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "media_", "voiceCall_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SoundPersonalizationFeature> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SoundPersonalizationFeature.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
        public Personalization getMedia() {
            Personalization personalization = this.media_;
            return personalization == null ? Personalization.getDefaultInstance() : personalization;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
        public Personalization getVoiceCall() {
            Personalization personalization = this.voiceCall_;
            return personalization == null ? Personalization.getDefaultInstance() : personalization;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
        public boolean hasMedia() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureOrBuilder
        public boolean hasVoiceCall() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(SoundPersonalizationFeature soundPersonalizationFeature) {
            return DEFAULT_INSTANCE.createBuilder(soundPersonalizationFeature);
        }

        public static SoundPersonalizationFeature parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SoundPersonalizationFeature parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SoundPersonalizationFeature parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SoundPersonalizationFeature parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SoundPersonalizationFeature parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SoundPersonalizationFeature parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SoundPersonalizationFeature parseFrom(InputStream inputStream) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SoundPersonalizationFeature parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SoundPersonalizationFeature parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SoundPersonalizationFeature parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SoundPersonalizationFeatureMetadata extends GeneratedMessageLite<SoundPersonalizationFeatureMetadata, Builder> implements SoundPersonalizationFeatureMetadataOrBuilder {
        private static final SoundPersonalizationFeatureMetadata DEFAULT_INSTANCE;
        public static final int MEDIA_FIELD_NUMBER = 1;
        private static volatile Parser<SoundPersonalizationFeatureMetadata> PARSER = null;
        public static final int VOICE_CALL_FIELD_NUMBER = 2;
        private int bitField0_;
        private PersonalizationMetadata media_;
        private PersonalizationMetadata voiceCall_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<SoundPersonalizationFeatureMetadata, Builder> implements SoundPersonalizationFeatureMetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearMedia() {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).clearMedia();
                return this;
            }

            public Builder clearVoiceCall() {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).clearVoiceCall();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
            public PersonalizationMetadata getMedia() {
                return ((SoundPersonalizationFeatureMetadata) this.instance).getMedia();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
            public PersonalizationMetadata getVoiceCall() {
                return ((SoundPersonalizationFeatureMetadata) this.instance).getVoiceCall();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
            public boolean hasMedia() {
                return ((SoundPersonalizationFeatureMetadata) this.instance).hasMedia();
            }

            @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
            public boolean hasVoiceCall() {
                return ((SoundPersonalizationFeatureMetadata) this.instance).hasVoiceCall();
            }

            public Builder mergeMedia(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).mergeMedia(personalizationMetadata);
                return this;
            }

            public Builder mergeVoiceCall(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).mergeVoiceCall(personalizationMetadata);
                return this;
            }

            public Builder setMedia(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).setMedia(personalizationMetadata);
                return this;
            }

            public Builder setVoiceCall(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).setVoiceCall(personalizationMetadata);
                return this;
            }

            private Builder() {
                super(SoundPersonalizationFeatureMetadata.DEFAULT_INSTANCE);
            }

            public Builder setMedia(PersonalizationMetadata.Builder builder) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).setMedia(builder.build());
                return this;
            }

            public Builder setVoiceCall(PersonalizationMetadata.Builder builder) {
                copyOnWrite();
                ((SoundPersonalizationFeatureMetadata) this.instance).setVoiceCall(builder.build());
                return this;
            }
        }

        static {
            SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata = new SoundPersonalizationFeatureMetadata();
            DEFAULT_INSTANCE = soundPersonalizationFeatureMetadata;
            GeneratedMessageLite.registerDefaultInstance(SoundPersonalizationFeatureMetadata.class, soundPersonalizationFeatureMetadata);
        }

        private SoundPersonalizationFeatureMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMedia() {
            this.media_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVoiceCall() {
            this.voiceCall_ = null;
            this.bitField0_ &= -3;
        }

        public static SoundPersonalizationFeatureMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMedia(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            PersonalizationMetadata personalizationMetadata2 = this.media_;
            if (personalizationMetadata2 == null || personalizationMetadata2 == PersonalizationMetadata.getDefaultInstance()) {
                this.media_ = personalizationMetadata;
            } else {
                this.media_ = PersonalizationMetadata.newBuilder(this.media_).mergeFrom(personalizationMetadata).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeVoiceCall(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            PersonalizationMetadata personalizationMetadata2 = this.voiceCall_;
            if (personalizationMetadata2 == null || personalizationMetadata2 == PersonalizationMetadata.getDefaultInstance()) {
                this.voiceCall_ = personalizationMetadata;
            } else {
                this.voiceCall_ = PersonalizationMetadata.newBuilder(this.voiceCall_).mergeFrom(personalizationMetadata).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static SoundPersonalizationFeatureMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<SoundPersonalizationFeatureMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMedia(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            this.media_ = personalizationMetadata;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoiceCall(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            this.voiceCall_ = personalizationMetadata;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SoundPersonalizationFeatureMetadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "media_", "voiceCall_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SoundPersonalizationFeatureMetadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SoundPersonalizationFeatureMetadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
        public PersonalizationMetadata getMedia() {
            PersonalizationMetadata personalizationMetadata = this.media_;
            return personalizationMetadata == null ? PersonalizationMetadata.getDefaultInstance() : personalizationMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
        public PersonalizationMetadata getVoiceCall() {
            PersonalizationMetadata personalizationMetadata = this.voiceCall_;
            return personalizationMetadata == null ? PersonalizationMetadata.getDefaultInstance() : personalizationMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
        public boolean hasMedia() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.SoundPersonalizationFeatureMetadataOrBuilder
        public boolean hasVoiceCall() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(SoundPersonalizationFeatureMetadata soundPersonalizationFeatureMetadata) {
            return DEFAULT_INSTANCE.createBuilder(soundPersonalizationFeatureMetadata);
        }

        public static SoundPersonalizationFeatureMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(InputStream inputStream) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SoundPersonalizationFeatureMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SoundPersonalizationFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface SoundPersonalizationFeatureMetadataOrBuilder extends MessageLiteOrBuilder {
        PersonalizationMetadata getMedia();

        PersonalizationMetadata getVoiceCall();

        boolean hasMedia();

        boolean hasVoiceCall();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface SoundPersonalizationFeatureOrBuilder extends MessageLiteOrBuilder {
        Personalization getMedia();

        Personalization getVoiceCall();

        boolean hasMedia();

        boolean hasVoiceCall();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class State extends GeneratedMessageLite<State, Builder> implements StateOrBuilder {
        private static final State DEFAULT_INSTANCE;
        private static volatile Parser<State> PARSER = null;
        public static final int SOUND_PERSONALIZATION_FIELD_NUMBER = 1;
        public static final int VOICE_CLARITY_FIELD_NUMBER = 2;
        private int bitField0_;
        private SoundPersonalizationFeature soundPersonalization_;
        private VoiceClarityFeature voiceClarity_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<State, Builder> implements StateOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearSoundPersonalization() {
                copyOnWrite();
                ((State) this.instance).clearSoundPersonalization();
                return this;
            }

            public Builder clearVoiceClarity() {
                copyOnWrite();
                ((State) this.instance).clearVoiceClarity();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
            public SoundPersonalizationFeature getSoundPersonalization() {
                return ((State) this.instance).getSoundPersonalization();
            }

            @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
            public VoiceClarityFeature getVoiceClarity() {
                return ((State) this.instance).getVoiceClarity();
            }

            @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
            public boolean hasSoundPersonalization() {
                return ((State) this.instance).hasSoundPersonalization();
            }

            @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
            public boolean hasVoiceClarity() {
                return ((State) this.instance).hasVoiceClarity();
            }

            public Builder mergeSoundPersonalization(SoundPersonalizationFeature soundPersonalizationFeature) {
                copyOnWrite();
                ((State) this.instance).mergeSoundPersonalization(soundPersonalizationFeature);
                return this;
            }

            public Builder mergeVoiceClarity(VoiceClarityFeature voiceClarityFeature) {
                copyOnWrite();
                ((State) this.instance).mergeVoiceClarity(voiceClarityFeature);
                return this;
            }

            public Builder setSoundPersonalization(SoundPersonalizationFeature soundPersonalizationFeature) {
                copyOnWrite();
                ((State) this.instance).setSoundPersonalization(soundPersonalizationFeature);
                return this;
            }

            public Builder setVoiceClarity(VoiceClarityFeature voiceClarityFeature) {
                copyOnWrite();
                ((State) this.instance).setVoiceClarity(voiceClarityFeature);
                return this;
            }

            private Builder() {
                super(State.DEFAULT_INSTANCE);
            }

            public Builder setSoundPersonalization(SoundPersonalizationFeature.Builder builder) {
                copyOnWrite();
                ((State) this.instance).setSoundPersonalization(builder.build());
                return this;
            }

            public Builder setVoiceClarity(VoiceClarityFeature.Builder builder) {
                copyOnWrite();
                ((State) this.instance).setVoiceClarity(builder.build());
                return this;
            }
        }

        static {
            State state = new State();
            DEFAULT_INSTANCE = state;
            GeneratedMessageLite.registerDefaultInstance(State.class, state);
        }

        private State() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSoundPersonalization() {
            this.soundPersonalization_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVoiceClarity() {
            this.voiceClarity_ = null;
            this.bitField0_ &= -3;
        }

        public static State getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSoundPersonalization(SoundPersonalizationFeature soundPersonalizationFeature) {
            soundPersonalizationFeature.getClass();
            SoundPersonalizationFeature soundPersonalizationFeature2 = this.soundPersonalization_;
            if (soundPersonalizationFeature2 == null || soundPersonalizationFeature2 == SoundPersonalizationFeature.getDefaultInstance()) {
                this.soundPersonalization_ = soundPersonalizationFeature;
            } else {
                this.soundPersonalization_ = SoundPersonalizationFeature.newBuilder(this.soundPersonalization_).mergeFrom(soundPersonalizationFeature).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeVoiceClarity(VoiceClarityFeature voiceClarityFeature) {
            voiceClarityFeature.getClass();
            VoiceClarityFeature voiceClarityFeature2 = this.voiceClarity_;
            if (voiceClarityFeature2 == null || voiceClarityFeature2 == VoiceClarityFeature.getDefaultInstance()) {
                this.voiceClarity_ = voiceClarityFeature;
            } else {
                this.voiceClarity_ = VoiceClarityFeature.newBuilder(this.voiceClarity_).mergeFrom(voiceClarityFeature).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static State parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (State) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static State parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<State> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSoundPersonalization(SoundPersonalizationFeature soundPersonalizationFeature) {
            soundPersonalizationFeature.getClass();
            this.soundPersonalization_ = soundPersonalizationFeature;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVoiceClarity(VoiceClarityFeature voiceClarityFeature) {
            voiceClarityFeature.getClass();
            this.voiceClarity_ = voiceClarityFeature;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new State();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "soundPersonalization_", "voiceClarity_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<State> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (State.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
        public SoundPersonalizationFeature getSoundPersonalization() {
            SoundPersonalizationFeature soundPersonalizationFeature = this.soundPersonalization_;
            return soundPersonalizationFeature == null ? SoundPersonalizationFeature.getDefaultInstance() : soundPersonalizationFeature;
        }

        @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
        public VoiceClarityFeature getVoiceClarity() {
            VoiceClarityFeature voiceClarityFeature = this.voiceClarity_;
            return voiceClarityFeature == null ? VoiceClarityFeature.getDefaultInstance() : voiceClarityFeature;
        }

        @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
        public boolean hasSoundPersonalization() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.StateOrBuilder
        public boolean hasVoiceClarity() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(State state) {
            return DEFAULT_INSTANCE.createBuilder(state);
        }

        public static State parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static State parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static State parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static State parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static State parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static State parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static State parseFrom(InputStream inputStream) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static State parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static State parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static State parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (State) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface StateOrBuilder extends MessageLiteOrBuilder {
        SoundPersonalizationFeature getSoundPersonalization();

        VoiceClarityFeature getVoiceClarity();

        boolean hasSoundPersonalization();

        boolean hasVoiceClarity();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class TransparencyEqualizer extends GeneratedMessageLite<TransparencyEqualizer, Builder> implements TransparencyEqualizerOrBuilder {
        private static final TransparencyEqualizer DEFAULT_INSTANCE;
        public static final int IS_ENABLED_FIELD_NUMBER = 1;
        private static volatile Parser<TransparencyEqualizer> PARSER = null;
        public static final int PRESET_ID_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean isEnabled_;
        private int presetId_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<TransparencyEqualizer, Builder> implements TransparencyEqualizerOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearIsEnabled() {
                copyOnWrite();
                ((TransparencyEqualizer) this.instance).clearIsEnabled();
                return this;
            }

            public Builder clearPresetId() {
                copyOnWrite();
                ((TransparencyEqualizer) this.instance).clearPresetId();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
            public boolean getIsEnabled() {
                return ((TransparencyEqualizer) this.instance).getIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
            public int getPresetId() {
                return ((TransparencyEqualizer) this.instance).getPresetId();
            }

            @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
            public boolean hasIsEnabled() {
                return ((TransparencyEqualizer) this.instance).hasIsEnabled();
            }

            @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
            public boolean hasPresetId() {
                return ((TransparencyEqualizer) this.instance).hasPresetId();
            }

            public Builder setIsEnabled(boolean z10) {
                copyOnWrite();
                ((TransparencyEqualizer) this.instance).setIsEnabled(z10);
                return this;
            }

            public Builder setPresetId(int i3) {
                copyOnWrite();
                ((TransparencyEqualizer) this.instance).setPresetId(i3);
                return this;
            }

            private Builder() {
                super(TransparencyEqualizer.DEFAULT_INSTANCE);
            }
        }

        static {
            TransparencyEqualizer transparencyEqualizer = new TransparencyEqualizer();
            DEFAULT_INSTANCE = transparencyEqualizer;
            GeneratedMessageLite.registerDefaultInstance(TransparencyEqualizer.class, transparencyEqualizer);
        }

        private TransparencyEqualizer() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsEnabled() {
            this.bitField0_ &= -2;
            this.isEnabled_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPresetId() {
            this.bitField0_ &= -3;
            this.presetId_ = 0;
        }

        public static TransparencyEqualizer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static TransparencyEqualizer parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TransparencyEqualizer parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<TransparencyEqualizer> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsEnabled(boolean z10) {
            this.bitField0_ |= 1;
            this.isEnabled_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPresetId(int i3) {
            this.bitField0_ |= 2;
            this.presetId_ = i3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new TransparencyEqualizer();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"bitField0_", "isEnabled_", "presetId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TransparencyEqualizer> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (TransparencyEqualizer.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
        public boolean getIsEnabled() {
            return this.isEnabled_;
        }

        @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
        public int getPresetId() {
            return this.presetId_;
        }

        @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
        public boolean hasIsEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.TransparencyEqualizerOrBuilder
        public boolean hasPresetId() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(TransparencyEqualizer transparencyEqualizer) {
            return DEFAULT_INSTANCE.createBuilder(transparencyEqualizer);
        }

        public static TransparencyEqualizer parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TransparencyEqualizer parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static TransparencyEqualizer parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static TransparencyEqualizer parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static TransparencyEqualizer parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static TransparencyEqualizer parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static TransparencyEqualizer parseFrom(InputStream inputStream) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static TransparencyEqualizer parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static TransparencyEqualizer parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static TransparencyEqualizer parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TransparencyEqualizer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface TransparencyEqualizerOrBuilder extends MessageLiteOrBuilder {
        boolean getIsEnabled();

        int getPresetId();

        boolean hasIsEnabled();

        boolean hasPresetId();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class VoiceClarityFeature extends GeneratedMessageLite<VoiceClarityFeature, Builder> implements VoiceClarityFeatureOrBuilder {
        public static final int AFC_FIELD_NUMBER = 9;
        public static final int AMBIENT_FIELD_NUMBER = 1;
        public static final int BEAMFORMER_FIELD_NUMBER = 3;
        private static final VoiceClarityFeature DEFAULT_INSTANCE;
        public static final int DENOISER_FIELD_NUMBER = 2;
        public static final int DRC_FIELD_NUMBER = 14;
        public static final int EQUALIZER_FIELD_NUMBER = 5;
        public static final int FBC_FIELD_NUMBER = 13;
        public static final int HOWLING_DETECTOR_FIELD_NUMBER = 10;
        public static final int IMPULSE_AGC_FIELD_NUMBER = 11;
        public static final int IS_RUNNING_FIELD_NUMBER = 15;
        public static final int OUTPUT_GAIN_FIELD_NUMBER = 7;
        public static final int OVAD_FIELD_NUMBER = 12;
        private static volatile Parser<VoiceClarityFeature> PARSER = null;
        public static final int PRE_GAIN_FIELD_NUMBER = 8;
        public static final int TRANSPARENCY_EQUALIZER_FIELD_NUMBER = 6;
        private AFC afc_;
        private Personalization ambient_;
        private Beamformer beamformer_;
        private int bitField0_;
        private Denoiser denoiser_;
        private DRC drc_;
        private Equalizer equalizer_;
        private FBC fbc_;
        private HowlingDetector howlingDetector_;
        private ImpulseAGC impulseAgc_;
        private boolean isRunning_;
        private OutputGain outputGain_;
        private OwnVoiceActivityDetector ovad_;
        private PreGain preGain_;
        private TransparencyEqualizer transparencyEqualizer_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<VoiceClarityFeature, Builder> implements VoiceClarityFeatureOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAfc() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearAfc();
                return this;
            }

            public Builder clearAmbient() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearAmbient();
                return this;
            }

            public Builder clearBeamformer() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearBeamformer();
                return this;
            }

            public Builder clearDenoiser() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearDenoiser();
                return this;
            }

            public Builder clearDrc() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearDrc();
                return this;
            }

            public Builder clearEqualizer() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearEqualizer();
                return this;
            }

            public Builder clearFbc() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearFbc();
                return this;
            }

            public Builder clearHowlingDetector() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearHowlingDetector();
                return this;
            }

            public Builder clearImpulseAgc() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearImpulseAgc();
                return this;
            }

            public Builder clearIsRunning() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearIsRunning();
                return this;
            }

            public Builder clearOutputGain() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearOutputGain();
                return this;
            }

            public Builder clearOvad() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearOvad();
                return this;
            }

            public Builder clearPreGain() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearPreGain();
                return this;
            }

            public Builder clearTransparencyEqualizer() {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).clearTransparencyEqualizer();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public AFC getAfc() {
                return ((VoiceClarityFeature) this.instance).getAfc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public Personalization getAmbient() {
                return ((VoiceClarityFeature) this.instance).getAmbient();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public Beamformer getBeamformer() {
                return ((VoiceClarityFeature) this.instance).getBeamformer();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public Denoiser getDenoiser() {
                return ((VoiceClarityFeature) this.instance).getDenoiser();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public DRC getDrc() {
                return ((VoiceClarityFeature) this.instance).getDrc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public Equalizer getEqualizer() {
                return ((VoiceClarityFeature) this.instance).getEqualizer();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public FBC getFbc() {
                return ((VoiceClarityFeature) this.instance).getFbc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public HowlingDetector getHowlingDetector() {
                return ((VoiceClarityFeature) this.instance).getHowlingDetector();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public ImpulseAGC getImpulseAgc() {
                return ((VoiceClarityFeature) this.instance).getImpulseAgc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean getIsRunning() {
                return ((VoiceClarityFeature) this.instance).getIsRunning();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public OutputGain getOutputGain() {
                return ((VoiceClarityFeature) this.instance).getOutputGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public OwnVoiceActivityDetector getOvad() {
                return ((VoiceClarityFeature) this.instance).getOvad();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public PreGain getPreGain() {
                return ((VoiceClarityFeature) this.instance).getPreGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public TransparencyEqualizer getTransparencyEqualizer() {
                return ((VoiceClarityFeature) this.instance).getTransparencyEqualizer();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasAfc() {
                return ((VoiceClarityFeature) this.instance).hasAfc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasAmbient() {
                return ((VoiceClarityFeature) this.instance).hasAmbient();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasBeamformer() {
                return ((VoiceClarityFeature) this.instance).hasBeamformer();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasDenoiser() {
                return ((VoiceClarityFeature) this.instance).hasDenoiser();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasDrc() {
                return ((VoiceClarityFeature) this.instance).hasDrc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasEqualizer() {
                return ((VoiceClarityFeature) this.instance).hasEqualizer();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasFbc() {
                return ((VoiceClarityFeature) this.instance).hasFbc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasHowlingDetector() {
                return ((VoiceClarityFeature) this.instance).hasHowlingDetector();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasImpulseAgc() {
                return ((VoiceClarityFeature) this.instance).hasImpulseAgc();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasIsRunning() {
                return ((VoiceClarityFeature) this.instance).hasIsRunning();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasOutputGain() {
                return ((VoiceClarityFeature) this.instance).hasOutputGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasOvad() {
                return ((VoiceClarityFeature) this.instance).hasOvad();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasPreGain() {
                return ((VoiceClarityFeature) this.instance).hasPreGain();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
            public boolean hasTransparencyEqualizer() {
                return ((VoiceClarityFeature) this.instance).hasTransparencyEqualizer();
            }

            public Builder mergeAfc(AFC afc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeAfc(afc);
                return this;
            }

            public Builder mergeAmbient(Personalization personalization) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeAmbient(personalization);
                return this;
            }

            public Builder mergeBeamformer(Beamformer beamformer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeBeamformer(beamformer);
                return this;
            }

            public Builder mergeDenoiser(Denoiser denoiser) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeDenoiser(denoiser);
                return this;
            }

            public Builder mergeDrc(DRC drc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeDrc(drc);
                return this;
            }

            public Builder mergeEqualizer(Equalizer equalizer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeEqualizer(equalizer);
                return this;
            }

            public Builder mergeFbc(FBC fbc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeFbc(fbc);
                return this;
            }

            public Builder mergeHowlingDetector(HowlingDetector howlingDetector) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeHowlingDetector(howlingDetector);
                return this;
            }

            public Builder mergeImpulseAgc(ImpulseAGC impulseAGC) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeImpulseAgc(impulseAGC);
                return this;
            }

            public Builder mergeOutputGain(OutputGain outputGain) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeOutputGain(outputGain);
                return this;
            }

            public Builder mergeOvad(OwnVoiceActivityDetector ownVoiceActivityDetector) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeOvad(ownVoiceActivityDetector);
                return this;
            }

            public Builder mergePreGain(PreGain preGain) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergePreGain(preGain);
                return this;
            }

            public Builder mergeTransparencyEqualizer(TransparencyEqualizer transparencyEqualizer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).mergeTransparencyEqualizer(transparencyEqualizer);
                return this;
            }

            public Builder setAfc(AFC afc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setAfc(afc);
                return this;
            }

            public Builder setAmbient(Personalization personalization) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setAmbient(personalization);
                return this;
            }

            public Builder setBeamformer(Beamformer beamformer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setBeamformer(beamformer);
                return this;
            }

            public Builder setDenoiser(Denoiser denoiser) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setDenoiser(denoiser);
                return this;
            }

            public Builder setDrc(DRC drc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setDrc(drc);
                return this;
            }

            public Builder setEqualizer(Equalizer equalizer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setEqualizer(equalizer);
                return this;
            }

            public Builder setFbc(FBC fbc) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setFbc(fbc);
                return this;
            }

            public Builder setHowlingDetector(HowlingDetector howlingDetector) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setHowlingDetector(howlingDetector);
                return this;
            }

            public Builder setImpulseAgc(ImpulseAGC impulseAGC) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setImpulseAgc(impulseAGC);
                return this;
            }

            public Builder setIsRunning(boolean z10) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setIsRunning(z10);
                return this;
            }

            public Builder setOutputGain(OutputGain outputGain) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setOutputGain(outputGain);
                return this;
            }

            public Builder setOvad(OwnVoiceActivityDetector ownVoiceActivityDetector) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setOvad(ownVoiceActivityDetector);
                return this;
            }

            public Builder setPreGain(PreGain preGain) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setPreGain(preGain);
                return this;
            }

            public Builder setTransparencyEqualizer(TransparencyEqualizer transparencyEqualizer) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setTransparencyEqualizer(transparencyEqualizer);
                return this;
            }

            private Builder() {
                super(VoiceClarityFeature.DEFAULT_INSTANCE);
            }

            public Builder setAfc(AFC.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setAfc(builder.build());
                return this;
            }

            public Builder setAmbient(Personalization.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setAmbient(builder.build());
                return this;
            }

            public Builder setBeamformer(Beamformer.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setBeamformer(builder.build());
                return this;
            }

            public Builder setDenoiser(Denoiser.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setDenoiser(builder.build());
                return this;
            }

            public Builder setDrc(DRC.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setDrc(builder.build());
                return this;
            }

            public Builder setEqualizer(Equalizer.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setEqualizer(builder.build());
                return this;
            }

            public Builder setFbc(FBC.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setFbc(builder.build());
                return this;
            }

            public Builder setHowlingDetector(HowlingDetector.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setHowlingDetector(builder.build());
                return this;
            }

            public Builder setImpulseAgc(ImpulseAGC.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setImpulseAgc(builder.build());
                return this;
            }

            public Builder setOutputGain(OutputGain.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setOutputGain(builder.build());
                return this;
            }

            public Builder setOvad(OwnVoiceActivityDetector.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setOvad(builder.build());
                return this;
            }

            public Builder setPreGain(PreGain.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setPreGain(builder.build());
                return this;
            }

            public Builder setTransparencyEqualizer(TransparencyEqualizer.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeature) this.instance).setTransparencyEqualizer(builder.build());
                return this;
            }
        }

        static {
            VoiceClarityFeature voiceClarityFeature = new VoiceClarityFeature();
            DEFAULT_INSTANCE = voiceClarityFeature;
            GeneratedMessageLite.registerDefaultInstance(VoiceClarityFeature.class, voiceClarityFeature);
        }

        private VoiceClarityFeature() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAfc() {
            this.afc_ = null;
            this.bitField0_ &= -257;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAmbient() {
            this.ambient_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBeamformer() {
            this.beamformer_ = null;
            this.bitField0_ &= -9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDenoiser() {
            this.denoiser_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDrc() {
            this.drc_ = null;
            this.bitField0_ &= -8193;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEqualizer() {
            this.equalizer_ = null;
            this.bitField0_ &= -17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFbc() {
            this.fbc_ = null;
            this.bitField0_ &= -4097;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHowlingDetector() {
            this.howlingDetector_ = null;
            this.bitField0_ &= -513;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImpulseAgc() {
            this.impulseAgc_ = null;
            this.bitField0_ &= -1025;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearIsRunning() {
            this.bitField0_ &= -2;
            this.isRunning_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutputGain() {
            this.outputGain_ = null;
            this.bitField0_ &= -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOvad() {
            this.ovad_ = null;
            this.bitField0_ &= -2049;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPreGain() {
            this.preGain_ = null;
            this.bitField0_ &= GifError.ERR_UNKNOWN_CHIP;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTransparencyEqualizer() {
            this.transparencyEqualizer_ = null;
            this.bitField0_ &= -33;
        }

        public static VoiceClarityFeature getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAfc(AFC afc) {
            afc.getClass();
            AFC afc2 = this.afc_;
            if (afc2 == null || afc2 == AFC.getDefaultInstance()) {
                this.afc_ = afc;
            } else {
                this.afc_ = AFC.newBuilder(this.afc_).mergeFrom(afc).buildPartial();
            }
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAmbient(Personalization personalization) {
            personalization.getClass();
            Personalization personalization2 = this.ambient_;
            if (personalization2 == null || personalization2 == Personalization.getDefaultInstance()) {
                this.ambient_ = personalization;
            } else {
                this.ambient_ = Personalization.newBuilder(this.ambient_).mergeFrom(personalization).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBeamformer(Beamformer beamformer) {
            beamformer.getClass();
            Beamformer beamformer2 = this.beamformer_;
            if (beamformer2 == null || beamformer2 == Beamformer.getDefaultInstance()) {
                this.beamformer_ = beamformer;
            } else {
                this.beamformer_ = Beamformer.newBuilder(this.beamformer_).mergeFrom(beamformer).buildPartial();
            }
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDenoiser(Denoiser denoiser) {
            denoiser.getClass();
            Denoiser denoiser2 = this.denoiser_;
            if (denoiser2 == null || denoiser2 == Denoiser.getDefaultInstance()) {
                this.denoiser_ = denoiser;
            } else {
                this.denoiser_ = Denoiser.newBuilder(this.denoiser_).mergeFrom(denoiser).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDrc(DRC drc) {
            drc.getClass();
            DRC drc2 = this.drc_;
            if (drc2 == null || drc2 == DRC.getDefaultInstance()) {
                this.drc_ = drc;
            } else {
                this.drc_ = DRC.newBuilder(this.drc_).mergeFrom(drc).buildPartial();
            }
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeEqualizer(Equalizer equalizer) {
            equalizer.getClass();
            Equalizer equalizer2 = this.equalizer_;
            if (equalizer2 == null || equalizer2 == Equalizer.getDefaultInstance()) {
                this.equalizer_ = equalizer;
            } else {
                this.equalizer_ = Equalizer.newBuilder(this.equalizer_).mergeFrom(equalizer).buildPartial();
            }
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeFbc(FBC fbc) {
            fbc.getClass();
            FBC fbc2 = this.fbc_;
            if (fbc2 == null || fbc2 == FBC.getDefaultInstance()) {
                this.fbc_ = fbc;
            } else {
                this.fbc_ = FBC.newBuilder(this.fbc_).mergeFrom(fbc).buildPartial();
            }
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHowlingDetector(HowlingDetector howlingDetector) {
            howlingDetector.getClass();
            HowlingDetector howlingDetector2 = this.howlingDetector_;
            if (howlingDetector2 == null || howlingDetector2 == HowlingDetector.getDefaultInstance()) {
                this.howlingDetector_ = howlingDetector;
            } else {
                this.howlingDetector_ = HowlingDetector.newBuilder(this.howlingDetector_).mergeFrom(howlingDetector).buildPartial();
            }
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeImpulseAgc(ImpulseAGC impulseAGC) {
            impulseAGC.getClass();
            ImpulseAGC impulseAGC2 = this.impulseAgc_;
            if (impulseAGC2 == null || impulseAGC2 == ImpulseAGC.getDefaultInstance()) {
                this.impulseAgc_ = impulseAGC;
            } else {
                this.impulseAgc_ = ImpulseAGC.newBuilder(this.impulseAgc_).mergeFrom(impulseAGC).buildPartial();
            }
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOutputGain(OutputGain outputGain) {
            outputGain.getClass();
            OutputGain outputGain2 = this.outputGain_;
            if (outputGain2 == null || outputGain2 == OutputGain.getDefaultInstance()) {
                this.outputGain_ = outputGain;
            } else {
                this.outputGain_ = OutputGain.newBuilder(this.outputGain_).mergeFrom(outputGain).buildPartial();
            }
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOvad(OwnVoiceActivityDetector ownVoiceActivityDetector) {
            ownVoiceActivityDetector.getClass();
            OwnVoiceActivityDetector ownVoiceActivityDetector2 = this.ovad_;
            if (ownVoiceActivityDetector2 == null || ownVoiceActivityDetector2 == OwnVoiceActivityDetector.getDefaultInstance()) {
                this.ovad_ = ownVoiceActivityDetector;
            } else {
                this.ovad_ = OwnVoiceActivityDetector.newBuilder(this.ovad_).mergeFrom(ownVoiceActivityDetector).buildPartial();
            }
            this.bitField0_ |= 2048;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePreGain(PreGain preGain) {
            preGain.getClass();
            PreGain preGain2 = this.preGain_;
            if (preGain2 == null || preGain2 == PreGain.getDefaultInstance()) {
                this.preGain_ = preGain;
            } else {
                this.preGain_ = PreGain.newBuilder(this.preGain_).mergeFrom(preGain).buildPartial();
            }
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTransparencyEqualizer(TransparencyEqualizer transparencyEqualizer) {
            transparencyEqualizer.getClass();
            TransparencyEqualizer transparencyEqualizer2 = this.transparencyEqualizer_;
            if (transparencyEqualizer2 == null || transparencyEqualizer2 == TransparencyEqualizer.getDefaultInstance()) {
                this.transparencyEqualizer_ = transparencyEqualizer;
            } else {
                this.transparencyEqualizer_ = TransparencyEqualizer.newBuilder(this.transparencyEqualizer_).mergeFrom(transparencyEqualizer).buildPartial();
            }
            this.bitField0_ |= 32;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static VoiceClarityFeature parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VoiceClarityFeature parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<VoiceClarityFeature> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAfc(AFC afc) {
            afc.getClass();
            this.afc_ = afc;
            this.bitField0_ |= 256;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAmbient(Personalization personalization) {
            personalization.getClass();
            this.ambient_ = personalization;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBeamformer(Beamformer beamformer) {
            beamformer.getClass();
            this.beamformer_ = beamformer;
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDenoiser(Denoiser denoiser) {
            denoiser.getClass();
            this.denoiser_ = denoiser;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDrc(DRC drc) {
            drc.getClass();
            this.drc_ = drc;
            this.bitField0_ |= 8192;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEqualizer(Equalizer equalizer) {
            equalizer.getClass();
            this.equalizer_ = equalizer;
            this.bitField0_ |= 16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFbc(FBC fbc) {
            fbc.getClass();
            this.fbc_ = fbc;
            this.bitField0_ |= 4096;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHowlingDetector(HowlingDetector howlingDetector) {
            howlingDetector.getClass();
            this.howlingDetector_ = howlingDetector;
            this.bitField0_ |= 512;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImpulseAgc(ImpulseAGC impulseAGC) {
            impulseAGC.getClass();
            this.impulseAgc_ = impulseAGC;
            this.bitField0_ |= 1024;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsRunning(boolean z10) {
            this.bitField0_ |= 1;
            this.isRunning_ = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputGain(OutputGain outputGain) {
            outputGain.getClass();
            this.outputGain_ = outputGain;
            this.bitField0_ |= 64;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOvad(OwnVoiceActivityDetector ownVoiceActivityDetector) {
            ownVoiceActivityDetector.getClass();
            this.ovad_ = ownVoiceActivityDetector;
            this.bitField0_ |= 2048;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPreGain(PreGain preGain) {
            preGain.getClass();
            this.preGain_ = preGain;
            this.bitField0_ |= 128;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTransparencyEqualizer(TransparencyEqualizer transparencyEqualizer) {
            transparencyEqualizer.getClass();
            this.transparencyEqualizer_ = transparencyEqualizer;
            this.bitField0_ |= 32;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new VoiceClarityFeature();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဇ\u0000", new Object[]{"bitField0_", "ambient_", "denoiser_", "beamformer_", "equalizer_", "transparencyEqualizer_", "outputGain_", "preGain_", "afc_", "howlingDetector_", "impulseAgc_", "ovad_", "fbc_", "drc_", "isRunning_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<VoiceClarityFeature> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (VoiceClarityFeature.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public AFC getAfc() {
            AFC afc = this.afc_;
            return afc == null ? AFC.getDefaultInstance() : afc;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public Personalization getAmbient() {
            Personalization personalization = this.ambient_;
            return personalization == null ? Personalization.getDefaultInstance() : personalization;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public Beamformer getBeamformer() {
            Beamformer beamformer = this.beamformer_;
            return beamformer == null ? Beamformer.getDefaultInstance() : beamformer;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public Denoiser getDenoiser() {
            Denoiser denoiser = this.denoiser_;
            return denoiser == null ? Denoiser.getDefaultInstance() : denoiser;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public DRC getDrc() {
            DRC drc = this.drc_;
            return drc == null ? DRC.getDefaultInstance() : drc;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public Equalizer getEqualizer() {
            Equalizer equalizer = this.equalizer_;
            return equalizer == null ? Equalizer.getDefaultInstance() : equalizer;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public FBC getFbc() {
            FBC fbc = this.fbc_;
            return fbc == null ? FBC.getDefaultInstance() : fbc;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public HowlingDetector getHowlingDetector() {
            HowlingDetector howlingDetector = this.howlingDetector_;
            return howlingDetector == null ? HowlingDetector.getDefaultInstance() : howlingDetector;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public ImpulseAGC getImpulseAgc() {
            ImpulseAGC impulseAGC = this.impulseAgc_;
            return impulseAGC == null ? ImpulseAGC.getDefaultInstance() : impulseAGC;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean getIsRunning() {
            return this.isRunning_;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public OutputGain getOutputGain() {
            OutputGain outputGain = this.outputGain_;
            return outputGain == null ? OutputGain.getDefaultInstance() : outputGain;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public OwnVoiceActivityDetector getOvad() {
            OwnVoiceActivityDetector ownVoiceActivityDetector = this.ovad_;
            return ownVoiceActivityDetector == null ? OwnVoiceActivityDetector.getDefaultInstance() : ownVoiceActivityDetector;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public PreGain getPreGain() {
            PreGain preGain = this.preGain_;
            return preGain == null ? PreGain.getDefaultInstance() : preGain;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public TransparencyEqualizer getTransparencyEqualizer() {
            TransparencyEqualizer transparencyEqualizer = this.transparencyEqualizer_;
            return transparencyEqualizer == null ? TransparencyEqualizer.getDefaultInstance() : transparencyEqualizer;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasAfc() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasAmbient() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasBeamformer() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasDenoiser() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasDrc() {
            return (this.bitField0_ & 8192) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasEqualizer() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasFbc() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasHowlingDetector() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasImpulseAgc() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasIsRunning() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasOutputGain() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasOvad() {
            return (this.bitField0_ & 2048) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasPreGain() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureOrBuilder
        public boolean hasTransparencyEqualizer() {
            return (this.bitField0_ & 32) != 0;
        }

        public static Builder newBuilder(VoiceClarityFeature voiceClarityFeature) {
            return DEFAULT_INSTANCE.createBuilder(voiceClarityFeature);
        }

        public static VoiceClarityFeature parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VoiceClarityFeature parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static VoiceClarityFeature parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static VoiceClarityFeature parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static VoiceClarityFeature parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static VoiceClarityFeature parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static VoiceClarityFeature parseFrom(InputStream inputStream) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VoiceClarityFeature parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VoiceClarityFeature parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static VoiceClarityFeature parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeature) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class VoiceClarityFeatureMetadata extends GeneratedMessageLite<VoiceClarityFeatureMetadata, Builder> implements VoiceClarityFeatureMetadataOrBuilder {
        public static final int AMBIENT_FIELD_NUMBER = 1;
        private static final VoiceClarityFeatureMetadata DEFAULT_INSTANCE;
        public static final int DENOISER_FIELD_NUMBER = 2;
        private static volatile Parser<VoiceClarityFeatureMetadata> PARSER;
        private PersonalizationMetadata ambient_;
        private int bitField0_;
        private DenoiserMetadata denoiser_;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        public static final class Builder extends GeneratedMessageLite.Builder<VoiceClarityFeatureMetadata, Builder> implements VoiceClarityFeatureMetadataOrBuilder {
            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            public Builder clearAmbient() {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).clearAmbient();
                return this;
            }

            public Builder clearDenoiser() {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).clearDenoiser();
                return this;
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
            public PersonalizationMetadata getAmbient() {
                return ((VoiceClarityFeatureMetadata) this.instance).getAmbient();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
            public DenoiserMetadata getDenoiser() {
                return ((VoiceClarityFeatureMetadata) this.instance).getDenoiser();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
            public boolean hasAmbient() {
                return ((VoiceClarityFeatureMetadata) this.instance).hasAmbient();
            }

            @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
            public boolean hasDenoiser() {
                return ((VoiceClarityFeatureMetadata) this.instance).hasDenoiser();
            }

            public Builder mergeAmbient(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).mergeAmbient(personalizationMetadata);
                return this;
            }

            public Builder mergeDenoiser(DenoiserMetadata denoiserMetadata) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).mergeDenoiser(denoiserMetadata);
                return this;
            }

            public Builder setAmbient(PersonalizationMetadata personalizationMetadata) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).setAmbient(personalizationMetadata);
                return this;
            }

            public Builder setDenoiser(DenoiserMetadata denoiserMetadata) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).setDenoiser(denoiserMetadata);
                return this;
            }

            private Builder() {
                super(VoiceClarityFeatureMetadata.DEFAULT_INSTANCE);
            }

            public Builder setAmbient(PersonalizationMetadata.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).setAmbient(builder.build());
                return this;
            }

            public Builder setDenoiser(DenoiserMetadata.Builder builder) {
                copyOnWrite();
                ((VoiceClarityFeatureMetadata) this.instance).setDenoiser(builder.build());
                return this;
            }
        }

        static {
            VoiceClarityFeatureMetadata voiceClarityFeatureMetadata = new VoiceClarityFeatureMetadata();
            DEFAULT_INSTANCE = voiceClarityFeatureMetadata;
            GeneratedMessageLite.registerDefaultInstance(VoiceClarityFeatureMetadata.class, voiceClarityFeatureMetadata);
        }

        private VoiceClarityFeatureMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAmbient() {
            this.ambient_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDenoiser() {
            this.denoiser_ = null;
            this.bitField0_ &= -3;
        }

        public static VoiceClarityFeatureMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAmbient(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            PersonalizationMetadata personalizationMetadata2 = this.ambient_;
            if (personalizationMetadata2 == null || personalizationMetadata2 == PersonalizationMetadata.getDefaultInstance()) {
                this.ambient_ = personalizationMetadata;
            } else {
                this.ambient_ = PersonalizationMetadata.newBuilder(this.ambient_).mergeFrom(personalizationMetadata).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeDenoiser(DenoiserMetadata denoiserMetadata) {
            denoiserMetadata.getClass();
            DenoiserMetadata denoiserMetadata2 = this.denoiser_;
            if (denoiserMetadata2 == null || denoiserMetadata2 == DenoiserMetadata.getDefaultInstance()) {
                this.denoiser_ = denoiserMetadata;
            } else {
                this.denoiser_ = DenoiserMetadata.newBuilder(this.denoiser_).mergeFrom(denoiserMetadata).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static VoiceClarityFeatureMetadata parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VoiceClarityFeatureMetadata parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<VoiceClarityFeatureMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAmbient(PersonalizationMetadata personalizationMetadata) {
            personalizationMetadata.getClass();
            this.ambient_ = personalizationMetadata;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDenoiser(DenoiserMetadata denoiserMetadata) {
            denoiserMetadata.getClass();
            this.denoiser_ = denoiserMetadata;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            AnonymousClass1 anonymousClass1 = null;
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new VoiceClarityFeatureMetadata();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "ambient_", "denoiser_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<VoiceClarityFeatureMetadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (VoiceClarityFeatureMetadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
        public PersonalizationMetadata getAmbient() {
            PersonalizationMetadata personalizationMetadata = this.ambient_;
            return personalizationMetadata == null ? PersonalizationMetadata.getDefaultInstance() : personalizationMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
        public DenoiserMetadata getDenoiser() {
            DenoiserMetadata denoiserMetadata = this.denoiser_;
            return denoiserMetadata == null ? DenoiserMetadata.getDefaultInstance() : denoiserMetadata;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
        public boolean hasAmbient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // io.mimi.proto.v1.MimiProto.VoiceClarityFeatureMetadataOrBuilder
        public boolean hasDenoiser() {
            return (this.bitField0_ & 2) != 0;
        }

        public static Builder newBuilder(VoiceClarityFeatureMetadata voiceClarityFeatureMetadata) {
            return DEFAULT_INSTANCE.createBuilder(voiceClarityFeatureMetadata);
        }

        public static VoiceClarityFeatureMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VoiceClarityFeatureMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static VoiceClarityFeatureMetadata parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static VoiceClarityFeatureMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static VoiceClarityFeatureMetadata parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static VoiceClarityFeatureMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static VoiceClarityFeatureMetadata parseFrom(InputStream inputStream) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static VoiceClarityFeatureMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static VoiceClarityFeatureMetadata parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static VoiceClarityFeatureMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (VoiceClarityFeatureMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface VoiceClarityFeatureMetadataOrBuilder extends MessageLiteOrBuilder {
        PersonalizationMetadata getAmbient();

        DenoiserMetadata getDenoiser();

        boolean hasAmbient();

        boolean hasDenoiser();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface VoiceClarityFeatureOrBuilder extends MessageLiteOrBuilder {
        AFC getAfc();

        Personalization getAmbient();

        Beamformer getBeamformer();

        Denoiser getDenoiser();

        DRC getDrc();

        Equalizer getEqualizer();

        FBC getFbc();

        HowlingDetector getHowlingDetector();

        ImpulseAGC getImpulseAgc();

        boolean getIsRunning();

        OutputGain getOutputGain();

        OwnVoiceActivityDetector getOvad();

        PreGain getPreGain();

        TransparencyEqualizer getTransparencyEqualizer();

        boolean hasAfc();

        boolean hasAmbient();

        boolean hasBeamformer();

        boolean hasDenoiser();

        boolean hasDrc();

        boolean hasEqualizer();

        boolean hasFbc();

        boolean hasHowlingDetector();

        boolean hasImpulseAgc();

        boolean hasIsRunning();

        boolean hasOutputGain();

        boolean hasOvad();

        boolean hasPreGain();

        boolean hasTransparencyEqualizer();
    }

    private MimiProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
