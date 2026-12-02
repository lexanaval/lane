package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j08 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f15479m;

    /* JADX INFO: renamed from: n */
    public byte f15480n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f15481o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ l08 f15482p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j08(l08 l08Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f15479m = b;
        this.f15482p = l08Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15479m;
        dc9 dc9Var = dc9.f5870a;
        String str = (String) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((j08) mo6u(nn1Var, str)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f15479m;
        l08 l08Var = this.f15482p;
        switch (b) {
            case 0:
                j08 j08Var = new j08(l08Var, nn1Var, (byte) 0);
                j08Var.f15481o = obj;
                return j08Var;
            default:
                j08 j08Var2 = new j08(l08Var, nn1Var, (byte) 1);
                j08Var2.f15481o = obj;
                return j08Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        nq7 nq7Var;
        nq7 nq7Var2;
        nq7 nq7Var3;
        nq7 nq7Var4;
        byte b = this.f15479m;
        qk5 qk5Var = qk5.f28926i;
        l08 l08Var = this.f15482p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                String str = (String) this.f15481o;
                byte b2 = this.f15480n;
                try {
                    if (b2 == 0) {
                        yy4.m12769w(obj);
                        tx9 tx9Var = l08Var.f18891a;
                        xf3 xf3Var = new xf3(str);
                        this.f15481o = null;
                        this.f15480n = (byte) 1;
                        obj = tx9Var.m10515e(xf3Var, this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 == 2) {
                                yy4.m12769w(obj);
                                nq7Var2 = new nq7((InterfaceC0518ny) obj);
                                return nq7Var2;
                            }
                            if (b2 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            nq7Var2 = new nq7((InterfaceC0518ny) obj);
                            return nq7Var2;
                        }
                        yy4.m12769w(obj);
                    }
                    return new pq7((eh8) obj);
                } catch (CancellationException e) {
                    throw e;
                } catch (kd0 e2) {
                    nq7Var = new nq7(e2.f17620i);
                    return nq7Var;
                } catch (IOException unused) {
                    nq7Var2 = new nq7(qk5Var);
                } catch (m48 e3) {
                    String message = e3.getMessage();
                    nq7Var = new nq7(new rk5(message != null ? message : "Unknown serialization error"));
                    return nq7Var;
                } catch (m58 e4) {
                    this.f15481o = null;
                    this.f15480n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(e4.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e5) {
                    this.f15481o = null;
                    this.f15480n = (byte) 2;
                    obj = AbstractC0405kw.m6409a(e5.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (Exception e6) {
                    nq7Var = new nq7(new tk5(e6));
                    return nq7Var;
                }
                break;
            default:
                String str2 = (String) this.f15481o;
                byte b3 = this.f15480n;
                try {
                    if (b3 == 0) {
                        yy4.m12769w(obj);
                        tx9 tx9Var2 = l08Var.f18891a;
                        this.f15481o = null;
                        this.f15480n = (byte) 1;
                        obj = tx9Var2.m10574y(str2, this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 == 2) {
                                yy4.m12769w(obj);
                                nq7Var4 = new nq7((InterfaceC0518ny) obj);
                                return nq7Var4;
                            }
                            if (b3 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            nq7Var4 = new nq7((InterfaceC0518ny) obj);
                            return nq7Var4;
                        }
                        yy4.m12769w(obj);
                    }
                    return new pq7((eh8) obj);
                } catch (IOException unused2) {
                    nq7Var4 = new nq7(qk5Var);
                } catch (CancellationException e7) {
                    throw e7;
                } catch (kd0 e8) {
                    nq7Var3 = new nq7(e8.f17620i);
                    return nq7Var3;
                } catch (m48 e9) {
                    String message2 = e9.getMessage();
                    nq7Var3 = new nq7(new rk5(message2 != null ? message2 : "Unknown serialization error"));
                    return nq7Var3;
                } catch (m58 e10) {
                    this.f15481o = null;
                    this.f15480n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(e10.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e11) {
                    this.f15481o = null;
                    this.f15480n = (byte) 2;
                    obj = AbstractC0405kw.m6409a(e11.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (Exception e12) {
                    nq7Var3 = new nq7(new tk5(e12));
                    return nq7Var3;
                }
                break;
        }
    }
}
