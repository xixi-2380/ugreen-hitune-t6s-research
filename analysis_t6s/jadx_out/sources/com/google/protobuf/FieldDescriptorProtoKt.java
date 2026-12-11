package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.protobuf.kotlin.ProtoDslMarker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FieldDescriptorProtoKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FieldDescriptorProtoKt {
    public static final FieldDescriptorProtoKt INSTANCE = new FieldDescriptorProtoKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R$\u0010*\u001a\u00020$2\u0006\u0010%\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u00100\u001a\u00020+2\u0006\u0010%\u001a\u00020+8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00106\u001a\u0002012\u0006\u0010%\u001a\u0002018G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010<\u001a\u0002072\u0006\u0010%\u001a\u0002078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010?\u001a\u00020$2\u0006\u0010%\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b=\u0010'\"\u0004\b>\u0010)R$\u0010B\u001a\u00020$2\u0006\u0010%\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010'\"\u0004\bA\u0010)R$\u0010E\u001a\u00020$2\u0006\u0010%\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010'\"\u0004\bD\u0010)R$\u0010H\u001a\u00020+2\u0006\u0010%\u001a\u00020+8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010-\"\u0004\bG\u0010/R$\u0010K\u001a\u00020$2\u0006\u0010%\u001a\u00020$8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010'\"\u0004\bJ\u0010)R$\u0010Q\u001a\u00020L2\u0006\u0010%\u001a\u00020L8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0017\u0010T\u001a\u0004\u0018\u00010L*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bR\u0010SR$\u0010X\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010\u000e\"\u0004\bV\u0010W¨\u0006Z"}, d2 = {"Lcom/google/protobuf/FieldDescriptorProtoKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto;", "Lkotlin/m;", "clearName", "()V", "", "hasName", "()Z", "clearNumber", "hasNumber", "clearLabel", "hasLabel", "clearType", "hasType", "clearTypeName", "hasTypeName", "clearExtendee", "hasExtendee", "clearDefaultValue", "hasDefaultValue", "clearOneofIndex", "hasOneofIndex", "clearJsonName", "hasJsonName", "clearOptions", "hasOptions", "clearProto3Optional", "hasProto3Optional", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Builder;", "", TmpConstant.PROPERTY_VALUE, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "", "getNumber", "()I", "setNumber", "(I)V", "number", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Label;", "getLabel", "()Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Label;", "setLabel", "(Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Label;)V", AnnotatedPrivateKey.LABEL, "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Type;", "getType", "()Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Type;", "setType", "(Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Type;)V", "type", "getTypeName", "setTypeName", "typeName", "getExtendee", "setExtendee", "extendee", "getDefaultValue", "setDefaultValue", "defaultValue", "getOneofIndex", "setOneofIndex", "oneofIndex", "getJsonName", "setJsonName", "jsonName", "Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "getOptions", "()Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "setOptions", "(Lcom/google/protobuf/DescriptorProtos$FieldOptions;)V", "options", "getOptionsOrNull", "(Lcom/google/protobuf/FieldDescriptorProtoKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$FieldOptions;", "optionsOrNull", "getProto3Optional", "setProto3Optional", "(Z)V", "proto3Optional", "Companion", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FieldDescriptorProto.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FieldDescriptorProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FieldDescriptorProtoKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FieldDescriptorProto.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FieldDescriptorProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ DescriptorProtos.FieldDescriptorProto _build() {
            DescriptorProtos.FieldDescriptorProto fieldDescriptorProtoBuild = this._builder.build();
            h.f(fieldDescriptorProtoBuild, "build(...)");
            return fieldDescriptorProtoBuild;
        }

        public final void clearDefaultValue() {
            this._builder.clearDefaultValue();
        }

        public final void clearExtendee() {
            this._builder.clearExtendee();
        }

        public final void clearJsonName() {
            this._builder.clearJsonName();
        }

        public final void clearLabel() {
            this._builder.clearLabel();
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearNumber() {
            this._builder.clearNumber();
        }

        public final void clearOneofIndex() {
            this._builder.clearOneofIndex();
        }

        public final void clearOptions() {
            this._builder.clearOptions();
        }

        public final void clearProto3Optional() {
            this._builder.clearProto3Optional();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearTypeName() {
            this._builder.clearTypeName();
        }

        public final String getDefaultValue() {
            String defaultValue = this._builder.getDefaultValue();
            h.f(defaultValue, "getDefaultValue(...)");
            return defaultValue;
        }

        public final String getExtendee() {
            String extendee = this._builder.getExtendee();
            h.f(extendee, "getExtendee(...)");
            return extendee;
        }

        public final String getJsonName() {
            String jsonName = this._builder.getJsonName();
            h.f(jsonName, "getJsonName(...)");
            return jsonName;
        }

        public final DescriptorProtos.FieldDescriptorProto.Label getLabel() {
            DescriptorProtos.FieldDescriptorProto.Label label = this._builder.getLabel();
            h.f(label, "getLabel(...)");
            return label;
        }

        public final String getName() {
            String name = this._builder.getName();
            h.f(name, "getName(...)");
            return name;
        }

        public final int getNumber() {
            return this._builder.getNumber();
        }

        public final int getOneofIndex() {
            return this._builder.getOneofIndex();
        }

        public final DescriptorProtos.FieldOptions getOptions() {
            DescriptorProtos.FieldOptions options = this._builder.getOptions();
            h.f(options, "getOptions(...)");
            return options;
        }

        public final DescriptorProtos.FieldOptions getOptionsOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return FieldDescriptorProtoKtKt.getOptionsOrNull(dsl._builder);
        }

        public final boolean getProto3Optional() {
            return this._builder.getProto3Optional();
        }

        public final DescriptorProtos.FieldDescriptorProto.Type getType() {
            DescriptorProtos.FieldDescriptorProto.Type type = this._builder.getType();
            h.f(type, "getType(...)");
            return type;
        }

        public final String getTypeName() {
            String typeName = this._builder.getTypeName();
            h.f(typeName, "getTypeName(...)");
            return typeName;
        }

        public final boolean hasDefaultValue() {
            return this._builder.hasDefaultValue();
        }

        public final boolean hasExtendee() {
            return this._builder.hasExtendee();
        }

        public final boolean hasJsonName() {
            return this._builder.hasJsonName();
        }

        public final boolean hasLabel() {
            return this._builder.hasLabel();
        }

        public final boolean hasName() {
            return this._builder.hasName();
        }

        public final boolean hasNumber() {
            return this._builder.hasNumber();
        }

        public final boolean hasOneofIndex() {
            return this._builder.hasOneofIndex();
        }

        public final boolean hasOptions() {
            return this._builder.hasOptions();
        }

        public final boolean hasProto3Optional() {
            return this._builder.hasProto3Optional();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final boolean hasTypeName() {
            return this._builder.hasTypeName();
        }

        public final void setDefaultValue(String value) {
            h.g(value, "value");
            this._builder.setDefaultValue(value);
        }

        public final void setExtendee(String value) {
            h.g(value, "value");
            this._builder.setExtendee(value);
        }

        public final void setJsonName(String value) {
            h.g(value, "value");
            this._builder.setJsonName(value);
        }

        public final void setLabel(DescriptorProtos.FieldDescriptorProto.Label value) {
            h.g(value, "value");
            this._builder.setLabel(value);
        }

        public final void setName(String value) {
            h.g(value, "value");
            this._builder.setName(value);
        }

        public final void setNumber(int i3) {
            this._builder.setNumber(i3);
        }

        public final void setOneofIndex(int i3) {
            this._builder.setOneofIndex(i3);
        }

        public final void setOptions(DescriptorProtos.FieldOptions value) {
            h.g(value, "value");
            this._builder.setOptions(value);
        }

        public final void setProto3Optional(boolean z10) {
            this._builder.setProto3Optional(z10);
        }

        public final void setType(DescriptorProtos.FieldDescriptorProto.Type value) {
            h.g(value, "value");
            this._builder.setType(value);
        }

        public final void setTypeName(String value) {
            h.g(value, "value");
            this._builder.setTypeName(value);
        }

        private Dsl(DescriptorProtos.FieldDescriptorProto.Builder builder) {
            this._builder = builder;
        }
    }

    private FieldDescriptorProtoKt() {
    }
}
