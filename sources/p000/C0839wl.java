package p000;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: wl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0839wl extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f38887a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f38888b;

    public /* synthetic */ C0839wl(Object obj, byte b) {
        this.f38887a = b;
        this.f38888b = obj;
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        switch (this.f38887a) {
            case 0:
                webView.getClass();
                C0913yl c0913yl = (C0913yl) this.f38888b;
                if (!c0913yl.f42008g) {
                    c0913yl.f42011j = str;
                    C0913yl.m12663d(c0913yl, 3);
                }
                break;
            default:
                super.doUpdateVisitedHistory(webView, str, z);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        switch (b) {
            case 0:
                webView.getClass();
                C0913yl c0913yl = (C0913yl) obj;
                if (!c0913yl.f42008g && z14.m12812k(str, c0913yl.f42011j)) {
                    C0913yl.m12663d(c0913yl, 2);
                    break;
                }
                break;
            case 1:
            default:
                super.onPageFinished(webView, str);
                break;
            case 2:
                webView.getClass();
                str.getClass();
                C0250go c0250go = (C0250go) obj;
                if (!c0250go.f11545m && c0250go.f11544l == webView && str.equals(c0250go.f11536A)) {
                    c0250go.f11546n = true;
                    c0250go.m4216e();
                    xx6 xx6Var = c0250go.f11552t;
                    yx6 yx6VarM12341a = null;
                    if (!xx6Var.f41031g) {
                        xx6Var.f41030f = true;
                        xx6Var.f41033i = null;
                        yx6VarM12341a = xx6Var.m12341a();
                    }
                    if (yx6VarM12341a != null) {
                        c0250go.m4215d(yx6VarM12341a);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        switch (b) {
            case 0:
                webView.getClass();
                C0913yl c0913yl = (C0913yl) obj;
                if (!c0913yl.f42008g) {
                    c0913yl.f42011j = str;
                    c0913yl.m12666c(null, true);
                }
                break;
            case 1:
                webView.getClass();
                if (str != null && !str.equals("about:blank")) {
                    ((C0913yl) obj).m12667e(webView, str);
                    break;
                }
                break;
            default:
                super.onPageStarted(webView, str, bitmap);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        switch (b) {
            case 0:
                webView.getClass();
                webResourceRequest.getClass();
                webResourceError.getClass();
                if (webResourceRequest.isForMainFrame()) {
                    ((C0913yl) obj).m12666c(jd4.m5641b(mc4.f21371L2, new Object[0]), false);
                }
                break;
            case 1:
            default:
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                break;
            case 2:
                webView.getClass();
                webResourceRequest.getClass();
                webResourceError.getClass();
                if (webResourceRequest.isForMainFrame()) {
                    C0250go c0250go = (C0250go) obj;
                    if (c0250go.f11544l == webView && !c0250go.f11545m) {
                        c0250go.m4218g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        switch (this.f38887a) {
            case 0:
                webView.getClass();
                webResourceRequest.getClass();
                webResourceResponse.getClass();
                if (webResourceRequest.isForMainFrame()) {
                    ((C0913yl) this.f38888b).m12666c(jd4.m5641b(mc4.f21883sc, new Object[0]), false);
                }
                break;
            default:
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        switch (this.f38887a) {
            case 0:
                webView.getClass();
                sslErrorHandler.getClass();
                sslError.getClass();
                sslErrorHandler.cancel();
                ((C0913yl) this.f38888b).m12666c(jd4.m5641b(mc4.f21535W1, new Object[0]), false);
                break;
            default:
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                break;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        switch (b) {
            case 0:
                webView.getClass();
                renderProcessGoneDetail.getClass();
                C0913yl c0913yl = (C0913yl) obj;
                c0913yl.m12666c(jd4.m5641b(mc4.f21515Ub, new Object[0]), false);
                c0913yl.m12664a();
                return true;
            case 1:
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
            case 2:
                webView.getClass();
                renderProcessGoneDetail.getClass();
                C0250go c0250go = (C0250go) obj;
                if (c0250go.f11544l == webView && !c0250go.f11545m) {
                    c0250go.m4218g();
                }
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponse;
        switch (this.f38887a) {
            case 2:
                C0250go c0250go = (C0250go) this.f38888b;
                webView.getClass();
                webResourceRequest.getClass();
                if (z14.m12812k(webResourceRequest.getMethod(), "GET")) {
                    Uri url = webResourceRequest.getUrl();
                    url.getClass();
                    String str = c0250go.f11541i;
                    Set set = qw6.f29472a;
                    str.getClass();
                    if (z14.m12812k(url.getScheme(), "https") && z14.m12812k(url.getHost(), "appassets.androidplatform.net") && url.getPort() == -1 && url.getUserInfo() == null && url.getQuery() == null && url.getFragment() == null) {
                        Set<String> set2 = qw6.f29472a;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (String str2 : set2) {
                                if (z14.m12812k(url.getEncodedPath(), "/assets/" + str + "/" + str2)) {
                                    rf8 rf8Var = c0250go.f11540E;
                                    Uri url2 = webResourceRequest.getUrl();
                                    ArrayList arrayList = rf8Var.f30415a;
                                    int size = arrayList.size();
                                    int i = 0;
                                    while (true) {
                                        webResourceResponse = null;
                                        if (i < size) {
                                            Object obj = arrayList.get(i);
                                            i++;
                                            ol9 ol9Var = (ol9) obj;
                                            ol9Var.getClass();
                                            String str3 = ol9Var.f25855a;
                                            nl9 nl9Var = (url2.getScheme().equals("http") || !((url2.getScheme().equals("http") || url2.getScheme().equals("https")) && url2.getAuthority().equals("appassets.androidplatform.net") && url2.getPath().startsWith(str3))) ? null : ol9Var.f25856b;
                                            if (nl9Var != null) {
                                                String strReplaceFirst = url2.getPath().replaceFirst(str3, "");
                                                try {
                                                    wc3 wc3Var = nl9Var.f24042a;
                                                    String strSubstring = (strReplaceFirst.length() <= 1 || strReplaceFirst.charAt(0) != '/') ? strReplaceFirst : strReplaceFirst.substring(1);
                                                    InputStream inputStreamOpen = wc3Var.f38510a.getAssets().open(strSubstring, 2);
                                                    if (strSubstring.endsWith(".svgz")) {
                                                        inputStreamOpen = new GZIPInputStream(inputStreamOpen);
                                                    }
                                                    webResourceResponse = new WebResourceResponse(wc3.m11459b(strReplaceFirst), null, inputStreamOpen);
                                                } catch (IOException e) {
                                                    Log.e("WebViewAssetLoader", "Error opening asset path: " + strReplaceFirst, e);
                                                    webResourceResponse = new WebResourceResponse(null, null, null);
                                                }
                                            }
                                        }
                                    }
                                    if (webResourceResponse != null) {
                                        return webResourceResponse;
                                    }
                                    int i2 = C0250go.f11535F;
                                    return fy5.m3828q();
                                }
                            }
                        }
                    }
                }
                int i3 = C0250go.f11535F;
                return fy5.m3828q();
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        webView.getClass();
        webResourceRequest.getClass();
        switch (b) {
            case 0:
                String string = webResourceRequest.getUrl().toString();
                string.getClass();
                return ((C0913yl) obj).m12668f(string, webResourceRequest.isForMainFrame());
            case 1:
                String string2 = webResourceRequest.getUrl().toString();
                string2.getClass();
                ((C0913yl) obj).m12667e(webView, string2);
                return true;
            default:
                return true;
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        byte b = this.f38887a;
        Object obj = this.f38888b;
        webView.getClass();
        str.getClass();
        switch (b) {
            case 0:
                return ((C0913yl) obj).m12668f(str, true);
            case 1:
                ((C0913yl) obj).m12667e(webView, str);
                return true;
            default:
                return true;
        }
    }
}
