package p000;

import com.skiy.lane.MainActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oi1 extends AbstractC0041b0 {

    /* JADX INFO: renamed from: r */
    public final ky5 f25448r;

    /* JADX INFO: renamed from: s */
    public boolean f25449s;

    public oi1(MainActivity mainActivity) {
        super(mainActivity);
        this.f25448r = i15.m4847q(null);
    }

    @Override // p000.AbstractC0041b0
    /* JADX INFO: renamed from: a */
    public final void mo214a(int i, k93 k93Var) {
        k93Var.m6067d0(420213850);
        int i2 = (k93Var.m6074h(this) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            m83 m83Var = (m83) this.f25448r.getValue();
            if (m83Var == null) {
                k93Var.m6065c0(-1238823553);
            } else {
                k93Var.m6065c0(98585282);
                m83Var.mo5o(k93Var, 0);
            }
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0928z(this, i, (byte) 12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return oi1.class.getName();
    }

    @Override // p000.AbstractC0041b0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f25449s;
    }

    public final void setContent(m83 m83Var) {
        this.f25449s = true;
        this.f25448r.setValue(m83Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            m726d();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
