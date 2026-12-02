package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ph6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f27293m;

    /* JADX INFO: renamed from: n */
    public l54 f27294n;

    /* JADX INFO: renamed from: o */
    public boolean f27295o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f27296p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ sh6 f27297q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ph6(sh6 sh6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f27293m = b;
        this.f27297q = sh6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27293m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ph6) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f27293m) {
            case 0:
                ph6 ph6Var = new ph6(this.f27297q, nn1Var, (byte) 0);
                ph6Var.f27296p = obj;
                return ph6Var;
            case 1:
                ph6 ph6Var2 = new ph6(this.f27297q, nn1Var, (byte) 1);
                ph6Var2.f27296p = obj;
                return ph6Var2;
            case 2:
                ph6 ph6Var3 = new ph6(this.f27297q, nn1Var, (byte) 2);
                ph6Var3.f27296p = obj;
                return ph6Var3;
            default:
                ph6 ph6Var4 = new ph6(this.f27297q, nn1Var, (byte) 3);
                ph6Var4.f27296p = obj;
                return ph6Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6 A[LOOP:0: B:30:0x00a0->B:32:0x00a6, LOOP_END] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        l54 l54Var;
        l54 l54Var2;
        Object oq7Var;
        String str;
        String str2;
        l54 l54Var3;
        l54 l54Var4;
        ArrayList arrayList;
        Iterator it;
        byte b = this.f27293m;
        int i = 0;
        ap1 ap1Var = ap1.f1423i;
        sh6 sh6Var = this.f27297q;
        switch (b) {
            case 0:
                v02 v02Var = (v02) this.f27296p;
                boolean z = this.f27295o;
                if (!z) {
                    yy4.m12769w(obj);
                    l54 l54Var5 = sh6Var.f32305f;
                    this.f27296p = null;
                    this.f27294n = l54Var5;
                    this.f27295o = true;
                    Object objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                    if (objM6230j == ap1Var) {
                        return ap1Var;
                    }
                    obj = objM6230j;
                    l54Var = l54Var5;
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l54Var = this.f27294n;
                    yy4.m12769w(obj);
                }
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(new h00(re9.Companion.serializer(), (byte) 0), (String) obj);
                sh6Var.getClass();
                sh6.m9793i((List) objM2762b);
                return objM2762b;
            case 1:
                v02 v02Var2 = (v02) this.f27296p;
                boolean z2 = this.f27295o;
                if (z2) {
                    if (z2) {
                        l54Var2 = this.f27294n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var6 = sh6Var.f32305f;
                this.f27296p = null;
                this.f27294n = l54Var6;
                this.f27295o = true;
                Object objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                if (objM6230j2 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j2;
                l54Var2 = l54Var6;
                l54Var2.getClass();
                Object objM2762b2 = l54Var2.m2762b(xk6.Companion.serializer(), (String) obj);
                xk6 xk6Var = (xk6) objM2762b2;
                String str3 = xk6Var.f40520a;
                sh6Var.getClass();
                while (true) {
                    if (i >= str3.length()) {
                        try {
                            oq7Var = qp4.m8844c(str3);
                        } catch (Throwable th) {
                            oq7Var = new oq7(th);
                        }
                        if (oq7Var instanceof oq7) {
                            oq7Var = null;
                        }
                        vd9 vd9Var = (vd9) oq7Var;
                        if (vd9Var != null && vd9Var.f36928r.f7443i.equals("https") && !nl8.m7654p0(vd9Var.f36919i) && (((str = vd9Var.f36923m) == null || str.length() == 0) && (((str2 = vd9Var.f36924n) == null || str2.length() == 0) && xk6Var.f40521b > 0))) {
                            return objM2762b2;
                        }
                        break;
                    } else {
                        char cCharAt = str3.charAt(i);
                        if (cCharAt > ' ' && cCharAt != '\\' && cCharAt != 127) {
                            i++;
                        }
                    }
                }
                px7.m8574k("Invalid invitation link");
                return null;
            case 2:
                v02 v02Var3 = (v02) this.f27296p;
                boolean z3 = this.f27295o;
                if (z3) {
                    if (z3) {
                        l54Var3 = this.f27294n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var7 = sh6Var.f32305f;
                this.f27296p = null;
                this.f27294n = l54Var7;
                this.f27295o = true;
                Object objM6230j3 = kf2.m6230j(v02Var3, z81.f43002a, this);
                if (objM6230j3 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j3;
                l54Var3 = l54Var7;
                l54Var3.getClass();
                Object objM2762b3 = l54Var3.m2762b(uk6.Companion.serializer(), (String) obj);
                uk6 uk6Var = (uk6) objM2762b3;
                String str4 = uk6Var.f35818a;
                sh6Var.getClass();
                if (sh6.m9792h(str4) && sh6.m9792h(uk6Var.f35819b) && sh6.m9792h(uk6Var.f35822e.f30389g) && uk6Var.f35823f > 0) {
                    return objM2762b3;
                }
                px7.m8574k("Invalid invitation preview");
                return null;
            default:
                v02 v02Var4 = (v02) this.f27296p;
                boolean z4 = this.f27295o;
                if (z4) {
                    if (z4) {
                        l54Var4 = this.f27294n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var8 = sh6Var.f32305f;
                this.f27296p = null;
                this.f27294n = l54Var8;
                this.f27295o = true;
                Object objM6230j4 = kf2.m6230j(v02Var4, z81.f43002a, this);
                if (objM6230j4 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j4;
                l54Var4 = l54Var8;
                l54Var4.getClass();
                Object objM2762b4 = l54Var4.m2762b(new h00(d16.Companion.serializer(), (byte) 0), (String) obj);
                List list = (List) objM2762b4;
                if (list == null || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            d16 d16Var = (d16) it2.next();
                            String str5 = d16Var.f5358a;
                            sh6Var.getClass();
                            if (!sh6.m9792h(str5) || !sh6.m9792h(d16Var.f5359b.f30389g) || !sh6.m9792h(d16Var.f5360c.f30389g) || d16Var.f5361d < 0) {
                            }
                        } else {
                            arrayList = new ArrayList(yb1.m12566V(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((d16) it.next()).f5358a);
                            }
                            if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list.size()) {
                                return objM2762b4;
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList(yb1.m12566V(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((d16) it.next()).f5358a);
                    }
                    if (xb1.m12040T0(xb1.m12044X0(arrayList)).size() == list.size()) {
                        return objM2762b4;
                    }
                }
                px7.m8574k("Invalid pending invitations");
                return null;
        }
    }
}
