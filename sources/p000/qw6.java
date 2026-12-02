package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Set;
import org.jetbrains.compose.resources.AndroidContextProvider;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qw6 {

    /* JADX INFO: renamed from: a */
    public static final Set f29472a = r00.m9108q0(new String[]{"index.html", "embed.css", "wireframe.bundle.js", "fallback.png"});

    /* JADX WARN: Code duplicated, block: B:102:0x0181  */
    /* JADX WARN: Code duplicated, block: B:103:0x0184  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:107:0x0197  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x0202  */
    /* JADX WARN: Code duplicated, block: B:128:0x0205  */
    /* JADX WARN: Code duplicated, block: B:131:0x0210  */
    /* JADX WARN: Code duplicated, block: B:132:0x0213  */
    /* JADX WARN: Code duplicated, block: B:135:0x021a  */
    /* JADX WARN: Code duplicated, block: B:136:0x021d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0222  */
    /* JADX WARN: Code duplicated, block: B:143:0x022e  */
    /* JADX WARN: Code duplicated, block: B:148:0x025b  */
    /* JADX WARN: Code duplicated, block: B:150:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:78:0x0108 A[Catch: all -> 0x010e, FileNotFoundException -> 0x0110, TRY_ENTER, TryCatch #5 {FileNotFoundException -> 0x0110, blocks: (B:74:0x00f8, B:78:0x0108, B:79:0x010d), top: B:150:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0163  */
    /* JADX INFO: renamed from: a */
    public static final void m8995a(final ob5 ob5Var, final boolean z, final boolean z2, final boolean z3, final float f, final w73 w73Var, k93 k93Var, final int i) throws URISyntaxException, ri0, IOException {
        int i2;
        hj7 hj7VarM6095u;
        final String str;
        boolean zM6074h;
        Object objM6051Q;
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        int i6;
        boolean z7;
        boolean z8;
        final qn4 qn4Var;
        Object obj;
        final C0400kr c0400kr;
        int i7;
        boolean zM6074h2;
        Object objM6051Q2;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objM6051Q3;
        Object uri;
        AssetManager assetManager;
        InputStream inputStreamOpen;
        k93Var.m6067d0(-908082175);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6072g(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6064c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            qn4 qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
            Object objM6051Q4 = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q4 == c0769up) {
                objM6051Q4 = new C0400kr();
                k93Var.m6083l0(objM6051Q4);
            }
            C0400kr c0400kr2 = (C0400kr) objM6051Q4;
            final ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == c0769up) {
                we2 we2Var = tp7.f34510a;
                Context context = AndroidContextProvider.f26157i;
                AssetManager assets = null;
                AssetManager assets2 = context != null ? context.getAssets() : null;
                if (assets2 == null) {
                    throw new FileNotFoundException("Current AssetManager is null.");
                }
                try {
                    try {
                        InputStream inputStreamOpen2 = assets2.open("composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                            uri = Uri.parse("file:///android_asset/composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                            objM6051Q5 = nl8.m7635H0(nl8.m7661w0(uri.toString(), "file:///android_asset/"), '/');
                            k93Var.m6083l0(objM6051Q5);
                        }
                        throw new FileNotFoundException("Current AssetManager is null.");
                    } catch (FileNotFoundException unused) {
                        assets = AbstractC0393kk.m6323b().getAssets();
                        assetManager = assets;
                        if (assetManager != null) {
                            throw new FileNotFoundException("Current AssetManager is null.");
                        }
                        try {
                            inputStreamOpen = assetManager.open("composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                                uri = Uri.parse("file:///android_asset/composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                                objM6051Q5 = nl8.m7635H0(nl8.m7661w0(uri.toString(), "file:///android_asset/"), '/');
                                k93Var.m6083l0(objM6051Q5);
                                str = (String) objM6051Q5;
                                zM6074h = k93Var.m6074h(qn4VarMo1185g) | k93Var.m6074h(c0400kr2);
                                objM6051Q = k93Var.m6051Q();
                                if (zM6074h) {
                                    objM6051Q = new eg6((Object) qn4VarMo1185g, (Object) c0400kr2, (byte) 15);
                                    k93Var.m6083l0(objM6051Q);
                                } else {
                                    objM6051Q = new eg6((Object) qn4VarMo1185g, (Object) c0400kr2, (byte) 15);
                                    k93Var.m6083l0(objM6051Q);
                                }
                                ni0.m7547f(qn4VarMo1185g, c0400kr2, (y73) objM6051Q, k93Var);
                                boolean zM6070f = k93Var.m6070f(ef5VarM4851u) | k93Var.m6074h(c0400kr2);
                                i3 = i2 & 112;
                                if (i3 == 32) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                boolean zM6074h3 = zM6070f | z4 | k93Var.m6074h(qn4VarMo1185g);
                                i4 = i2 & 896;
                                if (i4 == 256) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                boolean z13 = zM6074h3 | z5;
                                i5 = i2 & 7168;
                                int i8 = i2;
                                if (i5 == 2048) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                boolean z14 = z13 | z6;
                                i6 = i8 & 57344;
                                if (i6 == 16384) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                z8 = z14 | z7;
                                Object objM6051Q6 = k93Var.m6051Q();
                                if (z8) {
                                    qn4Var = qn4VarMo1185g;
                                    c0400kr = c0400kr2;
                                    i7 = 16384;
                                    obj = new y73() { // from class: nw6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj2) {
                                            Context context2 = (Context) obj2;
                                            context2.getClass();
                                            C0250go c0250go = new C0250go(context2, str, new pp6(ef5VarM4851u, (byte) 7));
                                            c0400kr.f18502a = c0250go;
                                            c0250go.m4217f(z, qn4Var.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                                            if (!c0250go.f11558z && !c0250go.f11545m) {
                                                c0250go.f11558z = true;
                                                try {
                                                    WebView webView = new WebView(c0250go.getContext());
                                                    c0250go.f11544l = webView;
                                                    webView.setBackgroundColor(0);
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        webView.setForceDarkAllowed(false);
                                                    }
                                                    webView.setVerticalScrollBarEnabled(false);
                                                    webView.setHorizontalScrollBarEnabled(false);
                                                    byte b = 2;
                                                    webView.setOverScrollMode(2);
                                                    webView.setFocusable(false);
                                                    webView.setFocusableInTouchMode(false);
                                                    webView.setImportantForAccessibility(4);
                                                    webView.setImportantForAutofill(8);
                                                    webView.setOnLongClickListener(new ViewOnLongClickListenerC0101co());
                                                    webView.setLongClickable(false);
                                                    WebSettings settings = webView.getSettings();
                                                    settings.setJavaScriptEnabled(true);
                                                    settings.setDomStorageEnabled(false);
                                                    settings.setCacheMode(2);
                                                    settings.setAllowFileAccess(false);
                                                    settings.setAllowContentAccess(false);
                                                    settings.setAllowFileAccessFromFileURLs(false);
                                                    settings.setAllowUniversalAccessFromFileURLs(false);
                                                    settings.setBlockNetworkLoads(true);
                                                    settings.setMixedContentMode(1);
                                                    settings.setJavaScriptCanOpenWindowsAutomatically(false);
                                                    settings.setSupportMultipleWindows(false);
                                                    settings.setSupportZoom(false);
                                                    settings.setBuiltInZoomControls(false);
                                                    settings.setDisplayZoomControls(false);
                                                    settings.setTextZoom(100);
                                                    try {
                                                        WebSettings settings2 = webView.getSettings();
                                                        settings2.getClass();
                                                        c0250go.m4212a(settings2);
                                                    } catch (Throwable unused2) {
                                                    }
                                                    webView.setWebViewClient(new C0839wl(c0250go, b));
                                                    c0250go.addView(c0250go.f11544l, new FrameLayout.LayoutParams(-1, -1));
                                                    WebView webView2 = c0250go.f11544l;
                                                    if (webView2 != null) {
                                                        webView2.loadUrl(c0250go.f11536A);
                                                    }
                                                } catch (RuntimeException unused3) {
                                                    c0250go.m4218g();
                                                }
                                            }
                                            return c0250go;
                                        }
                                    };
                                    k93Var.m6083l0(obj);
                                } else {
                                    qn4Var = qn4VarMo1185g;
                                    c0400kr = c0400kr2;
                                    i7 = 16384;
                                    obj = new y73() { // from class: nw6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj2) {
                                            Context context2 = (Context) obj2;
                                            context2.getClass();
                                            C0250go c0250go = new C0250go(context2, str, new pp6(ef5VarM4851u, (byte) 7));
                                            c0400kr.f18502a = c0250go;
                                            c0250go.m4217f(z, qn4Var.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                                            if (!c0250go.f11558z && !c0250go.f11545m) {
                                                c0250go.f11558z = true;
                                                try {
                                                    WebView webView = new WebView(c0250go.getContext());
                                                    c0250go.f11544l = webView;
                                                    webView.setBackgroundColor(0);
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        webView.setForceDarkAllowed(false);
                                                    }
                                                    webView.setVerticalScrollBarEnabled(false);
                                                    webView.setHorizontalScrollBarEnabled(false);
                                                    byte b = 2;
                                                    webView.setOverScrollMode(2);
                                                    webView.setFocusable(false);
                                                    webView.setFocusableInTouchMode(false);
                                                    webView.setImportantForAccessibility(4);
                                                    webView.setImportantForAutofill(8);
                                                    webView.setOnLongClickListener(new ViewOnLongClickListenerC0101co());
                                                    webView.setLongClickable(false);
                                                    WebSettings settings = webView.getSettings();
                                                    settings.setJavaScriptEnabled(true);
                                                    settings.setDomStorageEnabled(false);
                                                    settings.setCacheMode(2);
                                                    settings.setAllowFileAccess(false);
                                                    settings.setAllowContentAccess(false);
                                                    settings.setAllowFileAccessFromFileURLs(false);
                                                    settings.setAllowUniversalAccessFromFileURLs(false);
                                                    settings.setBlockNetworkLoads(true);
                                                    settings.setMixedContentMode(1);
                                                    settings.setJavaScriptCanOpenWindowsAutomatically(false);
                                                    settings.setSupportMultipleWindows(false);
                                                    settings.setSupportZoom(false);
                                                    settings.setBuiltInZoomControls(false);
                                                    settings.setDisplayZoomControls(false);
                                                    settings.setTextZoom(100);
                                                    try {
                                                        WebSettings settings2 = webView.getSettings();
                                                        settings2.getClass();
                                                        c0250go.m4212a(settings2);
                                                    } catch (Throwable unused2) {
                                                    }
                                                    webView.setWebViewClient(new C0839wl(c0250go, b));
                                                    c0250go.addView(c0250go.f11544l, new FrameLayout.LayoutParams(-1, -1));
                                                    WebView webView2 = c0250go.f11544l;
                                                    if (webView2 != null) {
                                                        webView2.loadUrl(c0250go.f11536A);
                                                    }
                                                } catch (RuntimeException unused3) {
                                                    c0250go.m4218g();
                                                }
                                            }
                                            return c0250go;
                                        }
                                    };
                                    k93Var.m6083l0(obj);
                                }
                                y73 y73Var = (y73) obj;
                                zM6074h2 = k93Var.m6074h(c0400kr);
                                objM6051Q2 = k93Var.m6051Q();
                                if (zM6074h2) {
                                    objM6051Q2 = new oy4(c0400kr, (byte) 27);
                                    k93Var.m6083l0(objM6051Q2);
                                } else {
                                    objM6051Q2 = new oy4(c0400kr, (byte) 27);
                                    k93Var.m6083l0(objM6051Q2);
                                }
                                y73 y73Var2 = (y73) objM6051Q2;
                                if (i3 == 32) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                boolean zM6074h4 = z9 | k93Var.m6074h(qn4Var);
                                if (i4 == 256) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean z15 = zM6074h4 | z10;
                                if (i5 == 2048) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                z12 = z15 | z11 | (i6 == i7);
                                objM6051Q3 = k93Var.m6051Q();
                                if (z12) {
                                    final qn4 qn4Var2 = qn4Var;
                                    Object obj2 = new y73() { // from class: ow6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj3) {
                                            C0250go c0250go = (C0250go) obj3;
                                            c0250go.getClass();
                                            c0250go.m4217f(z, qn4Var2.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                                            return dc9.f5870a;
                                        }
                                    };
                                    k93Var.m6083l0(obj2);
                                    objM6051Q3 = obj2;
                                } else {
                                    final qn4 qn4Var3 = qn4Var;
                                    Object obj3 = new y73() { // from class: ow6
                                        @Override // p000.y73
                                        /* JADX INFO: renamed from: c */
                                        public final Object mo37c(Object obj4) {
                                            C0250go c0250go = (C0250go) obj4;
                                            c0250go.getClass();
                                            c0250go.m4217f(z, qn4Var3.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                                            return dc9.f5870a;
                                        }
                                    };
                                    k93Var.m6083l0(obj3);
                                    objM6051Q3 = obj3;
                                }
                                C0823w5.m11364a(y73Var, ob5Var, y73Var2, (y73) objM6051Q3, k93Var, ((i8 << 3) & 112) | 384, 0);
                                hj7VarM6095u = k93Var.m6095u();
                                if (hj7VarM6095u != null) {
                                    hj7VarM6095u.f12920d = new m83() { // from class: pw6
                                        @Override // p000.m83
                                        /* JADX INFO: renamed from: o */
                                        public final Object mo5o(Object obj4, Object obj5) throws URISyntaxException, ri0, IOException {
                                            ((Integer) obj5).getClass();
                                            qw6.m8995a(ob5Var, z, z2, z3, f, w73Var, (k93) obj4, i15.m4828F(i | 1));
                                            return dc9.f5870a;
                                        }
                                    };
                                }
                            }
                            throw new FileNotFoundException("Current AssetManager is null.");
                        } catch (FileNotFoundException unused2) {
                            ClassLoader classLoader = zz1.class.getClassLoader();
                            if (classLoader == null) {
                                fr2.m3619r("Cannot find class loader");
                                return;
                            }
                            URL resource = classLoader.getResource("composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                            if (resource == null) {
                                if (AndroidContextProvider.f26157i != null) {
                                    throw new ri0("Missing resource with path: composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                                }
                                throw new ri0("Missing resource with path: composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html. Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.");
                            }
                            uri = resource.toURI();
                        }
                        throw th;
                    }
                } catch (NoClassDefFoundError unused3) {
                    Log.d("ResourceReader", "Android Instrumentation context is not available.");
                    assetManager = assets;
                    if (assetManager != null) {
                        throw new FileNotFoundException("Current AssetManager is null.");
                    }
                    inputStreamOpen = assetManager.open("composeResources/lane.shared.generated.resources/files/premium-wireframe/index.html");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    throw new FileNotFoundException("Current AssetManager is null.");
                    throw th;
                }
                throw th;
            }
            str = (String) objM6051Q5;
            zM6074h = k93Var.m6074h(qn4VarMo1185g) | k93Var.m6074h(c0400kr2);
            objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == c0769up) {
                objM6051Q = new eg6((Object) qn4VarMo1185g, (Object) c0400kr2, (byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            ni0.m7547f(qn4VarMo1185g, c0400kr2, (y73) objM6051Q, k93Var);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM4851u) | k93Var.m6074h(c0400kr2);
            i3 = i2 & 112;
            if (i3 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zM6074h5 = zM6070f2 | z4 | k93Var.m6074h(qn4VarMo1185g);
            i4 = i2 & 896;
            if (i4 == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z16 = zM6074h5 | z5;
            i5 = i2 & 7168;
            int i9 = i2;
            if (i5 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z17 = z16 | z6;
            i6 = i9 & 57344;
            if (i6 == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z17 | z7;
            Object objM6051Q7 = k93Var.m6051Q();
            if (z8 || objM6051Q7 == c0769up) {
                qn4Var = qn4VarMo1185g;
                c0400kr = c0400kr2;
                i7 = 16384;
                obj = new y73() { // from class: nw6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj4) {
                        Context context2 = (Context) obj4;
                        context2.getClass();
                        C0250go c0250go = new C0250go(context2, str, new pp6(ef5VarM4851u, (byte) 7));
                        c0400kr.f18502a = c0250go;
                        c0250go.m4217f(z, qn4Var.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                        if (!c0250go.f11558z && !c0250go.f11545m) {
                            c0250go.f11558z = true;
                            try {
                                WebView webView = new WebView(c0250go.getContext());
                                c0250go.f11544l = webView;
                                webView.setBackgroundColor(0);
                                if (Build.VERSION.SDK_INT >= 29) {
                                    webView.setForceDarkAllowed(false);
                                }
                                webView.setVerticalScrollBarEnabled(false);
                                webView.setHorizontalScrollBarEnabled(false);
                                byte b = 2;
                                webView.setOverScrollMode(2);
                                webView.setFocusable(false);
                                webView.setFocusableInTouchMode(false);
                                webView.setImportantForAccessibility(4);
                                webView.setImportantForAutofill(8);
                                webView.setOnLongClickListener(new ViewOnLongClickListenerC0101co());
                                webView.setLongClickable(false);
                                WebSettings settings = webView.getSettings();
                                settings.setJavaScriptEnabled(true);
                                settings.setDomStorageEnabled(false);
                                settings.setCacheMode(2);
                                settings.setAllowFileAccess(false);
                                settings.setAllowContentAccess(false);
                                settings.setAllowFileAccessFromFileURLs(false);
                                settings.setAllowUniversalAccessFromFileURLs(false);
                                settings.setBlockNetworkLoads(true);
                                settings.setMixedContentMode(1);
                                settings.setJavaScriptCanOpenWindowsAutomatically(false);
                                settings.setSupportMultipleWindows(false);
                                settings.setSupportZoom(false);
                                settings.setBuiltInZoomControls(false);
                                settings.setDisplayZoomControls(false);
                                settings.setTextZoom(100);
                                try {
                                    WebSettings settings2 = webView.getSettings();
                                    settings2.getClass();
                                    c0250go.m4212a(settings2);
                                } catch (Throwable unused4) {
                                }
                                webView.setWebViewClient(new C0839wl(c0250go, b));
                                c0250go.addView(c0250go.f11544l, new FrameLayout.LayoutParams(-1, -1));
                                WebView webView2 = c0250go.f11544l;
                                if (webView2 != null) {
                                    webView2.loadUrl(c0250go.f11536A);
                                }
                            } catch (RuntimeException unused5) {
                                c0250go.m4218g();
                            }
                        }
                        return c0250go;
                    }
                };
                k93Var.m6083l0(obj);
            } else {
                obj = objM6051Q7;
                qn4Var = qn4VarMo1185g;
                c0400kr = c0400kr2;
                i7 = 16384;
            }
            y73 y73Var3 = (y73) obj;
            zM6074h2 = k93Var.m6074h(c0400kr);
            objM6051Q2 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new oy4(c0400kr, (byte) 27);
                k93Var.m6083l0(objM6051Q2);
            }
            y73 y73Var4 = (y73) objM6051Q2;
            if (i3 == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean zM6074h6 = z9 | k93Var.m6074h(qn4Var);
            if (i4 == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z18 = zM6074h6 | z10;
            if (i5 == 2048) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z18 | z11 | (i6 == i7);
            objM6051Q3 = k93Var.m6051Q();
            if (z12 || objM6051Q3 == c0769up) {
                final qn4 qn4Var4 = qn4Var;
                Object obj4 = new y73() { // from class: ow6
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj5) {
                        C0250go c0250go = (C0250go) obj5;
                        c0250go.getClass();
                        c0250go.m4217f(z, qn4Var4.f29073h.compareTo(en4.f8027m) >= 0, z2, z3, f);
                        return dc9.f5870a;
                    }
                };
                k93Var.m6083l0(obj4);
                objM6051Q3 = obj4;
            }
            C0823w5.m11364a(y73Var3, ob5Var, y73Var4, (y73) objM6051Q3, k93Var, ((i9 << 3) & 112) | 384, 0);
        } else {
            k93Var.m6056W();
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: pw6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj5, Object obj6) throws URISyntaxException, ri0, IOException {
                    ((Integer) obj6).getClass();
                    qw6.m8995a(ob5Var, z, z2, z3, f, w73Var, (k93) obj5, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
