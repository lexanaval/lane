package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qb1 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ cf7 f28571m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ cp7 f28572n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bf7 f28573o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ oa1 f28574p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb1(cf7 cf7Var, cp7 cp7Var, bf7 bf7Var, oa1 oa1Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f28571m = cf7Var;
        this.f28572n = cp7Var;
        this.f28573o = bf7Var;
        this.f28574p = oa1Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((qb1) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new qb1(this.f28571m, this.f28572n, this.f28573o, this.f28574p, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        boolean z;
        oa1 oa1Var = this.f28574p;
        bf7 bf7Var = this.f28573o;
        yy4.m12769w(obj);
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        cf7 cf7Var = this.f28571m;
        o64 o64Var = cf7Var.f4204b;
        cp7 cp7Var = this.f28572n;
        rg2 rg2VarM1720a = cf7Var.m1720a(cp7Var.f4913b);
        if (rg2VarM1720a == null) {
            return Boolean.FALSE;
        }
        try {
            d92 d92Var = (d92) rg2VarM1720a.f30433j;
            f92 f92Var = bf7Var.f2589i;
            if (f92Var.f9000j) {
                throw new IllegalStateException("snapshot is closed");
            }
            o64Var.m6393g((hz5) f92Var.f8999i.f7349c.get(0), d92Var.m2280b(0));
            z = true;
            o64Var.m6393g(bf7Var.m1155f(), d92Var.m2280b(1));
            b04.m782t(qo1Var);
            bf7 bf7VarM9276p = rg2VarM1720a.m9276p();
            try {
                if (bf7VarM9276p == null) {
                    return Boolean.FALSE;
                }
                bf7VarM9276p.close();
                bv4.m1347o((ff7) oa1Var.f25077k, cp7Var.f4913b);
                return Boolean.TRUE;
            } catch (Throwable th) {
                th = th;
                if (!z) {
                    try {
                        ((d92) rg2VarM1720a.f30433j).m2279a(false);
                    } catch (IOException | IllegalStateException unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }
}
