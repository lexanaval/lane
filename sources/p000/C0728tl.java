package p000;

import android.content.Context;
import android.os.Build;
import com.skiy.lane.R;

/* JADX INFO: renamed from: tl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0728tl implements ad3 {

    /* JADX INFO: renamed from: g */
    public static boolean f34330g = true;

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f34331a;

    /* JADX INFO: renamed from: b */
    public final Object f34332b = new Object();

    /* JADX INFO: renamed from: c */
    public fk9 f34333c;

    /* JADX INFO: renamed from: d */
    public boolean f34334d;

    /* JADX INFO: renamed from: e */
    public oa1 f34335e;

    /* JADX INFO: renamed from: f */
    public final ComponentCallbacks2C0654rl f34336f;

    public C0728tl(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f34331a = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        ComponentCallbacks2C0654rl componentCallbacks2C0654rl = new ComponentCallbacks2C0654rl(this, (byte) 0);
        this.f34336f = componentCallbacks2C0654rl;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj.isAttachedToWindow()) {
            Context context = viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext();
            if (!this.f34334d) {
                context.getApplicationContext().registerComponentCallbacks(componentCallbacks2C0654rl);
                this.f34334d = true;
            }
        }
        viewTreeObserverOnGlobalLayoutListenerC0429lj.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0691sl(this, (byte) 0));
    }

    @Override // p000.ad3
    /* JADX INFO: renamed from: a */
    public final void mo242a(dd3 dd3Var) {
        synchronized (this.f34332b) {
            if (!dd3Var.f5907s) {
                dd3Var.f5907s = true;
                dd3Var.m2335b();
            }
        }
    }

    @Override // p000.ad3
    /* JADX INFO: renamed from: b */
    public final oa1 mo243b() {
        oa1 oa1Var = this.f34335e;
        if (oa1Var != null) {
            return oa1Var;
        }
        oa1 oa1Var2 = new oa1((byte) 6, false);
        this.f34335e = oa1Var2;
        return oa1Var2;
    }

    @Override // p000.ad3
    /* JADX INFO: renamed from: c */
    public final dd3 mo244c() {
        fd3 md3Var;
        fd3 kd3Var;
        dd3 dd3Var;
        synchronized (this.f34332b) {
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f34331a;
            if (Build.VERSION.SDK_INT >= 29) {
                viewTreeObserverOnGlobalLayoutListenerC0429lj.getUniqueDrawingId();
                kd3Var = new kd3();
            } else {
                if (f34330g) {
                    try {
                        md3Var = new id3(this.f34331a, new b71(), new a71());
                    } catch (Throwable unused) {
                        f34330g = false;
                        md3Var = new md3(m10335e(this.f34331a));
                    }
                } else {
                    md3Var = new md3(m10335e(this.f34331a));
                }
                kd3Var = md3Var;
            }
            dd3Var = new dd3(kd3Var);
        }
        return dd3Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m10334d() {
        oa1 oa1Var = this.f34335e;
        if (oa1Var != null) {
            synchronized (oa1Var) {
                xe5 xe5Var = (xe5) oa1Var.f25076j;
                if (xe5Var != null) {
                    xe5Var.m12110a();
                }
                xe5 xe5Var2 = (xe5) oa1Var.f25077k;
                if (xe5Var2 != null) {
                    xe5Var2.m12110a();
                }
                oa1Var.f25078l = null;
            }
        }
        this.f34335e = null;
    }

    /* JADX INFO: renamed from: e */
    public final id2 m10335e(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        fk9 fk9Var = this.f34333c;
        if (fk9Var != null) {
            return fk9Var;
        }
        fk9 fk9Var2 = new fk9(viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext());
        fk9Var2.setClipChildren(false);
        fk9Var2.setClipToPadding(false);
        fk9Var2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        viewTreeObserverOnGlobalLayoutListenerC0429lj.addView(fk9Var2, -1);
        this.f34333c = fk9Var2;
        return fk9Var2;
    }
}
