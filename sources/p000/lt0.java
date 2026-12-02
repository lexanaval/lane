package p000;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f20353m;

    /* JADX INFO: renamed from: n */
    public boolean f20354n;

    /* JADX INFO: renamed from: o */
    public Object f20355o;

    /* JADX INFO: renamed from: p */
    public Object f20356p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f20357q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f20358r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt0(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f20353m = b;
        this.f20355o = obj;
        this.f20356p = obj2;
        this.f20357q = obj3;
        this.f20358r = obj4;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f20353m;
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
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
        }
        return ((lt0) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f20353m;
        Object obj = this.f20358r;
        Object obj2 = this.f20357q;
        switch (b) {
            case 0:
                return new lt0((zt0) this.f20355o, (ij0) this.f20356p, (rs0) obj2, (t07) obj, nn1Var, (byte) 0);
            case 1:
                return new lt0((su2) obj2, obj, nn1Var);
            case 2:
                return new lt0((y73) this.f20356p, (zz1) obj2, (String) obj, nn1Var, (byte) 2);
            case 3:
                return new lt0((cc4) this.f20355o, (String) this.f20356p, (C0556oz) obj2, (String) obj, nn1Var, (byte) 3);
            case 4:
                return new lt0((ff1) this.f20356p, (m83) obj2, (ep3) obj, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new lt0((bj6) this.f20356p, (oh8) obj2, (jk4) obj, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new lt0((bj6) this.f20356p, (y73) obj2, (za4) obj, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new lt0((il6) this.f20355o, (as6) this.f20356p, (ArrayList) obj2, (ArrayList) obj, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new lt0((wo6) this.f20355o, (String) this.f20356p, (List) obj2, (String) obj, nn1Var, (byte) 8);
            case 9:
                return new lt0((wo6) this.f20355o, (String) this.f20356p, (String) obj2, (es6) obj, nn1Var, (byte) 9);
            default:
                return new lt0((String) this.f20355o, (fs6) this.f20356p, (ef5) obj2, (ef5) obj, nn1Var, (byte) 10);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Exception {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        y73 y73Var;
        Object objM11350M;
        Object objMo5o;
        ff1 ff1Var;
        bj6 bj6Var;
        Object objMo37c;
        bj6 bj6Var2;
        Object objMo37c2;
        Object objMo25g;
        byte b = this.f20353m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f20358r;
        Object obj3 = this.f20357q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f20354n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                zt0 zt0Var = (zt0) this.f20355o;
                tx9 tx9Var = zt0Var.f43875a;
                ij0 ij0Var = (ij0) this.f20356p;
                String str = ij0Var.f14680a;
                int i = ij0Var.f14681b;
                rs0 rs0Var = (rs0) obj3;
                String str2 = rs0Var != null ? rs0Var.f31068b : null;
                String strM13127a = zt0Var.m13127a((t07) obj2);
                this.f20354n = true;
                Object objM10497X = tx9Var.m10497X(i, this, str, str2, strM13127a);
                return objM10497X == ap1Var ? ap1Var : objM10497X;
            case 1:
                File file = ((su2) obj3).f3241a;
                boolean z2 = this.f20354n;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        try {
                            rb9 rb9Var = new rb9(fileOutputStream3);
                            this.f20355o = fileOutputStream3;
                            this.f20356p = fileOutputStream3;
                            this.f20354n = true;
                            fv7.m3688q(obj2, rb9Var);
                            if (dc9Var == ap1Var) {
                                return ap1Var;
                            }
                            fileOutputStream2 = fileOutputStream3;
                            fileOutputStream = fileOutputStream2;
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream = fileOutputStream3;
                            throw th;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fileOutputStream2 = (FileOutputStream) this.f20356p;
                        fileOutputStream = (FileOutputStream) this.f20355o;
                        try {
                            yy4.m12769w(obj);
                        } catch (Throwable th3) {
                            th = th3;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                b04.m775m(fileOutputStream, th);
                                throw th4;
                            }
                        }
                    }
                    fileOutputStream2.getFD().sync();
                    b04.m775m(fileOutputStream, null);
                    return dc9Var;
                } catch (Exception e) {
                    if (e instanceof FileNotFoundException) {
                        throw j15.m5444L(file.getParent(), (FileNotFoundException) e);
                    }
                    throw e;
                }
            case 2:
                boolean z3 = this.f20354n;
                if (!z3) {
                    yy4.m12769w(obj);
                    y73Var = (y73) this.f20356p;
                    this.f20355o = y73Var;
                    this.f20354n = true;
                    ((zz1) obj3).getClass();
                    InputStream inputStreamM13177a = zz1.m13177a((String) obj2);
                    try {
                        objM11350M = C0823w5.m11350M(inputStreamM13177a);
                        inputStreamM13177a.close();
                        if (objM11350M == ap1Var) {
                            return ap1Var;
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            b04.m775m(inputStreamM13177a, th5);
                            throw th6;
                        }
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    y73Var = (y73) this.f20355o;
                    yy4.m12769w(obj);
                    objM11350M = obj;
                }
                return y73Var.mo37c(objM11350M);
            case 3:
                boolean z4 = this.f20354n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cc4 cc4Var = (cc4) this.f20355o;
                tx9 tx9Var2 = cc4Var.f4066a;
                String str3 = (String) this.f20356p;
                u54 u54VarM1591g = c54.m1591g(cc4Var.f4067b.m2763c(C0556oz.Companion.serializer(), (C0556oz) obj3));
                String strM11686e = wv8.m11686e("Bearer ", (String) obj2);
                this.f20354n = true;
                Object objM10512d = tx9Var2.m10512d(this, u54VarM1591g, str3, strM11686e);
                return objM10512d == ap1Var ? ap1Var : objM10512d;
            case 4:
                ff1 ff1Var2 = (ff1) this.f20356p;
                boolean z5 = this.f20354n;
                try {
                    if (!z5) {
                        yy4.m12769w(obj);
                        Object obj4 = ((ep3) obj2).f8166j;
                        this.f20355o = ff1Var2;
                        this.f20354n = true;
                        objMo5o = ((m83) obj3).mo5o(obj4, this);
                        if (objMo5o == ap1Var) {
                            return ap1Var;
                        }
                        ff1Var = ff1Var2;
                    } else {
                        if (!z5) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ff1 ff1Var3 = (ff1) this.f20355o;
                        yy4.m12769w(obj);
                        ff1Var = ff1Var3;
                        objMo5o = obj;
                    }
                    ff1Var.m889d0(objMo5o);
                    return dc9Var;
                } catch (CancellationException e2) {
                    ff1Var2.m867D(e2);
                    throw e2;
                } catch (Exception e3) {
                    ff1Var2.m889d0(new of1(e3, false));
                    return dc9Var;
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f20354n;
                if (!z6) {
                    yy4.m12769w(obj);
                    bj6Var = (bj6) this.f20356p;
                    this.f20355o = bj6Var;
                    this.f20354n = true;
                    objMo37c = ((oh8) obj3).mo37c(this);
                    if (objMo37c == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z6) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bj6Var = (bj6) this.f20355o;
                    yy4.m12769w(obj);
                    objMo37c = obj;
                }
                bj6Var.getClass();
                return bj6.m1191u((qq7) objMo37c, (jk4) obj2);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.f20354n;
                if (!z7) {
                    yy4.m12769w(obj);
                    bj6Var2 = (bj6) this.f20356p;
                    this.f20355o = bj6Var2;
                    this.f20354n = true;
                    objMo37c2 = ((y73) obj3).mo37c(this);
                    if (objMo37c2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z7) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bj6Var2 = (bj6) this.f20355o;
                    yy4.m12769w(obj);
                    objMo37c2 = obj;
                }
                jk4 jk4VarM2062A = cr4.m2062A((za4) obj2);
                bj6Var2.getClass();
                return bj6.m1191u((qq7) objMo37c2, jk4VarM2062A);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f20354n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                il6 il6Var = (il6) this.f20355o;
                this.f20354n = true;
                il6Var.getClass();
                return il6.m5142b(il6Var, (as6) this.f20356p, (ArrayList) obj3, (ArrayList) obj2, this) == ap1Var ? ap1Var : dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f20354n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                wo6 wo6Var = (wo6) this.f20355o;
                String strM6760m = ld0.m6760m(wo6Var.f39054b, (String) obj2);
                this.f20354n = true;
                Object objM10509c = wo6Var.f39053a.m10509c((String) this.f20356p, (List) obj3, strM6760m, this);
                return objM10509c == ap1Var ? ap1Var : objM10509c;
            case 9:
                boolean z10 = this.f20354n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var3 = ((wo6) this.f20355o).f39053a;
                String str4 = (String) this.f20356p;
                String str5 = (String) obj3;
                es6 es6Var = (es6) obj2;
                String str6 = es6Var != es6.f8336k ? es6Var.f8343i : null;
                this.f20354n = true;
                Object objM10566v0 = tx9Var3.m10566v0(str4, str5, str6, this);
                return objM10566v0 == ap1Var ? ap1Var : objM10566v0;
            default:
                fs6 fs6Var = (fs6) this.f20356p;
                boolean z11 = this.f20354n;
                if (!z11) {
                    yy4.m12769w(obj);
                    float f = hq6.f13223c;
                    n83 n83Var = (n83) ((ef5) obj3).getValue();
                    if (n83Var != null) {
                        String str7 = (String) this.f20355o;
                        es6 es6Var2 = fs6Var.f9926d;
                        this.f20354n = true;
                        objMo25g = n83Var.mo25g(str7, es6Var2, this);
                        if (objMo25g == ap1Var) {
                            return ap1Var;
                        }
                    }
                    if (!fs6Var.f9935m || fs6Var.f9925c.f5044e) {
                        return new nq7(qk5.f28926i);
                    }
                    float f2 = hq6.f13223c;
                    List list = (List) ((ef5) obj2).getValue();
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((j39) it.next()).f15651a);
                    }
                    return new pq7(arrayList);
                }
                if (!z11) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                objMo25g = obj;
                qq7 qq7Var = (qq7) objMo25g;
                if (qq7Var != null) {
                    return qq7Var;
                }
                if (fs6Var.f9935m) {
                }
                return new nq7(qk5.f28926i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lt0(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f20353m = b;
        this.f20356p = obj;
        this.f20357q = obj2;
        this.f20358r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(su2 su2Var, Object obj, nn1 nn1Var) {
        super(1, nn1Var);
        this.f20353m = (byte) 1;
        this.f20357q = su2Var;
        this.f20358r = obj;
    }
}
