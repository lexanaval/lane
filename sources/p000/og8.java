package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class og8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f25367m = 1;

    /* JADX INFO: renamed from: n */
    public float f25368n;

    /* JADX INFO: renamed from: o */
    public boolean f25369o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f25370p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f25371q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og8(C0917yp c0917yp, float f, k99 k99Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f25370p = c0917yp;
        this.f25368n = f;
        this.f25371q = k99Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f25367m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((og8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f25367m) {
            case 0:
                return new og8((C0917yp) this.f25370p, this.f25368n, (k99) this.f25371q, nn1Var);
            default:
                og8 og8Var = new og8((b89) this.f25371q, nn1Var);
                og8Var.f25370p = obj;
                return og8Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        float fM1995B;
        zo1 zo1Var;
        byte b = this.f25367m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f25371q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f25369o;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f25369o = true;
                    return C0585pr.m8474b((C0585pr) ((C0917yp) this.f25370p).f42172c, new Float(this.f25368n), (k99) obj2, null, null, this, 12) == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.f25369o;
                if (!z2) {
                    yy4.m12769w(obj);
                    zo1 zo1Var2 = (zo1) this.f25370p;
                    fM1995B = cp4.m1995B(zo1Var2.mo672f());
                    zo1Var = zo1Var2;
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fM1995B = this.f25368n;
                    zo1Var = (zo1) this.f25370p;
                    yy4.m12769w(obj);
                }
                while (iz1.m5336D(zo1Var)) {
                    ks1 ks1Var = new ks1((b89) obj2, fM1995B, (byte) 10);
                    this.f25370p = zo1Var;
                    this.f25368n = fM1995B;
                    this.f25369o = true;
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    if (rq4.m9396n(qo1Var).m10356a(this, ks1Var) == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og8(b89 b89Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f25371q = b89Var;
    }
}
