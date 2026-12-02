package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b03 extends nb5 implements pz2 {
    @Override // p000.pz2
    /* JADX INFO: renamed from: M */
    public final void mo736M(nz2 nz2Var) {
        View viewM11802z = x11.m11802z(this);
        nz2Var.mo4386c(this.f23501i.f23514v && x11.m11802z(this).hasFocusable());
        View viewFindFocus = viewM11802z.findFocus();
        if (viewFindFocus != null) {
            nz2Var.mo7778d(hz2.m4796a(viewFindFocus, viewM11802z));
        }
    }
}
