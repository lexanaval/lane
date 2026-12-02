package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sv8 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f32943m;

    /* JADX INFO: renamed from: n */
    public boolean f32944n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ pv8 f32945o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sv8(pv8 pv8Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f32943m = b;
        this.f32945o = pv8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32943m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((sv8) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f32943m;
        pv8 pv8Var = this.f32945o;
        switch (b) {
            case 0:
                return new sv8(pv8Var, nn1Var, (byte) 0);
            case 1:
                return new sv8(pv8Var, nn1Var, (byte) 1);
            default:
                return new sv8(pv8Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f32943m;
        dc9 dc9Var = dc9.f5870a;
        pv8 pv8Var = this.f32945o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f32944n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f32944n = true;
                    pv8Var.m8541d(this);
                    return dc9Var == ap1Var ? ap1Var : dc9Var;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f32944n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                boolean zBooleanValue = ((Boolean) pv8Var.f27985u.getValue()).booleanValue();
                this.f32944n = true;
                pv8Var.m8540c(zBooleanValue, this);
                return dc9Var == ap1Var ? ap1Var : dc9Var;
            default:
                boolean z3 = this.f32944n;
                if (!z3) {
                    yy4.m12769w(obj);
                    this.f32944n = true;
                    return pv8Var.m8554s(false, this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
