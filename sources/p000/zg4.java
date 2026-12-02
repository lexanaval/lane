package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zg4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f43347m;

    /* JADX INFO: renamed from: n */
    public boolean f43348n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ch4 f43349o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zg4(ch4 ch4Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f43347m = b;
        this.f43349o = ch4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43347m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((zg4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f43347m;
        ch4 ch4Var = this.f43349o;
        switch (b) {
            case 0:
                return new zg4(ch4Var, nn1Var, (byte) 0);
            case 1:
                return new zg4(ch4Var, nn1Var, (byte) 1);
            case 2:
                return new zg4(ch4Var, nn1Var, (byte) 2);
            case 3:
                return new zg4(ch4Var, nn1Var, (byte) 3);
            default:
                return new zg4(ch4Var, nn1Var, (byte) 4);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f43347m;
        dc9 dc9Var = dc9.f5870a;
        ch4 ch4Var = this.f43349o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f43348n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0585pr c0585pr = ch4Var.f4308q;
                Float f = new Float(1.0f);
                this.f43348n = true;
                return c0585pr.m8480g(this, f) == ap1Var ? ap1Var : dc9Var;
            case 1:
                boolean z2 = this.f43348n;
                if (!z2) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr2 = ch4Var.f4307p;
                    p04 p04Var = new p04(0L);
                    this.f43348n = true;
                    if (c0585pr2.m8480g(this, p04Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ch4Var.m1734d(0L);
                ch4Var.f4299h.setValue(Boolean.FALSE);
                return dc9Var;
            case 2:
                boolean z3 = this.f43348n;
                if (!z3) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr3 = ch4Var.f4307p;
                    this.f43348n = true;
                    return c0585pr3.m8481h(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z3) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.f43348n;
                if (!z4) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr4 = ch4Var.f4308q;
                    this.f43348n = true;
                    return c0585pr4.m8481h(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.f43348n;
                if (!z5) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr5 = ch4Var.f4308q;
                    this.f43348n = true;
                    return c0585pr5.m8481h(this) == ap1Var ? ap1Var : dc9Var;
                }
                if (z5) {
                    yy4.m12769w(obj);
                    return dc9Var;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
