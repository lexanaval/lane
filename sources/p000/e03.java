package p000;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e03 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f6968p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e03(Object obj, byte b) {
        super(0, obj, x53.class, "addToPlaylist", "addToPlaylist()V", 0);
        this.f6968p = b;
        switch (b) {
            case 14:
                super(0, obj, x53.class, "like", "like()V", 0);
                break;
            case 15:
                super(0, obj, x53.class, "comments", "comments()V", 0);
                break;
            case 16:
                super(0, obj, x53.class, "exclude", "exclude()V", 0);
                break;
            case 17:
                super(0, obj, x53.class, "shuffle", "shuffle()V", 0);
                break;
            case 18:
                super(0, obj, x53.class, "previous", "previous()V", 0);
                break;
            case 19:
                super(0, obj, x53.class, "playPause", "playPause()V", 0);
                break;
            case 20:
                super(0, obj, x53.class, "next", "next()V", 0);
                break;
            case 21:
                super(0, obj, x53.class, "repeat", "repeat()V", 0);
                break;
            case 22:
                super(0, obj, x53.class, "retryTrackDetails", "retryTrackDetails()V", 0);
                break;
            case 23:
                super(0, obj, x53.class, "download", "download()V", 0);
                break;
            case 24:
                super(0, obj, x53.class, "lyrics", "lyrics()V", 0);
                break;
            case 25:
                super(0, obj, x53.class, "queue", "queue()V", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0281  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        vg7 vg7Var;
        Long lValueOf;
        j39 j39VarM9709c;
        byte b = this.f6968p;
        long j = 1;
        bf6 bf6Var = bf6.f2585i;
        int i = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                return Boolean.valueOf(zz2.m13178w1(((f03) obj).f8658D));
            case 1:
                e53 e53Var = (e53) obj;
                z43 z43Var = (z43) e53Var.f7135e.f32186i.getValue();
                if (e53Var.f7140j && z43Var.f42841d.isEmpty()) {
                    Integer numM5816w = jo7.m5816w(z43Var);
                    Integer numValueOf = Integer.valueOf(numM5816w != null ? numM5816w.intValue() : ((Number) xb1.m12057h0(e53Var.f7142l)).intValue());
                    xf8 xf8Var = e53Var.f7143m;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    e53Var.f7143m = e65.m2776G(r00.m9066R(e53Var), null, null, new C0092cf(numValueOf, e53Var, null, (byte) 9), 3);
                }
                return dc9Var;
            case 2:
                ((u73) obj).f35236h.m303g(tg7.f33930a);
                return dc9Var;
            case 3:
                ah7 ah7Var = ((u73) obj).f35236h;
                if (((lh7) ah7Var.f802i.getValue()).f19772d != null && (vg7Var = ah7Var.f808o) != null) {
                    ah7Var.m303g(vg7Var);
                }
                return dc9Var;
            case 4:
                ((u73) obj).f35236h.m298b();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((x53) obj).m11878c();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((x53) obj).m11876a();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((x53) obj).m11878c();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                u73 u73Var = ((x53) obj).f39752a;
                u73Var.m10647w();
                vf6 vf6Var = u73Var.f35239k;
                mg8 mg8Var = vf6Var.f36998e;
                if (vf6Var.m11014a() && ((xf6) mg8Var.getValue()).f40242a != bf6Var && !((xf6) mg8Var.getValue()).f40246e) {
                    vf6Var.m11019f(true, false);
                }
                return dc9Var;
            case 9:
                x53 x53Var = (x53) obj;
                String string = nl8.m7639L0(x53Var.f39757f.f15658h.f28717b).toString();
                if (string.length() > 0) {
                    x53Var.f39766o.setValue(null);
                    ((y73) x53Var.f39768q.getValue()).mo37c(string);
                }
                return dc9Var;
            case 10:
                ((x53) obj).f39761j.setValue(Boolean.TRUE);
                return dc9Var;
            case 11:
                x53 x53Var2 = (x53) obj;
                x53Var2.f39759h.setValue(x53Var2.f39757f);
                return dc9Var;
            case 12:
                x53 x53Var3 = (x53) obj;
                ef5 ef5Var = x53Var3.f39766o;
                List list = x53Var3.f39765n;
                int size = list.size();
                if (size != 0) {
                    if (size == 1) {
                        ds7.m2486e(ef5Var, x53Var3.f39767p, (C0568pa) xb1.m12058i0(list));
                    } else if (x53Var3.f39753b.m268d()) {
                        ef5Var.setValue(list);
                    }
                }
                return dc9Var;
            case 13:
                x53 x53Var4 = (x53) obj;
                x53Var4.f39758g.setValue(x53Var4.f39757f);
                return dc9Var;
            case 14:
                x63 x63Var = ((x53) obj).f39752a.f35235g;
                LinkedHashMap linkedHashMap = x63Var.f39822x;
                mg8 mg8Var2 = x63Var.f39809k;
                j39 j39Var = ((i73) mg8Var2.getValue()).f13937a;
                if (j39Var != null) {
                    j39 j39Var2 = !nl8.m7654p0(j39Var.f15651a) ? j39Var : null;
                    if (j39Var2 != null) {
                        ox5 ox5VarM7310r = mr9.m7310r(j39Var2);
                        if (!linkedHashMap.containsKey(ox5VarM7310r)) {
                            j39 j39VarM9709c2 = ((sa6) x63Var.f39800b.f32186i.getValue()).m9709c();
                            if (z14.m12812k(j39VarM9709c2 != null ? mr9.m7310r(j39VarM9709c2) : null, ox5VarM7310r)) {
                                boolean z = ((i73) mg8Var2.getValue()).f13941e;
                                boolean z2 = !z;
                                Boolean boolValueOf = Boolean.valueOf(z);
                                if (!x63Var.f39821w) {
                                    boolValueOf = null;
                                }
                                r63 r63Var = new r63(z2, boolValueOf);
                                linkedHashMap.put(ox5VarM7310r, r63Var);
                                x63Var.m11902b();
                                while (true) {
                                    Object value = mg8Var2.getValue();
                                    i73 i73Var = (i73) value;
                                    long j2 = j;
                                    long j3 = i73Var.f13949m + j2;
                                    l69 l69Var = i73Var.f13938b;
                                    if (l69Var == null) {
                                        lValueOf = null;
                                    } else {
                                        if (!x63Var.f39821w) {
                                            l69Var = null;
                                        }
                                        if (l69Var != null) {
                                            long j4 = l69Var.f19228a + ((long) (!z ? i : -1));
                                            if (j4 < 0) {
                                                j4 = 0;
                                            }
                                            lValueOf = Long.valueOf(j4);
                                        } else {
                                            lValueOf = null;
                                        }
                                    }
                                    boolean z3 = z2;
                                    if (mg8Var2.m7179k(value, i73.m4897a(i73Var, null, null, false, null, z3, true, null, false, false, false, null, null, j3, false, false, false, lValueOf, 59855))) {
                                        e65.m2776G(x63Var.f39799a, null, null, new q72(x63Var, j39Var2, z3, ox5VarM7310r, r63Var, (nn1) null), 3);
                                        return dc9Var;
                                    }
                                    z2 = z3;
                                    j = j2;
                                    dc9Var = dc9Var;
                                    i = 1;
                                }
                            }
                        }
                    }
                }
                return dc9Var;
            case 15:
                x53 x53Var5 = (x53) obj;
                n83 n83Var = (n83) x53Var5.f39762k.getValue();
                j39 j39Var3 = x53Var5.f39757f;
                n83Var.mo25g(j39Var3, (Long) x53Var5.f39763l.getValue(), new v53(x53Var5.f39752a, j39Var3, (byte) 1));
                return dc9Var;
            case 16:
                x53 x53Var6 = (x53) obj;
                e65.m2776G(x53Var6.f39756e, null, null, new uc0(x53Var6.f39752a, null, (byte) 5), 3);
                return dc9Var;
            case 17:
                ((x53) obj).f39754c.m6669y0();
                return dc9Var;
            case 18:
                x53 x53Var7 = (x53) obj;
                hh6 hh6Var = x53Var7.f39755d;
                l86 l86Var = x53Var7.f39754c;
                sa6 sa6Var = (sa6) l86Var.f19399y.f32186i.getValue();
                hh6Var.getClass();
                sa6Var.getClass();
                int i2 = sa6Var.f32008b;
                if (sa6Var.f32012f <= 3000 && i2 > 0 && (j39VarM9709c = sa6Var.m9709c()) != null) {
                    gh6 gh6Var = new gh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b);
                    j39 j39Var4 = (j39) sa6Var.f32007a.get(i2 - 1);
                    gh6 gh6Var2 = new gh6(j39Var4.f15651a, j39Var4.f15652b);
                    if (!gh6Var2.equals(gh6Var)) {
                        hh6Var.f12813b = new fh6(gh6Var, gh6Var2, -1);
                    }
                }
                l86Var.m6662u0();
                return dc9Var;
            case 19:
                l86 l86Var2 = ((x53) obj).f39754c;
                se7 se7Var = l86Var2.f19399y;
                if (((sa6) se7Var.f32186i.getValue()).f32009c == xa6.f40021n) {
                    l86Var2.m6656r0(l86Var2.m6665w() + 1);
                    if (l86Var2.m6668y() && l86Var2.f19384q0) {
                        l86.m6604e0(l86Var2, true, 6);
                    } else if (((sa6) se7Var.f32186i.getValue()).m9709c() != null) {
                        l86.m6606z(l86Var2, ((sa6) se7Var.f32186i.getValue()).f32012f, null, o86.f24996n, 0, l86Var2.f19320K, 42);
                    }
                } else {
                    l86Var2.m6667x0();
                }
                return dc9Var;
            case 20:
                ((x53) obj).m11877b();
                return dc9Var;
            case 21:
                ((x53) obj).f39754c.m6651p();
                return dc9Var;
            case 22:
                u73 u73Var2 = ((x53) obj).f39752a;
                if (((i73) u73Var2.f35238j.f32186i.getValue()).f13947k != null) {
                    u73Var2.m10645u();
                } else {
                    u73Var2.f35235g.m11908h();
                }
                return dc9Var;
            case 23:
                x53 x53Var8 = (x53) obj;
                r39 r39Var = x53Var8.f39760i;
                j39 j39Var5 = x53Var8.f39757f;
                j39Var5.getClass();
                e65.m2776G(r39Var.f29934l, null, null, new q39(r39Var, j39Var5, null, (byte) 1), 3);
                return dc9Var;
            case 24:
                u73 u73Var3 = ((x53) obj).f39752a;
                u73Var3.m10647w();
                vf6 vf6Var2 = u73Var3.f35239k;
                mg8 mg8Var3 = vf6Var2.f36998e;
                if (vf6Var2.m11014a()) {
                    if (((xf6) mg8Var3.getValue()).f40242a != bf6Var) {
                        vf6Var2.m11017d();
                    } else {
                        mg8Var3.m7181m(null, xf6.m12125a((xf6) mg8Var3.getValue(), bf6.f2586j, false, false, null, null, 126));
                        if (!vf6Var2.f37004k) {
                            if (vf6Var2.f37002i != null) {
                                mg8Var3.m7181m(null, xf6.m12125a((xf6) mg8Var3.getValue(), null, false, true, null, null, 79));
                            } else {
                                vf6Var2.m11019f(false, false);
                            }
                        }
                    }
                }
                return dc9Var;
            case 25:
                ((x53) obj).f39764m.setValue(Boolean.TRUE);
                return dc9Var;
            case 26:
                ((l86) obj).m6613F();
                return dc9Var;
            case 27:
                ya3 ya3Var = (ya3) obj;
                mg8 mg8Var4 = ya3Var.f41603e;
                za3 za3Var = (za3) mg8Var4.getValue();
                if (za3Var != null && ya3Var.m12559a(ya3Var.f41606h) && !za3Var.f43069c) {
                    mg8Var4.m7181m(null, za3.m12905a(za3Var, null, null, true, null, 1));
                    long j5 = ya3Var.f41606h;
                    xf8 xf8Var2 = ya3Var.f41607i;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    ya3Var.f41607i = e65.m2776G(ya3Var.f41599a, null, null, new C0121d5(ya3Var, j5, null, (byte) 5), 3);
                }
                return dc9Var;
            case 28:
                ((nj3) obj).m7588u();
                return dc9Var;
            default:
                ((nj3) obj).f23907g.m2946e();
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e03(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f6968p = b;
    }
}
