package p000;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v84 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f36748p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v84(ck0 ck0Var, byte b) {
        super(1, ck0Var, ck0.class, "dismiss", "dismiss(J)V", 0);
        this.f36748p = b;
        switch (b) {
            case 19:
                super(1, ck0Var, ck0.class, "retry", "retry(J)V", 0);
                break;
            case 20:
                super(1, ck0Var, ck0.class, "modelFailed", "modelFailed(J)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r5v32, types: [int, short] */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        xf8 xf8Var;
        Object value2;
        byte b = this.f36748p;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41330j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return ld0.m6760m((id0) obj2, str);
            case 1:
                return ((fa0) obj2).m3362c((nn1) obj);
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                return ((ad4) obj2).m245a(str2);
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                return ((ad4) obj2).m245a(str3);
            case 4:
                sm4 sm4Var = (sm4) obj;
                sm4Var.getClass();
                an4 an4Var = (an4) obj2;
                an4Var.getClass();
                long j = an4Var.f1104m + 1;
                an4Var.f1104m = j;
                mg8 mg8Var = an4Var.f1096e;
                do {
                    value = mg8Var.getValue();
                } while (!mg8Var.m7179k(value, zl5.m13021U((vm4) value, sm4Var)));
                e65.m2776G(r00.m9066R(an4Var), null, null, new zm4(an4Var, j, sm4Var, (nn1) null), 3);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                List list = (List) obj;
                list.getClass();
                ((r49) obj2).m9202a(list);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str4 = (String) obj;
                str4.getClass();
                ((sd9) obj2).mo8697a(str4);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Map map = (Map) obj;
                map.getClass();
                ((uc7) obj2).getClass();
                j05 j05Var = uc7.f35428b;
                j05Var.getClass();
                j05Var.m5416v(map, true);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str5 = (String) obj;
                str5.getClass();
                ((kc4) obj2).getClass();
                hc4 hc4VarM6725a = lc4.m6725a(str5);
                if (hc4VarM6725a != null) {
                    kc4.f17596c.m7896M(hc4VarM6725a, true);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                Map map2 = (Map) obj;
                map2.getClass();
                ((uc7) obj2).getClass();
                j05 j05Var2 = uc7.f35428b;
                j05Var2.getClass();
                j05Var2.m5416v(map2, true);
                return dc9Var;
            case 10:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                uz4 uz4Var = (uz4) obj2;
                uz4Var.getClass();
                uz4Var.m10843t();
                l86.m6592G(uz4Var.f36312d, j39Var, new C0563p5(EnumC0309i9.f14078j), null, 10);
                return dc9Var;
            case 11:
                j39 j39Var2 = (j39) obj;
                j39Var2.getClass();
                ((uz4) obj2).m10841A(j39Var2);
                return dc9Var;
            case 12:
                List list2 = (List) obj;
                list2.getClass();
                ((r49) obj2).m9202a(list2);
                return dc9Var;
            case 13:
                hd4 hd4Var = (hd4) obj;
                hd4Var.getClass();
                id4 id4Var = (id4) obj2;
                id4Var.getClass();
                id4Var.f14372b.m7179k(hd4Var, null);
                return dc9Var;
            case 14:
                s39 s39Var = (s39) obj;
                s39Var.getClass();
                bj6 bj6Var = (bj6) obj2;
                bj6Var.getClass();
                e65.m2776G(bj6Var.f2751o, null, null, new C0905yd(bj6Var, s39Var, null, (byte) 28), 3);
                return dc9Var;
            case 15:
                hj6 hj6Var = (hj6) obj;
                hj6Var.getClass();
                bj6 bj6Var2 = (bj6) obj2;
                bj6Var2.getClass();
                e65.m2776G(bj6Var2.f2751o, null, null, new C0905yd(bj6Var2, hj6Var, null, (byte) 27), 3);
                return dc9Var;
            case 16:
                String str6 = (String) obj;
                str6.getClass();
                vw3 vw3Var = (vw3) obj2;
                vw3Var.getClass();
                vw3Var.f37702b.m8978g(str6);
                return dc9Var;
            case 17:
                String str7 = (String) obj;
                str7.getClass();
                vw3 vw3Var2 = (vw3) obj2;
                vw3Var2.getClass();
                qw3 qw3Var = vw3Var2.f37702b;
                mg8 mg8Var2 = qw3Var.f29441b;
                if (qw3Var.m8980i(str7)) {
                    AbstractC0704sy abstractC0704sy = (AbstractC0704sy) qw3Var.f29461v;
                    gl5 gl5Var = abstractC0704sy instanceof gl5 ? (gl5) abstractC0704sy : null;
                    if (gl5Var != null) {
                        mw3 mw3Var = ((rw3) mg8Var2.getValue()).f31240a;
                        lw3 lw3Var = mw3Var != null ? mw3Var.f22863e : null;
                        int i = lw3Var == null ? -1 : ow3.f26381a[lw3Var.ordinal()];
                        if (i == 1) {
                            qw3Var.m8983l(gl5Var);
                        } else if (i == 2 && (((xf8Var = qw3Var.f29451l) == null || !xf8Var.mo892g()) && !nl8.m7654p0(gl5Var.f11451e.f19409a))) {
                            nw3 nw3Var = (nw3) qw3Var.f29460u;
                            long j2 = qw3Var.f29445f;
                            long j3 = qw3Var.f29446g;
                            qw3Var.m8985n();
                            mw3 mw3Var2 = ((rw3) mg8Var2.getValue()).f31240a;
                            if (mw3Var2 != null) {
                                mg8Var2.m7181m(null, new rw3(mw3.m7342a(mw3Var2, lw3.f20479k, null, 15)));
                            }
                            xf8 xf8VarM2776G = e65.m2776G(qw3Var.f29440a, null, cp1.f4895j, new pw3(qw3Var, gl5Var, nw3Var, j2, j3, null, (byte) 1), 1);
                            qw3Var.f29451l = xf8VarM2776G;
                            xf8VarM2776G.start();
                        }
                    }
                }
                return dc9Var;
            case 18:
                long jLongValue = ((Number) obj).longValue();
                ck0 ck0Var = (ck0) obj2;
                oj0 oj0Var = ((nk0) ck0Var.f4525h.getValue()).f23964c;
                if (oj0Var != null) {
                    String str8 = oj0Var.f25515a;
                    if (ck0Var.f4527j && ck0Var.m1775b(jLongValue)) {
                        ck0Var.f4536s.add(str8);
                        ck0Var.f4537t.add(oj0Var.f25517c.f42175a.f37393a);
                        ck0Var.f4538u.add(str8);
                        ck0Var.m1779g((oj0) ck0Var.f4535r.m3885o());
                        ck0Var.m1774a();
                    }
                }
                return dc9Var;
            case 19:
                long jLongValue2 = ((Number) obj).longValue();
                ck0 ck0Var2 = (ck0) obj2;
                mg8 mg8Var3 = ck0Var2.f4525h;
                oj0 oj0Var2 = ((nk0) mg8Var3.getValue()).f23964c;
                if (oj0Var2 != null && ck0Var2.f4527j && ck0Var2.m1775b(jLongValue2)) {
                    nk0 nk0Var = (nk0) mg8Var3.getValue();
                    long j4 = ck0Var2.f4529l + 1;
                    ck0Var2.f4529l = j4;
                    mg8Var3.m7181m(null, nk0.m7593a(nk0Var, j4, null, null, false, null, false, 21));
                    ck0Var2.m1778f(oj0Var2);
                }
                return dc9Var;
            case 20:
                long jLongValue3 = ((Number) obj).longValue();
                ck0 ck0Var3 = (ck0) obj2;
                mg8 mg8Var4 = ck0Var3.f4525h;
                if (ck0Var3.f4527j && ck0Var3.m1775b(jLongValue3) && ((nk0) mg8Var4.getValue()).f23964c != null) {
                    ck0Var3.f4530m++;
                    xf8 xf8Var2 = ck0Var3.f4532o;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    ck0Var3.f4532o = null;
                    mg8Var4.m7181m(null, nk0.m7593a((nk0) mg8Var4.getValue(), 0L, null, null, false, jd4.m5641b(mc4.f21236C2, new Object[0]), true, 7));
                }
                return dc9Var;
            case 21:
                ((wh5) obj2).f38733B.mo37c(Long.valueOf(((Number) obj).longValue()));
                return dc9Var;
            case 22:
                ((wh5) obj2).m11524i(((Number) obj).longValue());
                return dc9Var;
            case 23:
                String str9 = (String) obj;
                str9.getClass();
                return ld0.m6760m((id0) obj2, str9);
            case 24:
                kn5 kn5Var = (kn5) obj;
                kn5Var.getClass();
                jo5 jo5Var = (jo5) obj2;
                jo5Var.getClass();
                eo5 eo5Var = jo5Var.f16518f;
                mg8 mg8Var5 = eo5Var.f8094k;
                if (!eo5Var.f8098o && kn5Var != ((fo5) mg8Var5.getValue()).f9709a) {
                    eo5Var.m3046d();
                    wn2 wn2Var = wn2.f38991i;
                    eo5Var.f8105v = wn2Var;
                    eo5Var.f8102s = 1;
                    eo5Var.f8103t = 0;
                    eo5Var.f8104u = false;
                    do {
                        value2 = mg8Var5.getValue();
                    } while (!mg8Var5.m7179k(value2, fo5.m3597a((fo5) value2, kn5Var, wn2Var, true, false, false, null, null, false, null, null, 896)));
                    if (eo5Var.f8097n) {
                        eo5Var.m3056n();
                    }
                }
                return dc9Var;
            case 25:
                rn5 rn5Var = (rn5) obj2;
                rn5Var.getClass();
                return rn5Var.m9356a(new pn5(rn5Var, null, (byte) 0), true, new qn5(rn5Var, null, (byte) 0), (nn1) obj);
            case 26:
                String str10 = (String) obj;
                str10.getClass();
                hq5 hq5Var = (hq5) obj2;
                hq5Var.getClass();
                if (!hq5Var.f13215j) {
                    mg8 mg8Var6 = hq5Var.f13211f;
                    mg8Var6.m7181m(null, iq5.m5237a((iq5) mg8Var6.getValue(), null, null, false, null, str10, null, null, 111));
                }
                return dc9Var;
            case 27:
                lp5 lp5Var = (lp5) obj;
                lp5Var.getClass();
                hq5 hq5Var2 = (hq5) obj2;
                hq5Var2.getClass();
                if (!hq5Var2.f13215j) {
                    mg8 mg8Var7 = hq5Var2.f13211f;
                    mg8Var7.m7181m(null, iq5.m5237a((iq5) mg8Var7.getValue(), null, null, false, null, null, lp5Var, null, 95));
                }
                return dc9Var;
            case 28:
                return ((rp5) obj2).m9377c((nn1) obj);
            default:
                hp3 hp3Var = (hp3) obj;
                fr5 fr5Var = ((ir5) obj2).f15054m;
                fr5Var.getClass();
                er5 er5Var = (er5) ir5.f15053r.getValue();
                er5Var.getClass();
                dr5 dr5Var = new dr5();
                dr5Var.f6567a = er5Var.f8284a;
                dr5Var.f6568b = er5Var.f8283C;
                xb1.m12045Y(dr5Var.f6569c, er5Var.f8285b);
                xb1.m12045Y(dr5Var.f6570d, er5Var.f8286c);
                dr5Var.f6571e = er5Var.f8287d;
                dr5Var.f6572f = er5Var.f8288e;
                dr5Var.f6573g = er5Var.f8289f;
                dr5Var.f6574h = er5Var.f8290g;
                dr5Var.f6575i = er5Var.f8291h;
                dr5Var.f6576j = er5Var.f8292i;
                dr5Var.f6577k = er5Var.f8293j;
                dr5Var.f6578l = er5Var.f8294k;
                dr5Var.f6579m = er5Var.f8295l;
                dr5Var.f6580n = er5Var.f8296m;
                dr5Var.f6581o = er5Var.f8297n;
                dr5Var.f6582p = er5Var.f8298o;
                dr5Var.f6583q = er5Var.f8299p;
                dr5Var.f6584r = er5Var.f8300q;
                dr5Var.f6585s = er5Var.f8301r;
                dr5Var.f6586t = er5Var.f8302s;
                dr5Var.f6587u = er5Var.f8303t;
                dr5Var.f6588v = er5Var.f8304u;
                dr5Var.f6589w = er5Var.f8305v;
                dr5Var.f6590x = er5Var.f8306w;
                dr5Var.f6591y = er5Var.f8307x;
                dr5Var.f6592z = er5Var.f8308y;
                dr5Var.f6564A = er5Var.f8309z;
                dr5Var.f6565B = er5Var.f8281A;
                dr5Var.f6566C = er5Var.f8282B;
                dr5Var.f6567a = new s58((byte) 10);
                fr5Var.f9855a.mo37c(dr5Var);
                if (hp3Var != null) {
                    Long l = hp3Var.f13157b;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    if (l != null) {
                        long jLongValue4 = l.longValue();
                        qt4 qt4Var = kp3.f18407a;
                        if (jLongValue4 == Long.MAX_VALUE) {
                            jLongValue4 = 0;
                        }
                        timeUnit.getClass();
                        dr5Var.f6589w = wx9.m11716b(jLongValue4);
                    }
                    Long l2 = hp3Var.f13158c;
                    if (l2 != null) {
                        long jLongValue5 = l2.longValue();
                        qt4 qt4Var2 = kp3.f18407a;
                        long j5 = jLongValue5 == Long.MAX_VALUE ? 0L : jLongValue5;
                        timeUnit.getClass();
                        dr5Var.f6590x = wx9.m11716b(j5);
                        dr5Var.f6591y = wx9.m11716b(jLongValue5 != Long.MAX_VALUE ? jLongValue5 : 0L);
                    }
                }
                return new er5(dr5Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v84(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f36748p = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v84(vw3 vw3Var, byte b) {
        super(1, vw3Var, vw3.class, "dismiss", "dismiss(Ljava/lang/String;)V", 0);
        this.f36748p = b;
        switch (b) {
            case 17:
                super(1, vw3Var, vw3.class, "follow", "follow(Ljava/lang/String;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v84(id4 id4Var) {
        super(1, id4Var, id4.class, "dismiss", "dismiss(Lcom/skiy/lane/ui/components/LaneSnackbarNotice;)V", 0);
        this.f36748p = (byte) 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v84(bj6 bj6Var, byte b) {
        super(1, bj6Var, bj6.class, "toggleTrack", "toggleTrack(Lcom/skiy/lane/player/TrackDownloadKey;)V", 0);
        this.f36748p = b;
        switch (b) {
            case 15:
                super(1, bj6Var, bj6.class, "setMode", "setMode(Lcom/skiy/lane/player/PlaylistDownloadMode;)V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v84(r49 r49Var) {
        super(1, r49Var, r49.class, "open", "open(Ljava/util/List;)V", 0);
        this.f36748p = (byte) 12;
    }
}
