package p000;

import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hq9 implements bj1, jn4 {

    /* JADX INFO: renamed from: i */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f13230i;

    /* JADX INFO: renamed from: j */
    public final hj1 f13231j;

    /* JADX INFO: renamed from: k */
    public boolean f13232k;

    /* JADX INFO: renamed from: l */
    public qn4 f13233l;

    /* JADX INFO: renamed from: m */
    public bh1 f13234m = C0863x8.f39930i;

    public hq9(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, hj1 hj1Var) {
        this.f13230i = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f13231j = hj1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m4695a() {
        if (!this.f13232k) {
            this.f13232k = true;
            ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f13230i;
            viewTreeObserverOnGlobalLayoutListenerC0429lj.getView().setTag(R.id.wrapped_composition_tag, null);
            qn4 qn4Var = this.f13233l;
            if (qn4Var != null) {
                qn4Var.m8805f(this);
            }
            this.f13233l = null;
            aa2 aa2Var = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19885o;
            if (aa2Var != null) {
                aa2Var.f416j.mo240b();
            }
            viewTreeObserverOnGlobalLayoutListenerC0429lj.f19885o = null;
        }
        this.f13231j.m4553m();
    }

    /* JADX INFO: renamed from: b */
    public final void m4696b(m83 m83Var) {
        this.f13230i.setOnReadyForComposition(new fq9(this, (bh1) m83Var, (byte) 0));
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        if (dn4Var == dn4.ON_DESTROY) {
            m4695a();
        } else {
            if (dn4Var != dn4.ON_CREATE || this.f13232k) {
                return;
            }
            m4696b(this.f13234m);
        }
    }
}
