package com.lolaspeak.lolaspeak.extensions;

import android.util.Log;
import com.danikula.videocache.HttpProxyCacheServer;
import java.io.InputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HttpProxyCacheServerExt.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.extensions.HttpProxyCacheServerExtKt$cacheUrlAsync$2", f = "HttpProxyCacheServerExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes3.dex */
final class HttpProxyCacheServerExtKt$cacheUrlAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
    final /* synthetic */ HttpProxyCacheServer $this_cacheUrlAsync;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpProxyCacheServerExtKt$cacheUrlAsync$2(String str, HttpProxyCacheServer httpProxyCacheServer, Continuation<? super HttpProxyCacheServerExtKt$cacheUrlAsync$2> continuation) {
        super(2, continuation);
        this.$url = str;
        this.$this_cacheUrlAsync = httpProxyCacheServer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpProxyCacheServerExtKt$cacheUrlAsync$2(this.$url, this.$this_cacheUrlAsync, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((HttpProxyCacheServerExtKt$cacheUrlAsync$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Log.d("cacheUrlAsync - Started!", this.$url);
            InputStream openStream = new URL(this.$this_cacheUrlAsync.getProxyUrl(this.$url)).openStream();
            Intrinsics.checkNotNullExpressionValue(openStream, "openStream(...)");
            while (openStream.read(new byte[1024]) != -1) {
            }
            return Boxing.boxInt(Log.d("cacheUrlAsync - Done!", this.$url));
        } catch (Exception e) {
            e.printStackTrace();
            return Unit.INSTANCE;
        }
    }
}
