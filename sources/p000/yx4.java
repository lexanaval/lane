package p000;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yx4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42494i;

    public /* synthetic */ yx4(byte b) {
        this.f42494i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42494i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                fj5 fj5Var = (fj5) obj;
                p91 p91VarM3566a = fk7.m3566a(bv3.class);
                fj5Var.getClass();
                fj5Var.f9514g = p91VarM3566a;
                fj5Var.f9512e = false;
                fj5Var.m3545a(-1);
                fj5Var.f9512e = true;
                fj5Var.f9513f = false;
                fj5Var.f9509b = true;
                return dc9Var;
            case 1:
                fj5 fj5Var2 = (fj5) obj;
                p91 p91VarM3566a2 = fk7.m3566a(bv3.class);
                fj5Var2.getClass();
                fj5Var2.f9514g = p91VarM3566a2;
                fj5Var2.f9512e = false;
                fj5Var2.m3545a(-1);
                fj5Var2.f9512e = true;
                fj5Var2.f9513f = false;
                fj5Var2.f9509b = true;
                return dc9Var;
            case 2:
                fj5 fj5Var3 = (fj5) obj;
                p91 p91VarM3566a3 = fk7.m3566a(ru3.class);
                fj5Var3.getClass();
                fj5Var3.f9514g = p91VarM3566a3;
                fj5Var3.f9512e = false;
                fj5Var3.m3545a(-1);
                fj5Var3.f9512e = true;
                fj5Var3.f9513f = false;
                fj5Var3.f9509b = true;
                return dc9Var;
            case 3:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                z64[] z64VarArr = m38.f20786a;
                o38Var.mo1515a(l38.f19087q, dc9Var);
                return dc9Var;
            case 4:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                z64[] z64VarArr2 = m38.f20786a;
                o38Var2.mo1515a(l38.f19087q, dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                z64[] z64VarArr3 = m38.f20786a;
                o38Var3.mo1515a(l38.f19087q, dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21558X9, new Object[0]));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.TRUE;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                m38.m7102t((o38) obj);
                return dc9Var;
            case 9:
                z64[] z64VarArr4 = m38.f20786a;
                ((o38) obj).mo1515a(l38.f19095y, dc9Var);
                return dc9Var;
            case 10:
                tx5 tx5Var = (tx5) obj;
                return tc5.m10169l("[", tx5Var.f34824b, ", ", tx5Var.f34825c, ")");
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return tc5.m10173p(new StringBuilder("  "), ((fv6) entry.getKey()).f10069a, " = ", value instanceof byte[] ? r00.m9069U((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            case 12:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 13:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17273c = false;
                return dc9Var;
            case 14:
                kr1 kr1Var = (kr1) obj;
                kr1Var.getClass();
                return new di5(ds7.m2503v(kr1Var));
            case 15:
                return new di0(ds7.m2503v((kr1) obj));
            case 16:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 17:
                qi5 qi5Var = (qi5) obj;
                qi5Var.getClass();
                return Integer.valueOf(qi5Var.f28868j.f29492a);
            case 18:
                fj5 fj5Var4 = (fj5) obj;
                fj5Var4.getClass();
                fj5Var4.f9510c = true;
                return dc9Var;
            case 19:
                qi5 qi5Var2 = (qi5) obj;
                qi5Var2.getClass();
                ti5 ti5Var = qi5Var2.f28869k;
                if (ti5Var == null || ti5Var.f33996n.f28969a != qi5Var2.f28868j.f29492a) {
                    return null;
                }
                return ti5Var;
            case 20:
                qi5 qi5Var3 = (qi5) obj;
                qi5Var3.getClass();
                ti5 ti5Var2 = qi5Var3.f28869k;
                if (ti5Var2 == null || ti5Var2.f33996n.f28969a != qi5Var3.f28868j.f29492a) {
                    return null;
                }
                return ti5Var2;
            case 21:
                ((kr1) obj).getClass();
                return new ji5();
            case 22:
                qi5 qi5Var4 = (qi5) obj;
                qi5Var4.getClass();
                return qi5Var4.f28869k;
            case 23:
                qi5 qi5Var5 = (qi5) obj;
                qi5Var5.getClass();
                if (!(qi5Var5 instanceof ti5)) {
                    return null;
                }
                C0617qm c0617qm = ((ti5) qi5Var5).f33996n;
                return c0617qm.m8750a(c0617qm.f28969a);
            case 24:
                return op2.m8099d(x11.m11780Q(700, 0, null, 6), 2);
            case 25:
                qi5 qi5Var6 = ((bi5) ((InterfaceC0180es) obj).mo6383d()).f2691j;
                qi5Var6.getClass();
                int i = qi5.f28866m;
                for (qi5 qi5Var7 : s85.m9669p((yh1) qi5Var6)) {
                }
                return null;
            case 26:
                return op2.m8100e(x11.m11780Q(700, 0, null, 6), 2);
            case 27:
                return ((bi5) obj).f2695n;
            case 28:
                fj5 fj5Var5 = (fj5) obj;
                fj5Var5.getClass();
                fj5Var5.f9509b = true;
                return dc9Var;
            default:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
        }
    }
}
