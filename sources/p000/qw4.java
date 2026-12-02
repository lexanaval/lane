package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29465i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f29466j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f29467k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f29468l;

    public /* synthetic */ qw4(c98 c98Var, ev2 ev2Var, ev2 ev2Var2, ev2 ev2Var3) {
        this.f29465i = (byte) 22;
        this.f29466j = c98Var;
        this.f29468l = ev2Var;
        this.f29467k = ev2Var2;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0384  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x021a  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        uj7 uj7VarMo2090n;
        uj7 uj7VarMo2090n2;
        Object obj;
        Iterator it;
        Object next;
        int iAbs;
        Object next2;
        int iAbs2;
        byte b = this.f29465i;
        z = false;
        int i = 0;
        z = false;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f29468l;
        Object obj3 = this.f29467k;
        Object obj4 = this.f29466j;
        switch (b) {
            case 0:
                fy4.m3725K((xi5) obj4, (C0715t8) obj2, (ef5) obj3, "lane_likes", new C0563p5(EnumC0309i9.f14079k));
                return dc9Var;
            case 1:
                aw3 aw3Var = (aw3) obj2;
                xi5 xi5Var = (xi5) obj4;
                ef5 ef5Var = (ef5) obj3;
                if (((pv3) ef5Var.getValue()).f27933o) {
                    jv3 jv3Var = ((pv3) ef5Var.getValue()).f27920b;
                    if (jv3Var == null) {
                        jv3Var = jv3.SPOTIFY;
                    }
                    if (aw3Var.m657E(jv3Var)) {
                        xi5Var.m12194b(new gx4((byte) 11), new dt3(jv3Var.name()));
                    }
                } else {
                    aw3Var.m661a();
                }
                return dc9Var;
            case 2:
                return Boolean.valueOf(fy4.m3778t0((xi5) obj4, (String) obj2, (String) obj3, null, null));
            case 3:
                im5 im5Var = (im5) obj2;
                xj7 xj7Var = (xj7) obj3;
                ar7 ar7Var = im5.f14782f0;
                ((y73) obj4).mo37c(ar7Var);
                boolean zM12812k = z14.m12812k(im5Var.f14802R, ar7Var.f1567w);
                byte b2 = im5Var.f14805U != ar7Var.f1568x ? (byte) 1 : (byte) 0;
                cr4 cr4VarMo6028a = ar7Var.f1567w.mo6028a(ar7Var.f1570z, ar7Var.f1548C, ar7Var.f1547B);
                ar7Var.f1552G = cr4VarMo6028a;
                boolean zM12812k2 = z14.m12812k(im5Var.f14804T, cr4VarMo6028a != null ? cr4VarMo6028a.mo2090n() : null);
                xj7Var.f40405i = !zM12812k2;
                if (!zM12812k || b2 != 0 || !zM12812k2) {
                    im5Var.f14802R = ar7Var.f1567w;
                    im5Var.f14805U = ar7Var.f1568x;
                    cr4 cr4Var = ar7Var.f1552G;
                    uj7 uj7Var = uj7.f35798e;
                    if (cr4Var == null || (uj7VarMo2090n = cr4Var.mo2090n()) == null) {
                        uj7VarMo2090n = uj7Var;
                    }
                    im5Var.f14804T = uj7VarMo2090n;
                    cr4 cr4Var2 = ar7Var.f1552G;
                    if (cr4Var2 != null && (uj7VarMo2090n2 = cr4Var2.mo2090n()) != null) {
                        t04 t04VarM4792z0 = hz0.m4792z0(uj7VarMo2090n2);
                        uj7Var = new uj7(t04VarM4792z0.f33180a, t04VarM4792z0.f33181b, t04VarM4792z0.f33182c, t04VarM4792z0.f33183d);
                    }
                    im5Var.f14803S = uj7Var;
                    if (im5Var.f14806V && (b2 != 0 || (im5Var.f14805U && !zM12812k))) {
                        im5Var.f14787C.m10211I();
                    }
                }
                im5Var.f14806V = true;
                return dc9Var;
            case 4:
                e93 e93Var = (e93) obj4;
                jc8 jc8Var = (jc8) obj2;
                tu5 tu5Var = (tu5) obj3;
                if (e93Var != null) {
                    jc8Var.m5583a(jc8Var.m5585c(e93Var) - jc8Var.f16049t);
                }
                List listM6294q = kg3.m6294q(jc8Var, null, jc8Var.f16049t, null);
                mi1 mi1Var = (mi1) xb1.m12068s0(listM6294q);
                Integer num = mi1Var != null ? mi1Var.f22260b : null;
                List listMo2692b = tu5Var.mo2692b(num);
                if (num != null && !listMo2692b.isEmpty()) {
                    listMo2692b = xb1.m12073x0(zl5.m13004D(new mi1(((mi1) xb1.m12058i0(listMo2692b)).f22259a, null, num)), xb1.m12053d0(listMo2692b, 1));
                }
                return new li1(xb1.m12073x0(listM6294q, listMo2692b), tu5Var.mo2693c());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                long j = ((bc1) ((jg8) obj4).getValue()).f2457a;
                return zl5.m13005E(((ef5) obj3).getValue(), Integer.valueOf((int) (((Number) ((C0585pr) obj2).m8478e()).floatValue() * 5.0f)), Integer.valueOf((int) (bc1.m1010h(j) * 16.0f)), Integer.valueOf((int) (bc1.m1009g(j) * 16.0f)), Integer.valueOf((int) (bc1.m1007e(j) * 16.0f)));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                l86 l86Var = (l86) obj4;
                String str = (String) obj3;
                if (z14.m12812k(l86Var.f19355c.getValue(), (String) obj2) && z14.m12812k(l86Var.f19359e.m10105h(), str)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ox5 ox5Var = (ox5) obj4;
                xc6 xc6Var = (xc6) obj3;
                if (ox5Var != null && (obj = this.f29468l) != null) {
                    xc6Var.getClass();
                    vc6 vc6Var = (vc6) xb1.m12068s0(xc6Var.m12090c());
                    if (vc6Var != null && z14.m12812k(vc6Var.f36855b, ox5Var) && !z14.m12812k(vc6Var.f36856c, obj)) {
                        xc6Var.f40113c.setValue(xb1.m12074y0(xb1.m12054e0(xc6Var.m12090c()), vc6.m10999a(vc6Var, obj, 0.0f, 0.0f, 0.0f, 0.0f, 123)));
                    }
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ef5 ef5Var2 = (ef5) obj2;
                String str2 = ((zc6) obj4).f43151a;
                if (str2.equals((String) ((ef5) obj3).getValue())) {
                    ((y73) ef5Var2.getValue()).mo37c(str2);
                }
                return dc9Var;
            case 9:
                ((md6) obj4).m7163v();
                ((l86) obj2).m6647n();
                ((w73) obj3).mo240b();
                return dc9Var;
            case 10:
                pe6 pe6Var = (pe6) obj4;
                ef5 ef5Var3 = (ef5) obj3;
                int i2 = -1;
                if (((qe6) ((jg8) obj2).getValue()) == null) {
                    Long l = (Long) ef5Var3.getValue();
                    long jLongValue = l != null ? l.longValue() : -1L;
                    ArrayList arrayList = pe6Var.f27196a;
                    if (pe6Var.f27197b && jLongValue >= 0) {
                        int size = arrayList.size();
                        while (i < size) {
                            int i3 = ((size - i) / 2) + i;
                            Long l2 = ((ue6) arrayList.get(i3)).f35563b;
                            if (l2 == null) {
                                fr2.m3618q("Required value was null.");
                                return null;
                            }
                            if (l2.longValue() <= jLongValue) {
                                i = i3 + 1;
                            } else {
                                size = i3;
                            }
                        }
                        int i4 = i - 1;
                        ue6 ue6Var = (ue6) xb1.m12061l0(i4, arrayList);
                        Long l3 = ue6Var != null ? ue6Var.f35564c : null;
                        if (l3 == null || jLongValue < l3.longValue()) {
                            i2 = i4;
                        } else {
                            for (int i5 = i - 2; -1 < i5; i5--) {
                                Long l4 = ((ue6) arrayList.get(i5)).f35564c;
                                if (l4 != null && jLongValue < l4.longValue()) {
                                    i2 = i5;
                                }
                            }
                        }
                    }
                }
                return Integer.valueOf(i2);
            case 11:
                jg8 jg8Var = (jg8) obj2;
                ef5 ef5Var4 = (ef5) obj3;
                if (((yi4) obj4).f41921j.mo2590a() || ((Float) ef5Var4.getValue()) != null || ((Number) jg8Var.getValue()).floatValue() > 0.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                w73 w73Var = (w73) obj2;
                y73 y73Var = (y73) obj3;
                if (((nk6) obj4).f24002f) {
                    w73Var.mo240b();
                } else {
                    y73Var.mo37c(Boolean.FALSE);
                }
                return dc9Var;
            case 13:
                yi4 yi4Var = (yi4) obj4;
                ef5 ef5Var5 = (ef5) obj3;
                int i6 = yi4Var.m12646j().f30569o;
                Integer num2 = ((mq5) obj2).f22627a;
                if (num2 != null) {
                    if (!((List) ef5Var5.getValue()).contains(Integer.valueOf(num2.intValue()))) {
                        num2 = null;
                    }
                    if (num2 == null) {
                        it = ((List) ef5Var5.getValue()).iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                iAbs = Math.abs(((Number) next).intValue() - yi4Var.m12644h());
                                do {
                                    next2 = it.next();
                                    iAbs2 = Math.abs(((Number) next2).intValue() - yi4Var.m12644h());
                                    if (iAbs > iAbs2) {
                                        next = next2;
                                        iAbs = iAbs2;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        num2 = (Integer) next;
                    }
                } else {
                    it = ((List) ef5Var5.getValue()).iterator();
                    if (it.hasNext()) {
                        next = null;
                    } else {
                        next = it.next();
                        if (it.hasNext()) {
                            iAbs = Math.abs(((Number) next).intValue() - yi4Var.m12644h());
                            do {
                                next2 = it.next();
                                iAbs2 = Math.abs(((Number) next2).intValue() - yi4Var.m12644h());
                                if (iAbs > iAbs2) {
                                    next = next2;
                                    iAbs = iAbs2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    num2 = (Integer) next;
                }
                if (num2 == null || num2.intValue() >= i6) {
                    return null;
                }
                return num2;
            case 14:
                jk4 jk4Var = (jk4) obj4;
                y73 y73Var2 = (y73) obj2;
                if (!((rq6) ((ef5) obj3).getValue()).f31008a) {
                    String str3 = jk4Var.f16357g;
                    Object obj5 = nl8.m7654p0(str3) ? null : str3;
                    if (obj5 != null) {
                        y73Var2.mo37c(obj5);
                    }
                }
                return dc9Var;
            case 15:
                kz2 kz2Var = (kz2) obj4;
                w73 w73Var2 = (w73) obj2;
                if (!((rq6) ((ef5) obj3).getValue()).f31008a) {
                    kz2.m6429a(kz2Var);
                    w73Var2.mo240b();
                }
                return dc9Var;
            case 16:
                ((y73) obj4).mo37c(new qh5((y73) obj2, (es6) obj3, (byte) 25));
                return dc9Var;
            case 17:
                w73 w73Var3 = (w73) obj4;
                ef5 ef5Var6 = (ef5) obj3;
                hy5 hy5Var = (hy5) obj2;
                if (((Boolean) ef5Var6.getValue()).booleanValue()) {
                    hy5Var.m4728i(hy5Var.m4727h() + 1);
                    ef5Var6.setValue(Boolean.FALSE);
                }
                w73Var3.mo240b();
                return dc9Var;
            case 18:
                n57 n57Var = (n57) obj2;
                ef5 ef5Var7 = (ef5) obj3;
                if (((z57) obj4).f42936f) {
                    ef5Var7.setValue(Boolean.TRUE);
                } else {
                    n57Var.f23295a.m12445j();
                }
                return dc9Var;
            case 19:
                gs1 gs1Var = (gs1) obj4;
                b87 b87Var = (b87) obj2;
                w73 w73Var4 = (w73) obj3;
                if (gs1Var.f11704b.f32186i.getValue() != null) {
                    gs1Var.m4264a(null);
                } else {
                    x77 x77Var = b87Var.f2272b;
                    mg8 mg8Var = x77Var.f39907j;
                    if (((y77) mg8Var.getValue()).f41479u != null) {
                        x77Var.m11916d();
                    } else if (!((y77) mg8Var.getValue()).f41468j) {
                        if (((y77) mg8Var.getValue()).m12493c()) {
                            mg8Var.m7181m(null, y77.m12491a((y77) mg8Var.getValue(), null, null, null, null, null, null, null, false, false, false, false, null, null, null, null, true, false, null, 1966079));
                        } else {
                            w73Var4.mo240b();
                        }
                    }
                }
                return dc9Var;
            case 20:
                return Float.valueOf(nv4.m7751j(((v27) obj4).m10937a(((iy5) obj3).m5328h()) / ((Long) obj2).longValue(), 0.0f, 1.0f));
            case 21:
                zo1 zo1Var = (zo1) obj2;
                c98 c98Var = (c98) obj3;
                if (((Boolean) ((c98) obj4).f3935c.mo37c(d98.f5743j)).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 9), 3);
                }
                return Boolean.TRUE;
            case 22:
                c98 c98Var2 = (c98) obj4;
                c98Var2.f3938f = (ev2) obj2;
                c98Var2.f3939g = (ev2) obj3;
                return dc9Var;
            case 23:
                ((q19) ((ef5) obj3).getValue()).mo1505f();
                ((y73) ((ef5) obj2).getValue()).mo37c(((pd4) obj4).f27141d);
                return dc9Var;
            case 24:
                s29.m9565i((bz0) obj4, (qe8) obj2, (ef5) obj3, new sk8((byte) 26));
                return dc9Var;
            case 25:
                AbstractC0041b0 abstractC0041b0 = (AbstractC0041b0) obj4;
                abstractC0041b0.removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC0691sl) obj2);
                qr4.m8917t(abstractC0041b0).f18601a.remove((px7) obj3);
                return dc9Var;
            default:
                Object string = nl8.m7639L0((String) ((ef5) obj3).getValue()).toString();
                Boolean bool = (Boolean) ((ef5) obj2).getValue();
                bool.booleanValue();
                ((m83) obj4).mo5o(string, bool);
                return dc9Var;
        }
    }

    public /* synthetic */ qw4(aw3 aw3Var, xi5 xi5Var, ef5 ef5Var) {
        this.f29465i = (byte) 1;
        this.f29468l = aw3Var;
        this.f29466j = xi5Var;
        this.f29467k = ef5Var;
    }

    public /* synthetic */ qw4(byte b, ef5 ef5Var, Object obj, Object obj2) {
        this.f29465i = b;
        this.f29466j = obj;
        this.f29467k = ef5Var;
        this.f29468l = obj2;
    }

    public /* synthetic */ qw4(Object obj, Object obj2, Object obj3, byte b) {
        this.f29465i = b;
        this.f29466j = obj;
        this.f29468l = obj2;
        this.f29467k = obj3;
    }
}
