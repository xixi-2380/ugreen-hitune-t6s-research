package io.mimi.sdk.core.api.group;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.m;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\f\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000bJ-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\b\b\u0001\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\b\b\u0001\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0015J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0001\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\u0016\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\b\b\u0001\u0010\f\u001a\u00020\b2\u000e\b\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\b\b\u0001\u0010\u001c\u001a\u00020\u001b2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\bH§@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lio/mimi/sdk/core/api/group/GroupsApi;", "", "Lretrofit2/Response;", "Lio/mimi/sdk/core/api/group/MimiGroupDto;", "createGroup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/group/MimiGroupsResponseDto;", "getGroups", "", "id", "getGroup", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "groupId", "Lkotlin/m;", "deleteGroup", "Lio/mimi/sdk/core/api/group/AddAliasUserGroupMemberRequestDto;", "member", "Lio/mimi/sdk/core/api/group/MimiGroupMemberDto;", "addGroupMember", "(Ljava/lang/String;Lio/mimi/sdk/core/api/group/AddAliasUserGroupMemberRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/group/AddMimiUserGroupMemberRequestDto;", "(Ljava/lang/String;Lio/mimi/sdk/core/api/group/AddMimiUserGroupMemberRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "memberId", "deleteGroupMember", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "members", "", "techLevel", "info", "Lio/mimi/sdk/core/api/group/GroupPersonalizationResponseDto;", "fetchGroupPreset", "(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GroupsApi {
    @POST("personalization/groups/{id}/members")
    Object addGroupMember(@Path("id") String str, @Body AddAliasUserGroupMemberRequestDto addAliasUserGroupMemberRequestDto, Continuation<? super Response<MimiGroupMemberDto>> continuation);

    @POST("personalization/groups/{id}/members")
    Object addGroupMember(@Path("id") String str, @Body AddMimiUserGroupMemberRequestDto addMimiUserGroupMemberRequestDto, Continuation<? super Response<MimiGroupMemberDto>> continuation);

    @POST("personalization/groups")
    Object createGroup(Continuation<? super Response<MimiGroupDto>> continuation);

    @DELETE("personalization/groups/{id}")
    Object deleteGroup(@Path("id") String str, Continuation<? super Response<m>> continuation);

    @DELETE("personalization/groups/{id}/members/{memberId}")
    Object deleteGroupMember(@Path("id") String str, @Path("memberId") String str2, Continuation<? super Response<m>> continuation);

    @GET("personalization/groups/{id}/preset")
    Object fetchGroupPreset(@Path("id") String str, @Query("members[]") List<String> list, @Query("techLevel") int i3, @Query("info") String str2, Continuation<? super Response<GroupPersonalizationResponseDto>> continuation);

    @GET("personalization/groups/{id}")
    Object getGroup(@Path("id") String str, Continuation<? super Response<MimiGroupDto>> continuation);

    @GET("personalization/groups")
    Object getGroups(Continuation<? super Response<MimiGroupsResponseDto>> continuation);
}
