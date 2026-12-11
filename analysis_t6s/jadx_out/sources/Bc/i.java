package Bc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$StringTable;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2007m;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.x;
import kotlin.reflect.jvm.internal.impl.protobuf.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC2007m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$StringTable f455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProtoBuf$QualifiedNameTable f456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProtoBuf$Package f457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f458h;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        ProtoBuf$PackageFragment protoBuf$PackageFragment = null;
        try {
            try {
                e((ProtoBuf$PackageFragment) ProtoBuf$PackageFragment.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                ProtoBuf$PackageFragment protoBuf$PackageFragment2 = (ProtoBuf$PackageFragment) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    protoBuf$PackageFragment = protoBuf$PackageFragment2;
                    if (protoBuf$PackageFragment != null) {
                        e(protoBuf$PackageFragment);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (protoBuf$PackageFragment != null) {
                e(protoBuf$PackageFragment);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        e((ProtoBuf$PackageFragment) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        ProtoBuf$PackageFragment protoBuf$PackageFragmentD = d();
        if (protoBuf$PackageFragmentD.isInitialized()) {
            return protoBuf$PackageFragmentD;
        }
        throw new UninitializedMessageException(protoBuf$PackageFragmentD);
    }

    public final Object clone() {
        i iVar = new i();
        iVar.f455e = ProtoBuf$StringTable.getDefaultInstance();
        iVar.f456f = ProtoBuf$QualifiedNameTable.getDefaultInstance();
        iVar.f457g = ProtoBuf$Package.getDefaultInstance();
        iVar.f458h = Collections.EMPTY_LIST;
        iVar.e(d());
        return iVar;
    }

    public final ProtoBuf$PackageFragment d() {
        ProtoBuf$PackageFragment protoBuf$PackageFragment = new ProtoBuf$PackageFragment(this);
        int i3 = this.f454d;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        protoBuf$PackageFragment.strings_ = this.f455e;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        protoBuf$PackageFragment.qualifiedNames_ = this.f456f;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        protoBuf$PackageFragment.package_ = this.f457g;
        if ((this.f454d & 8) == 8) {
            this.f458h = Collections.unmodifiableList(this.f458h);
            this.f454d &= -9;
        }
        protoBuf$PackageFragment.class__ = this.f458h;
        protoBuf$PackageFragment.bitField0_ = i10;
        return protoBuf$PackageFragment;
    }

    public final void e(ProtoBuf$PackageFragment protoBuf$PackageFragment) {
        if (protoBuf$PackageFragment == ProtoBuf$PackageFragment.getDefaultInstance()) {
            return;
        }
        if (protoBuf$PackageFragment.hasStrings()) {
            ProtoBuf$StringTable strings = protoBuf$PackageFragment.getStrings();
            if ((this.f454d & 1) != 1 || this.f455e == ProtoBuf$StringTable.getDefaultInstance()) {
                this.f455e = strings;
            } else {
                k kVarNewBuilder = ProtoBuf$StringTable.newBuilder(this.f455e);
                kVarNewBuilder.d(strings);
                this.f455e = kVarNewBuilder.c();
            }
            this.f454d |= 1;
        }
        if (protoBuf$PackageFragment.hasQualifiedNames()) {
            ProtoBuf$QualifiedNameTable qualifiedNames = protoBuf$PackageFragment.getQualifiedNames();
            if ((this.f454d & 2) != 2 || this.f456f == ProtoBuf$QualifiedNameTable.getDefaultInstance()) {
                this.f456f = qualifiedNames;
            } else {
                kotlin.reflect.jvm.internal.impl.metadata.m mVarNewBuilder = ProtoBuf$QualifiedNameTable.newBuilder(this.f456f);
                mVarNewBuilder.d(qualifiedNames);
                this.f456f = mVarNewBuilder.c();
            }
            this.f454d |= 2;
        }
        if (protoBuf$PackageFragment.hasPackage()) {
            ProtoBuf$Package protoBuf$Package = protoBuf$PackageFragment.getPackage();
            if ((this.f454d & 4) != 4 || this.f457g == ProtoBuf$Package.getDefaultInstance()) {
                this.f457g = protoBuf$Package;
            } else {
                h hVarNewBuilder = ProtoBuf$Package.newBuilder(this.f457g);
                hVarNewBuilder.e(protoBuf$Package);
                this.f457g = hVarNewBuilder.d();
            }
            this.f454d |= 4;
        }
        if (!protoBuf$PackageFragment.class__.isEmpty()) {
            if (this.f458h.isEmpty()) {
                this.f458h = protoBuf$PackageFragment.class__;
                this.f454d &= -9;
            } else {
                if ((this.f454d & 8) != 8) {
                    this.f458h = new ArrayList(this.f458h);
                    this.f454d |= 8;
                }
                this.f458h.addAll(protoBuf$PackageFragment.class__);
            }
        }
        c(protoBuf$PackageFragment);
        this.f34532a = this.f34532a.b(protoBuf$PackageFragment.unknownFields);
    }
}
