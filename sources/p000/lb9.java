package p000;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lb9 implements InterfaceC0445lz {

    /* JADX INFO: renamed from: i */
    public final te4 f19510i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f19511j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public Object f19512k;

    public lb9(te4 te4Var) {
        this.f19510i = te4Var;
        this.f19512k = te4Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m6715a() {
        this.f19511j.clear();
        this.f19512k = this.f19510i;
        this.f19510i.m10221S();
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: i */
    public final Object mo6716i() {
        return this.f19512k;
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: j */
    public final void mo6717j(int i, Object obj) {
        ((te4) this.f19512k).m10205C(i, (te4) obj);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: k */
    public final void mo6718k(Object obj) {
        this.f19511j.add(this.f19512k);
        this.f19512k = obj;
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: l */
    public final void mo6719l() {
        vj7 rectManager;
        C0538oh autofillManager;
        vj7 rectManager2;
        te4 te4Var = (te4) this.f19512k;
        C0288hp c0288hp = te4Var.f33828N;
        if (!te4Var.m10213K()) {
            sy3.m9964a("onReuse is only expected on attached node");
        }
        ak9 ak9Var = te4Var.f33854w;
        if (ak9Var != null) {
            View view = ak9Var.f8226j;
            if (view.getParent() != ak9Var) {
                ak9Var.addView(view);
            } else {
                ak9Var.f8230n.mo240b();
            }
        }
        gf4 gf4Var = te4Var.f33830P;
        if (gf4Var != null) {
            gf4Var.m4079i(false);
        }
        te4Var.f33816B = false;
        if (te4Var.f33839Y) {
            te4Var.f33839Y = false;
        } else {
            nb5 nb5Var = (dq8) te4Var.f33828N.f13143f;
            for (nb5 nb5Var2 = nb5Var; nb5Var2 != null; nb5Var2 = nb5Var2.f23505m) {
                if (nb5Var2.f23514v) {
                    nb5Var2.mo5988i1();
                }
            }
            for (nb5 nb5Var3 = nb5Var; nb5Var3 != null; nb5Var3 = nb5Var3.f23505m) {
                if (nb5Var3.f23514v) {
                    nb5Var3.mo5990k1();
                }
            }
            while (nb5Var != null) {
                if (nb5Var.f23514v) {
                    nb5Var.mo5987e1();
                }
                nb5Var = nb5Var.f23505m;
            }
        }
        int i = te4Var.f33841j;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = te4Var.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null && (rectManager2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.getRectManager()) != null) {
            rectManager2.m11042h(te4Var);
        }
        te4Var.f33841j = e38.f7080a.addAndGet(1);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = te4Var.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj2 != null) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj2.m13216getLayoutNodes().m1683g(i);
            viewTreeObserverOnGlobalLayoutListenerC0429lj2.m13216getLayoutNodes().m1685i(te4Var.f33841j, te4Var);
        }
        for (nb5 nb5Var4 = (nb5) c0288hp.f13144g; nb5Var4 != null; nb5Var4 = nb5Var4.f23506n) {
            nb5Var4.mo5986d1();
        }
        c0288hp.m4648i();
        if (c0288hp.m4646g(8)) {
            te4Var.m10211I();
        }
        te4.m10201Z(te4Var);
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj3 = te4Var.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj3 != null && (autofillManager = viewTreeObserverOnGlobalLayoutListenerC0429lj3.getAutofillManager()) != null) {
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj4 = autofillManager.f25375k;
            d65 d65Var = autofillManager.f25373i;
            de5 de5Var = autofillManager.f25380p;
            if (de5Var.m2350f(i)) {
                d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj4, i, false);
            }
            c38 c38VarM10254w = te4Var.m10254w();
            if (c38VarM10254w != null && c38VarM10254w.f3627i.m12111b(l38.f19088r)) {
                de5Var.m2345a(te4Var.f33841j);
                d65Var.m2263s(viewTreeObserverOnGlobalLayoutListenerC0429lj4, te4Var.f33841j, true);
            }
        }
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj5 = te4Var.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj5 == null || (rectManager = viewTreeObserverOnGlobalLayoutListenerC0429lj5.getRectManager()) == null) {
            return;
        }
        rectManager.m11041g(te4Var);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: m */
    public final void mo6720m(int i, int i2, int i3) {
        ((te4) this.f19512k).m10217O(i, i2, i3);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: n */
    public final void mo6721n(int i, int i2) {
        ((te4) this.f19512k).m10222T(i, i2);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: o */
    public final void mo6722o() {
        ArrayList arrayList = this.f19511j;
        this.f19512k = arrayList.remove(arrayList.size() - 1);
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: p */
    public final void mo6723p(int i, Object obj) {
    }

    @Override // p000.InterfaceC0445lz
    /* JADX INFO: renamed from: q */
    public final void mo6724q() {
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f19510i.f33853v;
        if (viewTreeObserverOnGlobalLayoutListenerC0429lj != null) {
            viewTreeObserverOnGlobalLayoutListenerC0429lj.m6861y();
        }
    }
}
