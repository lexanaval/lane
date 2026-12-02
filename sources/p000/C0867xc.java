package p000;

import android.webkit.WebView;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: xc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0867xc implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40080i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f40081j;

    public /* synthetic */ C0867xc(iz0 iz0Var, Object obj) {
        this.f40080i = (byte) 8;
        this.f40081j = obj;
    }

    /* JADX INFO: renamed from: a */
    private final Object m12079a(Object obj, Object obj2, Object obj3) {
        qz6 qz6Var;
        String strM5641b;
        String strM5641b2;
        az6 az6Var = (az6) this.f40081j;
        tz0 tz0Var = (tz0) obj;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        tz0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= k93Var.m6070f(tz0Var) ? 4 : 2;
        }
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarMo10593a = tz0Var.mo10593a(lb5Var);
            long j = bc1.f2451e;
            boolean zM719b = az6Var.m719b();
            wz6 wz6Var = az6Var.f1881c;
            qz0.m9034a(C0863x8.m11969p(ob5VarMo10593a, bc1.m1005c((zM719b || wz6Var.f39481d) ? 1.0f : 0.45f, j), ot7.f26218a), k93Var, 0);
            ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7962f(lb5Var, 1.0f), 16.0f, 16.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            boolean z = wz6Var.f39481d;
            qz6 qz6Var2 = wz6Var.f39480c;
            if (z) {
                k93Var.m6065c0(-1179041028);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 18.0f);
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new mu6((byte) 29);
                    k93Var.m6083l0(objM6051Q);
                }
                qz6Var = qz6Var2;
                la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var, 432, 56);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                k93Var.m6090p(false);
            } else {
                qz6Var = qz6Var2;
                k93Var.m6065c0(-1178743118);
                k93Var.m6090p(false);
            }
            if (wz6Var.f39481d) {
                strM5641b = jd4.m5641b(mc4.f21880s9, new Object[0]);
            } else {
                rz6 rz6VarM6124M = ka5.m6124M(qz6Var, wz6Var.f39479b);
                if (rz6VarM6124M != null) {
                    String str = rz6VarM6124M.f31352a;
                    int iOrdinal = qz6Var.ordinal();
                    if (iOrdinal == 0) {
                        strM5641b2 = jd4.m5641b(mc4.f21569Y5, new Object[0]);
                    } else if (iOrdinal == 1) {
                        strM5641b2 = jd4.m5641b(mc4.f21584Z5, new Object[0]);
                    } else {
                        if (iOrdinal != 2) {
                            fr2.m3615n();
                            return null;
                        }
                        strM5641b2 = jd4.m5641b(mc4.f21614b6, new Object[0]);
                    }
                    strM5641b = jd4.m5641b(mc4.f21734j6, strM5641b2, str);
                } else {
                    strM5641b = jd4.m5641b(mc4.f21765l6, new Object[0]);
                }
            }
            String str2 = strM5641b;
            pw8.m8565b(str2, null, bc1.f2448b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m12080e(Object obj, Object obj2, Object obj3) {
        m77 m77Var = (m77) this.f40081j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((tz0) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 14.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            if (m77Var.f20984m) {
                k93Var.m6065c0(-1215654149);
                lq3.m6935a(lq4.m6953n(), null, ob8.m7970n(lb5Var, 16.0f), bc1.f2451e, k93Var, 3504, 0);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1215454261);
                k93Var.m6090p(false);
            }
            pw8.m8565b(m77Var.f20973b, new if4(1.0f, false), bc1.f2451e, qu4.m8959o(13), null, null, cp4.m1996C(k93Var), 0L, null, null, qu4.m8959o(19), 2, false, 1, 0, null, null, k93Var, 24960, 25008, 239464);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    private final Object m12081h(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        ni7 ni7Var = (ni7) this.f40081j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((du7) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (ni7Var.f23886b) {
                k93Var.m6065c0(-428121847);
                la7.m6675a(ni0.m7533T(ob8.m7970n(lb5.f19503i, 20.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0L, 2.0f, 0L, 0, 0.0f, k93Var, 390, 58);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-427969048);
                k93Var.m6090p(false);
            }
            if (ni7Var.f23886b) {
                k93Var.m6065c0(-845087553);
                strM2880a = ec4.m2880a((dl8) ok8.f25758T.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(-845086179);
                strM2880a = ec4.m2880a((dl8) ok8.f25756S.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(false);
            pw8.m8565b(strM2880a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 0, 0, 262142);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: i */
    private final Object m12082i(Object obj, Object obj2, Object obj3) {
        xm7 xm7Var = (xm7) this.f40081j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((du7) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (xm7Var.f40617h) {
                k93Var.m6065c0(-1753011826);
                long j = bc1.f2448b;
                lb5 lb5Var = lb5.f19503i;
                la7.m6675a(ob8.m7970n(lb5Var, 18.0f), j, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-1752818665);
                k93Var.m6090p(false);
            }
            pw8.m8565b(ec4.m2880a((dl8) ok8.f25756S.getValue(), new Object[0], k93Var), null, 0L, qu4.m8959o(16), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597440, 0, 261934);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: j */
    private final Object m12083j(Object obj, Object obj2, Object obj3) {
        s58 s58Var = (s58) this.f40081j;
        int iIntValue = ((Integer) obj).intValue();
        String str = (String) obj2;
        jj5 jj5Var = (jj5) obj3;
        str.getClass();
        jj5Var.getClass();
        int iOrdinal = (((jj5Var instanceof wb1) || ((a74) s58Var.f31636k).mo24e().mo3931k(iIntValue)) ? st7.f32856j : st7.f32855i).ordinal();
        if (iOrdinal == 0) {
            s58Var.f31637l = ((String) s58Var.f31637l) + '/' + tc5.m10166i('}', "{", str);
        } else {
            if (iOrdinal != 1) {
                fr2.m3615n();
                return null;
            }
            s58Var.m9623m(str, "{" + str + '}');
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: k */
    private final Object m12084k(Object obj, Object obj2, Object obj3) {
        ((s38) this.f40081j).m9576c();
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0539  */
    /* JADX WARN: Code duplicated, block: B:193:0x0596  */
    /* JADX WARN: Code duplicated, block: B:224:0x0693  */
    /* JADX WARN: Code duplicated, block: B:315:0x0977  */
    /* JADX WARN: Code duplicated, block: B:319:0x0987 A[Catch: all -> 0x098c, TRY_LEAVE, TryCatch #1 {all -> 0x098c, blocks: (B:317:0x097d, B:319:0x0987), top: B:461:0x097d }] */
    /* JADX WARN: Code duplicated, block: B:321:0x098a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0998  */
    /* JADX WARN: Code duplicated, block: B:336:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:355:0x09f9  */
    /* JADX WARN: Code duplicated, block: B:361:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:364:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:366:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:369:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:371:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:381:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:405:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:407:0x0acb  */
    /* JADX WARN: Code duplicated, block: B:415:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:416:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:418:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:420:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:422:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:423:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:425:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:426:0x0b02  */
    /* JADX WARN: Code duplicated, block: B:429:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:432:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:435:0x0b38  */
    /* JADX WARN: Code duplicated, block: B:437:0x0b42  */
    /* JADX WARN: Code duplicated, block: B:439:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:440:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:442:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:444:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:449:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:461:0x097d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        Object oq7Var;
        boolean z;
        Object obj4;
        u54 u54Var;
        String strM12567A;
        String str;
        String strM12567A2;
        String upperCase;
        String str2;
        String strM12567A3;
        String str3;
        Object obj5;
        y54 y54Var;
        Integer numM1590f;
        int iIntValue;
        int iIntValue2;
        b54 b54Var;
        y54 y54Var2;
        String strMo7799a;
        String strM12583m;
        String strM12567A4;
        String str4;
        cw3 cw3Var;
        boolean z2;
        y54 y54Var3;
        boolean zM12812k;
        vd9 vd9VarM12793G;
        Object oq7Var2;
        b54 b54VarM2765e;
        String strM2880a;
        Integer num;
        Integer numValueOf;
        pg2 pg2Var;
        boolean z3;
        boolean z4;
        String strM2880a2;
        String strM2880a3;
        k93 k93Var;
        byte b = this.f40080i;
        int i = 3;
        C0769up c0769up = ti1.f33974a;
        cw3 cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        cw3Var2 = null;
        lb5 lb5Var = lb5.f19503i;
        boolean z5 = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj6 = this.f40081j;
        switch (b) {
            case 0:
                j39 j39Var = (j39) obj6;
                k93 k93Var2 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var2.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) tk8.f34237H0.getValue(), new Object[]{j39Var.f15653c}, k93Var2), null, bc1.f2451e, k93Var2, 3072, 4);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 1:
                C0913yl c0913yl = (C0913yl) obj6;
                String str5 = (String) obj;
                String str6 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str5.getClass();
                str6.getClass();
                boolean z6 = c0913yl.f42008g;
                WebView webView = c0913yl.f42002a;
                jv3 jv3Var = c0913yl.f42003b;
                if (!z6 && zBooleanValue && str5.length() <= 1100000 && z14.m12792F(jv3Var, str6)) {
                    String str7 = c0913yl.f42011j;
                    if (str7 == null) {
                        str7 = "";
                    }
                    if (z14.m12792F(jv3Var, str7)) {
                        if (webView.getUrl() == null) {
                            if (str5.length() <= 1100000) {
                                try {
                                    b54VarM2765e = e44.f7100d.m2765e(str5);
                                    if (b54VarM2765e instanceof u54) {
                                        oq7Var = (u54) b54VarM2765e;
                                    } else {
                                        oq7Var = null;
                                    }
                                } catch (Throwable th) {
                                    oq7Var = new oq7(th);
                                }
                                z = oq7Var instanceof oq7;
                                obj4 = oq7Var;
                                if (z) {
                                    obj4 = null;
                                }
                                u54Var = (u54) obj4;
                                if (u54Var != null && (strM12567A = yb4.m12567A(u54Var, "transport")) != null) {
                                    if (!strM12567A.equals("fetch") || strM12567A.equals("xhr")) {
                                        str = strM12567A;
                                    } else {
                                        str = null;
                                    }
                                    if (str != null && (strM12567A2 = yb4.m12567A(u54Var, "method")) != null) {
                                        upperCase = strM12567A2.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                        if (upperCase.length() > 0 || upperCase.length() > 32) {
                                            str2 = null;
                                        } else {
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < upperCase.length()) {
                                                    char cCharAt = upperCase.charAt(i2);
                                                    if (('A' > cCharAt || cCharAt >= '[') && cCharAt != '-') {
                                                        str2 = null;
                                                    } else {
                                                        i2++;
                                                    }
                                                } else {
                                                    str2 = upperCase;
                                                }
                                            }
                                        }
                                        if (str2 != null && (strM12567A3 = yb4.m12567A(u54Var, "url")) != null) {
                                            if (z14.m12792F(jv3Var, strM12567A3)) {
                                                str3 = strM12567A3;
                                            } else {
                                                str3 = null;
                                            }
                                            if (str3 != null) {
                                                obj5 = u54Var.get("status");
                                                if (obj5 instanceof y54) {
                                                    y54Var = (y54) obj5;
                                                } else {
                                                    y54Var = null;
                                                }
                                                if (y54Var != null) {
                                                    if (y54Var.mo7800c()) {
                                                        y54Var = null;
                                                    }
                                                    if (y54Var != null && (numM1590f = c54.m1590f(y54Var)) != null) {
                                                        iIntValue = numM1590f.intValue();
                                                        if (iIntValue >= 0 || iIntValue >= 600) {
                                                            numM1590f = null;
                                                        }
                                                        if (numM1590f != null) {
                                                            iIntValue2 = numM1590f.intValue();
                                                            if (z14.m12792F(jv3Var, str3) || (vd9VarM12793G = z14.m12793G(str3)) == null) {
                                                                b54Var = (b54) u54Var.get("responseBody");
                                                                if (b54Var != null || b54Var.equals(r54.INSTANCE) || ((b54Var instanceof y54) && ((y54) b54Var).mo7800c())) {
                                                                    if (b54Var instanceof y54) {
                                                                        y54Var2 = (y54) b54Var;
                                                                    } else {
                                                                        y54Var2 = null;
                                                                    }
                                                                    if (y54Var2 == null) {
                                                                        strMo7799a = null;
                                                                    } else {
                                                                        if (!y54Var2.mo7800c()) {
                                                                            y54Var2 = null;
                                                                        }
                                                                        if (y54Var2 != null) {
                                                                            strMo7799a = y54Var2.mo7799a();
                                                                        } else {
                                                                            strMo7799a = null;
                                                                        }
                                                                    }
                                                                    if (strMo7799a != null) {
                                                                        strM12583m = yb4.m12583m(262144, strMo7799a);
                                                                    } else {
                                                                        strM12583m = null;
                                                                    }
                                                                    strM12567A4 = yb4.m12567A(u54Var, "error");
                                                                    if (strM12567A4 == null && r00.m9108q0(new String[]{"network", "aborted", "unavailable"}).contains(strM12567A4)) {
                                                                        str4 = strM12567A4;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    Map mapM12592v = yb4.m12592v(u54Var, "requestHeaders");
                                                                    Map mapM12592v2 = yb4.m12592v(u54Var, "responseHeaders");
                                                                    if (z14.m12812k(strMo7799a, strM12583m)) {
                                                                        Object obj7 = u54Var.get("responseBodyTruncated");
                                                                        y54Var3 = obj7 instanceof y54 ? (y54) obj7 : null;
                                                                        if (y54Var3 != null) {
                                                                            zM12812k = z14.m12812k(c54.m1589e(y54Var3), Boolean.TRUE);
                                                                        } else {
                                                                            zM12812k = false;
                                                                        }
                                                                        if (zM12812k) {
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                    cw3Var = new cw3(str, str2, str3, iIntValue2, mapM12592v, mapM12592v2, strM12583m, z2, str4);
                                                                    cw3Var2 = cw3Var;
                                                                }
                                                            } else {
                                                                String lowerCase = vd9VarM12793G.f36919i.toLowerCase(Locale.ROOT);
                                                                lowerCase.getClass();
                                                                try {
                                                                    oq7Var2 = kb1.m6161c(vd9VarM12793G.m11001a());
                                                                } catch (Throwable th2) {
                                                                    oq7Var2 = new oq7(th2);
                                                                }
                                                                String strM11001a = vd9VarM12793G.m11001a();
                                                                boolean z7 = oq7Var2 instanceof oq7;
                                                                Object obj8 = oq7Var2;
                                                                if (z7) {
                                                                    obj8 = strM11001a;
                                                                }
                                                                String lowerCase2 = ((String) obj8).toLowerCase(Locale.ROOT);
                                                                lowerCase2.getClass();
                                                                if (!lowerCase.equals("accounts.spotify.com") && !ul8.m10761Y(lowerCase, "passport.yandex.", false)) {
                                                                    List listM7664z0 = nl8.m7664z0(lowerCase2, new char[]{'/'});
                                                                    if (!listM7664z0.isEmpty()) {
                                                                        Iterator it = listM7664z0.iterator();
                                                                        while (true) {
                                                                            if (it.hasNext()) {
                                                                                if (r00.m9108q0(new String[]{"oauth", "oauth2", "token"}).contains((String) it.next())) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    b54Var = (b54) u54Var.get("responseBody");
                                                                    if (b54Var != null) {
                                                                    }
                                                                    if (b54Var instanceof y54) {
                                                                        y54Var2 = (y54) b54Var;
                                                                    } else {
                                                                        y54Var2 = null;
                                                                    }
                                                                    if (y54Var2 == null) {
                                                                        strMo7799a = null;
                                                                    } else {
                                                                        if (!y54Var2.mo7800c()) {
                                                                            y54Var2 = null;
                                                                        }
                                                                        if (y54Var2 != null) {
                                                                            strMo7799a = y54Var2.mo7799a();
                                                                        } else {
                                                                            strMo7799a = null;
                                                                        }
                                                                    }
                                                                    if (strMo7799a != null) {
                                                                        strM12583m = yb4.m12583m(262144, strMo7799a);
                                                                    } else {
                                                                        strM12583m = null;
                                                                    }
                                                                    strM12567A4 = yb4.m12567A(u54Var, "error");
                                                                    if (strM12567A4 == null) {
                                                                        str4 = null;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    Map mapM12592v3 = yb4.m12592v(u54Var, "requestHeaders");
                                                                    Map mapM12592v4 = yb4.m12592v(u54Var, "responseHeaders");
                                                                    if (z14.m12812k(strMo7799a, strM12583m)) {
                                                                        Object obj9 = u54Var.get("responseBodyTruncated");
                                                                        if (obj9 instanceof y54) {
                                                                        }
                                                                        if (y54Var3 != null) {
                                                                            zM12812k = z14.m12812k(c54.m1589e(y54Var3), Boolean.TRUE);
                                                                        } else {
                                                                            zM12812k = false;
                                                                        }
                                                                        if (zM12812k) {
                                                                            z2 = false;
                                                                        } else {
                                                                            z2 = true;
                                                                        }
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                    cw3Var = new cw3(str, str2, str3, iIntValue2, mapM12592v3, mapM12592v4, strM12583m, z2, str4);
                                                                    cw3Var2 = cw3Var;
                                                                }
                                                                xn2 xn2Var = xn2.f40641i;
                                                                cw3Var = new cw3(str, str2, str3, iIntValue2, xn2Var, xn2Var, null, false, null);
                                                                cw3Var2 = cw3Var;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (cw3Var2 != null) {
                                c0913yl.f42005d.mo37c(cw3Var2);
                            }
                        } else {
                            String url = webView.getUrl();
                            if (z14.m12792F(jv3Var, url != null ? url : "")) {
                                if (str5.length() <= 1100000) {
                                    b54VarM2765e = e44.f7100d.m2765e(str5);
                                    if (b54VarM2765e instanceof u54) {
                                        oq7Var = (u54) b54VarM2765e;
                                    } else {
                                        oq7Var = null;
                                    }
                                    z = oq7Var instanceof oq7;
                                    obj4 = oq7Var;
                                    if (z) {
                                        obj4 = null;
                                    }
                                    u54Var = (u54) obj4;
                                    if (u54Var != null) {
                                        if (strM12567A.equals("fetch")) {
                                            str = strM12567A;
                                        } else {
                                            str = strM12567A;
                                        }
                                        if (str != null) {
                                            upperCase = strM12567A2.toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                            if (upperCase.length() > 0) {
                                                str2 = null;
                                            } else {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                                if (z14.m12792F(jv3Var, strM12567A3)) {
                                                    str3 = strM12567A3;
                                                } else {
                                                    str3 = null;
                                                }
                                                if (str3 != null) {
                                                    obj5 = u54Var.get("status");
                                                    if (obj5 instanceof y54) {
                                                        y54Var = (y54) obj5;
                                                    } else {
                                                        y54Var = null;
                                                    }
                                                    if (y54Var != null) {
                                                        if (y54Var.mo7800c()) {
                                                            y54Var = null;
                                                        }
                                                        if (y54Var != null) {
                                                            iIntValue = numM1590f.intValue();
                                                            if (iIntValue >= 0) {
                                                                numM1590f = null;
                                                            } else {
                                                                numM1590f = null;
                                                            }
                                                            if (numM1590f != null) {
                                                                iIntValue2 = numM1590f.intValue();
                                                                if (z14.m12792F(jv3Var, str3)) {
                                                                    b54Var = (b54) u54Var.get("responseBody");
                                                                    if (b54Var != null) {
                                                                    }
                                                                    if (b54Var instanceof y54) {
                                                                        y54Var2 = (y54) b54Var;
                                                                    } else {
                                                                        y54Var2 = null;
                                                                    }
                                                                    if (y54Var2 == null) {
                                                                        strMo7799a = null;
                                                                    } else {
                                                                        if (!y54Var2.mo7800c()) {
                                                                            y54Var2 = null;
                                                                        }
                                                                        if (y54Var2 != null) {
                                                                            strMo7799a = y54Var2.mo7799a();
                                                                        } else {
                                                                            strMo7799a = null;
                                                                        }
                                                                    }
                                                                    if (strMo7799a != null) {
                                                                        strM12583m = yb4.m12583m(262144, strMo7799a);
                                                                    } else {
                                                                        strM12583m = null;
                                                                    }
                                                                    strM12567A4 = yb4.m12567A(u54Var, "error");
                                                                    if (strM12567A4 == null) {
                                                                        str4 = null;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    Map mapM12592v5 = yb4.m12592v(u54Var, "requestHeaders");
                                                                    Map mapM12592v6 = yb4.m12592v(u54Var, "responseHeaders");
                                                                    if (z14.m12812k(strMo7799a, strM12583m)) {
                                                                        Object obj10 = u54Var.get("responseBodyTruncated");
                                                                        if (obj10 instanceof y54) {
                                                                        }
                                                                        if (y54Var3 != null) {
                                                                            zM12812k = z14.m12812k(c54.m1589e(y54Var3), Boolean.TRUE);
                                                                        } else {
                                                                            zM12812k = false;
                                                                        }
                                                                        if (zM12812k) {
                                                                            z2 = false;
                                                                        } else {
                                                                            z2 = true;
                                                                        }
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                    cw3Var = new cw3(str, str2, str3, iIntValue2, mapM12592v5, mapM12592v6, strM12583m, z2, str4);
                                                                    cw3Var2 = cw3Var;
                                                                } else {
                                                                    b54Var = (b54) u54Var.get("responseBody");
                                                                    if (b54Var != null) {
                                                                    }
                                                                    if (b54Var instanceof y54) {
                                                                        y54Var2 = (y54) b54Var;
                                                                    } else {
                                                                        y54Var2 = null;
                                                                    }
                                                                    if (y54Var2 == null) {
                                                                        strMo7799a = null;
                                                                    } else {
                                                                        if (!y54Var2.mo7800c()) {
                                                                            y54Var2 = null;
                                                                        }
                                                                        if (y54Var2 != null) {
                                                                            strMo7799a = y54Var2.mo7799a();
                                                                        } else {
                                                                            strMo7799a = null;
                                                                        }
                                                                    }
                                                                    if (strMo7799a != null) {
                                                                        strM12583m = yb4.m12583m(262144, strMo7799a);
                                                                    } else {
                                                                        strM12583m = null;
                                                                    }
                                                                    strM12567A4 = yb4.m12567A(u54Var, "error");
                                                                    if (strM12567A4 == null) {
                                                                        str4 = null;
                                                                    } else {
                                                                        str4 = null;
                                                                    }
                                                                    Map mapM12592v7 = yb4.m12592v(u54Var, "requestHeaders");
                                                                    Map mapM12592v8 = yb4.m12592v(u54Var, "responseHeaders");
                                                                    if (z14.m12812k(strMo7799a, strM12583m)) {
                                                                        Object obj11 = u54Var.get("responseBodyTruncated");
                                                                        if (obj11 instanceof y54) {
                                                                        }
                                                                        if (y54Var3 != null) {
                                                                            zM12812k = z14.m12812k(c54.m1589e(y54Var3), Boolean.TRUE);
                                                                        } else {
                                                                            zM12812k = false;
                                                                        }
                                                                        if (zM12812k) {
                                                                            z2 = false;
                                                                        } else {
                                                                            z2 = true;
                                                                        }
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                    cw3Var = new cw3(str, str2, str3, iIntValue2, mapM12592v7, mapM12592v8, strM12583m, z2, str4);
                                                                    cw3Var2 = cw3Var;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (cw3Var2 != null) {
                                    c0913yl.f42005d.mo37c(cw3Var2);
                                }
                            }
                        }
                    }
                    break;
                }
                return dc9Var;
            case 2:
                n60 n60Var = (n60) obj6;
                k93 k93Var3 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (!k93Var3.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    k93Var3.m6056W();
                } else if (n60Var.f23315h) {
                    k93Var3.m6065c0(43558047);
                    la7.m6675a(ob8.m7970n(lb5Var, 22.0f), jo7.m5801h(4279374354L), 2.0f, 0L, 0, 0.0f, k93Var3, 438, 56);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(43827530);
                    if (z14.m12812k(n60Var.f23314g, Boolean.TRUE)) {
                        k93Var3.m6065c0(832699419);
                        strM2880a = ec4.m2880a((dl8) xj8.f40488u0.getValue(), new Object[0], k93Var3);
                    } else {
                        k93Var3.m6065c0(832700888);
                        strM2880a = ec4.m2880a((dl8) xj8.f40480q0.getValue(), new Object[0], k93Var3);
                    }
                    k93Var3.m6090p(false);
                    pw8.m8565b(strM2880a, null, 0L, qu4.m8959o(16), null, p13.f26602n, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var3, 1597440, 24576, 245550);
                    k93Var3.m6090p(false);
                }
                return dc9Var;
            case 3:
                fb4 fb4Var = (fb4) obj6;
                k93 k93Var4 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var4.m6053T(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    pw8.m8565b(fb4Var.f9150a, ni0.m7531R(lb5Var, 18.0f, 0.0f, 2), bc1.f2451e, qu4.m8959o(15), null, null, cp4.m1996C(k93Var4), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var4, 25008, 24960, 241512);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                rr0 rr0Var = (rr0) obj6;
                k93 k93Var5 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var5.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    xr0.m12306b(rr0Var, k93Var5, 0);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                as0 as0Var = (as0) obj6;
                k93 k93Var6 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var6.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    pw8.m8565b(ec4.m2880a(nl8.m7654p0(nl8.m7661w0(nl8.m7639L0(as0Var.f1582a).toString(), "@")) ? (dl8) kj8.f18043T0.getValue() : (dl8) gk8.f11372R0.getValue(), new Object[0], k93Var6), ni0.m7531R(lb5Var, 0.0f, 16.0f, 1), xr0.f40799b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 25008, 0, 261992);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                u15 u15Var = (u15) obj;
                o15 o15Var = (o15) obj2;
                float f = ((gb2) ((uw8) obj6).f36234f.getValue()).f10801i;
                int iMo849H0 = u15Var.mo849H0(f);
                l36 l36VarMo30s = o15Var.mo30s(ol1.m8075e(((nl1) obj3).f24018a, ol1.m8071a(0, Integer.MAX_VALUE, iMo849H0, gb2.m3991c(f, 0.0f) ? Integer.MAX_VALUE : iMo849H0)));
                return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 4));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0645rc(obj3, (f11) obj6, (f28) obj, (byte) 8);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                f95.m3338f(null, obj6, (qo1) obj3);
                return dc9Var;
            case 9:
                ((oy4) obj6).mo37c((Throwable) obj);
                return dc9Var;
            case 10:
                lo1 lo1Var = (lo1) obj6;
                int iIntValue8 = ((Integer) obj).intValue();
                int iIntValue9 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue2) {
                    iIntValue8 = lo1Var.f20123C.mo10782c(iIntValue8);
                    iIntValue9 = lo1Var.f20123C.mo10782c(iIntValue9);
                }
                if (lo1Var.f20122B) {
                    long j = lo1Var.f20128z.f3362b;
                    int i3 = dx8.f6869c;
                    if (iIntValue8 == ((int) (j >> 32)) && iIntValue9 == ((int) (j & 4294967295L))) {
                        z5 = false;
                    } else {
                        int iMin = Math.min(iIntValue8, iIntValue9);
                        ee3 ee3Var = ee3.f7584i;
                        if (iMin < 0 || Math.max(iIntValue8, iIntValue9) > lo1Var.f20128z.f3361a.f32825j.length()) {
                            yu8 yu8Var = lo1Var.f20124D;
                            yu8Var.m12741u(false);
                            yu8Var.m12738r(ee3Var);
                            z5 = false;
                        } else {
                            if (zBooleanValue2 || iIntValue8 == iIntValue9) {
                                yu8 yu8Var2 = lo1Var.f20124D;
                                yu8Var2.m12741u(false);
                                yu8Var2.m12738r(ee3Var);
                            } else {
                                lo1Var.f20124D.m12725e(true);
                            }
                            lo1Var.f20121A.f32468v.mo37c(new bw8(lo1Var.f20128z.f3361a, qr4.m8900c(iIntValue8, iIntValue9), (dx8) null));
                        }
                    }
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 11:
                v52 v52Var = (v52) obj6;
                k93 k93Var7 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (!k93Var7.m6053T(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    k93Var7.m6056W();
                } else if (v52Var.f36611g) {
                    k93Var7.m6065c0(491306875);
                    la7.m6675a(ob8.m7970n(lb5Var, 18.0f), s52.f31601b, 2.0f, 0L, 0, 0.0f, k93Var7, 438, 56);
                    k93Var7.m6090p(false);
                } else {
                    k93Var7.m6065c0(-1949193090);
                    pw8.m8565b(ec4.m2880a((dl8) xj8.f40410C.getValue(), new Object[0], k93Var7), null, bc1.m1005c(v52Var.m10955c() ? 0.5f : 1.0f, s52.f31601b), qu4.m8959o(14), null, null, cp4.m1997D(k93Var7), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var7, 24576, 48, 259946);
                    k93Var7.m6090p(false);
                }
                return dc9Var;
            case 12:
                xg1 xg1Var = (xg1) obj6;
                qg2 qg2Var = (qg2) obj;
                uk5 uk5Var = (uk5) obj2;
                Long l = (Long) obj3;
                qg2Var.getClass();
                int i4 = 6;
                if (uk5Var == null) {
                    num = null;
                } else if (uk5Var.equals(qk5.f28926i)) {
                    num = 14;
                } else if (uk5Var.equals(sk5.f32500i)) {
                    num = 15;
                } else if (uk5Var instanceof pk5) {
                    num = 6;
                } else if (uk5Var instanceof rk5) {
                    num = 20;
                } else {
                    if (!(uk5Var instanceof tk5)) {
                        fr2.m3615n();
                        return null;
                    }
                    num = 17;
                }
                pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
                if (pk5Var != null) {
                    int i5 = pk5Var.f27406i;
                    numValueOf = Integer.valueOf(i5);
                    if (100 > i5 || i5 >= 600) {
                        numValueOf = null;
                    }
                } else {
                    numValueOf = null;
                }
                pg2 pg2Var2 = new pg2(qg2Var, num, numValueOf);
                mg8 mg8Var = (mg8) xg1Var.f40268o;
                while (true) {
                    Object value = mg8Var.getValue();
                    og2 og2Var = (og2) value;
                    int iOrdinal = qg2Var.ordinal();
                    if (iOrdinal == 1 || iOrdinal == i || iOrdinal == i4 || iOrdinal == 13 || iOrdinal == 17) {
                        pg2Var = null;
                    } else if (iOrdinal != 39 && iOrdinal != 49) {
                        switch (iOrdinal) {
                            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                            case 9:
                                pg2Var = null;
                                break;
                            case 10:
                                pg2Var = og2Var.f25340b;
                                if (pg2Var == null) {
                                    pg2Var = pg2Var2;
                                }
                                break;
                            default:
                                switch (iOrdinal) {
                                    case 19:
                                    case 20:
                                    case 21:
                                        pg2Var = pg2Var2;
                                        break;
                                    default:
                                        pg2Var = uk5Var != null ? pg2Var2 : og2Var.f25340b;
                                        break;
                                }
                                break;
                        }
                    } else {
                        pg2Var = pg2Var2;
                    }
                    switch (qg2Var.ordinal()) {
                        case 42:
                            if (uk5Var == null) {
                                z3 = true;
                                break;
                            }
                        case 43:
                        case 44:
                        case 45:
                            z3 = false;
                            break;
                        default:
                            z3 = og2Var.f25341c;
                            break;
                    }
                    int iOrdinal2 = qg2Var.ordinal();
                    if (iOrdinal2 != 40) {
                        if (iOrdinal2 != 41) {
                            z4 = og2Var.f25342d;
                        } else {
                            z4 = false;
                        }
                    } else if (uk5Var == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (mg8Var.m7179k(value, new og2(pg2Var2, pg2Var, z3, z4))) {
                        xg1Var.m12137q(pg2Var2, l);
                        return dc9Var;
                    }
                    i = 3;
                    i4 = 6;
                }
                break;
            case 13:
                sh2 sh2Var = (sh2) obj6;
                k93 k93Var8 = (k93) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var8.m6053T(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    sk2.m9878d(sh2Var.f32274d, 48, k93Var8, ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 56.0f, 0.0f, 0.0f, 13));
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case 14:
                jj2 jj2Var = (jj2) obj6;
                k93 k93Var9 = (k93) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var9.m6053T(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    lk2.m6865c(ec4.m2880a((dl8) xj8.f40455e.getValue(), new Object[0], k93Var9), null, false, k93Var9, 0, 6);
                    lk2.m6863a(48, 0, k93Var9, ni0.m7533T(lb5.f19503i, 0.0f, 0.0f, 0.0f, 8.0f, 7), ec4.m2880a((dl8) tj8.f34080C0.getValue(), new Object[]{String.valueOf(jj2Var.f16294c)}, k93Var9));
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 15:
                za3 za3Var = (za3) obj6;
                tz0 tz0Var = (tz0) obj;
                k93 k93Var10 = (k93) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                tz0Var.getClass();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= k93Var10.m6070f(tz0Var) ? 4 : 2;
                }
                if (k93Var10.m6053T(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    qz0.m9034a(C0863x8.m11969p(tz0Var.mo10593a(lb5Var), bc1.f2451e, ot7.f26218a), k93Var10, 0);
                    if (za3Var.f43067a.f35333a == ab3.f455i) {
                        k93Var10.m6065c0(-2004525114);
                        strM2880a2 = ec4.m2880a((dl8) ok8.f25810v0.getValue(), new Object[0], k93Var10);
                    } else {
                        k93Var10.m6065c0(-2004523675);
                        strM2880a2 = ec4.m2880a((dl8) ok8.f25725C0.getValue(), new Object[0], k93Var10);
                    }
                    k93Var10.m6090p(false);
                    pw8.m8565b(strM2880a2, null, bc1.f2448b, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var10), 0L, null, new ir8(3), qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var10, 1597824, 48, 258858);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
            case 16:
                jv3 jv3Var2 = (jv3) obj6;
                k93 k93Var11 = (k93) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (k93Var11.m6053T(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    pw8.m8565b(ec4.m2880a((dl8) tk8.f34259S0.getValue(), new Object[0], k93Var11), null, jv3Var2.f16820j, 0L, null, null, cp4.m1997D(k93Var11), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var11, 0, 0, 262010);
                } else {
                    k93Var11.m6056W();
                }
                return dc9Var;
            case 17:
                xf5 xf5Var = (xf5) obj6;
                xf5.f40240q.set(xf5Var, null);
                xf5Var.mo11013g(null);
                return dc9Var;
            case 18:
                fo5 fo5Var = (fo5) obj6;
                k93 k93Var12 = (k93) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var12.m6053T(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    if (fo5Var.f9709a == kn5.All) {
                        k93Var12.m6065c0(488797252);
                        strM2880a3 = ec4.m2880a((dl8) gk8.f11358K0.getValue(), new Object[0], k93Var12);
                    } else {
                        k93Var12.m6065c0(488799091);
                        strM2880a3 = ec4.m2880a((dl8) tk8.f34298p0.getValue(), new Object[0], k93Var12);
                    }
                    k93Var12.m6090p(false);
                    pw8.m8565b(strM2880a3, ni0.m7533T(lb5.f19503i, 0.0f, 8.0f, 0.0f, 0.0f, 13), zn5.f43641b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var12), 0L, null, null, qu4.m8959o(23), 0, false, 0, 0, null, null, k93Var12, 25008, 48, 259944);
                } else {
                    k93Var12.m6056W();
                }
                return dc9Var;
            case 19:
                m83 m83Var = (m83) obj6;
                k93 k93Var13 = (k93) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                if (k93Var13.m6053T(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    m83Var.mo5o(k93Var13, 0);
                } else {
                    k93Var13.m6056W();
                }
                return dc9Var;
            case 20:
                List list = ((fm6) obj6).f9604d;
                k93 k93Var14 = (k93) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var14.m6053T(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    sd5.m9736i(list, ni0.m7533T(lb5Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13), k93Var14, 48);
                    pw8.m8565b(tb1.m10138f(list.size()), ni0.m7533T(lb5Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13), tb1.f33635b, qu4.m8959o(16), null, null, cp4.m1997D(k93Var14), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var14, 24624, 0, 261992);
                } else {
                    k93Var14.m6056W();
                }
                return dc9Var;
            case 21:
                return m12079a(obj, obj2, obj3);
            case 22:
                n57 n57Var = (n57) obj6;
                k93 k93Var15 = (k93) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var15.m6053T(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    boolean zM6074h = k93Var15.m6074h(n57Var);
                    Object objM6051Q = k93Var15.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        uh6 uh6Var = new uh6(0, n57Var, n57.class, "loadMoreBadges", "loadMoreBadges()V", 0, (byte) 27);
                        k93Var15.m6083l0(uh6Var);
                        objM6051Q = uh6Var;
                    }
                    qp4.m8843b((w73) ((x83) objM6051Q), ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13), false, null, null, zl5.f43551l, k93Var15, 196656, 28);
                } else {
                    k93Var15.m6056W();
                }
                return dc9Var;
            case 23:
                y77 y77Var = (y77) obj6;
                k93 k93Var16 = (k93) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (k93Var16.m6053T(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    if (y77Var.f41468j) {
                        k93Var16.m6065c0(-1697933940);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 18.0f);
                        Object objM6051Q2 = k93Var16.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = new h67((byte) 18);
                            k93Var16.m6083l0(objM6051Q2);
                        }
                        la7.m6675a(e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q2), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var16, 432, 56);
                        k93Var = k93Var16;
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 10.0f));
                        k93Var.m6090p(false);
                    } else {
                        k93Var = k93Var16;
                        k93Var.m6065c0(-1697653328);
                        k93Var.m6090p(false);
                    }
                    pw8.m8565b(ec4.m2880a((dl8) ok8.f25756S.getValue(), new Object[0], k93Var), null, 0L, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597440, 0, 261934);
                } else {
                    k93Var16.m6056W();
                }
                return dc9Var;
            case 24:
                return m12080e(obj, obj2, obj3);
            case 25:
                return m12081h(obj, obj2, obj3);
            case 26:
                return m12082i(obj, obj2, obj3);
            case 27:
                return m12083j(obj, obj2, obj3);
            case 28:
                return m12084k(obj, obj2, obj3);
            default:
                eb2 eb2Var = (eb2) obj6;
                k93 k93Var17 = (k93) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var17.m6053T(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    lq3.m6935a(e72.m2820n(), ec4.m2880a((dl8) ok8.f25797p.getValue(), new Object[]{eb2Var.f7411a.f16353c}, k93Var17), ob8.m7970n(lb5Var, 22.0f), th8.f33966b, k93Var17, 3456, 0);
                } else {
                    k93Var17.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0867xc(xf5 xf5Var, wf5 wf5Var) {
        this.f40080i = (byte) 17;
        this.f40081j = xf5Var;
    }

    public /* synthetic */ C0867xc(Object obj, byte b) {
        this.f40080i = b;
        this.f40081j = obj;
    }
}
