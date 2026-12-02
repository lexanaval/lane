package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sj2 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public bk7 f32425m;

    /* JADX INFO: renamed from: n */
    public Serializable f32426n;

    /* JADX INFO: renamed from: o */
    public byte f32427o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ dp2 f32428p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ lf1 f32429q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f32430r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ hy5 f32431s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f32432t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f32433u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f32434v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f32435w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ ef5 f32436x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj2(dp2 dp2Var, lf1 lf1Var, float f, hy5 hy5Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32428p = dp2Var;
        this.f32429q = lf1Var;
        this.f32430r = f;
        this.f32431s = hy5Var;
        this.f32432t = ef5Var;
        this.f32433u = ef5Var2;
        this.f32434v = ef5Var3;
        this.f32435w = ef5Var4;
        this.f32436x = ef5Var5;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        ((sj2) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
        return ap1.f1423i;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new sj2(this.f32428p, this.f32429q, this.f32430r, this.f32431s, this.f32432t, this.f32433u, this.f32434v, this.f32435w, this.f32436x, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        bk7 bk7Var;
        Object objM10356a;
        bk7 bk7Var2;
        zj7 zj7Var;
        bk7 bk7Var3;
        rj2 rj2Var;
        byte b = this.f32427o;
        qo1 qo1Var = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            bk7Var = new bk7();
            yf2 yf2Var = new yf2((byte) 5);
            this.f32425m = bk7Var;
            this.f32426n = bk7Var;
            this.f32427o = (byte) 1;
            qo1Var.getClass();
            objM10356a = rq4.m9396n(qo1Var).m10356a(this, yf2Var);
            if (objM10356a != ap1Var) {
                bk7Var2 = bk7Var;
            }
            return ap1Var;
        }
        if (b == 1) {
            bk7Var = (bk7) this.f32426n;
            bk7 bk7Var4 = this.f32425m;
            yy4.m12769w(obj);
            bk7Var2 = bk7Var4;
            objM10356a = obj;
        } else {
            if (b != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7 zj7Var2 = (zj7) this.f32426n;
            bk7 bk7Var5 = this.f32425m;
            yy4.m12769w(obj);
            zj7Var = zj7Var2;
            bk7Var3 = bk7Var5;
        }
        do {
            rj2Var = new rj2(bk7Var3, this.f32428p, this.f32429q, this.f32430r, zj7Var, this.f32431s, this.f32432t, this.f32433u, this.f32434v, this.f32435w, this.f32436x);
            this.f32425m = bk7Var3;
            this.f32426n = zj7Var;
            this.f32427o = (byte) 2;
            qo1Var.getClass();
        } while (rq4.m9396n(qo1Var).m10356a(this, rj2Var) != ap1Var);
        return ap1Var;
        bk7Var.f2804i = ((Number) objM10356a).longValue();
        zj7 zj7Var3 = new zj7();
        zj7Var3.f43474i = this.f32428p.f6478d;
        zj7Var = zj7Var3;
        bk7Var3 = bk7Var2;
        do {
            rj2Var = new rj2(bk7Var3, this.f32428p, this.f32429q, this.f32430r, zj7Var, this.f32431s, this.f32432t, this.f32433u, this.f32434v, this.f32435w, this.f32436x);
            this.f32425m = bk7Var3;
            this.f32426n = zj7Var;
            this.f32427o = (byte) 2;
            qo1Var.getClass();
        } while (rq4.m9396n(qo1Var).m10356a(this, rj2Var) != ap1Var);
        return ap1Var;
    }
}
