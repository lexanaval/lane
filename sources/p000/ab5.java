package p000;

import android.content.Context;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ab5 extends AbstractC0041b0 implements p82 {

    /* JADX INFO: renamed from: r */
    public final Window f461r;

    /* JADX INFO: renamed from: s */
    public final ky5 f462s;

    /* JADX INFO: renamed from: t */
    public boolean f463t;

    public ab5(Context context, Window window) {
        super(context);
        this.f461r = window;
        this.f462s = i15.m4847q(o99.f25045g);
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: a */
    public final void mo214a(int i, k93 k93Var) {
        k93Var.m6067d0(576708319);
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ((m83) this.f462s.getValue()).mo5o(k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pt3(this, i, (byte) 12);
        }
    }

    @Override // p000.AbstractC0041b0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f463t;
    }

    @Override // p000.p82
    public final Window getWindow() {
        return this.f461r;
    }
}
