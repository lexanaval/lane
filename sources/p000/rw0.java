package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rw0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f31230m;

    /* JADX INFO: renamed from: n */
    public boolean f31231n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ o09 f31232o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw0(o09 o09Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f31230m = b;
        this.f31232o = o09Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31230m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((rw0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rw0 rw0Var = new rw0(this.f31232o, (nn1) obj2, (byte) 1);
                rw0Var.f31231n = zBooleanValue;
                rw0Var.mo7w(dc9Var);
                return dc9Var;
            default:
                return ((rw0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f31230m;
        o09 o09Var = this.f31232o;
        switch (b) {
            case 0:
                return new rw0(o09Var, nn1Var, (byte) 0);
            case 1:
                rw0 rw0Var = new rw0(o09Var, nn1Var, (byte) 1);
                rw0Var.f31231n = ((Boolean) obj).booleanValue();
                return rw0Var;
            default:
                return new rw0(o09Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f31230m;
        dc9 dc9Var = dc9.f5870a;
        o09 o09Var = this.f31232o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f31231n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f31231n = true;
                    if (o09Var.m7791c(nf5.f23753i, this) == ap1Var) {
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
            case 1:
                yy4.m12769w(obj);
                if (!this.f31231n) {
                    o09Var.m7789a();
                }
                return dc9Var;
            default:
                boolean z2 = this.f31231n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f31231n = true;
                    if (o09Var.m7791c(nf5.f23754j, this) == ap1Var) {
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
