package com.google.protobuf;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl;", "Lkotlin/m;", "block", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "-initializefileDescriptorProto", "(Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "fileDescriptorProto", "copy", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;Lkotlin/jvm/functions/Function1;)Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProtoOrBuilder;", "Lcom/google/protobuf/DescriptorProtos$FileOptions;", "getOptionsOrNull", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorProtoOrBuilder;)Lcom/google/protobuf/DescriptorProtos$FileOptions;", "optionsOrNull", "Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;", "getSourceCodeInfoOrNull", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorProtoOrBuilder;)Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;", "sourceCodeInfoOrNull", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class FileDescriptorProtoKtKt {
    /* JADX INFO: renamed from: -initializefileDescriptorProto, reason: not valid java name */
    public static final DescriptorProtos.FileDescriptorProto m445initializefileDescriptorProto(Function1 block) {
        h.g(block, "block");
        FileDescriptorProtoKt.Dsl.Companion companion = FileDescriptorProtoKt.Dsl.INSTANCE;
        DescriptorProtos.FileDescriptorProto.Builder builderNewBuilder = DescriptorProtos.FileDescriptorProto.newBuilder();
        h.f(builderNewBuilder, "newBuilder(...)");
        FileDescriptorProtoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FileDescriptorProto copy(DescriptorProtos.FileDescriptorProto fileDescriptorProto, Function1 block) {
        h.g(fileDescriptorProto, "<this>");
        h.g(block, "block");
        FileDescriptorProtoKt.Dsl.Companion companion = FileDescriptorProtoKt.Dsl.INSTANCE;
        DescriptorProtos.FileDescriptorProto.Builder builder = fileDescriptorProto.toBuilder();
        h.f(builder, "toBuilder(...)");
        FileDescriptorProtoKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DescriptorProtos.FileOptions getOptionsOrNull(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder) {
        h.g(fileDescriptorProtoOrBuilder, "<this>");
        if (fileDescriptorProtoOrBuilder.hasOptions()) {
            return fileDescriptorProtoOrBuilder.getOptions();
        }
        return null;
    }

    public static final DescriptorProtos.SourceCodeInfo getSourceCodeInfoOrNull(DescriptorProtos.FileDescriptorProtoOrBuilder fileDescriptorProtoOrBuilder) {
        h.g(fileDescriptorProtoOrBuilder, "<this>");
        if (fileDescriptorProtoOrBuilder.hasSourceCodeInfo()) {
            return fileDescriptorProtoOrBuilder.getSourceCodeInfo();
        }
        return null;
    }
}
