package p000;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jp3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16583m;

    /* JADX INFO: renamed from: n */
    public boolean f16584n;

    /* JADX INFO: renamed from: o */
    public Object f16585o;

    /* JADX INFO: renamed from: p */
    public Object f16586p;

    /* JADX INFO: renamed from: q */
    public Object f16587q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f16588r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f16589s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp3(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f16583m = b;
        this.f16587q = obj;
        this.f16588r = obj2;
        this.f16589s = obj3;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f16583m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f16589s;
        switch (b) {
            case 0:
                jp3 jp3Var = new jp3((Long) this.f16587q, (Long) this.f16588r, (Long) obj4, (nn1) obj3, (byte) 0);
                jp3Var.f16585o = (w38) obj;
                jp3Var.f16586p = (ho3) obj2;
                return jp3Var.mo7w(dc9Var);
            case 1:
                jp3 jp3Var2 = new jp3((id7) this.f16587q, (String) this.f16588r, (ld7) obj4, (nn1) obj3, (byte) 1);
                jp3Var2.f16585o = (String) obj;
                jp3Var2.f16586p = (String) obj2;
                return jp3Var2.mo7w(dc9Var);
            default:
                jp3 jp3Var3 = new jp3((n58) obj4, (nn1) obj3);
                jp3Var3.f16588r = (b36) obj;
                return jp3Var3.mo7w(dc9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ho3 ho3Var;
        String str;
        Object objM5002k;
        cf3 cf3Var;
        C0249gn c0249gn;
        cf3 cf3Var2;
        byte b = this.f16583m;
        boolean z = false;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f16589s;
        switch (b) {
            case 0:
                Long l = (Long) obj2;
                Long l2 = (Long) this.f16588r;
                Long l3 = (Long) this.f16587q;
                w38 w38Var = (w38) this.f16585o;
                ho3 ho3Var2 = (ho3) this.f16586p;
                boolean z2 = this.f16584n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qt4 qt4Var = kp3.f18407a;
                eb9 eb9VarM221d = ho3Var2.f13108a.m221d();
                eb9VarM221d.getClass();
                String str2 = eb9VarM221d.f7443i;
                if (!str2.equals("ws") && !str2.equals("wss")) {
                    z = true;
                }
                Map map = (Map) ho3Var2.f13113f.m12204d(vm3.f37278a);
                hp3 hp3Var = (hp3) (map != null ? map.get(gp3.f11596a) : null);
                if (hp3Var == null && ((z && l3 != null) || l2 != null || l != null)) {
                    hp3Var = new hp3();
                    ho3Var2.m4636b(hp3Var);
                }
                if (hp3Var != null) {
                    Long l4 = hp3Var.f13157b;
                    if (l4 != null) {
                        l2 = l4;
                    }
                    hp3Var.m4653b(l2);
                    Long l5 = hp3Var.f13158c;
                    if (l5 != null) {
                        l = l5;
                    }
                    hp3Var.m4655d(l);
                    if (z) {
                        Long l6 = hp3Var.f13156a;
                        if (l6 != null) {
                            l3 = l6;
                        }
                        hp3Var.m4654c(l3);
                        Long l7 = hp3Var.f13156a;
                        if (l7 != null && l7.longValue() != Long.MAX_VALUE) {
                            ho3Var2.f13112e.mo878S(new mi3(e65.m2776G(w38Var, new vo1("request-timeout"), null, new x42(l7, ho3Var2, ho3Var2.f13112e, (nn1) null, (byte) 9), 2), (byte) 8));
                        }
                    }
                }
                this.f16585o = null;
                this.f16586p = null;
                this.f16584n = true;
                Object objMo11610a = w38Var.f38085i.mo11610a(ho3Var2, this);
                return objMo11610a == ap1Var ? ap1Var : objMo11610a;
            case 1:
                String str3 = (String) this.f16585o;
                String str4 = (String) this.f16586p;
                boolean z3 = this.f16584n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f16585o = null;
                this.f16586p = null;
                this.f16584n = true;
                Object objM10543n1 = ((id7) this.f16587q).f14398a.m10543n1((String) this.f16588r, (ld7) obj2, str3, str4, this);
                return objM10543n1 == ap1Var ? ap1Var : objM10543n1;
            default:
                n58 n58Var = (n58) obj2;
                b36 b36Var = (b36) this.f16588r;
                boolean z4 = this.f16584n;
                dc9 dc9Var = dc9.f5870a;
                if (!z4) {
                    yy4.m12769w(obj);
                    ho3Var = (ho3) b36Var.f2007i;
                    C0813vw c0813vw = n58Var.f23301c;
                    ab9 ab9Var = ho3Var.f13108a;
                    cf3 cf3Var3 = ho3Var.f13110c;
                    if (c0813vw.m11147a(ab9Var.m219b())) {
                        id0 id0Var = (id0) n58Var.f23299a.mo240b();
                        str = "LDI";
                        String strM5291c1 = cf3Var3.m5291c1("LDI");
                        if (strM5291c1 != null && !nl8.m7654p0(strM5291c1)) {
                            if (z14.m12812k(ho3Var.f13109b, rn3.f30809c) && v58.m10958b(gp4.m4245n(ab9Var))) {
                                z = true;
                            } else {
                                rn3 rn3Var = ho3Var.f13109b;
                                String strM4245n = gp4.m4245n(ab9Var);
                                xk7 xk7Var = p58.f26849a;
                                if ((z14.m12812k(rn3Var, rn3.f30808b) && z14.m12812k(strM4245n, "/users/me/push-capabilities")) || ((z14.m12812k(rn3Var, rn3.f30810d) || z14.m12812k(rn3Var, rn3.f30812f)) && p58.f26849a.m12222d(strM4245n))) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            this.f16588r = null;
                            this.f16586p = ho3Var;
                            this.f16585o = cf3Var3;
                            this.f16587q = "LDI";
                            this.f16584n = true;
                            objM5002k = id0Var.m5002k(this);
                            if (objM5002k == ap1Var) {
                                return ap1Var;
                            }
                            cf3Var = cf3Var3;
                        }
                        c0249gn = n58Var.f23300b;
                        cf3Var2 = ho3Var.f13110c;
                        if (cf3Var2.m5291c1("Accept-Language") == null) {
                            c0249gn.getClass();
                            String language = Locale.getDefault().getLanguage();
                            language.getClass();
                            cf3Var2.m5282S0("Accept-Language", language);
                        }
                        if (cf3Var2.m5291c1("TZ") == null) {
                            c0249gn.getClass();
                            cf3Var2.m5282S0("TZ", C0249gn.m4162e());
                        }
                        cf3Var2.m5313y1("X-App-Version", c0249gn.m4163a());
                        cf3Var2.m5313y1("X-Platform", "android");
                        cf3Var2.m5313y1("X-Device-Platform", "android");
                        cf3Var2.m5313y1("X-Device-Name", C0249gn.m4160b());
                        cf3Var2.m5313y1("X-OS-Version", C0249gn.m4161c());
                        cf3Var2.m5313y1("User-Agent", "LaneMusic/1.5 (Android; Mobile)");
                    }
                    return dc9Var;
                }
                if (!z4) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str5 = (String) this.f16587q;
                cf3Var = (cf3) this.f16585o;
                ho3Var = (ho3) this.f16586p;
                yy4.m12769w(obj);
                str = str5;
                objM5002k = obj;
                cf3Var.m5313y1(str, (String) objM5002k);
                c0249gn = n58Var.f23300b;
                cf3Var2 = ho3Var.f13110c;
                if (cf3Var2.m5291c1("Accept-Language") == null) {
                    c0249gn.getClass();
                    String language2 = Locale.getDefault().getLanguage();
                    language2.getClass();
                    cf3Var2.m5282S0("Accept-Language", language2);
                }
                if (cf3Var2.m5291c1("TZ") == null) {
                    c0249gn.getClass();
                    cf3Var2.m5282S0("TZ", C0249gn.m4162e());
                }
                cf3Var2.m5313y1("X-App-Version", c0249gn.m4163a());
                cf3Var2.m5313y1("X-Platform", "android");
                cf3Var2.m5313y1("X-Device-Platform", "android");
                cf3Var2.m5313y1("X-Device-Name", C0249gn.m4160b());
                cf3Var2.m5313y1("X-OS-Version", C0249gn.m4161c());
                cf3Var2.m5313y1("User-Agent", "LaneMusic/1.5 (Android; Mobile)");
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp3(n58 n58Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f16583m = (byte) 2;
        this.f16589s = n58Var;
    }
}
