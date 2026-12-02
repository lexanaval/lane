package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12509m;

    /* JADX INFO: renamed from: n */
    public byte f12510n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ id0 f12511o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f12512p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hc0(id0 id0Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f12509m = b;
        this.f12511o = id0Var;
        this.f12512p = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12509m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((hc0) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f12509m;
        String str = this.f12512p;
        id0 id0Var = this.f12511o;
        switch (b) {
            case 0:
                return new hc0(id0Var, str, nn1Var, (byte) 0);
            default:
                return new hc0(id0Var, str, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0142  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        aw1 aw1Var;
        rx1 rx1Var;
        nq7 nq7Var;
        nq7 nq7Var2;
        byte b = this.f12509m;
        String str = this.f12512p;
        id0 id0Var = this.f12511o;
        ap1 ap1Var = ap1.f1423i;
        int i = 2;
        byte b2 = 1;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                mg8 mg8Var = id0Var.f14327u;
                byte b3 = this.f12510n;
                try {
                    try {
                        try {
                            try {
                                if (b3 != 0) {
                                    if (b3 == 1) {
                                        yy4.m12769w(obj);
                                    } else if (b3 == 2) {
                                        yy4.m12769w(obj);
                                        this.f12510n = (byte) 3;
                                        fv6 fv6Var = id0.f14298G;
                                        if (id0Var.m4998f(true, this) == ap1Var) {
                                            return ap1Var;
                                        }
                                        aw1Var = id0Var.f14309c;
                                        this.f12510n = (byte) 4;
                                        if (aw1Var.m648a(this) == ap1Var) {
                                            return ap1Var;
                                        }
                                        rx1Var = id0Var.f14310d;
                                        this.f12510n = (byte) 5;
                                        if (rx1Var.m9439a(this) == ap1Var) {
                                            return ap1Var;
                                        }
                                    } else if (b3 == 3) {
                                        yy4.m12769w(obj);
                                        aw1Var = id0Var.f14309c;
                                        this.f12510n = (byte) 4;
                                        if (aw1Var.m648a(this) == ap1Var) {
                                            return ap1Var;
                                        }
                                        rx1Var = id0Var.f14310d;
                                        this.f12510n = (byte) 5;
                                        if (rx1Var.m9439a(this) == ap1Var) {
                                            return ap1Var;
                                        }
                                    } else if (b3 == 4) {
                                        yy4.m12769w(obj);
                                        rx1Var = id0Var.f14310d;
                                        this.f12510n = (byte) 5;
                                        if (rx1Var.m9439a(this) == ap1Var) {
                                            return ap1Var;
                                        }
                                    } else {
                                        if (b3 != 5) {
                                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                        }
                                        yy4.m12769w(obj);
                                    }
                                    if (str != null) {
                                        mg8Var.m7181m(null, str);
                                    }
                                    return dc9.f5870a;
                                }
                                yy4.m12769w(obj);
                                gv1 gv1Var = id0Var.f14308b;
                                C0650rh c0650rh = new C0650rh(i, nn1Var, b2);
                                this.f12510n = (byte) 1;
                                if (fy4.m3733T(gv1Var, c0650rh, this) == ap1Var) {
                                    return ap1Var;
                                }
                                break;
                            } catch (IOException unused) {
                            }
                        } catch (IOException unused2) {
                            mg8Var.m7180l(jd4.m5641b(mc4.f21595a2, new Object[0]));
                        }
                    } catch (IOException unused3) {
                    }
                } catch (IOException unused4) {
                }
                fv6 fv6Var2 = id0.f14298G;
                id0Var.m4995c();
                C0316ih c0316ih = id0Var.f14312f;
                this.f12510n = (byte) 2;
                if (c0316ih.m5101b(null, this) == ap1Var) {
                    return ap1Var;
                }
                this.f12510n = (byte) 3;
                fv6 fv6Var3 = id0.f14298G;
                if (id0Var.m4998f(true, this) == ap1Var) {
                    return ap1Var;
                }
                aw1Var = id0Var.f14309c;
                this.f12510n = (byte) 4;
                if (aw1Var.m648a(this) == ap1Var) {
                    return ap1Var;
                }
                rx1Var = id0Var.f14310d;
                this.f12510n = (byte) 5;
                if (rx1Var.m9439a(this) == ap1Var) {
                    return ap1Var;
                }
                if (str != null) {
                    mg8Var.m7181m(null, str);
                }
                return dc9.f5870a;
            default:
                byte b4 = this.f12510n;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            yy4.m12769w(obj);
                        } else {
                            if (b4 != 2) {
                                if (b4 == 3) {
                                    yy4.m12769w(obj);
                                    nq7Var2 = new nq7((InterfaceC0518ny) obj);
                                    return nq7Var2;
                                }
                                if (b4 != 4) {
                                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                yy4.m12769w(obj);
                                nq7Var2 = new nq7((InterfaceC0518ny) obj);
                                return nq7Var2;
                            }
                            yy4.m12769w(obj);
                        }
                        return new pq7((String) obj);
                    }
                    yy4.m12769w(obj);
                    tx9 tx9Var = id0Var.f14307a;
                    rb0 rb0Var = id0Var.f14331y;
                    String str2 = "Bearer " + (rb0Var != null ? rb0Var.f30247a : null);
                    this.f12510n = (byte) 1;
                    obj = tx9Var.m10564u1(str, str2, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    this.f12510n = (byte) 2;
                    obj = kf2.m6230j((v02) obj, z81.f43002a, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    return new pq7((String) obj);
                } catch (IOException unused5) {
                    nq7Var2 = new nq7(qk5.f28926i);
                } catch (CancellationException e) {
                    throw e;
                } catch (kd0 e2) {
                    nq7Var = new nq7(e2.f17620i);
                    return nq7Var;
                } catch (m48 e3) {
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                    return nq7Var;
                } catch (m58 e4) {
                    this.f12510n = (byte) 4;
                    obj = AbstractC0405kw.m6409a(e4.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e5) {
                    this.f12510n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(e5.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (Exception e6) {
                    nq7Var = new nq7(new tk5(e6));
                    return nq7Var;
                }
                break;
        }
    }
}
