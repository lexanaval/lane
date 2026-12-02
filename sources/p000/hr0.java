package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hr0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13242m;

    /* JADX INFO: renamed from: n */
    public boolean f13243n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ jg8 f13244o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f13245p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr0(jg8 jg8Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f13242m = b;
        this.f13244o = jg8Var;
        this.f13245p = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13242m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((hr0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f13242m;
        ef5 ef5Var = this.f13245p;
        jg8 jg8Var = this.f13244o;
        switch (b) {
            case 0:
                return new hr0(jg8Var, ef5Var, nn1Var, (byte) 0);
            case 1:
                return new hr0(jg8Var, ef5Var, nn1Var, (byte) 1);
            case 2:
                return new hr0(jg8Var, ef5Var, nn1Var, (byte) 2);
            default:
                return new hr0(jg8Var, ef5Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13242m;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f13245p;
        jg8 jg8Var = this.f13244o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f13243n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) ef5Var.getValue();
                if (choreographerFrameCallbackC0539oi == null || jg8Var == null) {
                    return dc9Var;
                }
                iw1 iw1VarM9492G = s05.m9492G(new h50(jg8Var, (byte) 2));
                gr0 gr0Var = new gr0(choreographerFrameCallbackC0539oi, (byte) 0);
                this.f13243n = true;
                return iw1VarM9492G.mo418a(gr0Var, this) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f13243n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi2 = (ChoreographerFrameCallbackC0539oi) ef5Var.getValue();
                if (choreographerFrameCallbackC0539oi2 == null || jg8Var == null) {
                    return dc9Var;
                }
                iw1 iw1VarM9492G2 = s05.m9492G(new h50(jg8Var, (byte) 3));
                gr0 gr0Var2 = new gr0(choreographerFrameCallbackC0539oi2, (byte) 1);
                this.f13243n = true;
                return iw1VarM9492G2.mo418a(gr0Var2, this) == ap1Var ? ap1Var : dc9Var;
            case 2:
                boolean z3 = this.f13243n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi3 = (ChoreographerFrameCallbackC0539oi) ef5Var.getValue();
                if (choreographerFrameCallbackC0539oi3 == null || jg8Var == null) {
                    return dc9Var;
                }
                iw1 iw1VarM9492G3 = s05.m9492G(new h50(jg8Var, (byte) 4));
                gr0 gr0Var3 = new gr0(choreographerFrameCallbackC0539oi3, (byte) 2);
                this.f13243n = true;
                return iw1VarM9492G3.mo418a(gr0Var3, this) == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z4 = this.f13243n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                iw1 iw1VarM9492G4 = s05.m9492G(new h50(jg8Var, (byte) 15));
                C0942zd c0942zd = new C0942zd(ef5Var, (byte) 7);
                this.f13243n = true;
                return iw1VarM9492G4.mo418a(c0942zd, this) == ap1Var ? ap1Var : dc9Var;
        }
    }
}
