package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p84 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26943m;

    /* JADX INFO: renamed from: n */
    public boolean f26944n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ qx7 f26945o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p84(qx7 qx7Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f26943m = b;
        this.f26945o = qx7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26943m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((p84) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f26943m;
        qx7 qx7Var = this.f26945o;
        switch (b) {
            case 0:
                return new p84(qx7Var, nn1Var, (byte) 0);
            case 1:
                return new p84(qx7Var, nn1Var, (byte) 1);
            case 2:
                return new p84(qx7Var, nn1Var, (byte) 2);
            case 3:
                return new p84(qx7Var, nn1Var, (byte) 3);
            case 4:
                return new p84(qx7Var, nn1Var, (byte) 4);
            default:
                return new p84(qx7Var, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f26943m;
        dc9 dc9Var = dc9.f5870a;
        qx7 qx7Var = this.f26945o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f26944n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                dg2 dg2Var = (dg2) qx7Var.m9028e(fk7.m3566a(dg2.class), null, null);
                this.f26944n = true;
                Object objM2782O = e65.m2782O(dg2Var.f6099d, new x42(dg2Var, (nn1) null, (byte) 1), this);
                if (objM2782O != ap1Var) {
                    objM2782O = dc9Var;
                }
                return objM2782O == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f26944n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zi2 zi2Var = (zi2) qx7Var.m9028e(fk7.m3566a(zi2.class), null, null);
                p84 p84Var = new p84(qx7Var, null, (byte) 0);
                this.f26944n = true;
                return zi2Var.m12975e(p84Var, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f26944n;
                if (!z3) {
                    yy4.m12769w(obj);
                    ad7 ad7Var = (ad7) qx7Var.m9028e(fk7.m3566a(ad7.class), null, null);
                    this.f26944n = true;
                    return ad7Var.m257i(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f26944n;
                if (!z4) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = (ig9) qx7Var.m9028e(fk7.m3566a(ig9.class), null, null);
                    this.f26944n = true;
                    return ig9Var.f14558h.m2967e(false, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f26944n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                ig9 ig9Var2 = (ig9) qx7Var.m9028e(fk7.m3566a(ig9.class), null, null);
                this.f26944n = true;
                obj = ig9Var2.m5082f(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                C0561p3 c0561p3 = (C0561p3) obj;
                if (c0561p3 != null) {
                    return c0561p3.f26708c;
                }
                return null;
            default:
                boolean z6 = this.f26944n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                lb0 lb0Var = (lb0) qx7Var.m9028e(fk7.m3566a(lb0.class), null, null);
                this.f26944n = true;
                obj = lb0Var.m6681b(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return new pq7(dc9Var);
                }
                if (qq7Var instanceof nq7) {
                    return new nq7(new rk5(jd4.m5641b(mc4.f21714i1, new Object[0])));
                }
                fr2.m3615n();
                return null;
        }
    }
}
