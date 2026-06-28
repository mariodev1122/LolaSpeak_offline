package com.lolaspeak.lolaspeak.services.downloader;

import com.google.common.net.HttpHeaders;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Okio__JvmOkioKt;

/* compiled from: DownloaderService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.lolaspeak.lolaspeak.services.downloader.DownloaderService$downloadFile$2", f = "DownloaderService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
/* loaded from: classes5.dex */
final class DownloaderService$downloadFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $fileName;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DownloaderService$downloadFile$2(DownloaderService downloaderService, String str, String str2, Continuation<? super DownloaderService$downloadFile$2> continuation) {
        super(2, continuation);
        this.this$0 = downloaderService;
        this.$url = str;
        this.$fileName = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloaderService$downloadFile$2(this.this$0, this.$url, this.$fileName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((DownloaderService$downloadFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConcurrentHashMap concurrentHashMap;
        OkHttpClient okHttpClient;
        ResponseBody body;
        String fileExtension;
        File file;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                concurrentHashMap = this.this$0.downloadedFiles;
                if (concurrentHashMap.containsKey(this.$url)) {
                    concurrentHashMap3 = this.this$0.downloadedFiles;
                    return concurrentHashMap3.get(this.$url);
                }
                if (!StringsKt.startsWith$default(this.$url, "http", false, 2, (Object) null)) {
                    return this.$url;
                }
                Request build = new Request.Builder().url(this.$url).build();
                okHttpClient = this.this$0.client;
                Response execute = okHttpClient.newCall(build).execute();
                if (!execute.isSuccessful() || (body = execute.body()) == null) {
                    return null;
                }
                fileExtension = this.this$0.getFileExtension(this.$url, Response.header$default(execute, HttpHeaders.CONTENT_TYPE, null, 2, null));
                String str = this.$fileName;
                if (str == null) {
                    str = "download_" + System.currentTimeMillis() + "_" + this.$url.hashCode();
                }
                file = this.this$0.downloadDir;
                File file2 = new File(file, str + "." + fileExtension);
                BufferedSink buffer = Okio.buffer(Okio__JvmOkioKt.sink$default(file2, false, 1, null));
                BufferedSink source = body.getSource();
                try {
                    source = buffer;
                    try {
                        source.writeAll(source);
                        CloseableKt.closeFinally(source, null);
                        CloseableKt.closeFinally(source, null);
                        String absolutePath = file2.getAbsolutePath();
                        concurrentHashMap2 = this.this$0.downloadedFiles;
                        concurrentHashMap2.put(this.$url, absolutePath);
                        return absolutePath;
                    } finally {
                    }
                } finally {
                }
            } catch (Exception unused) {
                return null;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
