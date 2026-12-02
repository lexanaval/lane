package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gq6 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f11639i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fs6 f11640j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f11641k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ jq6 f11642l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ e42 f11643m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f11644n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ lh6 f11645o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ jk4 f11646p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ kz2 f11647q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ m83 f11648r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f11649s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ me3 f11650t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ sq6 f11651u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f11652v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ jg8 f11653w;

    public gq6(List list, fs6 fs6Var, ob5 ob5Var, jq6 jq6Var, e42 e42Var, ef5 ef5Var, lh6 lh6Var, jk4 jk4Var, kz2 kz2Var, m83 m83Var, ef5 ef5Var2, me3 me3Var, sq6 sq6Var, ef5 ef5Var3, jg8 jg8Var) {
        this.f11639i = list;
        this.f11640j = fs6Var;
        this.f11641k = ob5Var;
        this.f11642l = jq6Var;
        this.f11643m = e42Var;
        this.f11644n = ef5Var;
        this.f11645o = lh6Var;
        this.f11646p = jk4Var;
        this.f11647q = kz2Var;
        this.f11648r = m83Var;
        this.f11649s = ef5Var2;
        this.f11650t = me3Var;
        this.f11651u = sq6Var;
        this.f11652v = ef5Var3;
        this.f11653w = jg8Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        pg4 pg4Var = (pg4) obj;
        int iIntValue = ((Number) obj2).intValue();
        k93 k93Var = (k93) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= k93Var.m6066d(iIntValue) ? 32 : 16;
        }
        if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
            j39 j39Var = (j39) this.f11639i.get(iIntValue);
            k93Var.m6065c0(-986296633);
            fs6 fs6Var = this.f11640j;
            boolean zM3652c = fs6Var.m3652c(j39Var);
            boolean z = fs6Var.f9927e;
            ef5 ef5Var = this.f11644n;
            boolean z2 = (z || ((rq6) ef5Var.getValue()).f31012e || ((rq6) ef5Var.getValue()).f31011d) ? false : true;
            j39 j39Var2 = (zM3652c && z2 && !((rq6) ef5Var.getValue()).f31008a) ? j39Var : null;
            jq6 jq6Var = this.f11642l;
            boolean zM6070f = k93Var.m6070f(jq6Var);
            e42 e42Var = this.f11643m;
            boolean zM6070f2 = zM6070f | k93Var.m6070f(e42Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new ov3(jq6Var, e42Var, (byte) 26);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7311u = mr9.m7311u(this.f11641k, (y73) objM6051Q);
            tf8 tf8VarM11775L = x11.m11775L(1.0f, 400.0f, null, 4);
            k99 k99VarM11780Q = x11.m11780Q(150, 0, null, 6);
            pg4Var.getClass();
            jp8.m5824a(j39Var2, pg4.m8419a(ob5VarM7311u, null, tf8VarM11775L, k99VarM11780Q), e72.m2831y(-1500604178, new fq6(this.f11645o, j39Var, this.f11646p, this.f11647q, this.f11648r, iIntValue, this.f11649s, zM3652c, z2, this.f11650t, this.f11651u, this.f11652v, this.f11653w, ef5Var), k93Var), k93Var, j39.f15649n | 384, 0);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
