package p000;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q84 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28496m;

    /* JADX INFO: renamed from: n */
    public byte f28497n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ig9 f28498o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q84(ig9 ig9Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f28496m = b;
        this.f28498o = ig9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f28496m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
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
        return ((q84) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f28496m;
        ig9 ig9Var = this.f28498o;
        switch (b) {
            case 0:
                return new q84(ig9Var, nn1Var, (byte) 0);
            case 1:
                return new q84(ig9Var, nn1Var, (byte) 1);
            case 2:
                return new q84(ig9Var, nn1Var, (byte) 2);
            case 3:
                return new q84(ig9Var, nn1Var, (byte) 3);
            default:
                return new q84(ig9Var, nn1Var, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017a  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x0176  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str;
        qq7 qq7Var;
        qq7 qq7Var2;
        nq7 nq7Var;
        nq7 nq7Var2;
        nq7 nq7Var3;
        nq7 nq7Var4;
        byte b = this.f28496m;
        qk5 qk5Var = qk5.f28926i;
        ig9 ig9Var = this.f28498o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                byte b2 = this.f28497n;
                if (b2 != 0) {
                    if (b2 == 1) {
                        yy4.m12769w(obj);
                    } else if (b2 == 2) {
                        yy4.m12769w(obj);
                        qq7Var = (qq7) obj;
                        if (qq7Var instanceof pq7) {
                            return ((C0561p3) ((pq7) qq7Var).f27693a).f26708c;
                        }
                        if (!(qq7Var instanceof nq7)) {
                            fr2.m3615n();
                        }
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f28497n = (byte) 1;
                obj = ig9Var.m5082f(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                C0561p3 c0561p3 = (C0561p3) obj;
                if (c0561p3 != null && (str = c0561p3.f26708c) != null) {
                    return str;
                }
                this.f28497n = (byte) 2;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    return ((C0561p3) ((pq7) qq7Var).f27693a).f26708c;
                }
                if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                }
                return null;
            case 1:
                byte b3 = this.f28497n;
                if (b3 != 0) {
                    if (b3 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b3 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return (qq7) obj;
                }
                yy4.m12769w(obj);
                this.f28497n = (byte) 1;
                obj = ig9Var.m5082f(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                C0561p3 c0561p4 = (C0561p3) obj;
                if (c0561p4 != null) {
                    return new pq7(c0561p4);
                }
                this.f28497n = (byte) 2;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                return (qq7) obj;
            case 2:
                byte b4 = this.f28497n;
                if (b4 != 0) {
                    if (b4 == 1) {
                        yy4.m12769w(obj);
                    } else if (b4 == 2) {
                        yy4.m12769w(obj);
                        qq7Var2 = (qq7) obj;
                        if (qq7Var2 instanceof pq7) {
                            return new pq7(((C0561p3) ((pq7) qq7Var2).f27693a).f26708c);
                        }
                        if (!(qq7Var2 instanceof nq7)) {
                            return qq7Var2;
                        }
                        fr2.m3615n();
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                this.f28497n = (byte) 1;
                obj = ig9Var.m5082f(this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                C0561p3 c0561p5 = (C0561p3) obj;
                if (c0561p5 != null) {
                    return new pq7(c0561p5.f26708c);
                }
                this.f28497n = (byte) 2;
                obj = ig9Var.f14558h.m2967e(false, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7Var2 = (qq7) obj;
                if (qq7Var2 instanceof pq7) {
                    return new pq7(((C0561p3) ((pq7) qq7Var2).f27693a).f26708c);
                }
                if (!(qq7Var2 instanceof nq7)) {
                    return qq7Var2;
                }
                fr2.m3615n();
                return null;
            case 3:
                byte b5 = this.f28497n;
                try {
                    if (b5 == 0) {
                        yy4.m12769w(obj);
                        tx9 tx9Var = ig9Var.f14551a;
                        this.f28497n = (byte) 1;
                        obj = tx9Var.m10510c0(this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b5 != 1) {
                            if (b5 == 2) {
                                yy4.m12769w(obj);
                                nq7Var2 = new nq7((InterfaceC0518ny) obj);
                                return nq7Var2;
                            }
                            if (b5 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            nq7Var2 = new nq7((InterfaceC0518ny) obj);
                            return nq7Var2;
                        }
                        yy4.m12769w(obj);
                    }
                    return new pq7((C0561p3) obj);
                } catch (IOException unused) {
                    nq7Var2 = new nq7(qk5Var);
                } catch (CancellationException e) {
                    throw e;
                } catch (kd0 e2) {
                    nq7Var = new nq7(e2.f17620i);
                    return nq7Var;
                } catch (m48 e3) {
                    String message = e3.getMessage();
                    nq7Var = new nq7(new rk5(message != null ? message : "Unknown serialization error"));
                    return nq7Var;
                } catch (m58 e4) {
                    this.f28497n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(e4.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e5) {
                    this.f28497n = (byte) 2;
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
                byte b6 = this.f28497n;
                try {
                    if (b6 == 0) {
                        yy4.m12769w(obj);
                        tx9 tx9Var2 = ig9Var.f14551a;
                        this.f28497n = (byte) 1;
                        obj = tx9Var2.m10536l0(this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b6 != 1) {
                            if (b6 == 2) {
                                yy4.m12769w(obj);
                                nq7Var4 = new nq7((InterfaceC0518ny) obj);
                                return nq7Var4;
                            }
                            if (b6 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                            nq7Var4 = new nq7((InterfaceC0518ny) obj);
                            return nq7Var4;
                        }
                        yy4.m12769w(obj);
                    }
                    return new pq7((zl4) obj);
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
                    this.f28497n = (byte) 3;
                    obj = AbstractC0405kw.m6409a(e10.f13224i, null, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } catch (qa1 e11) {
                    this.f28497n = (byte) 2;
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
