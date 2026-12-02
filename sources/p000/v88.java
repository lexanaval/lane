package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v88 implements qw2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zj9 f36771a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ c98 f36772b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ e42 f36773c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ id8 f36774d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ w73 f36775e;

    public v88(zj9 zj9Var, c98 c98Var, e42 e42Var, id8 id8Var, w73 w73Var) {
        this.f36771a = zj9Var;
        this.f36772b = c98Var;
        this.f36773c = e42Var;
        this.f36774d = id8Var;
        this.f36775e = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // p000.qw2
    /* JADX INFO: renamed from: a */
    public final Object mo4721a(iy7 iy7Var, float f, nn1 nn1Var) {
        u88 u88Var;
        c98 c98Var = this.f36772b;
        C0723tg c0723tg = c98Var.f3937e;
        if (nn1Var instanceof u88) {
            u88Var = (u88) nn1Var;
            int i = u88Var.f35290n;
            if ((i & Integer.MIN_VALUE) != 0) {
                u88Var.f35290n = i - Integer.MIN_VALUE;
            } else {
                u88Var = new u88(this, (pn1) nn1Var);
            }
        } else {
            u88Var = new u88(this, (pn1) nn1Var);
        }
        Object objMo4721a = u88Var.f35288l;
        int i2 = u88Var.f35290n;
        w73 w73Var = this.f36775e;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo4721a);
                float fMo12296e = this.f36771a.mo12296e();
                float fM7751j = nv4.m7751j(f, -fMo12296e, fMo12296e);
                if (fM7751j > 0.0f) {
                    i02 i02VarM10299c = c0723tg.m10299c();
                    d98 d98Var = d98.f5742i;
                    if (i02VarM10299c.m4810c(d98Var)) {
                        float fMax = Math.max(0.0f, c0723tg.m10299c().m4813f(d98Var) - c0723tg.m10301e());
                        float f2 = zy0.f44076e;
                        e42 e42Var = this.f36773c;
                        float fMo859r0 = e42Var.mo859r0(f2);
                        if (fMax < fMo859r0) {
                            fM7751j *= fMax / fMo859r0;
                            float fMo859r1 = e42Var.mo859r0(zy0.f44075d);
                            if (f >= fMo859r1) {
                                fM7751j = Math.max(fM7751j, fMo859r1);
                            }
                        }
                    }
                }
                id8 id8Var = this.f36774d;
                u88Var.f35290n = 1;
                objMo4721a = id8Var.mo4721a(iy7Var, fM7751j, u88Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo4721a == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo4721a);
            }
            float fFloatValue = ((Number) objMo4721a).floatValue();
            if (!c98Var.m1637e()) {
                w73Var.mo240b();
            }
            return new Float(fFloatValue);
        } catch (Throwable th) {
            if (!c98Var.m1637e()) {
                w73Var.mo240b();
            }
            throw th;
        }
    }
}
