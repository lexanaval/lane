package p000;

import android.view.View;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class md1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22030i;

    public /* synthetic */ md1(byte b) {
        this.f22030i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22030i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21358K4, new Object[0]));
                return dc9Var;
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m567i(1);
                return dc9Var;
            case 2:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, jd4.m5641b(mc4.f21229Ba, new Object[0]));
                return dc9Var;
            case 3:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, jd4.m5641b(mc4.f21619bb, new Object[0]));
                return dc9Var;
            case 4:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7084b(o38Var4);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7093k(o38Var5, 0);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, jd4.m5641b(mc4.f21688g5, new Object[0]));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m567i(1);
                return dc9Var;
            case 9:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                long j = bc1.f2454h;
                ox5 ox5Var = new ox5(fValueOf, new bc1(j));
                Float fValueOf2 = Float.valueOf(0.08f);
                long j2 = bc1.f2451e;
                return u41Var.m10605d(new i30(C0958zt.m13108E(new ox5[]{ox5Var, new ox5(fValueOf2, new bc1(j2)), new ox5(Float.valueOf(0.9f), new bc1(j2)), new ox5(Float.valueOf(1.0f), new bc1(j))}, 0.0f, 14), (byte) 2));
            case 10:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(!nl8.m7654p0(str));
            case 11:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7084b(o38Var8);
                return dc9Var;
            case 12:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7084b(o38Var9);
                return dc9Var;
            case 13:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7084b(o38Var10);
                return dc9Var;
            case 14:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7084b(o38Var11);
                return dc9Var;
            case 15:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7084b(o38Var12);
                return dc9Var;
            case 16:
                o38 o38Var13 = (o38) obj;
                o38Var13.getClass();
                m38.m7084b(o38Var13);
                return dc9Var;
            case 17:
                ((o38) obj).getClass();
                return dc9Var;
            case 18:
                o38 o38Var14 = (o38) obj;
                o38Var14.getClass();
                m38.m7084b(o38Var14);
                return dc9Var;
            case 19:
                o38 o38Var15 = (o38) obj;
                o38Var15.getClass();
                m38.m7084b(o38Var15);
                return dc9Var;
            case 20:
                o38 o38Var16 = (o38) obj;
                o38Var16.getClass();
                m38.m7084b(o38Var16);
                return dc9Var;
            case 21:
                ((Long) obj).getClass();
                return dc9Var;
            case 22:
                ni1 ni1Var = (ni1) obj;
                te4 te4Var = ni1Var instanceof te4 ? (te4) ni1Var : null;
                if (te4Var != null && te4Var.f33839Y) {
                    sy3.m9965b("Apply is called on deactivated node " + ni1Var);
                }
                return dc9Var;
            case 23:
                return Boolean.valueOf(!(((mb5) obj) instanceof si1));
            case 24:
                View view = ((rk9) ((ij1) obj).mo524v0(pk3.f27403a)).f30687a;
                while (view != null) {
                    Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
                    if (tag != null) {
                        return tag;
                    }
                    Object objM5864l = jt4.m5864l(view);
                    view = objM5864l instanceof View ? (View) objM5864l : null;
                }
                return null;
            case 25:
                na1 na1Var = (na1) obj;
                na1Var.getClass();
                km1 km1Var = (km1) na1Var.f23473b;
                ArrayList arrayList = km1Var.f18257b;
                Set set = km1Var.f18256a;
                na1Var.m7452a(fv7.f10102g0, new mm1(na1Var, null, arrayList, set));
                na1Var.m7452a(hf3.f12681L, new nm1(na1Var, null, arrayList, set));
                return dc9Var;
            case 26:
                jm1 jm1Var = (jm1) obj;
                jm1Var.getClass();
                return jm1Var.f16422a.toString();
            case 27:
                return dc9Var;
            case 28:
                oo1 oo1Var = (oo1) obj;
                if (oo1Var instanceof so1) {
                    return (so1) oo1Var;
                }
                return null;
            default:
                o38 o38Var17 = (o38) obj;
                o38Var17.getClass();
                m38.m7089g(o38Var17, jd4.m5641b(mc4.f21378L9, new Object[0]));
                return dc9Var;
        }
    }
}
