package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ke9 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f17730m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f17731n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f17732o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f17733p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f17734q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f17735r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ List f17736s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f17737t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ mg4 f17738u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke9(boolean z, boolean z2, boolean z3, boolean z4, String str, List list, ef5 ef5Var, mg4 mg4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f17731n = z;
        this.f17732o = z2;
        this.f17733p = z3;
        this.f17734q = z4;
        this.f17735r = str;
        this.f17736s = list;
        this.f17737t = ef5Var;
        this.f17738u = mg4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ke9) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new ke9(this.f17731n, this.f17732o, this.f17733p, this.f17734q, this.f17735r, this.f17736s, this.f17737t, this.f17738u, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f17730m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f17737t;
        if (!z) {
            yy4.m12769w(obj);
            if (this.f17731n && this.f17732o && !this.f17733p && !this.f17734q && this.f17735r == null) {
                List list = this.f17736s;
                if (list.isEmpty()) {
                    int i = le9.f19655c;
                    ((w73) ef5Var.getValue()).mo240b();
                    return dc9Var;
                }
                iw1 iw1VarM9492G = s05.m9492G(new wf4(this.f17738u, (byte) 1));
                j67 j67Var = new j67(list, null, (byte) 2);
                this.f17730m = true;
                Object objM6768u = ld0.m6768u(iw1VarM9492G, j67Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM6768u == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9Var;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        int i2 = le9.f19655c;
        ((w73) ef5Var.getValue()).mo240b();
        return dc9Var;
    }
}
