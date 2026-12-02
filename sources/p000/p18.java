package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p18 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26644m;

    /* JADX INFO: renamed from: n */
    public boolean f26645n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ v18 f26646o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f26647p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ b89 f26648q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p18(v18 v18Var, Object obj, b89 b89Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f26644m = b;
        this.f26646o = v18Var;
        this.f26647p = obj;
        this.f26648q = b89Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26644m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((p18) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f26644m) {
            case 0:
                return new p18(this.f26646o, this.f26647p, this.f26648q, nn1Var, (byte) 0);
            default:
                return new p18(this.f26646o, this.f26647p, this.f26648q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        float f;
        byte b = this.f26644m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f26645n;
                if (!z) {
                    yy4.m12769w(obj);
                    C0404kv c0404kv = new C0404kv((Object) this.f26646o, this.f26647p, (Object) this.f26648q, (nn1) null, (byte) 6);
                    this.f26645n = true;
                    return iz1.m5370t(c0404kv, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f26645n;
                b89 b89Var = this.f26648q;
                if (!z2) {
                    yy4.m12769w(obj);
                    v18 v18Var = this.f26646o;
                    v18Var.m10918H1();
                    ky5 ky5Var = v18Var.f36410j;
                    v18Var.f36421u = Long.MIN_VALUE;
                    v18Var.m10923N1(0.0f);
                    Object value = v18Var.f36411k.getValue();
                    Object obj2 = this.f26647p;
                    if (obj2.equals(value)) {
                        f = -4.0f;
                    } else {
                        f = obj2.equals(ky5Var.getValue()) ? -5.0f : -3.0f;
                    }
                    b89Var.m973r(obj2);
                    b89Var.m970o(0L);
                    ky5Var.setValue(obj2);
                    v18Var.m10923N1(0.0f);
                    v18Var.mo5314z1(obj2);
                    b89Var.m966k(f);
                    if (f == -3.0f) {
                        this.f26645n = true;
                        if (v18Var.m10926Q1(this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                b89Var.m965j();
                return dc9Var;
        }
    }
}
