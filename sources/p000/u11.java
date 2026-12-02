package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u11 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34959m;

    /* JADX INFO: renamed from: n */
    public boolean f34960n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ wo6 f34961o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u11(wo6 wo6Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f34959m = b;
        this.f34961o = wo6Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f34959m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((u11) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f34959m;
        wo6 wo6Var = this.f34961o;
        switch (b) {
            case 0:
                return new u11(wo6Var, nn1Var, (byte) 0);
            case 1:
                return new u11(wo6Var, nn1Var, (byte) 1);
            case 2:
                return new u11(wo6Var, nn1Var, (byte) 2);
            default:
                return new u11(wo6Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f34959m;
        wo6 wo6Var = this.f34961o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f34960n;
                if (!z) {
                    yy4.m12769w(obj);
                    this.f34960n = true;
                    Object objM11655l = wo6Var.m11655l(false, this);
                    return objM11655l == ap1Var ? ap1Var : objM11655l;
                }
                if (z) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.f34960n;
                if (!z2) {
                    yy4.m12769w(obj);
                    this.f34960n = true;
                    Object objM11655l2 = wo6Var.m11655l(true, this);
                    return objM11655l2 == ap1Var ? ap1Var : objM11655l2;
                }
                if (z2) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.f34960n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = wo6Var.f39053a;
                this.f34960n = true;
                Object objM10483R0 = tx9Var.m10483R0(this);
                return objM10483R0 == ap1Var ? ap1Var : objM10483R0;
            default:
                boolean z4 = this.f34960n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f34960n = true;
                    Object objM11655l3 = wo6Var.m11655l(false, this);
                    return objM11655l3 == ap1Var ? ap1Var : objM11655l3;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
