package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wh8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f38772m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ xh8 f38773n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ uh8 f38774o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f38775p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f38776q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ boolean f38777r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh8(xh8 xh8Var, uh8 uh8Var, long j, long j2, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f38773n = xh8Var;
        this.f38774o = uh8Var;
        this.f38775p = j;
        this.f38776q = j2;
        this.f38777r = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((wh8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new wh8(this.f38773n, this.f38774o, this.f38775p, this.f38776q, this.f38777r, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f38772m;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f38775p;
        uh8 uh8Var = this.f38774o;
        long j2 = this.f38776q;
        xh8 xh8Var = this.f38773n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                if (xh8Var.m12166a(uh8Var, j) && j2 == xh8Var.f40329l) {
                    tz6 tz6Var = xh8Var.f40319b;
                    this.f38772m = true;
                    obj = tz6Var.mo37c(this);
                    ap1 ap1Var = ap1.f1423i;
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else if (j2 == xh8Var.f40329l) {
                    xh8Var.f40330m = null;
                }
                return dc9Var;
            }
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            qq7 qq7Var = (qq7) obj;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (xh8Var.m12166a(uh8Var, j) && j2 == xh8Var.f40329l) {
                xh8.m12165b(xh8Var, qq7Var, this.f38777r, false, 4);
            }
            if (j2 == xh8Var.f40329l) {
                xh8Var.f40330m = null;
            }
            return dc9Var;
        } catch (Throwable th) {
            if (j2 == xh8Var.f40329l) {
                xh8Var.f40330m = null;
            }
            throw th;
        }
    }
}
