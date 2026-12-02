package p000;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: fj */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0208fj extends nb5 implements zz0, f38, n74, ke4, m89 {

    /* JADX INFO: renamed from: w */
    public final m41 f9488w = new m41(this, 9);

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f9489x;

    public C0208fj(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        this.f9489x = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // p000.zz0
    /* JADX INFO: renamed from: A0 */
    public final Object mo3541A0(im5 im5Var, C0058bh c0058bh, pn1 pn1Var) {
        long jMo636P = im5Var.mo636P(0L);
        uj7 uj7Var = (uj7) c0058bh.mo240b();
        uj7 uj7VarM10739m = uj7Var != null ? uj7Var.m10739m(jMo636P) : null;
        if (uj7VarM10739m != null) {
            this.f9489x.requestRectangleOnScreen(new Rect((int) uj7VarM10739m.f35799a, (int) uj7VarM10739m.f35800b, (int) uj7VarM10739m.f35801c, (int) uj7VarM10739m.f35802d), false);
        }
        return dc9.f5870a;
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: N */
    public final boolean mo3542N(KeyEvent keyEvent) {
        az2 az2Var;
        int[] iArr = hz2.f13538a;
        long jM2466H = ds7.m2466H(keyEvent);
        byte b = 8;
        if (i74.m4898a(jM2466H, i74.f13970b)) {
            az2Var = new az2(2);
        } else if (i74.m4898a(jM2466H, i74.f13971c)) {
            az2Var = new az2(1);
        } else if (i74.m4898a(jM2466H, i74.f13984p)) {
            az2Var = new az2(keyEvent.isShiftPressed() ? 2 : 1);
        } else if (i74.m4898a(jM2466H, i74.f13975g)) {
            az2Var = new az2(4);
        } else if (i74.m4898a(jM2466H, i74.f13974f)) {
            az2Var = new az2(3);
        } else if (i74.m4898a(jM2466H, i74.f13972d) || i74.m4898a(jM2466H, i74.f13956C)) {
            az2Var = new az2(5);
        } else if (i74.m4898a(jM2466H, i74.f13973e) || i74.m4898a(jM2466H, i74.f13957D)) {
            az2Var = new az2(6);
        } else if (i74.m4898a(jM2466H, i74.f13976h) || i74.m4898a(jM2466H, i74.f13986r) || i74.m4898a(jM2466H, i74.f13958E)) {
            az2Var = new az2(7);
        } else {
            az2Var = (i74.m4898a(jM2466H, i74.f13969a) || i74.m4898a(jM2466H, i74.f13989u)) ? new az2(8) : null;
        }
        if (az2Var != null) {
            byte b2 = az2Var.f1869a;
            if (ds7.m2468J(keyEvent) == 2) {
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f9489x;
                zz2 zz2VarM7376g = ((mz2) viewTreeObserverOnGlobalLayoutListenerC0429lj.getFocusOwner()).m7376g();
                if (zz2VarM7376g != null && zz2VarM7376g.f44128w && viewTreeObserverOnGlobalLayoutListenerC0429lj.m6860x(b2)) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getPlayNavigationSoundEffect$ui().mo5o(az2Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                Boolean boolM7375f = ((mz2) viewTreeObserverOnGlobalLayoutListenerC0429lj.getFocusOwner()).m7375f(b2, viewTreeObserverOnGlobalLayoutListenerC0429lj.getEmbeddedViewFocusRect(), new m41(az2Var, b));
                if (boolM7375f == null) {
                    return true;
                }
                if (boolM7375f.booleanValue()) {
                    viewTreeObserverOnGlobalLayoutListenerC0429lj.getPlayNavigationSoundEffect$ui().mo5o(az2Var, Boolean.valueOf(keyEvent.getRepeatCount() > 0));
                    return true;
                }
                if (b2 != 1 && b2 != 2) {
                    return false;
                }
                Integer numM4798c = hz2.m4798c(b2);
                int iIntValue = numM4798c != null ? numM4798c.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = viewTreeObserverOnGlobalLayoutListenerC0429lj.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewTreeObserverOnGlobalLayoutListenerC0429lj.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(viewTreeObserverOnGlobalLayoutListenerC0429lj)) {
                    return ((mz2) viewTreeObserverOnGlobalLayoutListenerC0429lj.getFocusOwner()).m7378i(b2);
                }
            }
        }
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo1152s0(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, this.f9488w, new C0077c0(l36VarMo30s, (byte) 1));
    }

    @Override // p000.n74
    /* JADX INFO: renamed from: n */
    public final boolean mo3543n(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.m89
    /* JADX INFO: renamed from: s */
    public final Object mo3226s() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
    }
}
