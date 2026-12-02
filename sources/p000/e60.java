package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e60 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f7183p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e60(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f7183p = b;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x028f  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:18:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a A[LOOP:0: B:9:0x0032->B:19:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:253:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x011f A[LOOP:4: B:56:0x00f1->B:66:0x011f, LOOP_END] */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String str;
        String str2;
        xf8 xf8Var;
        Object value;
        k52 k52Var;
        i52 i52Var;
        j52 j52Var;
        String str3;
        Object value2;
        Object value3;
        C0288hp c0288hp;
        byte b = this.f7183p;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                y60 y60Var = (y60) obj;
                fb4 fb4Var = ((n60) y60Var.f41396d.getValue()).f23308a;
                if (fb4Var != null) {
                    y60Var.f41397e.m302f(new kh7(EnumC0527o6.f24867k, fb4Var.f9151b, fb4Var.f9152c, fb4Var.f9150a));
                }
                return dc9Var;
            case 1:
                cb0 cb0Var = (cb0) obj;
                w73 w73Var = cb0Var.f4008l;
                if (w73Var == null) {
                    cb0Var.f4008l = null;
                    cb0Var.f4004h.m7180l(null);
                    e65.m2776G(r00.m9066R(cb0Var), null, null, new ya0(cb0Var, null, (byte) 1), 3);
                } else {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 2:
                qn0 qn0Var = ((un0) obj).f35913d;
                if (qn0Var.f29049p && qn0Var.f29035b.f32186i.getValue() != null) {
                    if (qn0Var.f29057x == null && (str2 = qn0Var.f29053t) != null) {
                        qn0Var.m8790g(str2);
                    }
                    if (qn0Var.f29058y == null && (str = qn0Var.f29054u) != null) {
                        qn0Var.m8791h(str);
                    }
                }
                return dc9Var;
            case 3:
                qn0 qn0Var2 = ((un0) obj).f35913d;
                if (qn0Var2.f29049p && qn0Var2.f29035b.f32186i.getValue() != null) {
                    if (qn0Var2.f29057x != null) {
                        qn0Var2.m8790g(qn0Var2.f29059z);
                    }
                    if (qn0Var2.f29058y != null) {
                        qn0Var2.m8791h(qn0Var2.f29020A);
                    }
                }
                return dc9Var;
            case 4:
                ((un0) obj).f35913d.m8787d();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                qn0 qn0Var3 = ((un0) obj).f35913d;
                cm0 cm0Var = ((rn0) qn0Var3.f29045l.getValue()).f30792p;
                if (cm0Var != null) {
                    qn0Var3.m8793j(cm0Var.f4636a);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                zr0 zr0Var = (zr0) obj;
                if (((as0) zr0Var.f43795d.getValue()).f1588g != null) {
                    zr0Var.m13095a(zr0Var.f43798g, false);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                zr0 zr0Var2 = (zr0) obj;
                String str4 = zr0Var2.f43798g;
                if (str4 != null && (((xf8Var = zr0Var2.f43797f) == null || !xf8Var.mo892g()) && ((as0) zr0Var2.f43795d.getValue()).f1588g == null)) {
                    zr0Var2.m13095a(str4, false);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                un0 un0Var = (un0) obj;
                sq0 sq0Var = un0Var.f35911b;
                if (sq0Var != null) {
                    ((C0798vh) sq0Var).m11027c();
                }
                un0Var.f35911b = null;
                un0Var.f35912c = null;
                return dc9Var;
            case 9:
                ((vn0) obj).getClass();
                return Long.valueOf(re2.m9258d(yy8.m12773a(vn0.f37323b)));
            case 10:
                cq1 cq1Var = ((eq1) obj).f8193b;
                cq1Var.m2049e();
                mg8 mg8Var = cq1Var.f4938g;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, dq1.m2444a((dq1) value, null, null, null, false, null, false, null, 63)));
                return dc9Var;
            case 11:
                zs1 zs1Var = (zs1) obj;
                if (!((Boolean) zs1Var.f43850j.getValue()).booleanValue()) {
                    zs1Var.f43842b.m4264a(null);
                }
                return dc9Var;
            case 12:
                zs1 zs1Var2 = (zs1) obj;
                if (zs1Var2.f43842b.f11706d == null && !((Boolean) zs1Var2.f43850j.getValue()).booleanValue()) {
                    mg8 mg8Var2 = zs1Var2.f43848h;
                    int iOrdinal = ((cs1) mg8Var2.getValue()).ordinal() + 1;
                    cq2 cq2Var = cs1.f5028o;
                    mg8Var2.m7180l(cq2Var.get(iOrdinal % cq2Var.mo34a()));
                }
                return dc9Var;
            case 13:
                zs1 zs1Var3 = (zs1) obj;
                if (!((Boolean) zs1Var3.f43850j.getValue()).booleanValue()) {
                    mg8 mg8Var3 = zs1Var3.f43846f;
                    mg8Var3.m7181m(null, Float.valueOf((((Number) mg8Var3.getValue()).floatValue() - 90.0f) % 360.0f));
                }
                return dc9Var;
            case 14:
                zs1 zs1Var4 = (zs1) obj;
                if (!((Boolean) zs1Var4.f43850j.getValue()).booleanValue()) {
                    mg8 mg8Var4 = zs1Var4.f43846f;
                    mg8Var4.m7181m(null, Float.valueOf((((Number) mg8Var4.getValue()).floatValue() + 90.0f) % 360.0f));
                }
                return dc9Var;
            case 15:
                return ((vr8) obj).mo6989c0();
            case 16:
                d52 d52Var = (d52) obj;
                ee1 ee1Var = d52Var.f5530f;
                if (ee1Var != null) {
                    ee1Var.mo240b();
                } else {
                    e65.m2776G(r00.m9066R(d52Var), null, null, new C0045b4(d52Var, null, (byte) 15), 3);
                }
                return dc9Var;
            case 17:
                ly6 ly6Var = (ly6) obj;
                mg8 mg8Var5 = ly6Var.f20561e;
                mg8 mg8Var6 = ly6Var.f20558b.f32186i;
                if (mg8Var6.getValue() != null && !((lz6) mg8Var5.getValue()).f20606c) {
                    lz6 lz6Var = (lz6) mg8Var5.getValue();
                    t07 t07Var = (t07) mg8Var6.getValue();
                    String str5 = t07Var != null ? t07Var.f33186c : null;
                    t07 t07Var2 = (t07) mg8Var6.getValue();
                    mg8Var5.m7181m(null, lz6.m7030a(lz6Var, null, true, false, null, str5, t07Var2 != null ? Long.valueOf(t07Var2.f33185b) : null, 5));
                }
                return dc9Var;
            case 18:
                ((x52) obj).f39750b.m10614h();
                return dc9Var;
            case 19:
                u52 u52Var = ((x52) obj).f39750b;
                mg8 mg8Var7 = u52Var.f35122l;
                if (u52Var.m10608b() && !((v52) mg8Var7.getValue()).m10954b().isEmpty()) {
                    mg8Var7.m7181m(null, v52.m10953a((v52) mg8Var7.getValue(), null, false, false, null, null, null, false, i52.f13778a, 367));
                }
                return dc9Var;
            case 20:
                mg8 mg8Var8 = ((x52) obj).f39750b.f35122l;
                mg8Var8.m7181m(null, v52.m10953a((v52) mg8Var8.getValue(), null, false, false, null, null, null, false, null, 383));
                return dc9Var;
            case 21:
                u52 u52Var2 = ((x52) obj).f39750b;
                mg8 mg8Var9 = u52Var2.f35122l;
                if (u52Var2.m10608b() && (k52Var = ((v52) mg8Var9.getValue()).f36612h) != null) {
                    boolean z = k52Var instanceof j52;
                    if (z) {
                        ArrayList arrayListM10954b = ((v52) mg8Var9.getValue()).m10954b();
                        if (!arrayListM10954b.isEmpty()) {
                            int size = arrayListM10954b.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListM10954b.get(i);
                                i++;
                                if (z14.m12812k(((n52) obj2).f23252a, ((j52) k52Var).f15715a)) {
                                    i52Var = i52.f13778a;
                                    if (k52Var.equals(i52Var) || !((v52) mg8Var9.getValue()).m10954b().isEmpty()) {
                                        t52 t52Var = u52Var2.f35117g;
                                        long j = 1 + u52Var2.f35120j;
                                        u52Var2.f35120j = j;
                                        v52 v52Var = (v52) mg8Var9.getValue();
                                        if (z) {
                                            j52Var = (j52) k52Var;
                                        } else {
                                            j52Var = null;
                                        }
                                        if (j52Var != null) {
                                            str3 = j52Var.f15715a;
                                        } else {
                                            str3 = null;
                                        }
                                        mg8Var9.m7181m(null, v52.m10953a(v52Var, null, false, false, null, null, str3, k52Var.equals(i52Var), null, 263));
                                        xf8 xf8VarM2776G = e65.m2776G(u52Var2.f35111a, null, cp1.f4895j, new C0631r(k52Var, u52Var2, t52Var, j, (nn1) null, (byte) 3), 1);
                                        u52Var2.f35121k = xf8VarM2776G;
                                        xf8VarM2776G.start();
                                    }
                                }
                            }
                        }
                    } else {
                        i52Var = i52.f13778a;
                        if (k52Var.equals(i52Var)) {
                            t52 t52Var2 = u52Var2.f35117g;
                            long j2 = 1 + u52Var2.f35120j;
                            u52Var2.f35120j = j2;
                            v52 v52Var2 = (v52) mg8Var9.getValue();
                            if (z) {
                                j52Var = (j52) k52Var;
                            } else {
                                j52Var = null;
                            }
                            if (j52Var != null) {
                                str3 = j52Var.f15715a;
                            } else {
                                str3 = null;
                            }
                            mg8Var9.m7181m(null, v52.m10953a(v52Var2, null, false, false, null, null, str3, k52Var.equals(i52Var), null, 263));
                            xf8 xf8VarM2776G2 = e65.m2776G(u52Var2.f35111a, null, cp1.f4895j, new C0631r(k52Var, u52Var2, t52Var2, j2, (nn1) null, (byte) 3), 1);
                            u52Var2.f35121k = xf8VarM2776G2;
                            xf8VarM2776G2.start();
                        } else {
                            t52 t52Var3 = u52Var2.f35117g;
                            long j3 = 1 + u52Var2.f35120j;
                            u52Var2.f35120j = j3;
                            v52 v52Var3 = (v52) mg8Var9.getValue();
                            if (z) {
                                j52Var = (j52) k52Var;
                            } else {
                                j52Var = null;
                            }
                            if (j52Var != null) {
                                str3 = j52Var.f15715a;
                            } else {
                                str3 = null;
                            }
                            mg8Var9.m7181m(null, v52.m10953a(v52Var3, null, false, false, null, null, str3, k52Var.equals(i52Var), null, 263));
                            xf8 xf8VarM2776G3 = e65.m2776G(u52Var2.f35111a, null, cp1.f4895j, new C0631r(k52Var, u52Var2, t52Var3, j3, (nn1) null, (byte) 3), 1);
                            u52Var2.f35121k = xf8VarM2776G3;
                            xf8VarM2776G3.start();
                        }
                    }
                }
                return dc9Var;
            case 22:
                return e72.m2817k((id0) obj);
            case 23:
                ya2 ya2Var = (ya2) obj;
                mg8 mg8Var10 = ya2Var.f41594e;
                za2 za2Var = (za2) mg8Var10.getValue();
                if (za2Var != null && ya2Var.m12556b(ya2Var.f41597h) && !za2Var.f43064a) {
                    mg8Var10.m7181m(null, new za2(null, null, true));
                    long j4 = ya2Var.f41597h;
                    xf8 xf8Var2 = ya2Var.f41598i;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    ya2Var.f41598i = e65.m2776G(ya2Var.f41590a, null, null, new C0121d5(ya2Var, j4, null, (byte) 4), 3);
                }
                return dc9Var;
            case 24:
                ((ya2) obj).m12557c();
                return dc9Var;
            case 25:
                ((ya1) obj).getClass();
                return c04.f3512a.mo6876m();
            case 26:
                ((l86) obj).m6642k0();
                return dc9Var;
            case 27:
                cq1 cq1Var2 = ((hm2) obj).f13003b;
                cq1Var2.m2049e();
                mg8 mg8Var11 = cq1Var2.f4938g;
                fm2 fm2Var = (fm2) mg8Var11.getValue();
                boolean zM3579b = fm2Var.m3579b();
                b45 b45Var = fm2Var.f9585d;
                if (zM3579b) {
                    if (b45Var == null || !C0823w5.m11384u(b45Var) || cq1Var2.f4945n > ((Number) cq1Var2.f4937f.mo240b()).longValue()) {
                        jk4 jk4Var = fm2Var.f9582a;
                        if (jk4Var != null) {
                            long j5 = cq1Var2.f4940i;
                            ox5 ox5Var = cq1Var2.f4942k;
                            do {
                                value2 = mg8Var11.getValue();
                            } while (!mg8Var11.m7179k(value2, fm2.m3578a((fm2) value2, null, null, null, true, null, null, false, null, 463)));
                            cq1Var2.f4943l = e65.m2776G(cq1Var2.f4933b, null, null, new C0455m8(fm2Var, cq1Var2, jk4Var, j5, ox5Var, (nn1) null, (byte) 3), 3);
                        }
                    } else {
                        cq1Var2.m2051g(b45Var);
                    }
                }
                return dc9Var;
            case 28:
                cq1 cq1Var3 = ((hm2) obj).f13003b;
                cq1Var3.m2049e();
                mg8 mg8Var12 = cq1Var3.f4938g;
                do {
                    value3 = mg8Var12.getValue();
                } while (!mg8Var12.m7179k(value3, fm2.m3578a((fm2) value3, null, null, null, false, null, null, false, null, 255)));
                return dc9Var;
            default:
                iz2 iz2Var = (iz2) obj;
                ye5 ye5Var = iz2Var.f15403c;
                ye5 ye5Var2 = iz2Var.f15404d;
                mz2 mz2Var = iz2Var.f15401a;
                zz2 zz2VarM7376g = mz2Var.m7376g();
                uz2 uz2Var = uz2.f36307k;
                if (zz2VarM7376g == null) {
                    Object[] objArr = ye5Var2.f41744b;
                    long[] jArr = ye5Var2.f41743a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j6 = jArr[i2];
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j6 & 255) < 128) {
                                        ((bz2) objArr[(i2 << 3) + i4]).mo1384P(uz2Var);
                                    }
                                    j6 >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                } else if (zz2VarM7376g.f23514v) {
                    if (ye5Var.m12612c(zz2VarM7376g)) {
                        zz2VarM7376g.m13185t1();
                    }
                    uz2 uz2VarM13184s1 = zz2VarM7376g.m13184s1();
                    if (!zz2VarM7376g.f23501i.f23514v) {
                        sy3.m9965b("visitAncestors called on an unattached node");
                    }
                    nb5 nb5Var = zz2VarM7376g.f23501i;
                    te4 te4VarM11355R = C0823w5.m11355R(zz2VarM7376g);
                    int i5 = 0;
                    while (te4VarM11355R != null) {
                        if ((((nb5) te4VarM11355R.f33828N.f13144g).f23504l & 5120) != 0) {
                            while (nb5Var != null) {
                                int i6 = nb5Var.f23503k;
                                if ((i6 & 5120) != 0) {
                                    if ((i6 & 1024) != 0) {
                                        i5++;
                                    }
                                    if ((nb5Var instanceof bz2) && ye5Var2.m12612c(nb5Var)) {
                                        if (i5 <= 1) {
                                            ((bz2) nb5Var).mo1384P(uz2VarM13184s1);
                                        } else {
                                            ((bz2) nb5Var).mo1384P(uz2.f36306j);
                                        }
                                        ye5Var2.m12621l(nb5Var);
                                    }
                                }
                                nb5Var = nb5Var.f23505m;
                            }
                        }
                        te4VarM11355R = te4VarM11355R.m10252u();
                        nb5Var = (te4VarM11355R == null || (c0288hp = te4VarM11355R.f33828N) == null) ? null : (dq8) c0288hp.f13143f;
                    }
                    Object[] objArr2 = ye5Var2.f41744b;
                    long[] jArr2 = ye5Var2.f41743a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j7 = jArr2[i7];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j7 & 255) < 128) {
                                        ((bz2) objArr2[(i7 << 3) + i9]).mo1384P(uz2Var);
                                    }
                                    j7 >>= 8;
                                }
                                if (i8 == 8) {
                                    if (i7 != length2) {
                                        i7++;
                                    }
                                }
                            } else if (i7 != length2) {
                                i7++;
                            }
                        }
                    }
                }
                if (mz2Var.m7376g() == null || mz2Var.f23029c.m13184s1() == uz2Var) {
                    mz2Var.m7373d();
                }
                ye5Var.m12611b();
                ye5Var2.m12611b();
                iz2Var.f15405e = false;
                return dc9Var;
        }
    }
}
