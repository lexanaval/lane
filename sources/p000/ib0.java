package p000;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ib0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f14179m;

    /* JADX INFO: renamed from: n */
    public byte f14180n;

    /* JADX INFO: renamed from: o */
    public Object f14181o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f14182p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib0(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f14179m = b;
        this.f14181o = obj;
        this.f14182p = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f14179m;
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
        return ((ib0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f14179m;
        Object obj = this.f14182p;
        switch (b) {
            case 0:
                return new ib0((lb0) obj, nn1Var, (byte) 0);
            case 1:
                return new ib0((sw1) obj, nn1Var, (byte) 1);
            case 2:
                return new ib0((bu2) obj, nn1Var, (byte) 2);
            case 3:
                return new ib0((um4) this.f14181o, (v78) obj, nn1Var, (byte) 3);
            default:
                return new ib0((y73) this.f14181o, (ef5) obj, nn1Var, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v8, types: [byte] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Exception {
        Long l;
        n90 n90Var;
        Throwable th;
        ig8 ne7Var;
        Throwable th2;
        FileInputStream fileInputStream;
        byte b = this.f14179m;
        Object obj2 = this.f14182p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                lb0 lb0Var = (lb0) obj2;
                l90 l90Var = lb0Var.f19478a;
                byte b2 = this.f14180n;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    tv1 tv1Var = lb0Var.f19479b.f36176b;
                    this.f14180n = (byte) 1;
                    obj = ld0.m6767t(tv1Var, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 != 2) {
                            if (b2 != 3) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            l = (Long) this.f14181o;
                            yy4.m12769w(obj);
                            n90Var = (n90) obj;
                            return new nb0(n90Var, l);
                        }
                        l = (Long) this.f14181o;
                        yy4.m12769w(obj);
                        n90Var = (n90) obj;
                        lb0Var.f19483f = l;
                        lb0Var.f19484g = true;
                        lb0Var.f19481d.mo240b();
                        return new nb0(n90Var, l);
                    }
                    yy4.m12769w(obj);
                }
                Long l2 = (Long) obj;
                if (lb0Var.f19484g && z14.m12812k(l2, lb0Var.f19483f)) {
                    this.f14181o = l2;
                    this.f14180n = (byte) 3;
                    wh5 wh5Var = (wh5) l90Var;
                    Object objM2782O = e65.m2782O(wh5Var.f38744c, new uh5(wh5Var, null, (byte) 2), this);
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                    obj = objM2782O;
                    l = l2;
                    n90Var = (n90) obj;
                    return new nb0(n90Var, l);
                }
                this.f14181o = l2;
                this.f14180n = (byte) 2;
                wh5 wh5Var2 = (wh5) l90Var;
                Object objM2782O2 = e65.m2782O(wh5Var2.f38744c, new C0905yd(wh5Var2, l2, null, (byte) 24), this);
                if (objM2782O2 == ap1Var) {
                    return ap1Var;
                }
                obj = objM2782O2;
                l = l2;
                n90Var = (n90) obj;
                lb0Var.f19483f = l;
                lb0Var.f19484g = true;
                lb0Var.f19481d.mo240b();
                return new nb0(n90Var, l);
            case 1:
                sw1 sw1Var = (sw1) obj2;
                byte b3 = this.f14180n;
                try {
                    if (b3 == 0) {
                        yy4.m12769w(obj);
                        this.f14180n = (byte) 1;
                        obj = sw1Var.m9946h(true, this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.f14181o;
                            yy4.m12769w(obj);
                            ne7Var = new ne7(th, ((Number) obj).intValue());
                            return new ox5(ne7Var, Boolean.TRUE);
                        }
                        yy4.m12769w(obj);
                    }
                    ne7Var = (ig8) obj;
                    break;
                } catch (Throwable th3) {
                    wa8 wa8VarM9941c = sw1Var.m9941c();
                    this.f14181o = th3;
                    this.f14180n = (byte) 2;
                    Integer numM11447a = wa8VarM9941c.m11447a();
                    if (numM11447a == ap1Var) {
                        return ap1Var;
                    }
                    obj = numM11447a;
                    th = th3;
                }
                return new ox5(ne7Var, Boolean.TRUE);
            case 2:
                bu2 bu2Var = (bu2) obj2;
                ?? r0 = this.f14180n;
                try {
                    try {
                        try {
                            if (r0 == 0) {
                                yy4.m12769w(obj);
                                FileInputStream fileInputStream2 = new FileInputStream(bu2Var.f3241a);
                                this.f14181o = fileInputStream2;
                                this.f14180n = (byte) 1;
                                obj = fv7.m3687p(fileInputStream2);
                                r0 = fileInputStream2;
                                if (obj == ap1Var) {
                                    return ap1Var;
                                }
                            } else {
                                if (r0 != 1) {
                                    if (r0 != 2) {
                                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    fileInputStream = (FileInputStream) this.f14181o;
                                    try {
                                        yy4.m12769w(obj);
                                        b04.m775m(fileInputStream, null);
                                        return obj;
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                        try {
                                            throw th2;
                                        } catch (Throwable th5) {
                                            b04.m775m(fileInputStream, th2);
                                            throw th5;
                                        }
                                    }
                                }
                                FileInputStream fileInputStream3 = (FileInputStream) this.f14181o;
                                yy4.m12769w(obj);
                                r0 = fileInputStream3;
                            }
                            b04.m775m(r0, null);
                            break;
                        } catch (FileNotFoundException unused) {
                            if (!bu2Var.f3241a.exists()) {
                                return new te5(true);
                            }
                            FileInputStream fileInputStream4 = new FileInputStream(bu2Var.f3241a);
                            try {
                                this.f14181o = fileInputStream4;
                                this.f14180n = (byte) 2;
                                te5 te5VarM3687p = fv7.m3687p(fileInputStream4);
                                if (te5VarM3687p == ap1Var) {
                                    return ap1Var;
                                }
                                obj = te5VarM3687p;
                                fileInputStream = fileInputStream4;
                            } catch (Throwable th6) {
                                th2 = th6;
                                fileInputStream = fileInputStream4;
                                throw th2;
                            }
                        }
                        return obj;
                    } catch (Exception e) {
                        if (e instanceof FileNotFoundException) {
                            throw j15.m5444L(bu2Var.f3241a.getParent(), (FileNotFoundException) e);
                        }
                        throw e;
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        b04.m775m(r0, th7);
                        throw th8;
                    }
                }
            case 3:
                v78 v78Var = (v78) obj2;
                um4 um4Var = (um4) this.f14181o;
                String str = um4Var.f35876b;
                byte b4 = this.f14180n;
                if (b4 != 0) {
                    if (b4 == 1) {
                        yy4.m12769w(obj);
                        return (qq7) obj;
                    }
                    if (b4 == 2) {
                        yy4.m12769w(obj);
                        return (qq7) obj;
                    }
                    if (b4 == 3) {
                        yy4.m12769w(obj);
                        return (qq7) obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                int iOrdinal = um4Var.f35875a.ordinal();
                if (iOrdinal == 0) {
                    this.f14180n = (byte) 3;
                    obj = v78Var.m10973a("playlist", str, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    return (qq7) obj;
                }
                if (iOrdinal == 1) {
                    this.f14180n = (byte) 1;
                    obj = v78Var.m10973a("artist", str, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    return (qq7) obj;
                }
                if (iOrdinal != 2) {
                    fr2.m3615n();
                    return null;
                }
                this.f14180n = (byte) 2;
                obj = v78Var.m10973a("album", str, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                return (qq7) obj;
            default:
                byte b5 = this.f14180n;
                if (b5 != 0) {
                    if (b5 == 1) {
                        yy4.m12769w(obj);
                    } else {
                        if (b5 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return dc9.f5870a;
                }
                yy4.m12769w(obj);
                y73 y73Var = (y73) this.f14181o;
                this.f14180n = (byte) 1;
                if (y73Var.mo37c(this) == ap1Var) {
                    return ap1Var;
                }
                y73 y73Var2 = (y73) ((ef5) obj2).getValue();
                this.f14180n = (byte) 2;
                if (y73Var2.mo37c(this) == ap1Var) {
                    return ap1Var;
                }
                return dc9.f5870a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib0(Object obj, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f14179m = b;
        this.f14182p = obj;
    }
}
