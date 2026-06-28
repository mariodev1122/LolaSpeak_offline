package com.lolaspeak.lolaspeak.extensions;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: WebViewExt.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004"}, d2 = {"com/lolaspeak/lolaspeak/extensions/WebViewExtKt$loadHtml$2", "", "onPageFullyLoaded", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WebViewExtKt$loadHtml$2 {
    final /* synthetic */ Function0<Unit> $onPageLoaded;
    final /* synthetic */ WebView $this_loadHtml;

    WebViewExtKt$loadHtml$2(WebView webView, Function0<Unit> function0) {
        this.$this_loadHtml = webView;
        this.$onPageLoaded = function0;
    }

    @JavascriptInterface
    public final void onPageFullyLoaded() {
        WebView webView = this.$this_loadHtml;
        final Function0<Unit> function0 = this.$onPageLoaded;
        webView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.extensions.WebViewExtKt$loadHtml$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebViewExtKt$loadHtml$2.onPageFullyLoaded$lambda$0(Function0.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFullyLoaded$lambda$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
