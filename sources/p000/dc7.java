package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dc7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5848m;

    /* JADX INFO: renamed from: n */
    public boolean f5849n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ gc7 f5850o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dc7(gc7 gc7Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5848m = b;
        this.f5850o = gc7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5848m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((dc7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5848m;
        gc7 gc7Var = this.f5850o;
        switch (b) {
            case 0:
                return new dc7(gc7Var, nn1Var, (byte) 0);
            default:
                return new dc7(gc7Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f5848m;
        ap1 ap1Var = ap1.f1423i;
        gc7 gc7Var = this.f5850o;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f5849n;
                if (!z) {
                    yy4.m12769w(obj);
                    hc7 hc7Var = gc7Var.f10855B;
                    float f = gc7Var.f10860y ? 1.0f : 0.0f;
                    this.f5849n = true;
                    Object objM8480g = hc7Var.f12539a.m8480g(this, new Float(f));
                    if (objM8480g != ap1Var) {
                        objM8480g = dc9Var;
                    }
                    if (objM8480g == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z2 = this.f5849n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (!gc7Var.f10855B.f12539a.m8479f()) {
                        hc7 hc7Var2 = gc7Var.f10855B;
                        float fM4324h = gc7Var.f10858E.m4324h() / gc7Var.m4008t1();
                        this.f5849n = true;
                        Object objM8480g2 = hc7Var2.f12539a.m8480g(this, new Float(fM4324h));
                        if (objM8480g2 != ap1Var) {
                            objM8480g2 = dc9Var;
                        }
                        if (objM8480g2 == ap1Var) {
                            return ap1Var;
                        }
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
        }
    }
}
