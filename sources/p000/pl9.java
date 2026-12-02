package p000;

import android.net.Uri;
import android.webkit.WebView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pl9 {

    /* JADX INFO: renamed from: a */
    public static final WeakHashMap f27482a;

    static {
        Uri.parse("*");
        Uri.parse("");
        f27482a = new WeakHashMap();
    }

    /* JADX INFO: renamed from: a */
    public static vl9 m8450a(WebView webView) {
        if (!sl9.f32528h.mo8199b()) {
            return new vl9(ul9.f35870a.createWebView(webView));
        }
        WeakHashMap weakHashMap = f27482a;
        vl9 vl9Var = (vl9) weakHashMap.get(webView);
        if (vl9Var != null) {
            return vl9Var;
        }
        vl9 vl9Var2 = new vl9(ul9.f35870a.createWebView(webView));
        weakHashMap.put(webView, vl9Var2);
        return vl9Var2;
    }
}
