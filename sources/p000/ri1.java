package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ri1 {

    /* JADX INFO: renamed from: a */
    public final View f30516a;

    /* JADX INFO: renamed from: b */
    public boolean f30517b;

    /* JADX INFO: renamed from: c */
    public cj1 f30518c;

    /* JADX INFO: renamed from: d */
    public mn4 f30519d;

    /* JADX INFO: renamed from: e */
    public nw7 f30520e;

    /* JADX INFO: renamed from: f */
    public pk9 f30521f;

    /* JADX INFO: renamed from: g */
    public final sr3 f30522g;

    /* JADX INFO: renamed from: h */
    public final lo7 f30523h;

    /* JADX INFO: renamed from: i */
    public final Configuration f30524i;

    /* JADX INFO: renamed from: j */
    public final ky5 f30525j;

    /* JADX INFO: renamed from: k */
    public final C0945zg f30526k;

    /* JADX INFO: renamed from: l */
    public final C0770uq f30527l;

    /* JADX INFO: renamed from: m */
    public final d65 f30528m;

    /* JADX INFO: renamed from: n */
    public final C0873xi f30529n;

    /* JADX INFO: renamed from: o */
    public final C0431ll f30530o;

    /* JADX INFO: renamed from: p */
    public final ky5 f30531p;

    /* JADX INFO: renamed from: q */
    public final t36 f30532q;

    /* JADX INFO: renamed from: r */
    public final C0881xq f30533r;

    /* JADX INFO: renamed from: s */
    public final ve4 f30534s;

    /* JADX INFO: renamed from: t */
    public final jj4 f30535t;

    /* JADX INFO: renamed from: u */
    public final b71 f30536u;

    /* JADX INFO: renamed from: v */
    public int f30537v;

    /* JADX INFO: renamed from: w */
    public final C0083c6 f30538w;

    /* JADX INFO: renamed from: x */
    public C0843wp f30539x;

    /* JADX INFO: renamed from: y */
    public final qi1 f30540y;

    public ri1(ri1 ri1Var, View view, cj1 cj1Var, mn4 mn4Var, nw7 nw7Var, pk9 pk9Var) {
        sr3 sr3Var;
        Configuration configuration;
        ky5 ky5VarM4847q;
        C0945zg c0945zg;
        C0770uq c0770uq;
        d65 d65Var;
        C0873xi c0873xi;
        C0431ll c0431ll;
        ky5 ky5Var;
        C0881xq c0881xq;
        boolean zM12812k = z14.m12812k(ri1Var != null ? ri1Var.f30516a.getContext() : null, view.getContext());
        this.f30516a = view;
        this.f30518c = cj1Var;
        this.f30519d = mn4Var;
        this.f30520e = nw7Var;
        this.f30521f = pk9Var;
        if (zM12812k) {
            ri1Var.getClass();
            sr3Var = ri1Var.f30522g;
        } else {
            sr3Var = new sr3();
        }
        this.f30522g = sr3Var;
        this.f30523h = ri1Var != null ? ri1Var.f30523h : new lo7();
        if (zM12812k) {
            ri1Var.getClass();
            configuration = ri1Var.f30524i;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.f30524i = configuration;
        if (zM12812k) {
            ri1Var.getClass();
            ky5VarM4847q = ri1Var.f30525j;
        } else {
            ky5VarM4847q = i15.m4847q(new Configuration(configuration));
        }
        this.f30525j = ky5VarM4847q;
        if (zM12812k) {
            ri1Var.getClass();
            c0945zg = ri1Var.f30526k;
        } else {
            c0945zg = new C0945zg(view.getContext());
        }
        this.f30526k = c0945zg;
        if (zM12812k) {
            ri1Var.getClass();
            c0770uq = ri1Var.f30527l;
        } else {
            c0770uq = new C0770uq(view.getContext());
        }
        this.f30527l = c0770uq;
        if (zM12812k) {
            ri1Var.getClass();
            d65Var = ri1Var.f30528m;
        } else {
            d65Var = new d65(view.getContext(), (byte) 1);
        }
        this.f30528m = d65Var;
        if (zM12812k) {
            ri1Var.getClass();
            c0873xi = ri1Var.f30529n;
        } else {
            c0873xi = new C0873xi(d65Var);
        }
        this.f30529n = c0873xi;
        if (zM12812k) {
            ri1Var.getClass();
            c0431ll = ri1Var.f30530o;
        } else {
            view.getContext();
            c0431ll = new C0431ll((byte) 0);
        }
        this.f30530o = c0431ll;
        if (zM12812k) {
            ri1Var.getClass();
            ky5Var = ri1Var.f30531p;
        } else {
            ky5Var = new ky5(iz1.m5372v(view.getContext()), fv7.f10092W);
        }
        this.f30531p = ky5Var;
        this.f30532q = view == (ri1Var != null ? ri1Var.f30516a : null) ? ri1Var.f30532q : new t36(view);
        if (zM12812k) {
            ri1Var.getClass();
            c0881xq = ri1Var.f30533r;
        } else {
            c0881xq = new C0881xq(ViewConfiguration.get(view.getContext()));
        }
        this.f30533r = c0881xq;
        this.f30534s = ri1Var != null ? ri1Var.f30534s : new ve4();
        this.f30535t = new jj4();
        this.f30536u = ri1Var != null ? ri1Var.f30536u : new b71();
        this.f30538w = new C0083c6(this, (byte) 21);
        this.f30540y = new qi1(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m9285a(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(123858079);
        byte b = 4;
        int i2 = (k93Var.m6074h(viewTreeObserverOnGlobalLayoutListenerC0429lj) ? 4 : 2) | i | (k93Var.m6074h(bh1Var) ? 32 : 16) | (k93Var.m6074h(this) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            Object tag = viewTreeObserverOnGlobalLayoutListenerC0429lj.getTag(R.id.inspection_slot_table_set);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof s64) && !(tag instanceof x64))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = viewTreeObserverOnGlobalLayoutListenerC0429lj.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof s64) || (tag2 instanceof x64))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(k93Var.m6099y());
                k93Var.f17488q = true;
                k93Var.f17453C = true;
                k93Var.f17474c.m4013c();
                k93Var.f17458H.m4013c();
                jc8 jc8Var = k93Var.f17459I;
                gc8 gc8Var = jc8Var.f16030a;
                jc8Var.f16034e = gc8Var.f10871r;
                jc8Var.f16035f = gc8Var.f10872s;
            }
            boolean zM6070f = k93Var.m6070f(viewTreeObserverOnGlobalLayoutListenerC0429lj.getView());
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new rk9(viewTreeObserverOnGlobalLayoutListenerC0429lj.getView());
                k93Var.m6083l0(objM6051Q);
            }
            rk9 rk9Var = (rk9) objM6051Q;
            fb7 fb7VarMo1659a = os4.f26174a.mo1659a(m9288d());
            cb7 cb7Var = ss4.f32800a;
            m9291g();
            nw7 nw7Var = this.f30520e;
            nw7Var.getClass();
            fb7 fb7VarMo1659a2 = cb7Var.mo1659a(nw7Var);
            fb7 fb7VarMo1659a3 = AbstractC0097ck.f4515d.mo1659a(this.f30522g);
            fb7 fb7VarMo1659a4 = AbstractC0097ck.f4516e.mo1659a(this.f30523h);
            we2 we2Var = oj1.f25539v;
            boolean zM6074h = k93Var.m6074h(this);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6074h || objM6051Q2 == c0769up) {
                objM6051Q2 = new s11(this, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            fb7 fb7VarM1661c = we2Var.m1661c((y73) objM6051Q2);
            fb7 fb7VarMo1659a5 = AbstractC0097ck.f4513b.mo1659a(viewTreeObserverOnGlobalLayoutListenerC0429lj.getContext());
            fb7 fb7VarMo1659a6 = yz3.f42541a.mo1659a(set);
            fb7 fb7VarMo1659a7 = AbstractC0097ck.f4512a.mo1659a(viewTreeObserverOnGlobalLayoutListenerC0429lj.getConfiguration());
            we2 we2Var2 = nv7.f24455a;
            boolean zM6074h2 = k93Var.m6074h(viewTreeObserverOnGlobalLayoutListenerC0429lj);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0910yi(viewTreeObserverOnGlobalLayoutListenerC0429lj, (byte) 3);
                k93Var.m6083l0(objM6051Q3);
            }
            fb7 fb7VarM1661c2 = we2Var2.m1661c((y73) objM6051Q3);
            fb7 fb7VarMo1659a8 = AbstractC0097ck.f4517f.mo1659a(viewTreeObserverOnGlobalLayoutListenerC0429lj.getView());
            we2 we2Var3 = oj1.f25541x;
            boolean zM6074h3 = k93Var.m6074h(viewTreeObserverOnGlobalLayoutListenerC0429lj);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h3 || objM6051Q4 == c0769up) {
                objM6051Q4 = new C0910yi(viewTreeObserverOnGlobalLayoutListenerC0429lj, b);
                k93Var.m6083l0(objM6051Q4);
            }
            yb4.m12573c(new fb7[]{fb7VarMo1659a, fb7VarMo1659a2, fb7VarMo1659a3, fb7VarMo1659a4, fb7VarM1661c, fb7VarMo1659a5, fb7VarMo1659a6, fb7VarMo1659a7, fb7VarM1661c2, fb7VarMo1659a8, we2Var3.m1661c((y73) objM6051Q4), oj1.f25537t.mo1659a(viewTreeObserverOnGlobalLayoutListenerC0429lj.getViewConfiguration()), pk3.f27403a.mo1659a(rk9Var)}, e72.m2831y(1317454175, new pi1(viewTreeObserverOnGlobalLayoutListenerC0429lj, this, bh1Var), k93Var), k93Var, 56);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pi1(this, viewTreeObserverOnGlobalLayoutListenerC0429lj, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9286b() {
        int i = this.f30537v - 1;
        this.f30537v = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.f30537v = 0;
        }
        if (i == 0) {
            View view = this.f30516a;
            Context context = view.getContext();
            qi1 qi1Var = this.f30540y;
            context.unregisterComponentCallbacks(qi1Var);
            jj4 jj4Var = this.f30535t;
            if (jj4Var.f16313b == null) {
                jj4Var.f16312a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(qi1Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final cj1 m9287c() {
        m9291g();
        cj1 cj1Var = this.f30518c;
        cj1Var.getClass();
        return cj1Var;
    }

    /* JADX INFO: renamed from: d */
    public final mn4 m9288d() {
        m9291g();
        mn4 mn4Var = this.f30519d;
        mn4Var.getClass();
        return mn4Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m9289e() {
        int i = this.f30537v + 1;
        this.f30537v = i;
        if (i == 1) {
            View view = this.f30516a;
            Context context = view.getContext();
            qi1 qi1Var = this.f30540y;
            context.registerComponentCallbacks(qi1Var);
            m9290f(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            jj4 jj4Var = this.f30535t;
            jj4Var.f16314c.setValue(Boolean.valueOf(zHasWindowFocus));
            ky5 ky5Var = jj4Var.f16313b;
            C0083c6 c0083c6 = this.f30538w;
            if (ky5Var == null) {
                jj4Var.f16312a = c0083c6;
            }
            if (ky5Var != null) {
                ky5Var.setValue(c0083c6.mo240b());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(qi1Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9290f(Configuration configuration) {
        int iUpdateFrom = this.f30524i.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.f30522g.f32762a.entrySet().iterator();
            while (it.hasNext()) {
                qr3 qr3Var = (qr3) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (qr3Var == null || Configuration.needNewResources(iUpdateFrom, qr3Var.f29258b)) {
                    it.remove();
                }
            }
            this.f30525j.setValue(new Configuration(configuration));
            lo7 lo7Var = this.f30523h;
            synchronized (lo7Var) {
                lo7Var.f20154a.m1679c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.f30531p.setValue(iz1.m5372v(this.f30516a.getContext()));
            }
            if ((iUpdateFrom & 805248384) != 0) {
                jj4 jj4Var = this.f30535t;
                C0083c6 c0083c6 = this.f30538w;
                ky5 ky5Var = jj4Var.f16313b;
                if (ky5Var != null) {
                    ky5Var.setValue(c0083c6.mo240b());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m9291g() {
        if (this.f30517b) {
            return;
        }
        this.f30517b = true;
        cj1 cj1Var = this.f30518c;
        View view = this.f30516a;
        if (cj1Var == null) {
            cj1 cj1VarM1829a = co9.m1829a(view);
            if (cj1VarM1829a == null) {
                Object parent = view.getParent();
                while (cj1VarM1829a == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    cj1VarM1829a = co9.m1829a(view2);
                    parent = jt4.m5864l(view2);
                }
            }
            if (cj1VarM1829a == null) {
                cj1VarM1829a = co9.m1830b(view);
            }
            this.f30518c = cj1VarM1829a;
        }
        if (this.f30519d == null) {
            mn4 mn4VarM10395u = tt4.m10395u(view);
            if (mn4VarM10395u == null) {
                fr2.m3619r("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.f30519d = mn4VarM10395u;
        }
        if (this.f30520e == null) {
            nw7 nw7VarM2563w = du4.m2563w(view);
            if (nw7VarM2563w == null) {
                fr2.m3619r("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.f30520e = nw7VarM2563w;
        }
        if (this.f30521f == null) {
            this.f30521f = qu4.m8955k(view);
        }
    }
}
