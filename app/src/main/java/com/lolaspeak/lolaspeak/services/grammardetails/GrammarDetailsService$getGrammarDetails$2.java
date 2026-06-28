package com.lolaspeak.lolaspeak.services.grammardetails;

import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService;
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Credentials;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: GrammarDetailsService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/lolaspeak/lolaspeak/services/grammardetails/model/GrammarDetailsItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService$getGrammarDetails$2", f = "GrammarDetailsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class GrammarDetailsService$getGrammarDetails$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends GrammarDetailsItem>>, Object> {
    final /* synthetic */ String $assignmentText;
    final /* synthetic */ String $language;
    final /* synthetic */ String $sentence;
    final /* synthetic */ String $targetSentence;
    final /* synthetic */ String $task;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GrammarDetailsService$getGrammarDetails$2(String str, String str2, String str3, String str4, String str5, Continuation<? super GrammarDetailsService$getGrammarDetails$2> continuation) {
        super(2, continuation);
        this.$sentence = str;
        this.$targetSentence = str2;
        this.$language = str3;
        this.$task = str4;
        this.$assignmentText = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrammarDetailsService$getGrammarDetails$2(this.$sentence, this.$targetSentence, this.$language, this.$task, this.$assignmentText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends GrammarDetailsItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<GrammarDetailsItem>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<GrammarDetailsItem>> continuation) {
        return ((GrammarDetailsService$getGrammarDetails$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map;
        Map map2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        GrammarDetailsService.GrammarDetailsRequest grammarDetailsRequest = new GrammarDetailsService.GrammarDetailsRequest(this.$sentence, this.$targetSentence, this.$language, this.$task, this.$assignmentText);
        map = GrammarDetailsService.cachedGrammarDetails;
        List list = (List) map.get(grammarDetailsRequest);
        if (list != null) {
            return list;
        }
        Gson create = new GsonBuilder().create();
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = create.toJson(grammarDetailsRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        try {
            Response execute = new OkHttpClient.Builder().connectTimeout(2L, TimeUnit.MINUTES).readTimeout(2L, TimeUnit.MINUTES).writeTimeout(2L, TimeUnit.MINUTES).build().newCall(new Request.Builder().url("http://188.166.94.9:8882/grammar_details").addHeader(HttpHeaders.AUTHORIZATION, Credentials.basic$default("free-speaking-user-13", "free-speaking-user-13-pswd", null, 4, null)).post(companion.create(json, MediaType.INSTANCE.parse("application/json; charset=utf-8"))).build()).execute();
            Type type = new TypeToken<List<? extends GrammarDetailsItem>>() { // from class: com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService$getGrammarDetails$2$listType$1
            }.getType();
            ResponseBody body = execute.body();
            Object fromJson = create.fromJson(body != null ? body.string() : null, type);
            Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
            List list2 = (List) fromJson;
            map2 = GrammarDetailsService.cachedGrammarDetails;
            map2.put(grammarDetailsRequest, list2);
            return list2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
