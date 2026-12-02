package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class bn9 extends an9 {

    /* JADX INFO: renamed from: t */
    public nz3 f2981t;

    /* JADX INFO: renamed from: u */
    public nz3 f2982u;

    /* JADX INFO: renamed from: v */
    public nz3 f2983v;

    public bn9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
        this.f2981t = null;
        this.f2982u = null;
        this.f2983v = null;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: k */
    public nz3 mo1225k() {
        nz3 nz3Var = this.f2982u;
        if (nz3Var != null) {
            return nz3Var;
        }
        nz3 nz3VarM7782c = nz3.m7782c(this.f42074c.getMandatorySystemGestureInsets());
        this.f2982u = nz3VarM7782c;
        return nz3VarM7782c;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: m */
    public nz3 mo1226m() {
        nz3 nz3Var = this.f2981t;
        if (nz3Var != null) {
            return nz3Var;
        }
        nz3 nz3VarM7782c = nz3.m7782c(this.f42074c.getSystemGestureInsets());
        this.f2981t = nz3VarM7782c;
        return nz3VarM7782c;
    }

    @Override // p000.gn9
    /* JADX INFO: renamed from: o */
    public nz3 mo1227o() {
        nz3 nz3Var = this.f2983v;
        if (nz3Var != null) {
            return nz3Var;
        }
        nz3 nz3VarM7782c = nz3.m7782c(this.f42074c.getTappableElementInsets());
        this.f2983v = nz3VarM7782c;
        return nz3VarM7782c;
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: r */
    public jn9 mo1228r(int i, int i2, int i3, int i4) {
        return jn9.m5773c(null, this.f42074c.inset(i, i2, i3, i4));
    }

    public bn9(jn9 jn9Var, bn9 bn9Var) {
        super(jn9Var, bn9Var);
        this.f2981t = null;
        this.f2982u = null;
        this.f2983v = null;
    }

    @Override // p000.zm9, p000.gn9
    /* JADX INFO: renamed from: z */
    public void mo1229z(nz3 nz3Var) {
    }
}
