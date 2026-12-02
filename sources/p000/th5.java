package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class th5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33956m;

    /* JADX INFO: renamed from: n */
    public boolean f33957n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ wh5 f33958o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ w73 f33959p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ th5(wh5 wh5Var, w73 w73Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33956m = b;
        this.f33958o = wh5Var;
        this.f33959p = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33956m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((th5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f33956m;
        w73 w73Var = this.f33959p;
        wh5 wh5Var = this.f33958o;
        switch (b) {
            case 0:
                return new th5(wh5Var, w73Var, nn1Var, (byte) 0);
            default:
                return new th5(wh5Var, w73Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f33956m;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f33959p;
        wh5 wh5Var = this.f33958o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f33957n;
                if (!z) {
                    yy4.m12769w(obj);
                    xf8 xf8Var = wh5Var.f38740I;
                    this.f33957n = true;
                    if (xf8Var.mo906t(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                w73Var.mo240b();
                return dc9Var;
            default:
                boolean z2 = this.f33957n;
                if (!z2) {
                    yy4.m12769w(obj);
                    xf8 xf8Var2 = wh5Var.f38740I;
                    this.f33957n = true;
                    if (xf8Var2.mo906t(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                w73Var.mo240b();
                return dc9Var;
        }
    }
}
