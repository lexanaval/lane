package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: go */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0250go extends FrameLayout {

    /* JADX INFO: renamed from: F */
    public static final /* synthetic */ int f11535F = 0;

    /* JADX INFO: renamed from: A */
    public final String f11536A;

    /* JADX INFO: renamed from: B */
    public ImageView f11537B;

    /* JADX INFO: renamed from: C */
    public final C0213fo f11538C;

    /* JADX INFO: renamed from: D */
    public final C0427lh f11539D;

    /* JADX INFO: renamed from: E */
    public final rf8 f11540E;

    /* JADX INFO: renamed from: i */
    public final String f11541i;

    /* JADX INFO: renamed from: j */
    public w73 f11542j;

    /* JADX INFO: renamed from: k */
    public final Handler f11543k;

    /* JADX INFO: renamed from: l */
    public WebView f11544l;

    /* JADX INFO: renamed from: m */
    public boolean f11545m;

    /* JADX INFO: renamed from: n */
    public boolean f11546n;

    /* JADX INFO: renamed from: o */
    public boolean f11547o;

    /* JADX INFO: renamed from: p */
    public boolean f11548p;

    /* JADX INFO: renamed from: q */
    public boolean f11549q;

    /* JADX INFO: renamed from: r */
    public boolean f11550r;

    /* JADX INFO: renamed from: s */
    public boolean f11551s;

    /* JADX INFO: renamed from: t */
    public final xx6 f11552t;

    /* JADX INFO: renamed from: u */
    public final oy2 f11553u;

    /* JADX INFO: renamed from: v */
    public Long f11554v;

    /* JADX INFO: renamed from: w */
    public boolean f11555w;

    /* JADX INFO: renamed from: x */
    public boolean f11556x;

    /* JADX INFO: renamed from: y */
    public final RunnableC0001a0 f11557y;

    /* JADX INFO: renamed from: z */
    public boolean f11558z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0250go(Context context, String str, pp6 pp6Var) {
        super(context);
        str.getClass();
        this.f11541i = str;
        this.f11542j = pp6Var;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f11543k = handler;
        this.f11551s = !ValueAnimator.areAnimatorsEnabled();
        this.f11552t = new xx6();
        this.f11553u = new oy2();
        this.f11557y = new RunnableC0001a0(this, (byte) 4);
        this.f11536A = ml1.m7224l("https://appassets.androidplatform.net/assets/", str, "/index.html");
        this.f11538C = new C0213fo(this, handler, (byte) 0);
        this.f11539D = new C0427lh(this, (byte) 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new px5("/assets/", new nl9(context)));
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            px5 px5Var = (px5) obj;
            arrayList2.add(new ol9((String) px5Var.f28103a, (nl9) px5Var.f28104b));
        }
        this.f11540E = new rf8(arrayList2);
        setBackgroundColor(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            setForceDarkAllowed(false);
        }
        setVisibility(4);
        setImportantForAccessibility(4);
        setFocusable(false);
        setClickable(false);
        setClipChildren(true);
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, this.f11538C);
        IntentFilter intentFilter = new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
        C0427lh c0427lh = this.f11539D;
        if (i2 >= 33) {
            context.registerReceiver(c0427lh, intentFilter, 4);
        } else {
            context.registerReceiver(c0427lh, intentFilter);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m4212a(WebSettings webSettings) {
        if (sl9.m9895b("ALGORITHMIC_DARKENING")) {
            if (!sl9.f32522b.mo8199b()) {
                throw sl9.m9894a();
            }
            kl9.m6330a(webSettings).mo6887x();
        }
        if (getContext().getApplicationInfo().targetSdkVersion >= 33 || !sl9.m9895b("FORCE_DARK")) {
            return;
        }
        C0516nw c0516nw = sl9.f32524d;
        if (c0516nw.mo7768a()) {
            webSettings.setForceDark(0);
        } else {
            if (!c0516nw.mo8199b()) {
                throw sl9.m9894a();
            }
            kl9.m6330a(webSettings).mo6888y();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4213b() {
        if (this.f11545m) {
            return;
        }
        byte b = 1;
        this.f11545m = true;
        xx6 xx6Var = this.f11552t;
        xx6Var.f41031g = true;
        byte b2 = 0;
        xx6Var.f41030f = false;
        xx6Var.f41033i = null;
        xx6Var.f41032h++;
        this.f11553u.f26484b = true;
        this.f11542j = new C0061bk((byte) 5);
        RunnableC0001a0 runnableC0001a0 = this.f11557y;
        Handler handler = this.f11543k;
        handler.removeCallbacks(runnableC0001a0);
        getContext().getContentResolver().unregisterContentObserver(this.f11538C);
        getContext().unregisterReceiver(this.f11539D);
        ImageView imageView = this.f11537B;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        this.f11537B = null;
        WebView webView = this.f11544l;
        this.f11544l = null;
        if (webView != null) {
            removeView(webView);
            webView.stopLoading();
            RunnableC0172ek runnableC0172ek = new RunnableC0172ek(new xj7(), webView, b);
            if (this.f11546n) {
                handler.postDelayed(runnableC0172ek, 100L);
                webView.evaluateJavascript("window.LaneWireframe && window.LaneWireframe.dispose()", new C0176eo(this, runnableC0172ek, b2));
            } else {
                runnableC0172ek.run();
            }
        }
        removeAllViews();
    }

    /* JADX INFO: renamed from: c */
    public final void m4214c() {
        boolean z = this.f11545m;
        RunnableC0001a0 runnableC0001a0 = this.f11557y;
        Handler handler = this.f11543k;
        if (z || this.f11553u.f26483a || !this.f11550r || !(this.f11549q || this.f11547o)) {
            handler.removeCallbacks(runnableC0001a0);
            this.f11555w = false;
            this.f11554v = null;
        } else {
            if (this.f11554v == null) {
                this.f11554v = Long.valueOf(SystemClock.uptimeMillis());
            }
            if (this.f11555w) {
                return;
            }
            this.f11555w = true;
            handler.postDelayed(runnableC0001a0, 50L);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4215d(final yx6 yx6Var) {
        boolean z = yx6Var.f42499c;
        final WebView webView = this.f11544l;
        if (webView == null || this.f11545m) {
            return;
        }
        if (!z) {
            webView.onResume();
        }
        webView.evaluateJavascript(yx6Var.f42498b, new ValueCallback() { // from class: ao
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                String str = (String) obj;
                C0250go c0250go = this.f1367a;
                if (c0250go.f11545m) {
                    return;
                }
                WebView webView2 = c0250go.f11544l;
                WebView webView3 = webView;
                if (webView2 == webView3) {
                    xx6 xx6Var = c0250go.f11552t;
                    yx6 yx6Var2 = yx6Var;
                    int i = yx6Var2.f42497a;
                    if (xx6Var.f41031g || i != xx6Var.f41032h) {
                        return;
                    }
                    if (z14.m12812k(str, "null") || str == null) {
                        c0250go.m4218g();
                    } else if (yx6Var2.f42499c) {
                        webView3.onPause();
                    }
                }
            }
        });
        if (z) {
            this.f11543k.postDelayed(new RunnableC0065bo((Object) this, (Object) webView, (Object) yx6Var, (byte) 0), 100L);
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m4216e() {
        yx6 yx6VarM12341a;
        if (this.f11545m) {
            return;
        }
        boolean z = this.f11548p;
        boolean z2 = this.f11550r;
        boolean z3 = this.f11551s;
        boolean z4 = this.f11549q;
        boolean z5 = this.f11547o;
        xx6 xx6Var = this.f11552t;
        if (xx6Var.f41031g) {
            yx6VarM12341a = null;
        } else {
            xx6Var.f41025a = z;
            xx6Var.f41026b = z2;
            xx6Var.f41027c = z3;
            xx6Var.f41028d = z4;
            xx6Var.f41029e = z5;
            yx6VarM12341a = xx6Var.m12341a();
        }
        if (yx6VarM12341a != null) {
            m4215d(yx6VarM12341a);
        }
        m4214c();
    }

    /* JADX INFO: renamed from: f */
    public final void m4217f(boolean z, boolean z2, boolean z3, boolean z4, float f) {
        if (this.f11545m) {
            return;
        }
        this.f11548p = z;
        this.f11547o = z4;
        this.f11549q = z3;
        this.f11550r = z2;
        this.f11551s = !ValueAnimator.areAnimatorsEnabled();
        setVisibility((z4 || z3) ? 0 : 4);
        setAlpha(z4 ? nv4.m7751j(f, 0.0f, 1.0f) : 1.0f);
        ImageView imageView = this.f11537B;
        if (imageView != null) {
            imageView.setAlpha(z4 ? 1.0f : 0.0f);
        }
        m4216e();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009e A[Catch: all -> 0x00b0, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:15:0x007d, B:20:0x008d, B:22:0x0091, B:24:0x0095, B:28:0x009e, B:25:0x0098), top: B:38:0x007d, outer: #2 }] */
    /* JADX INFO: renamed from: g */
    public final void m4218g() {
        if (this.f11545m) {
            return;
        }
        WebView webView = this.f11544l;
        this.f11544l = null;
        this.f11546n = false;
        xx6 xx6Var = this.f11552t;
        boolean z = true;
        xx6Var.f41031g = true;
        xx6Var.f41030f = false;
        xx6Var.f41033i = null;
        xx6Var.f41032h++;
        if (webView != null) {
            removeView(webView);
            webView.setWebViewClient(new WebViewClient());
            webView.destroy();
        }
        if (this.f11537B == null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setBackgroundColor(0);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setRotation(90.0f);
            imageView.setAlpha(this.f11547o ? 1.0f : 0.0f);
            imageView.setImportantForAccessibility(2);
            this.f11537B = imageView;
            addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            try {
                InputStream inputStreamOpen = getContext().getAssets().open(this.f11541i + "/fallback.png");
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                    imageView.setImageBitmap(bitmapDecodeStream);
                    oy2 oy2Var = this.f11553u;
                    if (bitmapDecodeStream != null) {
                        if (!oy2Var.f26484b && !oy2Var.f26483a) {
                            oy2Var.f26483a = true;
                        }
                        if (z) {
                            this.f11543k.removeCallbacks(this.f11557y);
                            this.f11555w = false;
                            this.f11542j.mo240b();
                        }
                        b04.m775m(inputStreamOpen, null);
                    }
                    oy2Var.getClass();
                    z = false;
                    if (z) {
                        this.f11543k.removeCallbacks(this.f11557y);
                        this.f11555w = false;
                        this.f11542j.mo240b();
                    }
                    b04.m775m(inputStreamOpen, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        b04.m775m(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    public final void setForeground(boolean z) {
        boolean z2 = this.f11545m;
        if (z2) {
            return;
        }
        this.f11550r = z;
        if (z2) {
            return;
        }
        this.f11551s = !ValueAnimator.areAnimatorsEnabled();
        m4216e();
    }
}
