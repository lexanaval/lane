package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class co9 {

    /* JADX INFO: renamed from: a */
    public static final xe5 f4709a;

    static {
        long[] jArr = gx7.f11914a;
        f4709a = new xe5();
    }

    /* JADX INFO: renamed from: a */
    public static final cj1 m1829a(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof cj1) {
            return (cj1) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final oj7 m1830b(View view) {
        qo1 qo1Var;
        C0733tq c0733tq;
        if (!view.isAttachedToWindow()) {
            sy3.m9965b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object objM5864l = jt4.m5864l(view);
        while (objM5864l instanceof View) {
            View view2 = (View) objM5864l;
            if (view2.getId() == 16908290) {
                break;
            }
            objM5864l = view2.getParent();
            view = view2;
        }
        cj1 cj1VarM1829a = m1829a(view);
        if (cj1VarM1829a != null) {
            if (cj1VarM1829a instanceof oj7) {
                return (oj7) cj1VarM1829a;
            }
            fr2.m3619r("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((xn9) yn9.f42116a.get()).getClass();
        qo1 qo1Var2 = tn2.f34412i;
        rp8 rp8Var = C0659rq.f30988u;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            qo1Var = (qo1) C0659rq.f30988u.getValue();
        } else {
            qo1Var = (qo1) C0659rq.f30989v.get();
            if (qo1Var == null) {
                fr2.m3619r("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        qo1 qo1VarMo88J = qo1Var.mo88J(qo1Var2);
        C0733tq c0733tq2 = (C0733tq) qo1VarMo88J.mo89O(hf3.f12670A);
        if (c0733tq2 != null) {
            c0733tq = new C0733tq(c0733tq2);
            d92 d92Var = (d92) c0733tq.f34519k;
            synchronized (d92Var.f5694b) {
                d92Var.f5693a = false;
            }
        } else {
            c0733tq = null;
        }
        ck7 ck7Var = new ck7();
        qo1 ic5Var = (hc5) qo1VarMo88J.mo89O(ko3.f18370z);
        if (ic5Var == null) {
            ic5Var = new ic5(view.getContext().getApplicationContext());
            ck7Var.f4584i = ic5Var;
        }
        if (c0733tq != null) {
            qo1Var2 = c0733tq;
        }
        qo1 qo1VarMo88J2 = qo1VarMo88J.mo88J(qo1Var2).mo88J(ic5Var);
        oj7 oj7Var = new oj7(qo1VarMo88J2);
        synchronized (oj7Var.f25572c) {
            oj7Var.f25589t = true;
        }
        q41 q41VarM5358e = iz1.m5358e(qo1VarMo88J2);
        mn4 mn4VarM10395u = tt4.m10395u(view);
        qn4 qn4VarMo1185g = mn4VarM10395u != null ? mn4VarM10395u.mo1185g() : null;
        if (qn4VarMo1185g == null) {
            sy3.m9966c("ViewTreeLifecycleOwner not found from " + view);
            fr2.m3617p();
            return null;
        }
        view.addOnAttachStateChangeListener(new zn9(view, oj7Var));
        qn4VarMo1185g.m8800a(new bo9(q41VarM5358e, c0733tq, oj7Var, ck7Var));
        view.setTag(R.id.androidx_compose_ui_view_composition_context, oj7Var);
        ub3 ub3Var = ub3.f35381i;
        Handler handler = view.getHandler();
        int i = he3.f12608a;
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0691sl(e65.m2776G(ub3Var, new ge3(handler, "windowRecomposer cleanup", false).f10964n, null, new m98(oj7Var, view, null, (byte) 17), 2), (byte) 4));
        return oj7Var;
    }
}
