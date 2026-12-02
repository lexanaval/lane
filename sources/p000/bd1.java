package p000;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bd1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2488m;

    /* JADX INFO: renamed from: n */
    public boolean f2489n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int f2490o;

    /* JADX INFO: renamed from: p */
    public Object f2491p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f2492q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f2493r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd1(ex2[] ex2VarArr, int i, AtomicInteger atomicInteger, f11 f11Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2488m = (byte) 0;
        this.f2491p = ex2VarArr;
        this.f2490o = i;
        this.f2492q = atomicInteger;
        this.f2493r = f11Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2488m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((bd1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((bd1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 2:
                return ((bd1) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 3:
                return ((bd1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
            case 4:
                return ((bd1) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((bd1) mo6u((nn1) obj2, Integer.valueOf(((Number) obj).intValue()))).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((bd1) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            default:
                return ((bd1) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2488m;
        Object obj2 = this.f2493r;
        switch (b) {
            case 0:
                return new bd1((ex2[]) this.f2491p, this.f2490o, (AtomicInteger) this.f2492q, (f11) obj2, nn1Var);
            case 1:
                bd1 bd1Var = new bd1(this.f2492q, this.f2490o, obj2, nn1Var, (byte) 1);
                bd1Var.f2491p = obj;
                return bd1Var;
            case 2:
                bd1 bd1Var2 = new bd1(obj2, this.f2490o, nn1Var, (byte) 2);
                bd1Var2.f2492q = obj;
                return bd1Var2;
            case 3:
                bd1 bd1Var3 = new bd1(this.f2492q, this.f2490o, obj2, nn1Var, (byte) 3);
                bd1Var3.f2491p = obj;
                return bd1Var3;
            case 4:
                bd1 bd1Var4 = new bd1(obj2, this.f2490o, nn1Var, (byte) 4);
                bd1Var4.f2492q = obj;
                return bd1Var4;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                bd1 bd1Var5 = new bd1((fr6) this.f2491p, (String) this.f2492q, (String) obj2, nn1Var);
                bd1Var5.f2490o = ((Number) obj).intValue();
                return bd1Var5;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                bd1 bd1Var6 = new bd1(this.f2492q, this.f2490o, obj2, nn1Var, (byte) 6);
                bd1Var6.f2491p = obj;
                return bd1Var6;
            default:
                bd1 bd1Var7 = new bd1((a29) this.f2492q, (String) obj2, this.f2490o, nn1Var);
                bd1Var7.f2491p = obj;
                return bd1Var7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        l54 l54Var;
        Object objM6230j;
        String string;
        l54 l54Var2;
        Object objM6230j2;
        byte b = this.f2488m;
        Object obj2 = this.f2493r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                AtomicInteger atomicInteger = (AtomicInteger) this.f2492q;
                f11 f11Var = (f11) obj2;
                boolean z = this.f2489n;
                try {
                    if (!z) {
                        yy4.m12769w(obj);
                        ex2[] ex2VarArr = (ex2[]) this.f2491p;
                        int i = this.f2490o;
                        ex2 ex2Var = ex2VarArr[i];
                        ad1 ad1Var = new ad1(f11Var, i);
                        this.f2489n = true;
                        if (ex2Var.mo418a(ad1Var, this) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        f11Var.mo3252c(null);
                    }
                    return dc9.f5870a;
                } catch (Throwable th) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        f11Var.mo3252c(null);
                    }
                    throw th;
                }
            case 1:
                String str = (String) this.f2491p;
                boolean z2 = this.f2489n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f2491p = null;
                this.f2489n = true;
                Object objM10545o0 = ((rn5) this.f2492q).f30821a.m10545o0(this.f2490o, 20, this, (String) obj2, str);
                return objM10545o0 == ap1Var ? ap1Var : objM10545o0;
            case 2:
                rn5 rn5Var = (rn5) obj2;
                v02 v02Var = (v02) this.f2492q;
                boolean z3 = this.f2489n;
                if (z3) {
                    if (z3) {
                        l54 l54Var3 = (l54) this.f2491p;
                        yy4.m12769w(obj);
                        l54Var = l54Var3;
                        objM6230j = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54Var = rn5Var.f30825e;
                this.f2492q = null;
                this.f2491p = l54Var;
                this.f2489n = true;
                objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(kx5.Companion.serializer(AbstractC0704sy.Companion.serializer()), (String) objM6230j);
                int i2 = this.f2490o;
                kx5 kx5Var = (kx5) objM2762b;
                int i3 = kx5Var.f18782c;
                List list = kx5Var.f18780a;
                if (i3 == i2 && kx5Var.f18783d == 20 && kx5Var.f18781b >= 0 && kx5Var.f18784e >= 0) {
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (rn5.m9355d(((AbstractC0704sy) it.next()).mo4145a())) {
                                }
                            } else if (list.size() <= 20) {
                                return objM2762b;
                            }
                        }
                    } else if (list.size() <= 20) {
                        return objM2762b;
                    }
                }
                px7.m8574k("Invalid notification page");
                return null;
            case 3:
                String str2 = (String) this.f2491p;
                boolean z4 = this.f2489n;
                if (z4) {
                    if (z4) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                tx9 tx9Var = ((sh6) this.f2492q).f32300a;
                int i4 = this.f2490o;
                String str3 = (String) obj2;
                String str4 = (str3 == null || (string = nl8.m7639L0(str3).toString()) == null || string.length() <= 0) ? null : string;
                this.f2491p = null;
                this.f2489n = true;
                Object objM10525h0 = tx9Var.m10525h0(i4, 20, this, str4, str2);
                return objM10525h0 == ap1Var ? ap1Var : objM10525h0;
            case 4:
                sh6 sh6Var = (sh6) obj2;
                v02 v02Var2 = (v02) this.f2492q;
                boolean z5 = this.f2489n;
                if (z5) {
                    if (z5) {
                        l54 l54Var4 = (l54) this.f2491p;
                        yy4.m12769w(obj);
                        l54Var2 = l54Var4;
                        objM6230j2 = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54Var2 = sh6Var.f32305f;
                this.f2492q = null;
                this.f2491p = l54Var2;
                this.f2489n = true;
                objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                if (objM6230j2 == ap1Var) {
                    return ap1Var;
                }
                l54Var2.getClass();
                Object objM2762b2 = l54Var2.m2762b(kx5.Companion.serializer(re9.Companion.serializer()), (String) objM6230j2);
                int i5 = this.f2490o;
                kx5 kx5Var2 = (kx5) objM2762b2;
                int i6 = kx5Var2.f18782c;
                List list2 = kx5Var2.f18780a;
                if (i6 != i5 || kx5Var2.f18783d != 20 || kx5Var2.f18781b < 0 || kx5Var2.f18784e < 0 || list2.size() > 20) {
                    px7.m8574k("Invalid friends page");
                    return null;
                }
                sh6.m9793i(list2);
                return objM2762b2;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int i7 = this.f2490o;
                boolean z6 = this.f2489n;
                if (z6) {
                    if (z6) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                Integer num = new Integer(i7);
                this.f2490o = i7;
                this.f2489n = true;
                Object objMo272m = ((fr6) this.f2491p).f9872c.mo272m((String) this.f2492q, (String) obj2, num, this);
                return objMo272m == ap1Var ? ap1Var : objMo272m;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                fo7 fo7Var = (fo7) this.f2491p;
                boolean z7 = this.f2489n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f2491p = null;
                this.f2489n = true;
                Object objM6152z = ka5.m6152z((zs6) this.f2492q, this.f2490o, (zz1) obj2, fo7Var, this);
                return objM6152z == ap1Var ? ap1Var : objM6152z;
            default:
                String str5 = (String) this.f2491p;
                boolean z8 = this.f2489n;
                if (z8) {
                    if (z8) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                int i8 = this.f2490o;
                this.f2491p = null;
                this.f2489n = true;
                Object objM10463K0 = ((a29) this.f2492q).f86a.m10463K0(i8, 5, this, (String) obj2, str5);
                return objM10463K0 == ap1Var ? ap1Var : objM10463K0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd1(a29 a29Var, String str, int i, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2488m = (byte) 7;
        this.f2492q = a29Var;
        this.f2493r = str;
        this.f2490o = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd1(Object obj, int i, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2488m = b;
        this.f2493r = obj;
        this.f2490o = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd1(Object obj, int i, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2488m = b;
        this.f2492q = obj;
        this.f2490o = i;
        this.f2493r = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd1(fr6 fr6Var, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f2488m = (byte) 5;
        this.f2491p = fr6Var;
        this.f2492q = str;
        this.f2493r = str2;
    }
}
