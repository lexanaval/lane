package p000;

import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tz6 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f34906p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tz6(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f34906p = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str;
        Object value;
        Object value2;
        e18 e18Var;
        f08 f08Var;
        f08 f08Var2;
        Object value3;
        j74 j74VarM6878u;
        Integer numM3212a;
        byte b = this.f34906p;
        boolean z = false;
        String strM7661w0 = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41330j;
        switch (b) {
            case 0:
                qz6 qz6Var = (qz6) obj;
                qz6Var.getClass();
                ((zz6) obj2).m13197z(qz6Var);
                return dc9Var;
            case 1:
                return ((ig9) obj2).m5084i((nn1) obj);
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                n57 n57Var = (n57) obj2;
                n57Var.getClass();
                y57 y57Var = n57Var.f23295a;
                y57Var.getClass();
                mg8 mg8Var = y57Var.f41359h;
                mg8Var.m7181m(null, z57.m12890a((z57) mg8Var.getValue(), false, false, null, null, null, false, null, null, null, 0, nl8.m7637J0(200, str2), null, false, false, null, null, false, false, false, false, 1047551));
                return dc9Var;
            case 3:
                b45 b45Var = (b45) obj;
                b45Var.getClass();
                b87 b87Var = (b87) obj2;
                b87Var.getClass();
                x77 x77Var = b87Var.f2272b;
                x77Var.getClass();
                x77Var.m11925m(b45Var, false);
                return dc9Var;
            case 4:
                b45 b45Var2 = (b45) obj;
                b45Var2.getClass();
                b87 b87Var2 = (b87) obj2;
                b87Var2.getClass();
                x77 x77Var2 = b87Var2.f2272b;
                x77Var2.getClass();
                x77Var2.m11925m(b45Var2, true);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str3 = (String) obj;
                str3.getClass();
                o77 o77Var = (o77) obj2;
                o77Var.getClass();
                x77 x77Var3 = o77Var.f24946b.f2272b;
                x77Var3.getClass();
                if (x77Var3.m11913a()) {
                    mg8 mg8Var2 = x77Var3.f39907j;
                    mg8Var2.m7181m(null, y77.m12491a((y77) mg8Var2.getValue(), str3, null, null, null, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 2064381));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str4 = (String) obj;
                str4.getClass();
                o77 o77Var2 = (o77) obj2;
                o77Var2.getClass();
                x77 x77Var4 = o77Var2.f24946b.f2272b;
                mg8 mg8Var3 = x77Var4.f39907j;
                if (x77Var4.m11913a()) {
                    String strM7661w1 = nl8.m7661w0(str4, "@");
                    if (!strM7661w1.equals(((y77) mg8Var3.getValue()).f41461c)) {
                        x77Var4.m11914b();
                        mg8Var3.m7181m(null, y77.m12491a((y77) mg8Var3.getValue(), null, strM7661w1, null, null, null, null, null, false, false, false, false, null, null, a87.f362i, null, false, false, null, 2047995));
                        C0561p3 c0561p3 = ((y77) mg8Var3.getValue()).f41459a;
                        if (c0561p3 != null && (str = c0561p3.f26707b) != null) {
                            strM7661w0 = nl8.m7661w0(str, "@");
                        }
                        if (!strM7661w1.equals(strM7661w0) && ((y77) mg8Var3.getValue()).m12495e() == null) {
                            x77Var4.m11920h();
                        }
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str5 = (String) obj;
                str5.getClass();
                o77 o77Var3 = (o77) obj2;
                o77Var3.getClass();
                x77 x77Var5 = o77Var3.f24946b.f2272b;
                x77Var5.getClass();
                if (x77Var5.m11913a()) {
                    mg8 mg8Var4 = x77Var5.f39907j;
                    mg8Var4.m7181m(null, y77.m12491a((y77) mg8Var4.getValue(), null, null, str5, null, null, null, null, false, false, false, false, null, null, null, null, false, false, null, 2064375));
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yp0 yp0Var = (yp0) obj;
                yp0Var.getClass();
                ca7 ca7Var = (ca7) obj2;
                ca7Var.getClass();
                ca7Var.f3988h.m10639j(yp0Var);
                return dc9Var;
            case 9:
                yp0 yp0Var2 = (yp0) obj;
                yp0Var2.getClass();
                ca7 ca7Var2 = (ca7) obj2;
                ca7Var2.getClass();
                ca7Var2.f3988h.m10639j(yp0Var2);
                return dc9Var;
            case 10:
                return ((ig9) obj2).m5082f((nn1) obj);
            case 11:
                String str6 = (String) obj;
                str6.getClass();
                return ld0.m6760m((id0) obj2, str6);
            case 12:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                mi7 mi7Var = ((oi7) ((bi7) obj2)).f25506b;
                mi7Var.getClass();
                mi7Var.m7195d(new uz6((byte) 4, zBooleanValue));
                return dc9Var;
            case 13:
                String str7 = (String) obj;
                str7.getClass();
                mi7 mi7Var2 = ((oi7) ((bi7) obj2)).f25506b;
                mi7Var2.getClass();
                mi7Var2.m7195d(new s87(str7, (byte) 2));
                return dc9Var;
            case 14:
                String str8 = (String) obj;
                str8.getClass();
                mi7 mi7Var3 = ((oi7) ((bi7) obj2)).f25506b;
                mi7Var3.getClass();
                mi7Var3.m7195d(new s87(str8, (byte) 1));
                return dc9Var;
            case 15:
                xh7 xh7Var = (xh7) obj2;
                xh7Var.getClass();
                return xh7Var.m12160a(new th7(xh7Var, null, (byte) 1), new C0768uo(2, (nn1) null, (byte) 8), (nn1) obj);
            case 16:
                String str9 = (String) obj;
                str9.getClass();
                zm7 zm7Var = (zm7) obj2;
                zm7Var.getClass();
                zm7Var.m13062t(new my6(zm7Var, str9, (byte) 12));
                return dc9Var;
            case 17:
                List list = (List) obj;
                list.getClass();
                ((r49) obj2).m9202a(list);
                return dc9Var;
            case 18:
                String str10 = (String) obj;
                str10.getClass();
                ((j18) obj2).m5472u(str10);
                return dc9Var;
            case 19:
                jz7 jz7Var = (jz7) obj;
                jz7Var.getClass();
                j18 j18Var = (j18) obj2;
                j18Var.getClass();
                mg8 mg8Var5 = j18Var.f15537c;
                do {
                    value = mg8Var5.getValue();
                } while (!mg8Var5.m7179k(value, e18.m2729a((e18) value, null, jz7Var, null, null, null, null, null, null, null, null, 2045)));
                return dc9Var;
            case 20:
                g08 g08Var = (g08) obj;
                g08Var.getClass();
                j18 j18Var2 = (j18) obj2;
                j18Var2.getClass();
                mg8 mg8Var6 = j18Var2.f15537c;
                if (((e18) mg8Var6.getValue()).f7026c != g08Var) {
                    e18 e18Var2 = (e18) mg8Var6.getValue();
                    do {
                        value2 = mg8Var6.getValue();
                        e18Var = (e18) value2;
                        f08Var = e18Var.f7027d;
                        f08Var2 = f08.f8671j;
                    } while (!mg8Var6.m7179k(value2, (f08Var != f08Var2 || nl8.m7654p0(e18Var.f7024a)) ? e18.m2729a(e18Var, null, null, g08Var, null, null, null, null, null, null, null, 2043) : e18.m2729a(e18Var, null, null, g08Var, null, d18.f5363j, null, wn2.f38991i, null, null, null, 1835)));
                    f08 f08Var3 = e18Var2.f7027d;
                    String str11 = e18Var2.f7024a;
                    if (f08Var3 == f08Var2 && !nl8.m7654p0(str11)) {
                        mg8 mg8Var7 = j18Var2.f15538d;
                        do {
                            value3 = mg8Var7.getValue();
                        } while (!mg8Var7.m7179k(value3, new m08(nl8.m7639L0(str11).toString(), f08Var2, g08Var, ((m08) value3).f20649d + 1)));
                    }
                }
                return dc9Var;
            case 21:
                ih8 ih8Var = (ih8) obj;
                ih8Var.getClass();
                ai8 ai8Var = (ai8) obj2;
                ai8Var.getClass();
                xh8 xh8Var = ai8Var.f873d;
                mg8 mg8Var8 = xh8Var.f40325h;
                if (!xh8Var.f40338u && !((yh8) mg8Var8.getValue()).f41888a && !((yh8) mg8Var8.getValue()).f41892e && ih8Var != ((yh8) mg8Var8.getValue()).f41891d) {
                    xh8Var.m12170f(new oh8(xh8Var, ih8Var, null, (byte) 1), false);
                }
                return dc9Var;
            case 22:
                return ((lb0) obj2).m6681b((nn1) obj);
            case 23:
                return ((lb0) obj2).m6680a((nn1) obj);
            case 24:
                long j = ((nq5) obj).f24231a;
                zr8 zr8Var = (zr8) obj2;
                zr8Var.getClass();
                fs8 fs8Var = (fs8) z14.m12822v(zr8Var, gs8.f11757a);
                if (fs8Var != null) {
                    e65.m2776G(zr8Var.m7465b1(), null, null, new C0631r(zr8Var, j, fs8Var, new yr8(zr8Var, j), (nn1) null, (byte) 14), 3);
                }
                return dc9Var;
            case 25:
                ((sr8) obj2).f32771b.m8393a((y73) obj);
                return dc9Var;
            case 26:
                KeyEvent keyEvent = ((k74) obj).f17392a;
                au8 au8Var = (au8) obj2;
                cx8 cx8Var = au8Var.f1706f;
                boolean z2 = au8Var.f1704d;
                pe1 pe1Var = (!i15.m4842l(keyEvent) || (numM3212a = au8Var.f1709i.m3212a(keyEvent)) == null) ? null : new pe1(1, new StringBuilder().appendCodePoint(numM3212a.intValue()).toString());
                if (pe1Var != null) {
                    if (z2) {
                        au8Var.m629a(zl5.m13004D(pe1Var));
                        cx8Var.f5255a = null;
                        z = true;
                    }
                } else if (ds7.m2468J(keyEvent) == 2 && (j74VarM6878u = x11.f39563l.m6878u(keyEvent)) != null && (!j74VarM6878u.f15857i || z2)) {
                    xj7 xj7Var = new xj7();
                    xj7Var.f40405i = true;
                    iv7 iv7Var = new iv7(j74VarM6878u, au8Var, xj7Var, (byte) 5);
                    bw8 bw8Var = au8Var.f1703c;
                    nu8 nu8Var = new nu8(bw8Var, au8Var.f1707g, au8Var.f1701a.m9871d(), cx8Var);
                    iv7Var.mo37c(nu8Var);
                    boolean zM2610c = dx8.m2610c(nu8Var.f24414f, bw8Var.f3362b);
                    C0699st c0699st = nu8Var.f24415g;
                    if (!zM2610c || !z14.m12812k(c0699st, bw8Var.f3361a)) {
                        au8Var.f1710j.mo37c(bw8.m1360a(bw8Var, c0699st, nu8Var.f24414f, 4));
                    }
                    au8Var.f1708h.f41656e = true;
                    z = xj7Var.f40405i;
                }
                return Boolean.valueOf(z);
            case 27:
                yd1 yd1Var = (yd1) obj;
                yd1Var.getClass();
                ((q19) obj2).mo1503d(yd1Var);
                return dc9Var;
            case 28:
                String str12 = (String) obj;
                str12.getClass();
                ((q19) obj2).mo1501b(str12);
                return dc9Var;
            default:
                pd4 pd4Var = (pd4) obj;
                pd4Var.getClass();
                return ((c39) obj2).m1537S(pd4Var);
        }
    }
}
