package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gw1 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f11869m;

    /* JADX INFO: renamed from: n */
    public boolean f11870n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f11871o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw1(sw1 sw1Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f11869m = (byte) 0;
        this.f11871o = sw1Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f11869m;
        int i = 3;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new gw1((sw1) this.f11871o, (nn1) obj3).mo7w(dc9Var);
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                gw1 gw1Var = new gw1(i, (nn1) obj3, (byte) 1);
                gw1Var.f11871o = (String) obj;
                gw1Var.f11870n = zBooleanValue;
                return gw1Var.mo7w(dc9Var);
            default:
                ((Boolean) obj2).getClass();
                gw1 gw1Var2 = new gw1(i, (nn1) obj3, (byte) 2);
                gw1Var2.f11871o = (bu2) obj;
                return gw1Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws IOException {
        byte b = this.f11869m;
        ap1 ap1Var = ap1.f1423i;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f11870n;
                if (!z) {
                    yy4.m12769w(obj);
                    sw1 sw1Var = (sw1) this.f11871o;
                    this.f11870n = true;
                    if (sw1Var.m9940b(this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case 1:
                String str = (String) this.f11871o;
                boolean z2 = this.f11870n;
                yy4.m12769w(obj);
                if (z2) {
                    return Boolean.valueOf(str != null);
                }
                return null;
            default:
                boolean z3 = this.f11870n;
                if (!z3) {
                    yy4.m12769w(obj);
                    bu2 bu2Var = (bu2) this.f11871o;
                    this.f11870n = true;
                    if (!bu2Var.f3242b.get()) {
                        Object objM70x = a25.m70x(bu2Var.f3241a, new ib0(bu2Var, nn1Var, (byte) 2), this);
                        return objM70x == ap1Var ? ap1Var : objM70x;
                    }
                    fr2.m3619r("This scope has already been closed.");
                } else {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw1(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f11869m = b;
    }
}
