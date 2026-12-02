package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rq9 implements qt2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC0263h0 f31024a;

    /* JADX INFO: renamed from: b */
    public final Integer f31025b;

    /* JADX INFO: renamed from: c */
    public final Integer f31026c;

    /* JADX INFO: renamed from: d */
    public final dw5 f31027d;

    public rq9(dw5 dw5Var) {
        w93 w93Var = xq9.f40792a;
        Integer numValueOf = Integer.valueOf(dw5Var != dw5.f6782i ? 1 : 4);
        Integer num = dw5Var != dw5.f6783j ? null : 4;
        w93Var.getClass();
        this.f31024a = w93Var;
        this.f31025b = numValueOf;
        this.f31026c = num;
        this.f31027d = dw5Var;
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: a */
    public final sj1 mo3282a() {
        int iIntValue = this.f31025b.intValue();
        sj1 sj1Var = new sj1();
        if (iIntValue < 0) {
            fr2.m3611j(tc5.m10168k(iIntValue, "The minimum number of digits (", ") is negative"));
            return null;
        }
        if (iIntValue <= 9) {
            return this.f31026c != null ? new sj1() : sj1Var;
        }
        fr2.m3611j(tc5.m10168k(iIntValue, "The minimum number of digits (", ") exceeds the length of an Int"));
        return null;
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: b */
    public final vy5 mo3283b() {
        AbstractC0263h0 abstractC0263h0 = this.f31024a;
        pa7 pa7VarMo4337a = abstractC0263h0.mo4337a();
        String strMo4339c = abstractC0263h0.mo4339c();
        pa7VarMo4337a.getClass();
        strMo4339c.getClass();
        Integer num = this.f31025b;
        Integer num2 = this.f31026c;
        ArrayList arrayListM13010J = zl5.m13010J(s05.m9493H(num, null, num2, pa7VarMo4337a, strMo4339c, true));
        arrayListM13010J.add(s05.m9493H(num, 4, num2, pa7VarMo4337a, strMo4339c, false));
        List listM13005E = zl5.m13005E(new p36("+"), new wo5(zl5.m13004D(new wc9(5, null, pa7VarMo4337a, strMo4339c, false))));
        wn2 wn2Var = wn2.f38991i;
        arrayListM13010J.add(new vy5(listM13005E, wn2Var));
        return new vy5(wn2Var, arrayListM13010J);
    }

    @Override // p000.qt2
    /* JADX INFO: renamed from: c */
    public final AbstractC0263h0 mo3284c() {
        return this.f31024a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rq9) {
            return this.f31027d == ((rq9) obj).f31027d;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f31027d.hashCode() * 31) + 1237;
    }
}
