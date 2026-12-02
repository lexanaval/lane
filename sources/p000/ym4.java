package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ym4 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42060m;

    /* JADX INFO: renamed from: n */
    public an4 f42061n;

    /* JADX INFO: renamed from: o */
    public byte f42062o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ an4 f42063p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ um4 f42064q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym4(an4 an4Var, um4 um4Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42060m = b;
        this.f42063p = an4Var;
        this.f42064q = um4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42060m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ym4) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f42060m;
        um4 um4Var = this.f42064q;
        an4 an4Var = this.f42063p;
        switch (b) {
            case 0:
                return new ym4(an4Var, um4Var, nn1Var, (byte) 0);
            default:
                return new ym4(an4Var, um4Var, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        fm4 fm4Var;
        String strM5641b;
        fm4 fm4Var2;
        String strM5641b2;
        byte b = this.f42060m;
        dc9 dc9Var = dc9.f5870a;
        an4 an4Var = this.f42063p;
        ap1 ap1Var = ap1.f1423i;
        um4 um4Var = this.f42064q;
        switch (b) {
            case 0:
                byte b2 = this.f42062o;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    ig9 ig9Var = an4Var.f1093b;
                    int iOrdinal = um4Var.f35875a.ordinal();
                    if (iOrdinal == 0) {
                        fm4Var = fm4.f9596l;
                    } else if (iOrdinal == 1) {
                        fm4Var = fm4.f9595k;
                    } else {
                        if (iOrdinal != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        fm4Var = fm4.f9594j;
                    }
                    String str = um4Var.f35876b;
                    this.f42061n = an4Var;
                    this.f42062o = (byte) 1;
                    obj = ig9Var.m5094s(fm4Var, str, this);
                    if (obj != ap1Var) {
                        strM5641b = jd4.m5641b(mc4.f21810o3, new Object[0]);
                        this.f42061n = null;
                        this.f42062o = (byte) 2;
                        if (an4Var.m424t((qq7) obj, strM5641b, this) != ap1Var) {
                            return dc9Var;
                        }
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    an4Var = this.f42061n;
                    yy4.m12769w(obj);
                    strM5641b = jd4.m5641b(mc4.f21810o3, new Object[0]);
                    this.f42061n = null;
                    this.f42062o = (byte) 2;
                    if (an4Var.m424t((qq7) obj, strM5641b, this) != ap1Var) {
                        return dc9Var;
                    }
                }
                return ap1Var;
            default:
                byte b3 = this.f42062o;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    ig9 ig9Var2 = an4Var.f1093b;
                    int iOrdinal2 = um4Var.f35875a.ordinal();
                    if (iOrdinal2 == 0) {
                        fm4Var2 = fm4.f9596l;
                    } else if (iOrdinal2 == 1) {
                        fm4Var2 = fm4.f9595k;
                    } else {
                        if (iOrdinal2 != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        fm4Var2 = fm4.f9594j;
                    }
                    String str2 = um4Var.f35876b;
                    boolean z = um4Var.f35880f == null;
                    this.f42061n = an4Var;
                    this.f42062o = (byte) 1;
                    obj = ig9Var2.m5096u(fm4Var2, str2, z, this);
                    if (obj != ap1Var) {
                        strM5641b2 = jd4.m5641b(mc4.f21776m1, new Object[0]);
                        this.f42061n = null;
                        this.f42062o = (byte) 2;
                        if (an4Var.m424t((qq7) obj, strM5641b2, this) != ap1Var) {
                            return dc9Var;
                        }
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            yy4.m12769w(obj);
                            return dc9Var;
                        }
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    an4Var = this.f42061n;
                    yy4.m12769w(obj);
                    strM5641b2 = jd4.m5641b(mc4.f21776m1, new Object[0]);
                    this.f42061n = null;
                    this.f42062o = (byte) 2;
                    if (an4Var.m424t((qq7) obj, strM5641b2, this) != ap1Var) {
                        return dc9Var;
                    }
                }
                return ap1Var;
        }
    }
}
