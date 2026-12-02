package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nm1 extends zo8 implements p83 {

    /* JADX INFO: renamed from: m */
    public boolean f24046m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ v02 f24047n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ n31 f24048o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ n99 f24049p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Set f24050q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ArrayList f24051r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ na1 f24052s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm1(na1 na1Var, nn1 nn1Var, ArrayList arrayList, Set set) {
        super(5, nn1Var);
        this.f24050q = set;
        this.f24051r = arrayList;
        this.f24052s = na1Var;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ArrayList arrayList = this.f24051r;
        nm1 nm1Var = new nm1(this.f24052s, (nn1) obj5, arrayList, this.f24050q);
        nm1Var.f24047n = (v02) obj2;
        nm1Var.f24048o = (n31) obj3;
        nm1Var.f24049p = (n99) obj4;
        return nm1Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws yl1 {
        v02 v02Var = this.f24047n;
        n31 n31Var = this.f24048o;
        n99 n99Var = this.f24049p;
        boolean z = this.f24046m;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        an1 an1VarM6462j = l14.m6462j(v02Var);
        if (an1VarM6462j == null) {
            return null;
        }
        Charset charsetM2428a = dn1.m2428a(an1VarM6462j);
        if (charsetM2428a == null) {
            charsetM2428a = z81.f43002a;
        }
        Charset charset = charsetM2428a;
        vd9 url = v02Var.m10857H().m7668d().getUrl();
        this.f24047n = null;
        this.f24048o = null;
        this.f24049p = null;
        this.f24046m = true;
        Object objM8769b = qm1.m8769b(this.f24050q, this.f24051r, url, n99Var, n31Var, an1VarM6462j, charset, this);
        ap1 ap1Var = ap1.f1423i;
        return objM8769b == ap1Var ? ap1Var : objM8769b;
    }
}
