package p000;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: renamed from: x1 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0856x1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39536i;

    public /* synthetic */ C0856x1(byte b) {
        this.f39536i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        byte b = this.f39536i;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                vt6 vt6Var = (vt6) obj;
                if (vt6Var != null && vt6Var.f37559a == 2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 1:
            case 2:
                return dc9Var;
            case 3:
                ((o38) obj).getClass();
                return dc9Var;
            case 4:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("DELETE FROM activity_checkpoint");
                try {
                    qu7VarMo2194W.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W.close();
                }
            case 9:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("DELETE FROM activity_event");
                try {
                    qu7VarMo2194W2.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W2.close();
                }
            case 10:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 11:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17271a = true;
                k44Var.f17272b = false;
                return dc9Var;
            case 12:
                return Long.valueOf(ce7.f4136j.mo1132g(0L, ((Long) obj).longValue() + 1));
            case 13:
                C0716t9 c0716t9 = (C0716t9) obj;
                c0716t9.getClass();
                return c0716t9.f33562a;
            case 14:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21263E, new Object[0]));
                return dc9Var;
            case 15:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 16:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 17:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21256D7, new Object[0]));
                m38.m7096n(o38Var4, da7.f5780d);
                return dc9Var;
            case 18:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 19:
                return Float.valueOf(((Float) obj).floatValue() / 2.0f);
            case 20:
                return Boolean.TRUE;
            case 21:
                ((Integer) obj).getClass();
                return Float.valueOf(Float.NaN);
            case 22:
                return Boolean.TRUE;
            case 23:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17273c = true;
                k44Var2.f17271a = true;
                return dc9Var;
            case 24:
                return Boolean.TRUE;
            case 25:
                return Boolean.valueOf(qu4.m8961q((h38) obj));
            case 26:
                return (i56) obj;
            case 27:
                ij1 ij1Var = (ij1) obj;
                ij1Var.mo524v0(AbstractC0097ck.f4512a);
                return ((Context) ij1Var.mo524v0(AbstractC0097ck.f4513b)).getResources();
            case 28:
                return Boolean.valueOf(qu4.m8961q((h38) obj));
            default:
                z64[] z64VarArr = m38.f20786a;
                ((o38) obj).mo1515a(l38.f19095y, dc9Var);
                return dc9Var;
        }
    }
}
