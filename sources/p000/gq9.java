package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gq9 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f11658m;

    /* JADX INFO: renamed from: n */
    public boolean f11659n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ hq9 f11660o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gq9(hq9 hq9Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f11658m = b;
        this.f11660o = hq9Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f11658m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((gq9) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f11658m;
        hq9 hq9Var = this.f11660o;
        switch (b) {
            case 0:
                return new gq9(hq9Var, nn1Var, (byte) 0);
            default:
                return new gq9(hq9Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f11658m;
        hq9 hq9Var = this.f11660o;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f11659n;
                if (!z) {
                    yy4.m12769w(obj);
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = hq9Var.f13230i;
                    this.f11659n = true;
                    Object objM9853g = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19833E.m9853g(this);
                    if (objM9853g != ap1Var) {
                        objM9853g = dc9Var;
                    }
                    if (objM9853g == ap1Var) {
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
                boolean z2 = this.f11659n;
                if (!z2) {
                    yy4.m12769w(obj);
                    ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj2 = hq9Var.f13230i;
                    this.f11659n = true;
                    Object objM4579a = viewTreeObserverOnGlobalLayoutListenerC0429lj2.f19835F.m4579a(this);
                    if (objM4579a != ap1Var) {
                        objM4579a = dc9Var;
                    }
                    if (objM4579a == ap1Var) {
                        return ap1Var;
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
