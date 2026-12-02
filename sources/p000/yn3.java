package p000;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yn3 extends zo8 implements p83 {

    /* JADX INFO: renamed from: m */
    public boolean f42093m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ v02 f42094n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ n31 f42095o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ n99 f42096p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Charset f42097q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn3(Charset charset, nn1 nn1Var) {
        super(5, nn1Var);
        this.f42097q = charset;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        yn3 yn3Var = new yn3(this.f42097q, (nn1) obj5);
        yn3Var.f42094n = (v02) obj2;
        yn3Var.f42095o = (n31) obj3;
        yn3Var.f42096p = (n99) obj4;
        return yn3Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        v02 v02Var = this.f42094n;
        n31 n31Var = this.f42095o;
        n99 n99Var = this.f42096p;
        boolean z = this.f42093m;
        if (!z) {
            yy4.m12769w(obj);
            if (!n99Var.f23463a.equals(fk7.m3566a(String.class))) {
                return null;
            }
            this.f42094n = v02Var;
            this.f42095o = null;
            this.f42096p = null;
            this.f42093m = true;
            obj = ni0.m7545d0(n31Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        af8 af8Var = (af8) obj;
        nm3 nm3VarM10857H = v02Var.m10857H();
        qt4 qt4Var = zn3.f43636a;
        an1 an1VarM6462j = l14.m6462j(nm3VarM10857H.m7669e());
        Charset charsetM2428a = an1VarM6462j != null ? dn1.m2428a(an1VarM6462j) : null;
        if (charsetM2428a == null) {
            charsetM2428a = this.f42097q;
        }
        zn3.f43636a.mo7288h("Reading response body for " + nm3VarM10857H.m7668d().getUrl() + " as String with charset " + charsetM2428a);
        return v15.m10872D(af8Var, charsetM2428a, 2);
    }
}
