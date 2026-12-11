package kotlin.reflect.jvm.internal.impl.metadata;

import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34433b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$VersionRequirement.Level f34435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProtoBuf$VersionRequirement.VersionKind f34438h;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$VersionRequirement protoBuf$VersionRequirement = null;
        try {
            try {
                d((ProtoBuf$VersionRequirement) ProtoBuf$VersionRequirement.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$VersionRequirement protoBuf$VersionRequirement2 = (ProtoBuf$VersionRequirement) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$VersionRequirement = protoBuf$VersionRequirement2;
                    if (protoBuf$VersionRequirement != null) {
                        d(protoBuf$VersionRequirement);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$VersionRequirement != null) {
                d(protoBuf$VersionRequirement);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((ProtoBuf$VersionRequirement) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final kotlin.reflect.jvm.internal.impl.protobuf.y build() {
        ProtoBuf$VersionRequirement protoBuf$VersionRequirementC = c();
        if (protoBuf$VersionRequirementC.isInitialized()) {
            return protoBuf$VersionRequirementC;
        }
        throw new UninitializedMessageException(protoBuf$VersionRequirementC);
    }

    public final ProtoBuf$VersionRequirement c() {
        ProtoBuf$VersionRequirement protoBuf$VersionRequirement = new ProtoBuf$VersionRequirement(this);
        int i3 = this.f34433b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$VersionRequirement.version_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$VersionRequirement.versionFull_ = this.f34434d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$VersionRequirement.level_ = this.f34435e;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        protoBuf$VersionRequirement.errorCode_ = this.f34436f;
        if ((i3 & 16) == 16) {
            i10 |= 16;
        }
        protoBuf$VersionRequirement.message_ = this.f34437g;
        if ((i3 & 32) == 32) {
            i10 |= 32;
        }
        protoBuf$VersionRequirement.versionKind_ = this.f34438h;
        protoBuf$VersionRequirement.bitField0_ = i10;
        return protoBuf$VersionRequirement;
    }

    public final Object clone() {
        w wVar = new w();
        wVar.f34435e = ProtoBuf$VersionRequirement.Level.ERROR;
        wVar.f34438h = ProtoBuf$VersionRequirement.VersionKind.LANGUAGE_VERSION;
        wVar.d(c());
        return wVar;
    }

    public final void d(ProtoBuf$VersionRequirement protoBuf$VersionRequirement) {
        if (protoBuf$VersionRequirement == ProtoBuf$VersionRequirement.getDefaultInstance()) {
            return;
        }
        if (protoBuf$VersionRequirement.hasVersion()) {
            int version = protoBuf$VersionRequirement.getVersion();
            this.f34433b |= 1;
            this.c = version;
        }
        if (protoBuf$VersionRequirement.hasVersionFull()) {
            int versionFull = protoBuf$VersionRequirement.getVersionFull();
            this.f34433b |= 2;
            this.f34434d = versionFull;
        }
        if (protoBuf$VersionRequirement.hasLevel()) {
            ProtoBuf$VersionRequirement.Level level = protoBuf$VersionRequirement.getLevel();
            level.getClass();
            this.f34433b |= 4;
            this.f34435e = level;
        }
        if (protoBuf$VersionRequirement.hasErrorCode()) {
            int errorCode = protoBuf$VersionRequirement.getErrorCode();
            this.f34433b |= 8;
            this.f34436f = errorCode;
        }
        if (protoBuf$VersionRequirement.hasMessage()) {
            int message = protoBuf$VersionRequirement.getMessage();
            this.f34433b |= 16;
            this.f34437g = message;
        }
        if (protoBuf$VersionRequirement.hasVersionKind()) {
            ProtoBuf$VersionRequirement.VersionKind versionKind = protoBuf$VersionRequirement.getVersionKind();
            versionKind.getClass();
            this.f34433b |= 32;
            this.f34438h = versionKind;
        }
        this.f34532a = this.f34532a.b(protoBuf$VersionRequirement.unknownFields);
    }
}
