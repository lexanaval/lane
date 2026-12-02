package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a18 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43m;

    /* JADX INFO: renamed from: n */
    public boolean f44n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ig9 f45o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ j39 f46p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a18(ig9 ig9Var, j39 j39Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f43m = b;
        this.f45o = ig9Var;
        this.f46p = j39Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((a18) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f43m;
        j39 j39Var = this.f46p;
        ig9 ig9Var = this.f45o;
        switch (b) {
            case 0:
                return new a18(ig9Var, j39Var, nn1Var, (byte) 0);
            case 1:
                return new a18(ig9Var, j39Var, nn1Var, (byte) 1);
            default:
                return new a18(ig9Var, j39Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f43m;
        j39 j39Var = this.f46p;
        ig9 ig9Var = this.f45o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f44n;
                if (!z) {
                    yy4.m12769w(obj);
                    String str = j39Var.f15651a;
                    this.f44n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str, true, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
            case 1:
                boolean z2 = this.f44n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                String str2 = j39Var.f15651a;
                this.f44n = true;
                obj = ig9Var.f14561k.m12133m(dg7.f6137j, str2, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return (Boolean) ((pq7) qq7Var).f27693a;
                }
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                }
                return null;
            default:
                boolean z3 = this.f44n;
                if (!z3) {
                    yy4.m12769w(obj);
                    String str3 = j39Var.f15651a;
                    this.f44n = true;
                    ig9Var.getClass();
                    obj = ig9.m5071w(ig9Var, dg7.f6137j, str3, false, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return Boolean.valueOf(obj instanceof pq7);
        }
    }
}
