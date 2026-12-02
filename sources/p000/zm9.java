package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class zm9 extends ym9 {

    /* JADX INFO: renamed from: s */
    public nz3 f43603s;

    public zm9(jn9 jn9Var, zm9 zm9Var) {
        super(jn9Var, zm9Var);
        this.f43603s = null;
        this.f43603s = zm9Var.f43603s;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: b */
    public jn9 mo4201b() {
        return jn9.m5773c(null, this.f42074c.consumeStableInsets());
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: c */
    public jn9 mo4202c() {
        return jn9.m5773c(null, this.f42074c.consumeSystemWindowInsets());
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: l */
    public final nz3 mo4204l() {
        nz3 nz3Var = this.f43603s;
        if (nz3Var != null) {
            return nz3Var;
        }
        WindowInsets windowInsets = this.f42074c;
        nz3 nz3VarM7781b = nz3.m7781b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.f43603s = nz3VarM7781b;
        return nz3VarM7781b;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: s */
    public boolean mo4206s() {
        return this.f42074c.isConsumed();
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: z */
    public void mo1229z(nz3 nz3Var) {
        this.f43603s = nz3Var;
    }

    public zm9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
        this.f43603s = null;
    }
}
