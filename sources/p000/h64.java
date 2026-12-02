package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h64 extends f64 {

    /* JADX INFO: renamed from: j */
    public final u54 f12240j;

    /* JADX INFO: renamed from: k */
    public final List f12241k;

    /* JADX INFO: renamed from: l */
    public final int f12242l;

    /* JADX INFO: renamed from: m */
    public int f12243m;

    public h64(e44 e44Var, u54 u54Var) {
        super(e44Var, u54Var, (String) null, 12);
        this.f12240j = u54Var;
        List listM12040T0 = xb1.m12040T0(u54Var.f35127i.keySet());
        this.f12241k = listM12040T0;
        this.f12242l = listM12040T0.size() << 1;
        this.f12243m = -1;
    }

    @Override // p000.f64, p000.AbstractC0892y0
    /* JADX INFO: renamed from: F */
    public final b54 mo3313F(String str) {
        str.getClass();
        return this.f12243m % 2 == 0 ? c54.m1587c(str) : (b54) s05.m9516o(str, this.f12240j);
    }

    @Override // p000.f64, p000.AbstractC0892y0
    /* JADX INFO: renamed from: R */
    public final String mo3314R(g48 g48Var, int i) {
        g48Var.getClass();
        return (String) this.f12241k.get(i / 2);
    }

    @Override // p000.f64, p000.AbstractC0892y0
    /* JADX INFO: renamed from: T */
    public final b54 mo3315T() {
        return this.f12240j;
    }

    @Override // p000.f64
    /* JADX INFO: renamed from: Y */
    public final u54 mo3315T() {
        return this.f12240j;
    }

    @Override // p000.f64, p000.AbstractC0892y0, p000.yi1
    /* JADX INFO: renamed from: a */
    public final void mo2660a(g48 g48Var) {
        g48Var.getClass();
    }

    @Override // p000.f64, p000.yi1
    /* JADX INFO: renamed from: j */
    public final int mo3317j(g48 g48Var) {
        g48Var.getClass();
        int i = this.f12243m;
        if (i >= this.f12242l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f12243m = i2;
        return i2;
    }
}
