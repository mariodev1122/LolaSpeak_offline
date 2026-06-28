package com.lolaspeak.lolaspeak.extensions;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebViewExt.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/lolaspeak/lolaspeak/extensions/WebViewExtKt$loadHtml$1", "Landroid/webkit/WebViewClient;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WebViewExtKt$loadHtml$1 extends WebViewClient {
    final /* synthetic */ WebView $this_loadHtml;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinished$lambda$0(String str) {
    }

    WebViewExtKt$loadHtml$1(WebView webView) {
        this.$this_loadHtml = webView;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onPageFinished(view, url);
        this.$this_loadHtml.evaluateJavascript("(function() { \n    function notifyLoaded() {\n        Android.onPageFullyLoaded();\n    }\n    \n    if (document.readyState === 'complete') {\n        setTimeout(notifyLoaded, 0);\n    } else {\n        window.addEventListener('load', function() {\n            setTimeout(notifyLoaded, 0);\n        });\n    }\n})();", new ValueCallback() { // from class: com.lolaspeak.lolaspeak.extensions.WebViewExtKt$loadHtml$1$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                WebViewExtKt$loadHtml$1.onPageFinished$lambda$0((String) obj);
            }
        });
    }
}
