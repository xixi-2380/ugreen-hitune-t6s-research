package kotlin.reflect.jvm.internal.impl.metadata.jvm;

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
public final class JvmProtoBuf$JvmMethodSignature extends GeneratedMessageLite implements z {
    public static A PARSER = new Bc.b(21);
    private static final JvmProtoBuf$JvmMethodSignature defaultInstance;
    private int bitField0_;
    private int desc_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private final AbstractC1998d unknownFields;

    static {
        JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature = new JvmProtoBuf$JvmMethodSignature(true);
        defaultInstance = jvmProtoBuf$JvmMethodSignature;
        jvmProtoBuf$JvmMethodSignature.initFields();
    }

    public static JvmProtoBuf$JvmMethodSignature getDefaultInstance() {
        return defaultInstance;
    }

    private void initFields() {
        this.name_ = 0;
        this.desc_ = 0;
    }

    public static Ec.c newBuilder(JvmProtoBuf$JvmMethodSignature jvmProtoBuf$JvmMethodSignature) {
        Ec.c cVarNewBuilder = newBuilder();
        cVarNewBuilder.d(jvmProtoBuf$JvmMethodSignature);
        return cVarNewBuilder;
    }

    public int getDesc() {
        return this.desc_;
    }

    public int getName() {
        return this.name_;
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
        int iB = (this.bitField0_ & 1) == 1 ? C2000f.b(1, this.name_) : 0;
        if ((this.bitField0_ & 2) == 2) {
            iB += C2000f.b(2, this.desc_);
        }
        int size = this.unknownFields.size() + iB;
        this.memoizedSerializedSize = size;
        return size;
    }

    public boolean hasDesc() {
        return (this.bitField0_ & 2) == 2;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) == 1;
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
            c2000f.l(1, this.name_);
        }
        if ((this.bitField0_ & 2) == 2) {
            c2000f.l(2, this.desc_);
        }
        c2000f.p(this.unknownFields);
    }

    public static Ec.c newBuilder() {
        return new Ec.c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
    public JvmProtoBuf$JvmMethodSignature getDefaultInstanceForType() {
        return defaultInstance;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Ec.c newBuilderForType() {
        return newBuilder();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite, kotlin.reflect.jvm.internal.impl.protobuf.y
    public Ec.c toBuilder() {
        return newBuilder(this);
    }

    private JvmProtoBuf$JvmMethodSignature(AbstractC2006l abstractC2006l) {
        super(abstractC2006l);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = abstractC2006l.f34532a;
    }

    private JvmProtoBuf$JvmMethodSignature(boolean z10) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = AbstractC1998d.f34511a;
    }

    private JvmProtoBuf$JvmMethodSignature(C1999e c1999e, C2002h c2002h) throws InvalidProtocolBufferException {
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
                            this.name_ = c1999e.j();
                        } else if (iM != 16) {
                            if (!parseUnknownField(c1999e, c2000fI, c2002h, iM)) {
                            }
                        } else {
                            this.bitField0_ |= 2;
                            this.desc_ = c1999e.j();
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
