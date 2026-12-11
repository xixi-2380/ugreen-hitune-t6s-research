package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.A;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC1998d;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1997c;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2000f;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProtoBuf$VersionRequirement extends GeneratedMessageLite implements z {
    public static A PARSER = new Bc.b(18);
    private static final ProtoBuf$VersionRequirement defaultInstance;
    private int bitField0_;
    private int errorCode_;
    private Level level_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int message_;
    private final AbstractC1998d unknownFields;
    private int versionFull_;
    private VersionKind versionKind_;
    private int version_;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Level implements kotlin.reflect.jvm.internal.impl.protobuf.q {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);

        private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new x();
        private final int value;

        Level(int i3, int i10) {
            this.value = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        public final int getNumber() {
            return this.value;
        }

        public static Level valueOf(int i3) {
            if (i3 == 0) {
                return WARNING;
            }
            if (i3 == 1) {
                return ERROR;
            }
            if (i3 != 2) {
                return null;
            }
            return HIDDEN;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum VersionKind implements kotlin.reflect.jvm.internal.impl.protobuf.q {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);

        private static kotlin.reflect.jvm.internal.impl.protobuf.r internalValueMap = new y();
        private final int value;

        VersionKind(int i3, int i10) {
            this.value = i10;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.q
        public final int getNumber() {
            return this.value;
        }

        public static VersionKind valueOf(int i3) {
            if (i3 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i3 == 1) {
                return COMPILER_VERSION;
            }
            if (i3 != 2) {
                return null;
            }
            return API_VERSION;
        }
    }

    static {
        ProtoBuf$VersionRequirement protoBuf$VersionRequirement = new ProtoBuf$VersionRequirement(true);
        defaultInstance = protoBuf$VersionRequirement;
        protoBuf$VersionRequirement.initFields();
    }

    public static ProtoBuf$VersionRequirement getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.version_ = 0;
        this.versionFull_ = 0;
        this.level_ = Level.ERROR;
        this.errorCode_ = 0;
        this.message_ = 0;
        this.versionKind_ = VersionKind.LANGUAGE_VERSION;
    }

    public static w newBuilder(ProtoBuf$VersionRequirement protoBuf$VersionRequirement) {
        w wVarNewBuilder = newBuilder();
        wVarNewBuilder.d(protoBuf$VersionRequirement);
        return wVarNewBuilder;
    }

    public int getErrorCode() {
        return this.errorCode_;
    }

    public Level getLevel() {
        return this.level_;
    }

    public int getMessage() {
        return this.message_;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public A getParserForType() {
        return PARSER;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public int getSerializedSize() {
        int i3 = this.memoizedSerializedSize;
        if (i3 != -1) {
            return i3;
        }
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.version_) : 0;
        if ((this.bitField0_ & 2) == 2) {
            iB += C2000f.b(2, this.versionFull_);
        }
        if ((this.bitField0_ & 4) == 4) {
            iB += C2000f.a(3, this.level_.getNumber());
        }
        if ((this.bitField0_ & 8) == 8) {
            iB += C2000f.b(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) == 16) {
            iB += C2000f.b(5, this.message_);
        }
        if ((this.bitField0_ & 32) == 32) {
            iB += C2000f.a(6, this.versionKind_.getNumber());
        }
        int size = this.unknownFields.size() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public int getVersion() {
        return this.version_;
    }

    public int getVersionFull() {
        return this.versionFull_;
    }

    public VersionKind getVersionKind() {
        return this.versionKind_;
    }

    public boolean hasErrorCode() {
        return (this.bitField0_ & 8) == 8;
    }

    public boolean hasLevel() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean hasMessage() {
        return (this.bitField0_ & 16) == 16;
    }

    public boolean hasVersion() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean hasVersionFull() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasVersionKind() {
        return (this.bitField0_ & 32) == 32;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.z
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public void writeTo(C2000f c2000f) throws IOException {
        getSerializedSize();
        if ((this.bitField0_ & 1) == 1) {
            c2000f.l(1, this.version_);
        }
        if ((this.bitField0_ & 2) == 2) {
            c2000f.l(2, this.versionFull_);
        }
        if ((this.bitField0_ & 4) == 4) {
            c2000f.k(3, this.level_.getNumber());
        }
        if ((this.bitField0_ & 8) == 8) {
            c2000f.l(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) == 16) {
            c2000f.l(5, this.message_);
        }
        if ((this.bitField0_ & 32) == 32) {
            c2000f.k(6, this.versionKind_.getNumber());
        }
        c2000f.p(this.unknownFields);
    }

    public static w newBuilder() {
        w wVar = new w();
        wVar.f34435e = Level.ERROR;
        wVar.f34438h = VersionKind.LANGUAGE_VERSION;
        return wVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public ProtoBuf$VersionRequirement getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public w newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public w toBuilder() {
        return newBuilder(this);
    }

    private ProtoBuf$VersionRequirement(AbstractC2006l abstractC2006l) {
        super(abstractC2006l);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2006l.f34532a;
    }

    private ProtoBuf$VersionRequirement(boolean z10) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private ProtoBuf$VersionRequirement(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        initFields();
        C1997c c1997c = new C1997c();
        C2000f c2000fI = C2000f.i(c1997c, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iM = c1999e.m();
                    if (iM != 0) {
                        if (iM == 8) {
                            this.bitField0_ |= 1;
                            this.version_ = c1999e.j();
                        } else if (iM == 16) {
                            this.bitField0_ |= 2;
                            this.versionFull_ = c1999e.j();
                        } else if (iM == 24) {
                            int iJ = c1999e.j();
                            Level levelValueOf = Level.valueOf(iJ);
                            if (levelValueOf == null) {
                                c2000fI.t(iM);
                                c2000fI.t(iJ);
                            } else {
                                this.bitField0_ |= 4;
                                this.level_ = levelValueOf;
                            }
                        } else if (iM == 32) {
                            this.bitField0_ |= 8;
                            this.errorCode_ = c1999e.j();
                        } else if (iM == 40) {
                            this.bitField0_ |= 16;
                            this.message_ = c1999e.j();
                        } else if (iM != 48) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            int iJ2 = c1999e.j();
                            VersionKind versionKindValueOf = VersionKind.valueOf(iJ2);
                            if (versionKindValueOf == null) {
                                c2000fI.t(iM);
                                c2000fI.t(iJ2);
                            } else {
                                this.bitField0_ |= 32;
                                this.versionKind_ = versionKindValueOf;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        c2000fI.h();
                    } catch (IOException unused) {
                    } finally {
                        this.unknownFields = c1997c.d();
                    }
                    makeExtensionsImmutable();
                    throw th;
                }
            } catch (InvalidProtocolBufferException e10) {
                throw e10.setUnfinishedMessage(this);
            } catch (IOException e11) {
                throw new InvalidProtocolBufferException(e11.getMessage()).setUnfinishedMessage(this);
            }
        }
        try {
            c2000fI.h();
        } catch (IOException unused2) {
        } finally {
            this.unknownFields = c1997c.d();
        }
        makeExtensionsImmutable();
    }
}
