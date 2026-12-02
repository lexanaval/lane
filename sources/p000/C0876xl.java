package p000;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: xl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0876xl extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0913yl f40525a;

    public C0876xl(C0913yl c0913yl) {
        this.f40525a = c0913yl;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        webView.getClass();
        C0913yl c0913yl = this.f40525a;
        if (!c0913yl.f42008g && z2) {
            WebView.HitTestResult hitTestResult = webView.getHitTestResult();
            String extra = hitTestResult != null ? hitTestResult.getExtra() : null;
            if (extra != null && yb4.m12581k(extra)) {
                c0913yl.m12665b(extra);
                return false;
            }
            Object obj = message != null ? message.obj : null;
            WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
            if (webViewTransport != null) {
                WebView webView2 = new WebView(webView.getContext());
                try {
                    s58 s58Var = c0913yl.f42009h;
                    if (s58Var != null) {
                        String str = (String) s58Var.f31635j;
                        WeakHashMap weakHashMap = pl9.f27482a;
                        if (!sl9.f32527g.mo8199b()) {
                            throw sl9.m9894a();
                        }
                        pl9.m8450a(webView2).f37257a.setProfile(str);
                        ((b0a) s58Var.f31636k).m809p().setAcceptThirdPartyCookies(webView2, true);
                    }
                    WebSettings settings = webView2.getSettings();
                    settings.setJavaScriptEnabled(false);
                    settings.setAllowFileAccess(false);
                    settings.setAllowContentAccess(false);
                    settings.setMixedContentMode(1);
                    c0913yl.f42012k.add(webView2);
                    webView2.setWebViewClient(new C0839wl(c0913yl, (byte) 1));
                    webViewTransport.setWebView(webView2);
                    message.sendToTarget();
                    return true;
                } catch (RuntimeException unused) {
                    webView2.destroy();
                }
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        webView.getClass();
        C0913yl c0913yl = this.f40525a;
        if (c0913yl.f42008g || c0913yl.f42010i.f3340c != null || i < 100) {
            return;
        }
        C0913yl.m12663d(c0913yl, 2);
    }
}
