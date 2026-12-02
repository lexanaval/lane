package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uh6 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f35673p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh6(ms6 ms6Var, byte b) {
        super(0, ms6Var, ms6.class, "loadMore", "loadMore()V", 0);
        this.f35673p = b;
        switch (b) {
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                super(0, ms6Var, ms6.class, "refresh", "refresh()V", 0);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                super(0, ms6Var, ms6.class, "syncTracks", "syncTracks()V", 0);
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                super(0, ms6Var, ms6.class, "retrySearch", "retrySearch()V", 0);
                break;
            case 9:
                super(0, ms6Var, ms6.class, "save", "save()V", 0);
                break;
            case 10:
                super(0, ms6Var, ms6.class, "removeFromLibrary", "removeFromLibrary()V", 0);
                break;
            case 11:
                super(0, ms6Var, ms6.class, "checkTrackOrderAccess", "checkTrackOrderAccess()V", 0);
                break;
            case 12:
                super(0, ms6Var, ms6.class, "toggleVisibility", "toggleVisibility()V", 0);
                break;
            case 13:
                super(0, ms6Var, ms6.class, "delete", "delete()V", 0);
                break;
            case 14:
                super(0, ms6Var, ms6.class, "clearDeleteError", "clearDeleteError()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Object value;
        String str;
        xf8 xf8Var;
        Object value2;
        fs6 fs6Var;
        fs6 fs6Var2;
        jk4 jk4Var;
        String str2;
        Object value3;
        fs6 fs6Var3;
        jk4 jk4Var2;
        String str3;
        Object value4;
        Object value5;
        fs6 fs6Var4;
        jk4 jk4Var3;
        Object value6;
        fs6 fs6Var5;
        Object value7;
        Object value8;
        t07 t07Var;
        jz6 jz6Var;
        String str4;
        byte b = this.f35673p;
        cp1 cp1Var = cp1.f4895j;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                y24 y24Var = ((ai6) obj).f861c;
                if (y24Var.m12402d()) {
                    z24 z24Var = (z24) y24Var.f41202l.getValue();
                    if (z24Var.f42751l && !z24Var.f42748i && !z24Var.f42749j && z24Var.f42750k && z24Var.f42752m == null && z24Var.f42753n == null) {
                        y24Var.m12406h(y24Var.f41207q + 1);
                    }
                }
                return dc9Var;
            case 1:
                y24 y24Var2 = ((ai6) obj).f861c;
                if (y24Var2.m12402d()) {
                    z24 z24Var2 = (z24) y24Var2.f41202l.getValue();
                    if (!z24Var2.f42748i && !z24Var2.f42749j) {
                        if (!z24Var2.f42751l || z24Var2.f42744e == null) {
                            y24Var2.m12404f(z24Var2.f42740a);
                        } else {
                            y24Var2.m12406h(z24Var2.f42753n != null ? 1 + y24Var2.f41207q : 1);
                        }
                    }
                }
                return dc9Var;
            case 2:
                y24 y24Var3 = ((ai6) obj).f861c;
                mg8 mg8Var = y24Var3.f41202l;
                if (y24Var3.m12402d()) {
                    z24 z24Var3 = (z24) mg8Var.getValue();
                    if (z24Var3.f42751l && !z24Var3.f42759t && z24Var3.f42760u == null) {
                        long j = y24Var3.f41205o;
                        do {
                            value = mg8Var.getValue();
                        } while (!mg8Var.m7179k(value, z24.m12867b((z24) value, null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, null, null, true, null, null, 1572863)));
                        y24Var3.f41212v = e65.m2776G(y24Var3.f41191a, null, null, new C0082c5(y24Var3, z24Var3, j, (nn1) null, (byte) 14), 3);
                    }
                }
                return dc9Var;
            case 3:
                ((ai6) obj).f860b.m3025f();
                return dc9Var;
            case 4:
                al6 al6Var = (al6) obj;
                uk5 uk5Var = ((bl6) al6Var.f1027e.getValue()).f2919c;
                if (uk5Var != null && !z14.m12812k(uk5Var, sk5.f32500i) && bv4.m1356x(uk5Var) == null && (str = al6Var.f1030h) != null) {
                    al6Var.m377c(str);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fr6 fr6Var = ((ms6) obj).f22710c;
                mg8 mg8Var2 = fr6Var.f9881l;
                if (!((fs6) mg8Var2.getValue()).f9932j && !((fs6) mg8Var2.getValue()).f9927e && !((fs6) mg8Var2.getValue()).f9942t && !((fs6) mg8Var2.getValue()).f9943u) {
                    if (((fs6) mg8Var2.getValue()).f9925c.m2102b()) {
                        String str5 = fr6Var.f9885p;
                        if (str5 != null) {
                            cs6 cs6Var = ((fs6) mg8Var2.getValue()).f9925c;
                            if (cs6Var.m2102b() && !cs6Var.f5042c && cs6Var.f5044e && ((xf8Var = fr6Var.f9860D) == null || !xf8Var.mo892g())) {
                                String string = nl8.m7639L0(cs6Var.f5040a).toString();
                                long j2 = fr6Var.f9888s;
                                long j3 = fr6Var.f9857A;
                                int i = fr6Var.f9858B + 1;
                                do {
                                    value2 = mg8Var2.getValue();
                                    fs6Var = (fs6) value2;
                                } while (!mg8Var2.m7179k(value2, fs6.m3650b(fs6Var, null, null, cs6.m2101a(fs6Var.f9925c, null, null, true, false, false, null, 87), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 268435451)));
                                xf8 xf8VarM2776G = e65.m2776G(fr6Var.f9870a, null, cp1Var, new cr6(fr6Var, str5, string, i, j2, j3, null), 1);
                                fr6Var.f9860D = xf8VarM2776G;
                                xf8VarM2776G.start();
                            }
                        }
                    } else {
                        fr6Var.m3636o();
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((ms6) obj).f22710c.m3635n(false, true);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((ms6) obj).m7327v();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                fr6 fr6Var2 = ((ms6) obj).f22710c;
                mg8 mg8Var3 = fr6Var2.f9881l;
                if (!((fs6) mg8Var3.getValue()).f9932j && !((fs6) mg8Var3.getValue()).f9927e && !((fs6) mg8Var3.getValue()).f9942t && !((fs6) mg8Var3.getValue()).f9943u) {
                    String str6 = ((fs6) mg8Var3.getValue()).f9925c.f5040a;
                    if (!nl8.m7654p0(str6)) {
                        fr6Var2.m3638q(1, 0L, str6, false);
                    }
                }
                return dc9Var;
            case 9:
                ((ms6) obj).f22710c.m3629d(true);
                return dc9Var;
            case 10:
                ((ms6) obj).f22710c.m3629d(false);
                return dc9Var;
            case 11:
                fr6 fr6Var3 = ((ms6) obj).f22710c;
                mg8 mg8Var4 = fr6Var3.f9881l;
                String str7 = fr6Var3.f9885p;
                if (str7 != null && (jk4Var = (fs6Var2 = (fs6) mg8Var4.getValue()).f9923a) != null && str7.equals("lane_likes") && z14.m12812k(jk4Var.f16351a, str7) && jk4Var.f16365o == lk4.f19990k && !jk4Var.f16366p.f11325c && !fs6Var2.f9947y && !z14.m12812k(fr6Var3.f9861E, Boolean.TRUE) && !fs6Var2.f9931i && !fs6Var2.f9932j && !fs6Var2.f9927e && !fs6Var2.f9934l && !fs6Var2.f9939q && !fs6Var2.f9942t && !fs6Var2.f9943u && !fs6Var2.f9945w && (str2 = (String) fr6Var3.f9876g.mo240b()) != null) {
                    long jLongValue = ((Number) fr6Var3.f9877h.mo240b()).longValue();
                    long j4 = fr6Var3.f9867K + 1;
                    fr6Var3.f9867K = j4;
                    do {
                        value3 = mg8Var4.getValue();
                    } while (!mg8Var4.m7179k(value3, fs6.m3650b((fs6) value3, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, true, null, false, null, null, false, 255852543)));
                    xf8 xf8VarM2776G2 = e65.m2776G(fr6Var3.f9870a, null, cp1Var, new nz4(j4, jLongValue, (nn1) null, jk4Var, fr6Var3, str7, str2), 1);
                    fr6Var3.f9866J = xf8VarM2776G2;
                    xf8VarM2776G2.start();
                }
                return dc9Var;
            case 12:
                fr6 fr6Var4 = ((ms6) obj).f22710c;
                mg8 mg8Var5 = fr6Var4.f9881l;
                String str8 = fr6Var4.f9885p;
                if (str8 != null && (jk4Var2 = (fs6Var3 = (fs6) mg8Var5.getValue()).f9923a) != null && !fs6Var3.f9931i && !fs6Var3.f9932j && !fs6Var3.f9927e && !fs6Var3.f9939q && !fs6Var3.f9942t && !fs6Var3.f9943u && !fs6Var3.f9940r && !fs6Var3.f9947y && !z14.m12812k(fr6Var4.f9861E, Boolean.TRUE) && z14.m12812k(jk4Var2.f16351a, str8) && jk4Var2.f16365o == lk4.f19989j && jk4Var2.f16366p.f11329g) {
                    String str9 = jk4Var2.f16361k;
                    if (!z14.m12812k(str9, "public")) {
                        str3 = z14.m12812k(str9, "private") ? "public" : "private";
                    }
                    String str10 = (String) fr6Var4.f9876g.mo240b();
                    if (str10 == null) {
                        do {
                            value5 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value5, fs6.m3650b((fs6) value5, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, jd4.m5641b(mc4.f21834pb, new Object[0]), false, null, false, null, false, null, null, false, 268173311)));
                    } else {
                        long jLongValue2 = ((Number) fr6Var4.f9877h.mo240b()).longValue();
                        long j5 = fr6Var4.f9888s;
                        long j6 = fr6Var4.f9864H + 1;
                        fr6Var4.f9864H = j6;
                        do {
                            value4 = mg8Var5.getValue();
                        } while (!mg8Var5.m7179k(value4, fs6.m3650b((fs6) value4, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, true, null, false, null, false, null, false, null, null, false, 268042239)));
                        xf8 xf8VarM2776G3 = e65.m2776G(fr6Var4.f9870a, null, cp1Var, new er6(fr6Var4, jk4Var2, str3, j6, str8, j5, str10, jLongValue2, null), 1);
                        fr6Var4.f9863G = xf8VarM2776G3;
                        xf8VarM2776G3.start();
                    }
                }
                return dc9Var;
            case 13:
                fr6 fr6Var5 = ((ms6) obj).f22710c;
                mg8 mg8Var6 = fr6Var5.f9881l;
                String str11 = fr6Var5.f9885p;
                if (str11 != null && (jk4Var3 = (fs6Var4 = (fs6) mg8Var6.getValue()).f9923a) != null && !fs6Var4.f9931i && !fs6Var4.f9939q && !fs6Var4.f9942t && !fs6Var4.f9943u && !fs6Var4.f9940r && jk4Var3.f16365o == lk4.f19989j && jk4Var3.f16366p.f11327e && z14.m12812k(jk4Var3.f16351a, str11)) {
                    String str12 = (String) fr6Var5.f9876g.mo240b();
                    if (str12 == null) {
                        do {
                            value7 = mg8Var6.getValue();
                        } while (!mg8Var6.m7179k(value7, fs6.m3650b((fs6) value7, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, jd4.m5641b(mc4.f21850qb, new Object[0]), false, null, false, null, null, false, 266338303)));
                    } else {
                        fr6Var5.m3626a();
                        long jLongValue3 = ((Number) fr6Var5.f9877h.mo240b()).longValue();
                        long j7 = fr6Var5.f9888s + 1;
                        fr6Var5.f9888s = j7;
                        fr6Var5.f9889t++;
                        xf8 xf8Var2 = fr6Var5.f9892w;
                        if (xf8Var2 != null) {
                            xf8Var2.mo895i(null);
                        }
                        xf8 xf8Var3 = fr6Var5.f9893x;
                        if (xf8Var3 != null) {
                            xf8Var3.mo895i(null);
                        }
                        p34 p34Var = fr6Var5.f9895z;
                        if (p34Var != null) {
                            ((b44) p34Var).mo895i(null);
                        }
                        fr6Var5.f9895z = null;
                        fr6Var5.f9857A++;
                        xf8 xf8Var4 = fr6Var5.f9859C;
                        if (xf8Var4 != null) {
                            xf8Var4.mo895i(null);
                        }
                        xf8 xf8Var5 = fr6Var5.f9860D;
                        if (xf8Var5 != null) {
                            xf8Var5.mo895i(null);
                        }
                        fr6Var5.f9860D = null;
                        do {
                            value6 = mg8Var6.getValue();
                            fs6Var5 = (fs6) value6;
                        } while (!mg8Var6.m7179k(value6, fs6.m3650b(fs6Var5, null, null, cs6.m2101a(fs6Var5.f9925c, null, null, false, false, false, null, 115), null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, true, null, false, null, false, null, null, false, 265811435)));
                        xf8 xf8VarM2776G4 = e65.m2776G(fr6Var5.f9870a, null, cp1Var, new mn0(j7, jLongValue3, null, jk4Var3, fr6Var5, str11, str12), 1);
                        fr6Var5.f9862F = xf8VarM2776G4;
                        xf8VarM2776G4.start();
                    }
                }
                return dc9Var;
            case 14:
                mg8 mg8Var7 = ((ms6) obj).f22710c.f9881l;
                if (!((fs6) mg8Var7.getValue()).f9942t) {
                    do {
                        value8 = mg8Var7.getValue();
                    } while (!mg8Var7.m7179k(value8, fs6.m3650b((fs6) value8, null, null, null, null, false, false, 0L, null, false, false, false, false, false, null, false, false, false, null, false, null, false, null, false, null, null, false, 266338303)));
                }
                return dc9Var;
            case 15:
                sq6 sq6Var = (sq6) obj;
                mg8 mg8Var8 = sq6Var.f32737c;
                rq6 rq6Var = (rq6) mg8Var8.getValue();
                if (rq6Var.f31008a && !rq6Var.f31012e && !rq6Var.f31011d) {
                    if (rq6Var.f31010c) {
                        mg8Var8.m7181m(null, rq6.m9409a(rq6Var, co2.f4694i, false, null, 25));
                    } else {
                        mg8Var8.m7181m(null, rq6.m9409a(rq6Var, null, false, null, 23));
                        sq6Var.f32739e = e65.m2776G(sq6Var.f32735a, null, null, new h86(sq6Var, rq6Var, (nn1) null, (byte) 8), 3);
                    }
                }
                return dc9Var;
            case 16:
                ((fr6) obj).m3639s();
                return dc9Var;
            case 17:
                vx6 vx6Var = (vx6) obj;
                if (vx6Var.f37797p) {
                    vx6Var.m11155w();
                }
                return dc9Var;
            case 18:
                fz6 fz6Var = (fz6) obj;
                zz6 zz6Var = fz6Var.f10273i;
                if (fz6Var.m3866t()) {
                    az6 az6VarM718a = az6.m718a((az6) fz6Var.f10268d.getValue(), null, null, (wz6) zz6Var.f44145h.f32186i.getValue(), 11);
                    if (az6VarM718a.m719b() && (t07Var = fz6Var.f10270f) != null && (jz6Var = az6VarM718a.f1879a) != null && (str4 = jz6Var.f17053a) != null) {
                        String str13 = az6VarM718a.f1881c.f39480c.f29612i;
                        String str14 = az6VarM718a.f1880b;
                        if (nl8.m7654p0(str14)) {
                            str14 = null;
                        }
                        cz6 cz6Var = new cz6(t07Var, str4, str13, str14);
                        bz6 bz6Var = fz6Var.f10272h;
                        if (!z14.m12812k(bz6Var != null ? bz6Var.f3472a : null, cz6Var)) {
                            fz6Var.f10272h = new bz6(cz6Var, f95.m3330B().toString());
                        }
                        zz6Var.m13189B(((wz6) zz6Var.f44145h.f32186i.getValue()).f39480c, new h86(zz6Var, (nn1) null, (byte) 12));
                        fz6Var.m3868v();
                    }
                }
                return dc9Var;
            case 19:
                fz6 fz6Var2 = (fz6) obj;
                if (fz6Var2.m3866t()) {
                    fz6Var2.f10273i.m13196y();
                    fz6Var2.m3868v();
                }
                return dc9Var;
            case 20:
                zz6 zz6Var2 = (zz6) obj;
                zz6Var2.m13189B(((wz6) zz6Var2.f44145h.f32186i.getValue()).f39480c, new h86(zz6Var2, (nn1) null, (byte) 12));
                return dc9Var;
            case 21:
                ((zz6) obj).m13196y();
                return dc9Var;
            case 22:
                ((u07) obj).getClass();
                return Long.valueOf(re2.m9258d(yy8.m12773a(u07.f34946b)));
            case 23:
                ((n47) obj).m7413t();
                return dc9Var;
            case 24:
                ((n57) obj).m7417d();
                return dc9Var;
            case 25:
                ((n57) obj).f23295a.m12444i();
                return dc9Var;
            case 26:
                y57 y57Var = ((n57) obj).f23295a;
                if (!((z57) y57Var.f41359h.getValue()).f42943m) {
                    y57Var.m12442g();
                }
                return dc9Var;
            case 27:
                y57 y57Var2 = ((n57) obj).f23295a;
                if (y57Var2.f41365n != null && !((z57) y57Var2.f41359h.getValue()).f42943m) {
                    y57Var2.m12442g();
                }
                return dc9Var;
            case 28:
                ((n57) obj).m7414a();
                return dc9Var;
            default:
                y57 y57Var3 = ((n57) obj).f23295a;
                mg8 mg8Var9 = y57Var3.f41359h;
                if (y57Var3.m12439d()) {
                    if (y57Var3.m12440e() || !((z57) mg8Var9.getValue()).f42938h.isEmpty()) {
                        mg8Var9.m7181m(null, z57.m12890a((z57) mg8Var9.getValue(), false, false, null, null, null, false, null, null, f57.f8851j, 0, null, null, false, false, null, null, false, false, false, false, 1048319));
                    } else {
                        y57Var3.m12445j();
                    }
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uh6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f35673p = b;
    }
}
