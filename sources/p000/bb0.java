package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bb0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2398m;

    /* JADX INFO: renamed from: n */
    public boolean f2399n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ cb0 f2400o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ db0 f2401p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ r90 f2402q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bb0(cb0 cb0Var, db0 db0Var, r90 r90Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f2398m = b;
        this.f2400o = cb0Var;
        this.f2401p = db0Var;
        this.f2402q = r90Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f2398m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((bb0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        switch (this.f2398m) {
            case 0:
                return new bb0(this.f2400o, this.f2401p, this.f2402q, nn1Var, (byte) 0);
            default:
                return new bb0(this.f2400o, this.f2401p, this.f2402q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2398m;
        byte b2 = 8;
        r90 r90Var = this.f2402q;
        db0 db0Var = this.f2401p;
        cb0 cb0Var = this.f2400o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f2399n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                fa0 fa0Var = cb0Var.f3998b;
                this.f2399n = true;
                fa0Var.getClass();
                Object objM3365f = fa0Var.m3365f(new C0483n(db0Var, r90Var, b2), this);
                return objM3365f == ap1Var ? ap1Var : objM3365f;
            default:
                boolean z2 = this.f2399n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                fa0 fa0Var2 = cb0Var.f3998b;
                this.f2399n = true;
                fa0Var2.getClass();
                Object objM3365f2 = fa0Var2.m3365f(new C0483n(db0Var, r90Var, b2), this);
                return objM3365f2 == ap1Var ? ap1Var : objM3365f2;
        }
    }
}
