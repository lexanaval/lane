package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yv8 extends k32 implements ke4, sb3, jj1 {

    /* JADX INFO: renamed from: A */
    public final e01 f42437A;

    /* JADX INFO: renamed from: B */
    public LinkedHashMap f42438B;

    /* JADX INFO: renamed from: y */
    public uw8 f42439y;

    /* JADX INFO: renamed from: z */
    public boolean f42440z;

    public yv8(uw8 uw8Var, p79 p79Var, lx8 lx8Var, boolean z, u74 u74Var) {
        this.f42439y = uw8Var;
        this.f42440z = z;
        e01 e01Var = new e01(uw8Var.f36235g);
        m5993n1(e01Var);
        this.f42437A = e01Var;
        uw8 uw8Var2 = this.f42439y;
        uw8Var2.getClass();
        boolean z2 = this.f42440z;
        uw8Var2.f36229a.f11834i.setValue(new fu8(p79Var, lx8Var, z2, !z2, u74Var.f35244c == 4));
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        uw8 uw8Var = this.f42439y;
        ce4 layoutDirection = u15Var.getLayoutDirection();
        j03 j03Var = (j03) z14.m12822v(this, oj1.f25528k);
        gu8 gu8Var = uw8Var.f36229a;
        eu8 eu8Var = new eu8(u15Var, layoutDirection, j03Var, j);
        gu8Var.f11835j.setValue(eu8Var);
        fu8 fu8Var = (fu8) gu8Var.f11834i.getValue();
        if (fu8Var == null) {
            vy3.m11160d("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
            fr2.m3617p();
            return null;
        }
        sw8 sw8VarM4300e = gu8Var.m4300e(fu8Var, eu8Var);
        long j2 = sw8VarM4300e.f32984c;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        l36 l36VarMo30s = o15Var.mo30s(e65.m2771B(i, i, i2, i2));
        this.f42439y.f36234f.setValue(new gb2(this.f42440z ? u15Var.mo854b0(nv4.m7746e(sw8VarM4300e.f32983b.m3454b(0))) : 0.0f));
        LinkedHashMap linkedHashMap = this.f42438B;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap(2);
        }
        linkedHashMap.put(AbstractC0796vf.f36988a, Integer.valueOf(Math.round(sw8VarM4300e.f32985d)));
        linkedHashMap.put(AbstractC0796vf.f36989b, Integer.valueOf(Math.round(sw8VarM4300e.f32986e)));
        this.f42438B = linkedHashMap;
        return u15Var.mo7507T(i, i2, linkedHashMap, new C0077c0(l36VarMo30s, (byte) 22));
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        this.f42439y.f36231c.setValue(im5Var);
    }
}
