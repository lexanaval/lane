package p000;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class va3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36805i;

    public /* synthetic */ va3(byte b) {
        this.f36805i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        switch (this.f36805i) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9.f5870a;
            case 1:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, "LANE");
                return dc9.f5870a;
            case 2:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 23.0f;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat);
                    md2.m7147Z0(md2Var, (C0951zm) xa3.f40013e.getValue(), bc1.f2451e, 0.0f, new vl8(1.0f, 0.0f, 0, 0, null, 30), 52);
                    return dc9.f5870a;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            case 3:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9.f5870a;
            case 4:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7100r(o38Var5, jd4.m5641b(mc4.f21781m6, new Object[0]));
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, jd4.m5641b(mc4.f21798n7, new Object[0]));
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                synchronized (sd8.f32154c) {
                    List list = sd8.f32160i;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        ((y73) list.get(i)).mo37c(obj);
                    }
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m567i(1);
                return dc9.f5870a;
            case 9:
                te5 te5Var = (te5) obj;
                long j = 0;
                for (Map.Entry entry : te5Var.m10257a().entrySet()) {
                    if (entry.getValue() instanceof Set) {
                        fv6 fv6Var = (fv6) entry.getKey();
                        Set set = (Set) entry.getValue();
                        String strM6797b = lf3.m6797b(System.currentTimeMillis());
                        if (set.contains(strM6797b)) {
                            Object[] objArr = {strM6797b};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                bf2.m1140k(obj2, "duplicate element: ");
                                return null;
                            }
                            te5Var.m10261e(fv6Var, Collections.unmodifiableSet(hashSet));
                            j++;
                        } else {
                            te5Var.m10260d(fv6Var);
                        }
                    }
                }
                fv6 fv6Var2 = lf3.f19676c;
                if (j == 0) {
                    te5Var.m10260d(fv6Var2);
                } else {
                    te5Var.m10261e(fv6Var2, Long.valueOf(j));
                }
                return null;
            case 10:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4Var.m7191T(3, new va3((byte) 12), new va3((byte) 13), C0823w5.f38210e);
                return dc9.f5870a;
            case 11:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, jd4.m5641b(mc4.f21331I7, new Object[0]));
                return dc9.f5870a;
            case 12:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 13:
                ((Integer) obj).getClass();
                return "home-loading-card";
            case 14:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21738ja, new Object[0]));
                return dc9.f5870a;
            case 15:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m572q(0.82f);
                ar7Var2.m577z(yy4.m12756i(1.0f, 0.0f));
                return dc9.f5870a;
            case 16:
                return ov6.m8185m(((Integer) obj).intValue(), "home-loading-more:");
            case 17:
                ((Integer) obj).getClass();
                return "home-section-loading";
            case 18:
                return ov6.m8185m(((Integer) obj).intValue(), "home-loading-section:");
            case 19:
                ((Integer) obj).getClass();
                return "home-section-loading";
            case 20:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7084b(o38Var9);
                return dc9.f5870a;
            case 21:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7084b(o38Var10);
                return dc9.f5870a;
            case 22:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7084b(o38Var11);
                return dc9.f5870a;
            case 23:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7084b(o38Var12);
                return dc9.f5870a;
            case 24:
                ((rk3) obj).getClass();
                return Boolean.TRUE;
            case 25:
                int iByteValue = ((Byte) obj).byteValue() & 255;
                vv6.m11125k(16);
                String string = Integer.toString(iByteValue, 16);
                string.getClass();
                return nl8.m7659u0(2, string);
            case 26:
                na1 na1Var = (na1) obj;
                na1Var.getClass();
                cm3 cm3Var = (cm3) na1Var.f23473b;
                List listM12028H0 = xb1.m12028H0(cm3Var.f4647a);
                List listM12028H1 = xb1.m12028H0(cm3Var.f4648b);
                na1Var.m7452a(ko3.f18347G, new C0768uo(cm3Var.f4649c, (nn1) null, (byte) 5));
                na1Var.m7452a(hf3.f12677H, new by2(listM12028H0, (nn1) null, (byte) 4));
                na1Var.m7452a(ko3.f18345E, new em3(listM12028H1, null, (byte) 0));
                na1Var.m7452a(ko3.f18344D, new em3(listM12028H1, null, (byte) 1));
                return dc9.f5870a;
            case 27:
                km3 km3Var = (km3) obj;
                km3Var.getClass();
                qt4 qt4Var = w22.f37986a;
                km3Var.f18267l.m99g(bo3.f3011l, new yw1(3, (nn1) null, (byte) 1));
                bo3 bo3Var = km3Var.f18268m;
                hn2 hn2Var = bo3.f3014o;
                bo3Var.m99g(hn2Var, new v22(km3Var, null));
                bo3Var.m99g(hn2Var, new yw1(3, (nn1) null, (byte) 2));
                return dc9.f5870a;
            case 28:
                ((fr5) obj).getClass();
                return dc9.f5870a;
            default:
                obj.getClass();
                return dc9.f5870a;
        }
    }

    public /* synthetic */ va3(Object obj, byte b) {
        this.f36805i = b;
    }
}
