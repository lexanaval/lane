package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i21 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f13633m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0585pr f13634n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f13635o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f13636p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ j21 f13637q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ a14 f13638r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i21(C0585pr c0585pr, float f, boolean z, j21 j21Var, a14 a14Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13634n = c0585pr;
        this.f13635o = f;
        this.f13636p = z;
        this.f13637q = j21Var;
        this.f13638r = a14Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((i21) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new i21(this.f13634n, this.f13635o, this.f13636p, this.f13637q, this.f13638r, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d0 A[RETURN] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        a14 fz2Var;
        Object objM8480g;
        byte b = this.f13633m;
        dc9 dc9Var = dc9.f5870a;
        k99 k99Var = null;
        if (b != 0) {
            if (b == 1 || b == 2) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        C0585pr c0585pr = this.f13634n;
        float f = ((gb2) c0585pr.f27704e.getValue()).f10801i;
        float f2 = this.f13635o;
        if (!gb2.m3991c(f, f2)) {
            boolean z = this.f13636p;
            ap1 ap1Var = ap1.f1423i;
            if (z) {
                float f3 = ((gb2) c0585pr.f27704e.getValue()).f10801i;
                if (gb2.m3991c(f3, 0.0f)) {
                    fz2Var = new d37(0L);
                } else if (gb2.m3991c(f3, this.f13637q.f15558a)) {
                    fz2Var = new sk3();
                } else {
                    fz2Var = gb2.m3991c(f3, 0.0f) ? new fz2() : null;
                }
                this.f13633m = (byte) 2;
                k99 k99Var2 = pm2.f27493b;
                k99 k99Var3 = pm2.f27492a;
                a14 a14Var = this.f13638r;
                if (a14Var != null) {
                    if ((a14Var instanceof d37) || (a14Var instanceof vc2) || (a14Var instanceof sk3) || (a14Var instanceof fz2)) {
                        k99Var = k99Var3;
                    }
                } else if (fz2Var != null) {
                    if ((fz2Var instanceof d37) || (fz2Var instanceof vc2)) {
                        k99Var = k99Var2;
                    } else if (fz2Var instanceof sk3) {
                        k99Var = pm2.f27494c;
                    } else if (fz2Var instanceof fz2) {
                        k99Var = k99Var2;
                    }
                }
                k99 k99Var4 = k99Var;
                C0585pr c0585pr2 = this.f13634n;
                if (k99Var4 == null ? (objM8480g = c0585pr2.m8480g(this, new gb2(f2))) != ap1Var : (objM8480g = C0585pr.m8474b(c0585pr2, new gb2(f2), k99Var4, null, null, this, 12)) != ap1Var) {
                    objM8480g = dc9Var;
                }
                if (objM8480g == ap1Var) {
                    return ap1Var;
                }
            } else {
                gb2 gb2Var = new gb2(f2);
                this.f13633m = (byte) 1;
                if (c0585pr.m8480g(this, gb2Var) == ap1Var) {
                    return ap1Var;
                }
            }
        }
        return dc9Var;
    }
}
