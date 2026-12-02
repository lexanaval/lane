package p000;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ui4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35707i;

    public /* synthetic */ ui4(int i, ri4 ri4Var) {
        this.f35707i = (byte) 1;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        lk3 lk3Var;
        byte b = this.f35707i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                List list = (List) obj;
                return new yi4(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 1:
                return dc9Var;
            case 2:
                return dc9Var;
            case 3:
                return dc9Var;
            case 4:
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                return Boolean.valueOf(!nl8.m7654p0(j39Var.f15651a));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                j39 j39Var2 = (j39) obj;
                j39Var2.getClass();
                String lowerCase = j39Var2.f15652b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return new ox5(lowerCase, j39Var2.f15651a);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 9:
                um4 um4Var = (um4) obj;
                um4Var.getClass();
                return um4Var.f35875a + ":" + um4Var.f35879e + ":" + um4Var.f35876b;
            case 10:
                um4 um4Var2 = (um4) obj;
                um4Var2.getClass();
                return um4Var2.f35875a;
            case 11:
                tk4 tk4Var = (tk4) obj;
                tk4Var.getClass();
                return tk4Var.name();
            case 12:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 13:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 14:
                fq4 fq4Var = (fq4) obj;
                fq4Var.getClass();
                return ar4.m557h(fq4Var.f9802a.f8198a);
            case 15:
                ((fq4) obj).getClass();
                return "history-repeat";
            case 16:
                ((o38) obj).getClass();
                return dc9Var;
            case 17:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7084b(o38Var4);
                return dc9Var;
            case 18:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 19:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, jd4.m5641b(mc4.f21361K7, new Object[0]));
                return dc9Var;
            case 20:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7093k(o38Var7, 0);
                return dc9Var;
            case 21:
                ks4 ks4Var = (ks4) obj;
                ks4Var.getClass();
                mr9.m7305m(ks4Var, 't');
                return dc9Var;
            case 22:
                ks4 ks4Var2 = (ks4) obj;
                ks4Var2.getClass();
                mr9.m7305m(ks4Var2, 'T');
                return dc9Var;
            case 23:
                ((gy1) obj).getClass();
                return dc9Var;
            case 24:
                gy1 gy1Var = (gy1) obj;
                gy1Var.getClass();
                mr9.m7305m(gy1Var, ':');
                ((InterfaceC0118d2) gy1Var).mo2192d(new nv0(new k18(dw5.f6782i)));
                mr9.m7312v(gy1Var, "", new ui4((byte) 25));
                return dc9Var;
            case 25:
                gy1 gy1Var2 = (gy1) obj;
                gy1Var2.getClass();
                mr9.m7305m(gy1Var2, '.');
                ((InterfaceC0118d2) gy1Var2).mo2192d(new nv0(new f23()));
                return dc9Var;
            case 26:
                n36 n36Var = (n36) obj;
                if (n36Var.mo669z()) {
                    xu4 xu4Var = n36Var.f23179j;
                    if (!xu4Var.f40908w) {
                        y73 y73VarMo280g = n36Var.f23178i.mo280g();
                        if (n36Var.f23178i.mo1699f() != null) {
                            xu4Var.m12321T0();
                        } else if (y73VarMo280g == null) {
                            xu4Var.f40901p = null;
                            xu4Var.f40902q = null;
                            xu4Var.f40900o = null;
                            xu4Var.m12321T0();
                        } else {
                            xu4Var.f40901p = null;
                            xu4Var.f40902q = null;
                            xu4Var.m12323t0(n36Var, 9223372034707292159L, 0L);
                            xu4Var.f40900o = y73VarMo280g;
                        }
                    }
                }
                return dc9Var;
            case 27:
                n36 n36Var2 = (n36) obj;
                if (n36Var2.mo669z() && (lk3Var = n36Var2.f23180k) != null) {
                    xu4 xu4Var2 = n36Var2.f23179j;
                    xe5 xe5Var = xu4Var2.f40911z;
                    ye5 ye5Var = xe5Var != null ? (ye5) xe5Var.m12116g(lk3Var) : null;
                    if (ye5Var != null) {
                        C0628qx c0628qx = xu4Var2.f40910y;
                        if (c0628qx != null) {
                            c0628qx.m9012e(lk3Var);
                        }
                        xu4Var2.m12320M0(ye5Var);
                        ye5Var.m12611b();
                    }
                }
                return dc9Var;
            case 28:
                ((Long) obj).getClass();
                return dc9Var;
            default:
                fj5 fj5Var = (fj5) obj;
                fj5Var.getClass();
                fj5Var.f9509b = true;
                return dc9Var;
        }
    }

    public /* synthetic */ ui4(byte b) {
        this.f35707i = b;
    }
}
