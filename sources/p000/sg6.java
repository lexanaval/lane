package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sg6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f32245m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f32246n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ mm7 f32247o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ud7 f32248p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ yi4 f32249q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ zo1 f32250r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f32251s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0585pr f32252t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ int f32253u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg6(boolean z, List list, mm7 mm7Var, ud7 ud7Var, yi4 yi4Var, zo1 zo1Var, ef5 ef5Var, C0585pr c0585pr, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f32245m = z;
        this.f32246n = list;
        this.f32247o = mm7Var;
        this.f32248p = ud7Var;
        this.f32249q = yi4Var;
        this.f32250r = zo1Var;
        this.f32251s = ef5Var;
        this.f32252t = c0585pr;
        this.f32253u = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        sg6 sg6Var = (sg6) mo6u((nn1) obj2, (zo1) obj);
        dc9 dc9Var = dc9.f5870a;
        sg6Var.mo7w(dc9Var);
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new sg6(this.f32245m, this.f32246n, this.f32247o, this.f32248p, this.f32249q, this.f32250r, this.f32251s, this.f32252t, this.f32253u, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        int i = zg6.f43368d;
        ef5 ef5Var = this.f32251s;
        boolean zBooleanValue = ((Boolean) ef5Var.getValue()).booleanValue();
        boolean z = false;
        boolean z2 = this.f32245m;
        boolean z3 = zBooleanValue != z2;
        mm7 mm7Var = this.f32247o;
        List list = this.f32246n;
        if (z2 && list.size() > mm7Var.f22482g.m5413s().size()) {
            z = true;
        }
        this.f32248p.f35517a = null;
        if (z3 || z) {
            mm7Var.m7240b();
            xf8 xf8Var = mm7Var.f22488m;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            mm7Var.f22483h.setValue(null);
            if (!list.isEmpty()) {
                yi4 yi4Var = this.f32249q;
                int iM12644h = yi4Var.m12644h();
                int size = list.size() - 1;
                if (iM12644h > size) {
                    iM12644h = size;
                }
                yi4Var.m12648l(iM12644h, yi4Var.m12645i());
            }
        } else {
            mm7Var.m7240b();
        }
        mm7Var.m7244f(list);
        ef5Var.setValue(Boolean.valueOf(z2));
        if (z3 && !list.isEmpty()) {
            e65.m2776G(this.f32250r, null, cp1.f4897l, new rg6(this.f32252t, this.f32253u, null), 1);
        }
        return dc9.f5870a;
    }
}
