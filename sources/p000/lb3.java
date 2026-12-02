package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lb3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f19493m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f19494n;

    /* JADX INFO: renamed from: o */
    public boolean f19495o;

    /* JADX INFO: renamed from: p */
    public float f19496p;

    /* JADX INFO: renamed from: q */
    public Serializable f19497q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f19498r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f19499s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb3(boolean z, cb3 cb3Var, gy5 gy5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f19495o = z;
        this.f19498r = cb3Var;
        this.f19499s = gy5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19493m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((lb3) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((lb3) mo6u((nn1) obj2, Float.valueOf(((Number) obj).floatValue()))).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f19493m;
        Object obj2 = this.f19499s;
        Object obj3 = this.f19498r;
        switch (b) {
            case 0:
                return new lb3(this.f19495o, (cb3) obj3, (gy5) obj2, nn1Var);
            default:
                lb3 lb3Var = new lb3((v85) obj3, (zo1) obj2, nn1Var);
                lb3Var.f19496p = ((Number) obj).floatValue();
                return lb3Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        bk7 bk7Var;
        float f;
        ck7 ck7Var;
        boolean z;
        byte b = this.f19493m;
        qo1 qo1Var = this.f27540j;
        Object obj2 = this.f19499s;
        ap1 ap1Var = ap1.f1423i;
        Object obj3 = this.f19498r;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                gy5 gy5Var = (gy5) obj2;
                cb3 cb3Var = (cb3) obj3;
                boolean z2 = this.f19494n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (this.f19495o) {
                        qo1Var.getClass();
                        hc5 hc5Var = (hc5) qo1Var.mo89O(ko3.f18370z);
                        float fMo1630B = hc5Var != null ? hc5Var.mo1630B() : 1.0f;
                        if (fMo1630B <= 0.0f) {
                            cb3Var.m1657a(Long.MAX_VALUE);
                            long j = cb3Var.f4028a - 1600000000;
                            if (j < 0) {
                                j = 0;
                            }
                            gy5Var.m4325i((float) (j / 9.0E8d));
                        } else {
                            bk7Var = new bk7();
                            f = fMo1630B;
                        }
                    }
                    return dc9Var;
                }
                if (!z2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f = this.f19496p;
                bk7Var = (bk7) this.f19497q;
                yy4.m12769w(obj);
                while (cb3Var.f4028a != 2500000000L) {
                    kb3 kb3Var = new kb3(bk7Var, cb3Var, f, gy5Var);
                    this.f19497q = bk7Var;
                    this.f19496p = f;
                    this.f19494n = true;
                    qo1Var.getClass();
                    if (rq4.m9396n(qo1Var).m10356a(this, kb3Var) == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
            default:
                v85 v85Var = (v85) obj3;
                float f2 = this.f19496p;
                boolean z3 = this.f19495o;
                if (!z3) {
                    yy4.m12769w(obj);
                    boolean z4 = Math.abs(f2) <= Float.MAX_VALUE && f2 > 0.0f;
                    v85Var.f36750b.setValue(Boolean.valueOf(z4));
                    if (z4) {
                        ck7Var = new ck7();
                        z = z4;
                    }
                    return dc9Var;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.f19494n;
                ck7Var = (ck7) this.f19497q;
                yy4.m12769w(obj);
                while (iz1.m5336D((zo1) obj2)) {
                    C0578pk c0578pk = new C0578pk(ck7Var, v85Var, f2, (byte) 4);
                    this.f19497q = ck7Var;
                    this.f19496p = f2;
                    this.f19494n = z;
                    this.f19495o = true;
                    qo1Var.getClass();
                    if (rq4.m9396n(qo1Var).m10356a(this, c0578pk) == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb3(v85 v85Var, zo1 zo1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f19498r = v85Var;
        this.f19499s = zo1Var;
    }
}
