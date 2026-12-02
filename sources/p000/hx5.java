package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hx5 implements qw2 {

    /* JADX INFO: renamed from: a */
    public final id8 f13436a;

    /* JADX INFO: renamed from: b */
    public final l12 f13437b;

    public hx5(id8 id8Var, l12 l12Var) {
        this.f13436a = id8Var;
        this.f13437b = l12Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.qw2
    /* JADX INFO: renamed from: a */
    public final Object mo4721a(iy7 iy7Var, float f, nn1 nn1Var) {
        gx5 gx5Var;
        if (nn1Var instanceof gx5) {
            gx5Var = (gx5) nn1Var;
            int i = gx5Var.f11905n;
            if ((i & Integer.MIN_VALUE) != 0) {
                gx5Var.f11905n = i - Integer.MIN_VALUE;
            } else {
                gx5Var = new gx5(this, (pn1) nn1Var);
            }
        } else {
            gx5Var = new gx5(this, (pn1) nn1Var);
        }
        Object objM5040c = gx5Var.f11903l;
        int i2 = gx5Var.f11905n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(objM5040c);
            oy4 oy4Var = new oy4(this, iy7Var, (byte) 12);
            gx5Var.f11905n = 1;
            objM5040c = this.f13436a.m5040c(iy7Var, f, oy4Var, gx5Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM5040c == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM5040c);
        }
        float fFloatValue = ((Number) objM5040c).floatValue();
        l12 l12Var = this.f13437b;
        if (l12Var.m2600l() == 0.0f || Math.abs(l12Var.m2600l()) >= 0.001d) {
            new Float(l12Var.m2600l());
        } else {
            int iM2599k = l12Var.m2599k();
            if (l12Var.f6847k.mo2590a()) {
                e65.m2776G(((tw5) l12Var.f6849m.getValue()).f34791s, null, null, new qw5(l12Var, nn1Var2, (byte) 2), 3);
            }
            l12Var.m2607t(iM2599k, 0.0f, false);
        }
        return new Float(fFloatValue);
    }
}
