package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m30 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20761m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f20762n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f20763o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f20764p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ List f20765q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ yi4 f20766r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f20767s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f20768t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(boolean z, boolean z2, w73 w73Var, ef5 ef5Var, List list, yi4 yi4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20763o = z;
        this.f20764p = z2;
        this.f20768t = w73Var;
        this.f20767s = ef5Var;
        this.f20765q = list;
        this.f20766r = yi4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20761m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m30) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f20761m;
        Object obj2 = this.f20768t;
        switch (b) {
            case 0:
                List list = this.f20765q;
                yi4 yi4Var = this.f20766r;
                return new m30(this.f20763o, this.f20764p, (w73) obj2, this.f20767s, list, yi4Var, nn1Var);
            default:
                yi4 yi4Var2 = this.f20766r;
                ef5 ef5Var = this.f20767s;
                return new m30(this.f20763o, this.f20764p, (String) obj2, this.f20765q, yi4Var2, ef5Var, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f20761m;
        ef5 ef5Var = this.f20767s;
        yi4 yi4Var = this.f20766r;
        Object obj2 = this.f20768t;
        boolean z = this.f20764p;
        boolean z2 = this.f20763o;
        ap1 ap1Var = ap1.f1423i;
        List list = this.f20765q;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = 1;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                boolean z3 = this.f20762n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (z2) {
                        float f = p30.f26731c;
                        if (((Boolean) ef5Var.getValue()).booleanValue() && !z) {
                            iw1 iw1VarM9492G = s05.m9492G(new l30(list, yi4Var));
                            C0566p8 c0566p8 = new C0566p8(2, nn1Var, b2);
                            this.f20762n = true;
                            if (ld0.m6768u(iw1VarM9492G, c0566p8, this) == ap1Var) {
                                return ap1Var;
                            }
                        }
                    }
                    return dc9Var;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                float f2 = p30.f26731c;
                ef5Var.setValue(Boolean.TRUE);
                ((w73) obj2).mo240b();
                return dc9Var;
            default:
                boolean z4 = this.f20762n;
                if (!z4) {
                    yy4.m12769w(obj);
                    if (z2 && !z && ((String) obj2) == null && !list.isEmpty()) {
                        iw1 iw1VarM9492G2 = s05.m9492G(new C0128dc(yi4Var, (byte) 25));
                        j67 j67Var = new j67(list, null, (byte) 0);
                        this.f20762n = true;
                        if (ld0.m6768u(iw1VarM9492G2, j67Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    }
                    return dc9Var;
                }
                if (!z4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                int i = o67.f24881b;
                ((w73) ef5Var.getValue()).mo240b();
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m30(boolean z, boolean z2, String str, List list, yi4 yi4Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20763o = z;
        this.f20764p = z2;
        this.f20768t = str;
        this.f20765q = list;
        this.f20766r = yi4Var;
        this.f20767s = ef5Var;
    }
}
