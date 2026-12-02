package p000;

import android.view.View;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m98 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f21078m;

    /* JADX INFO: renamed from: n */
    public boolean f21079n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f21080o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f21081p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m98(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f21078m = b;
        this.f21080o = obj;
        this.f21081p = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f21078m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 1:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((m98) mo6u((nn1) obj2, (C0322in) obj)).mo7w(dc9Var);
                return ap1Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 9:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 11:
                ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 12:
                return ((m98) mo6u((nn1) obj2, (j39) obj)).mo7w(dc9Var);
            case 13:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                return ((m98) mo6u((nn1) obj2, (az5) obj)).mo7w(dc9Var);
            case 15:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                return ((m98) mo6u((nn1) obj2, obj)).mo7w(dc9Var);
            default:
                return ((m98) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f21078m;
        Object obj2 = this.f21081p;
        switch (b) {
            case 0:
                return new m98((f98) this.f21080o, (g98) obj2, nn1Var, (byte) 0);
            case 1:
                return new m98((dc8) this.f21080o, (C0314ie) obj2, nn1Var, (byte) 1);
            case 2:
                return new m98((C0917yp) this.f21080o, (k99) obj2, nn1Var, (byte) 2);
            case 3:
                return new m98((ep3) this.f21080o, (am8) obj2, nn1Var, (byte) 3);
            case 4:
                return new m98((hm8) this.f21080o, (ee5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new m98((Long) this.f21080o, (ef5) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                m98 m98Var = new m98((ot8) obj2, nn1Var, (byte) 6);
                m98Var.f21080o = obj;
                return m98Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                m98 m98Var2 = new m98((mu8) obj2, nn1Var, (byte) 7);
                m98Var2.f21080o = obj;
                return m98Var2;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new m98((d39) this.f21080o, (c29) obj2, nn1Var, (byte) 8);
            case 9:
                return new m98((C0585pr) this.f21080o, (ef5) obj2, nn1Var, (byte) 9);
            case 10:
                return new m98((id0) this.f21080o, (g39) obj2, nn1Var, (byte) 10);
            case 11:
                return new m98((l57) this.f21080o, (g39) obj2, nn1Var, (byte) 11);
            case 12:
                m98 m98Var3 = new m98((b69) obj2, nn1Var, (byte) 12);
                m98Var3.f21080o = obj;
                return m98Var3;
            case 13:
                return new m98((m98) this.f21080o, (j39) obj2, nn1Var, (byte) 13);
            case 14:
                m98 m98Var4 = new m98((c99) obj2, nn1Var, (byte) 14);
                m98Var4.f21080o = obj;
                return m98Var4;
            case 15:
                return new m98((c99) this.f21080o, (zh3) obj2, nn1Var, (byte) 15);
            case 16:
                m98 m98Var5 = new m98((fx2) obj2, nn1Var, (byte) 16);
                m98Var5.f21080o = obj;
                return m98Var5;
            default:
                return new m98((oj7) this.f21080o, (View) obj2, nn1Var, (byte) 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [dc8] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Boolean, java.lang.Object] */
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
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM8474b;
        Object objM1643d;
        switch (this.f21078m) {
            case 0:
                ap1 ap1Var = ap1.f1423i;
                boolean z = this.f21079n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = ((f98) this.f21080o).f9052c;
                jy6 jy6Var = new jy6((g98) this.f21081p, (byte) 12);
                this.f21079n = true;
                mg8Var.mo418a(jy6Var, this);
                return ap1Var;
            case 1:
                dc8 dc8Var = (dc8) this.f21080o;
                ap1 ap1Var2 = ap1.f1423i;
                boolean z2 = this.f21079n;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        dc8Var.f5864n.setValue(Boolean.TRUE);
                        tf5 tf5Var = dc8Var.f5869s;
                        cc8 cc8Var = dc8Var.f5868r;
                        nf5 nf5Var = nf5.f23754j;
                        C0314ie c0314ie = (C0314ie) this.f21081p;
                        this.f21079n = true;
                        tf5Var.getClass();
                        if (iz1.m5370t(new sf5(nf5Var, tf5Var, c0314ie, cc8Var, null), this) == ap1Var2) {
                            return ap1Var2;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    ky5 ky5Var = dc8Var.f5864n;
                    dc8Var = Boolean.FALSE;
                    ky5Var.setValue(dc8Var);
                    return dc9.f5870a;
                } catch (Throwable th) {
                    dc8Var.f5864n.setValue(Boolean.FALSE);
                    throw th;
                }
            case 2:
                ap1 ap1Var3 = ap1.f1423i;
                boolean z3 = this.f21079n;
                if (!z3) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr = (C0585pr) ((C0917yp) this.f21080o).f42172c;
                    Float f = new Float(0.0f);
                    k99 k99Var = (k99) this.f21081p;
                    this.f21079n = true;
                    if (C0585pr.m8474b(c0585pr, f, k99Var, null, null, this, 12) == ap1Var3) {
                        return ap1Var3;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case 3:
                ap1 ap1Var4 = ap1.f1423i;
                boolean z4 = this.f21079n;
                try {
                    if (!z4) {
                        yy4.m12769w(obj);
                        Object obj2 = ((ep3) this.f21080o).f8166j;
                        am8 am8Var = (am8) this.f21081p;
                        synchronized (obj2) {
                            if (am8Var.f1079c == bm8.f2951m) {
                                am8Var.f1079c = bm8.f2948j;
                            }
                            break;
                        }
                        float fFloatValue = ((Number) kg3.f17821B.f19431b.mo37c(((am8) this.f21081p).f1078b.f27702c.f11764k)).floatValue();
                        ((am8) this.f21081p).f1078b = l14.m6454a(0.0f);
                        C0585pr c0585pr2 = ((am8) this.f21081p).f1078b;
                        Float f2 = new Float(1.0f);
                        InterfaceC0181et interfaceC0181et = ((am8) this.f21081p).f1077a;
                        Float f3 = new Float(fFloatValue);
                        this.f21079n = true;
                        objM8474b = C0585pr.m8474b(c0585pr2, f2, interfaceC0181et, f3, null, this, 8);
                        if (objM8474b == ap1Var4) {
                            return ap1Var4;
                        }
                    } else {
                        if (!z4) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM8474b = obj;
                    }
                    ((ep3) this.f21080o).m3128u();
                    return dc9.f5870a;
                } catch (Throwable th2) {
                    ((ep3) this.f21080o).m3128u();
                    throw th2;
                }
            case 4:
                dc9 dc9Var = dc9.f5870a;
                ap1 ap1Var5 = ap1.f1423i;
                boolean z5 = this.f21079n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                if5 if5Var = ((hm8) this.f21080o).f13025G;
                ee5 ee5Var = (ee5) this.f21081p;
                this.f21079n = true;
                b14 b14Var = new b14();
                b14 b14Var2 = new b14();
                b14 b14Var3 = new b14();
                gf5 gf5Var = if5Var.f14480c;
                gf5 gf5Var2 = if5Var.f14480c;
                gf5Var.m4085b(1, false);
                gf5Var2.m4085b(2, false);
                gf5Var2.m4085b(4, false);
                ee5Var.f7591a.mo418a(new c81(b14Var, if5Var, b14Var2, b14Var3, (byte) 6), this);
                return ap1Var5;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                dc9 dc9Var2 = dc9.f5870a;
                ap1 ap1Var6 = ap1.f1423i;
                boolean z6 = this.f21079n;
                if (!z6) {
                    yy4.m12769w(obj);
                    Long l = (Long) this.f21080o;
                    if (l != null) {
                        long jLongValue = l.longValue() - c04.f3512a.mo6876m().m12c();
                        if (jLongValue > 0) {
                            this.f21079n = true;
                            if (C0860x5.m11865s(jLongValue, this) == ap1Var6) {
                                return ap1Var6;
                            }
                        }
                    }
                    return dc9Var2;
                }
                if (!z6) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ((ef5) this.f21081p).setValue(ex6.f8569i);
                return dc9Var2;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ot8 ot8Var = (ot8) this.f21081p;
                ap1 ap1Var7 = ap1.f1423i;
                boolean z7 = this.f21079n;
                if (z7) {
                    if (z7) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0322in c0322in = (C0322in) this.f21080o;
                p79 p79Var = ot8Var.f26240y;
                uw8 uw8Var = ot8Var.f26241z;
                zr3 zr3VarM10649b = ot8Var.f26223E.m10649b(ot8Var.f26225G);
                vx7 vx7Var = new vx7(1, ot8Var, ot8.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)Z", 8, (byte) 2);
                ft8 ft8Var = new ft8(ot8Var, (byte) 12);
                bf5 bf5Var = ot8Var.f26227I;
                zj9 zj9Var = (zj9) z14.m12822v(ot8Var, oj1.f25537t);
                gt8 gt8Var = new gt8(ot8Var, (byte) 7);
                this.f21079n = true;
                AbstractC0021ak.m355x(c0322in, p79Var, uw8Var, zr3VarM10649b, vx7Var, ft8Var, bf5Var, zj9Var, gt8Var, this);
                return ap1Var7;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                mu8 mu8Var = (mu8) this.f21081p;
                ap1 ap1Var8 = ap1.f1423i;
                boolean z8 = this.f21079n;
                if (!z8) {
                    yy4.m12769w(obj);
                    zo1 zo1Var = (zo1) this.f21080o;
                    iw1 iw1VarM9492G = s05.m9492G(new mw7(mu8Var, (byte) 15));
                    s10 s10Var = new s10(mu8Var, zo1Var, (byte) 23);
                    this.f21079n = true;
                    if (iw1VarM9492G.mo418a(s10Var, this) == ap1Var8) {
                        return ap1Var8;
                    }
                } else {
                    if (!z8) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ap1 ap1Var9 = ap1.f1423i;
                boolean z9 = this.f21079n;
                if (!z9) {
                    yy4.m12769w(obj);
                    if (((d39) this.f21080o).f5446J != null) {
                        this.f21079n = true;
                        if (C0860x5.m11865s(4000L, this) == ap1Var9) {
                            return ap1Var9;
                        }
                    }
                    return dc9.f5870a;
                }
                if (!z9) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ((c29) this.f21081p).mo1502c();
                return dc9.f5870a;
            case 9:
                ef5 ef5Var = (ef5) this.f21081p;
                ap1 ap1Var10 = ap1.f1423i;
                boolean z10 = this.f21079n;
                if (!z10) {
                    yy4.m12769w(obj);
                    k99 k99Var2 = s29.f31497b;
                    if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                        ef5Var.setValue(Boolean.TRUE);
                        C0585pr c0585pr3 = (C0585pr) this.f21080o;
                        Float f4 = new Float(1.0f);
                        k99 k99Var3 = s29.f31497b;
                        this.f21079n = true;
                        if (C0585pr.m8474b(c0585pr3, f4, k99Var3, null, null, this, 12) == ap1Var10) {
                            return ap1Var10;
                        }
                    }
                } else {
                    if (!z10) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            case 10:
                ap1 ap1Var11 = ap1.f1423i;
                boolean z11 = this.f21079n;
                if (z11) {
                    if (z11) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = ((id0) this.f21080o).f14322p;
                e39 e39Var = new e39((g39) this.f21081p, (byte) 0);
                this.f21079n = true;
                se7Var.f32186i.mo418a(e39Var, this);
                return ap1Var11;
            case 11:
                ap1 ap1Var12 = ap1.f1423i;
                boolean z12 = this.f21079n;
                if (z12) {
                    if (z12) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var2 = ((l57) this.f21080o).f19164j;
                e39 e39Var2 = new e39((g39) this.f21081p, (byte) 1);
                this.f21079n = true;
                se7Var2.f32186i.mo418a(e39Var2, this);
                return ap1Var12;
            case 12:
                j39 j39Var = (j39) this.f21080o;
                ap1 ap1Var13 = ap1.f1423i;
                boolean z13 = this.f21079n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                b69 b69Var = (b69) this.f21081p;
                String str = j39Var.f15652b;
                String str2 = j39Var.f15651a;
                this.f21080o = null;
                this.f21079n = true;
                Object objM925a = b69Var.m925a(str, str2, this);
                return objM925a == ap1Var13 ? ap1Var13 : objM925a;
            case 13:
                ap1 ap1Var14 = ap1.f1423i;
                boolean z14 = this.f21079n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m98 m98Var = (m98) this.f21080o;
                j39 j39Var2 = (j39) this.f21081p;
                this.f21079n = true;
                Object objMo5o = m98Var.mo5o(j39Var2, this);
                return objMo5o != ap1Var14 ? objMo5o : ap1Var14;
            case 14:
                ap1 ap1Var15 = ap1.f1423i;
                boolean z15 = this.f21079n;
                if (z15) {
                    if (z15) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                az5 az5Var = (az5) this.f21080o;
                c99 c99Var = (c99) this.f21081p;
                this.f21079n = true;
                Object objM1641b = c99Var.m1641b(az5Var, this);
                return objM1641b != ap1Var15 ? objM1641b : ap1Var15;
            case 15:
                zh3 zh3Var = (zh3) this.f21081p;
                ap1 ap1Var16 = ap1.f1423i;
                boolean z16 = this.f21079n;
                try {
                    if (!z16) {
                        yy4.m12769w(obj);
                        c99 c99Var2 = (c99) this.f21080o;
                        this.f21079n = true;
                        objM1643d = c99Var2.m1643d(this);
                        if (objM1643d == ap1Var16) {
                            return ap1Var16;
                        }
                    } else {
                        if (!z16) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                        objM1643d = obj;
                    }
                    zh3Var.getClass();
                    return dc9.f5870a;
                } catch (Throwable th3) {
                    zh3Var.getClass();
                    throw th3;
                }
            case 16:
                Object obj3 = this.f21080o;
                ap1 ap1Var17 = ap1.f1423i;
                boolean z17 = this.f21079n;
                if (!z17) {
                    yy4.m12769w(obj);
                    fx2 fx2Var = (fx2) this.f21081p;
                    this.f21080o = null;
                    this.f21079n = true;
                    if (fx2Var.mo104j(obj3, this) == ap1Var17) {
                        return ap1Var17;
                    }
                } else {
                    if (!z17) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
            default:
                dc9 dc9Var3 = dc9.f5870a;
                oj7 oj7Var = (oj7) this.f21080o;
                View view = (View) this.f21081p;
                ap1 ap1Var18 = ap1.f1423i;
                boolean z18 = this.f21079n;
                try {
                    if (!z18) {
                        yy4.m12769w(obj);
                        this.f21079n = true;
                        Object objM6768u = ld0.m6768u(oj7Var.f25590u, new C0650rh(2, null, (byte) 16), this);
                        if (objM6768u != ap1Var18) {
                            objM6768u = dc9Var3;
                        }
                        if (objM6768u == ap1Var18) {
                            return ap1Var18;
                        }
                    } else {
                        if (!z18) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    if (co9.m1829a(view) == oj7Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    return dc9Var3;
                } catch (Throwable th4) {
                    if (co9.m1829a(view) == oj7Var) {
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
                    }
                    throw th4;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m98(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f21078m = b;
        this.f21081p = obj;
    }
}
