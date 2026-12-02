package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lk6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19993i;

    public /* synthetic */ lk6(byte b) {
        this.f19993i = b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ea  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f19993i;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case 1:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 4:
                re9 re9Var = (re9) obj;
                re9Var.getClass();
                return re9Var.f30389g;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((re9) obj).getClass();
                return "participant";
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                d16 d16Var = (d16) obj;
                d16Var.getClass();
                return wv8.m11686e("invite:", d16Var.f5358a);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((d16) obj).getClass();
                return "invitation";
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case 9:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case 10:
                List list = (List) obj;
                list.getClass();
                List listM12043W0 = xb1.m12043W0(list);
                Collections.shuffle(listM12043W0);
                return listM12043W0;
            case 11:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 12:
                jk4 jk4Var = (jk4) obj;
                jk4Var.getClass();
                String str = jk4Var.f16351a;
                return Boolean.valueOf(!(str == null || nl8.m7654p0(str)));
            case 13:
                jk4 jk4Var2 = (jk4) obj;
                jk4Var2.getClass();
                return jk4Var2.f16351a;
            case 14:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                k44Var.f17271a = true;
                return dc9Var;
            case 15:
                jk4 jk4Var3 = (jk4) obj;
                jk4Var3.getClass();
                if (jk4Var3.f16365o == lk4.f19990k) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 16:
                jk4 jk4Var4 = (jk4) obj;
                jk4Var4.getClass();
                gk4 gk4Var = jk4Var4.f16366p;
                if (!gk4Var.f11323a && !gk4Var.f11324b) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 17:
                ((o38) obj).getClass();
                return dc9Var;
            case 18:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7084b(o38Var6);
                return dc9Var;
            case 19:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 20:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 21:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, jd4.m5641b(mc4.f21421O7, new Object[0]));
                m38.m7096n(o38Var7, da7.f5780d);
                return dc9Var;
            case 22:
                List list2 = (List) obj;
                list2.getClass();
                jq6 jq6Var = new jq6();
                jq6Var.f16689a.setValue(new gb2(((Number) list2.get(0)).floatValue()));
                jq6Var.f16690b.setValue(new gb2(((Number) list2.get(1)).floatValue()));
                jq6Var.f16691c.setValue(new gb2(((Number) list2.get(2)).floatValue()));
                jq6Var.m5832a(((Number) list2.get(3)).floatValue());
                return jq6Var;
            case 23:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7102t(o38Var8);
                return dc9Var;
            case 24:
                ((o38) obj).getClass();
                return dc9Var;
            case 25:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7102t(o38Var9);
                return dc9Var;
            case 26:
                ((o38) obj).getClass();
                return dc9Var;
            case 27:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7093k(o38Var10, 0);
                return dc9Var;
            case 28:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7084b(o38Var11);
                return dc9Var;
            default:
                return dc9Var;
        }
    }
}
