package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dd0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5873m;

    /* JADX INFO: renamed from: n */
    public boolean f5874n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ id0 f5875o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ec0 f5876p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd0(id0 id0Var, ec0 ec0Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f5873m = b;
        this.f5875o = id0Var;
        this.f5876p = ec0Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f5873m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((dd0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f5873m;
        ec0 ec0Var = this.f5876p;
        id0 id0Var = this.f5875o;
        switch (b) {
            case 0:
                return new dd0(id0Var, ec0Var, nn1Var, (byte) 0);
            default:
                return new dd0(id0Var, ec0Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f5873m;
        id0 id0Var = this.f5875o;
        ap1 ap1Var = ap1.f1423i;
        ec0 ec0Var = this.f5876p;
        switch (b) {
            case 0:
                boolean z = this.f5874n;
                if (!z) {
                    yy4.m12769w(obj);
                    tx9 tx9Var = id0Var.f14307a;
                    mk7 mk7Var = new mk7(ec0Var.f7448a, ec0Var.f7449b);
                    String str = ec0Var.f7451d;
                    if (str != null) {
                        this.f5874n = true;
                        Object objM10537l1 = tx9Var.m10537l1(mk7Var, str, this);
                        return objM10537l1 == ap1Var ? ap1Var : objM10537l1;
                    }
                    fr2.m3618q("Required value was null.");
                } else {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                boolean z2 = this.f5874n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var2 = id0Var.f14307a;
                sk7 sk7Var = new sk7(ec0Var.f7448a, ec0Var.f7449b);
                String str2 = ec0Var.f7451d;
                this.f5874n = true;
                Object objM10540m1 = tx9Var2.m10540m1(sk7Var, str2, this);
                return objM10540m1 == ap1Var ? ap1Var : objM10540m1;
        }
    }
}
