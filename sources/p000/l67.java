package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l67 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f19216m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f19217n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f19218o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f19219p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f19220q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f19221r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ List f19222s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f19223t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f19224u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ yi4 f19225v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ef5 f19226w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l67(boolean z, boolean z2, boolean z3, boolean z4, String str, List list, ef5 ef5Var, ef5 ef5Var2, yi4 yi4Var, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f19217n = z;
        this.f19218o = z2;
        this.f19219p = z3;
        this.f19220q = z4;
        this.f19221r = str;
        this.f19222s = list;
        this.f19223t = ef5Var;
        this.f19224u = ef5Var2;
        this.f19225v = yi4Var;
        this.f19226w = ef5Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((l67) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new l67(this.f19217n, this.f19218o, this.f19219p, this.f19220q, this.f19221r, this.f19222s, this.f19223t, this.f19224u, this.f19225v, this.f19226w, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f19216m;
        dc9 dc9Var = dc9.f5870a;
        if (!z) {
            yy4.m12769w(obj);
            if (this.f19217n) {
                int i = o67.f24881b;
                if (((Boolean) this.f19223t.getValue()).booleanValue() && !((Boolean) this.f19224u.getValue()).booleanValue() && !this.f19218o && !this.f19219p && this.f19220q && this.f19221r == null) {
                    List list = this.f19222s;
                    if (!list.isEmpty()) {
                        iw1 iw1VarM9492G = s05.m9492G(new C0128dc(this.f19225v, (byte) 26));
                        j67 j67Var = new j67(list, null, (byte) 1);
                        this.f19216m = true;
                        Object objM6768u = ld0.m6768u(iw1VarM9492G, j67Var, this);
                        ap1 ap1Var = ap1.f1423i;
                        if (objM6768u == ap1Var) {
                            return ap1Var;
                        }
                    }
                }
            }
            return dc9Var;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        int i2 = o67.f24881b;
        ((w73) this.f19226w.getValue()).mo240b();
        return dc9Var;
    }
}
