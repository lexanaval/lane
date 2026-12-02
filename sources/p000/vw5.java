package p000;

import com.google.android.gms.common.internal.AbstractC0102a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vw5 implements gv0 {

    /* JADX INFO: renamed from: i */
    public boolean f37706i;

    /* JADX INFO: renamed from: j */
    public final Object f37707j;

    /* JADX INFO: renamed from: k */
    public final Object f37708k;

    /* JADX INFO: renamed from: l */
    public Object f37709l;

    /* JADX INFO: renamed from: m */
    public Object f37710m;

    /* JADX INFO: renamed from: n */
    public final Object f37711n;

    public vw5(int i, float f, dx5 dx5Var) {
        this.f37707j = dx5Var;
        this.f37708k = new hy5(i);
        this.f37709l = new gy5(f);
        this.f37711n = new ph4(i, 30, 100);
    }

    @Override // p000.gv0
    /* JADX INFO: renamed from: a */
    public final void mo2111a(ok1 ok1Var) {
        ((ic3) this.f37711n).f14280m.post(new a93(this, ok1Var, false, (byte) 10));
    }

    /* JADX INFO: renamed from: b */
    public final void m11148b(ok1 ok1Var) {
        fy9 fy9Var = (fy9) ((ic3) this.f37711n).f14277j.get((C0590pw) this.f37708k);
        if (fy9Var != null) {
            fy9Var.m3853j(ok1Var);
        }
    }

    public vw5(ic3 ic3Var, AbstractC0102a abstractC0102a, C0590pw c0590pw) {
        Objects.requireNonNull(ic3Var);
        this.f37711n = ic3Var;
        this.f37709l = null;
        this.f37710m = null;
        this.f37706i = false;
        this.f37707j = abstractC0102a;
        this.f37708k = c0590pw;
    }
}
