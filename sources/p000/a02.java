package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a02 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f5m;

    /* JADX INFO: renamed from: n */
    public byte f6n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f7o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ c02 f8p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f9q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a02(c02 c02Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f5m = b;
        this.f8p = c02Var;
        this.f9q = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((a02) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f5m;
        String str = this.f9q;
        c02 c02Var = this.f8p;
        switch (b) {
            case 0:
                a02 a02Var = new a02(c02Var, str, nn1Var, (byte) 0);
                a02Var.f7o = obj;
                return a02Var;
            default:
                a02 a02Var2 = new a02(c02Var, str, nn1Var, (byte) 1);
                a02Var2.f7o = obj;
                return a02Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        r99 r99VarM3568c;
        byte b = this.f5m;
        String str = this.f9q;
        c02 c02Var = this.f8p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str2 = (String) this.f7o;
                byte b2 = this.f6n;
                if (b2 != 0) {
                    if (b2 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b2 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return new nq7((InterfaceC0518ny) obj);
                }
                yy4.m12769w(obj);
                tx9 tx9Var = c02Var.f3502a;
                this.f7o = null;
                this.f6n = (byte) 1;
                obj = tx9Var.m10568w(str, str2, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                v02 v02Var = (v02) obj;
                if (kg3.m6270E(v02Var.m10861e())) {
                    return new pq7(dc9.f5870a);
                }
                this.f7o = null;
                this.f6n = (byte) 2;
                obj = AbstractC0405kw.m6409a(v02Var, null, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                return new nq7((InterfaceC0518ny) obj);
            default:
                String str3 = (String) this.f7o;
                byte b3 = this.f6n;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    tx9 tx9Var2 = c02Var.f3502a;
                    this.f7o = null;
                    this.f6n = (byte) 1;
                    obj = tx9Var2.m10465L(str, str3, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 == 2) {
                            yy4.m12769w(obj);
                            if (obj != null) {
                                return new pq7((z00) obj);
                            }
                            fr2.m3614m("null cannot be cast to non-null type com.skiy.lane.data.model.ArtistCandleStateResponse");
                        } else {
                            if (b3 == 3) {
                                yy4.m12769w(obj);
                                return new nq7((InterfaceC0518ny) obj);
                            }
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                v02 v02Var2 = (v02) obj;
                if (!kg3.m6270E(v02Var2.m10861e())) {
                    this.f7o = null;
                    this.f6n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(v02Var2, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    return new nq7((InterfaceC0518ny) obj);
                }
                nm3 nm3VarM10857H = v02Var2.m10857H();
                p91 p91VarM3566a = fk7.m3566a(z00.class);
                try {
                    r99VarM3568c = fk7.m3568c(z00.class);
                    break;
                } catch (Throwable unused) {
                    r99VarM3568c = null;
                }
                n99 n99Var = new n99(p91VarM3566a, r99VarM3568c);
                this.f7o = null;
                this.f6n = (byte) 2;
                obj = nm3VarM10857H.m7666b(n99Var, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                if (obj != null) {
                    return new pq7((z00) obj);
                }
                fr2.m3614m("null cannot be cast to non-null type com.skiy.lane.data.model.ArtistCandleStateResponse");
                return null;
        }
    }
}
