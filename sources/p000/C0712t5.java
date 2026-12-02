package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: t5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0712t5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33382i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f33383j;

    public /* synthetic */ C0712t5(Object obj, String str, byte b) {
        this.f33382i = b;
        this.f33383j = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) throws Exception {
        byte b = this.f33382i;
        boolean z = false;
        C0452m5 c0452m5 = null;
        dc9 dc9Var = dc9.f5870a;
        String str = this.f33383j;
        switch (b) {
            case 0:
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                qu7 qu7VarMo2194W = ku7Var.mo2194W("SELECT * FROM activity_event WHERE ownerKey = ? ORDER BY sequence, eventId");
                try {
                    qu7VarMo2194W.mo2572x(1, str);
                    int iM8856o = qp4.m8856o(qu7VarMo2194W, "eventId");
                    int iM8856o2 = qp4.m8856o(qu7VarMo2194W, "ownerKey");
                    int iM8856o3 = qp4.m8856o(qu7VarMo2194W, "sequence");
                    int iM8856o4 = qp4.m8856o(qu7VarMo2194W, "payload");
                    ArrayList arrayList = new ArrayList();
                    while (qu7VarMo2194W.mo2568U()) {
                        arrayList.add(new C0564p6(qu7VarMo2194W.getLong(iM8856o3), qu7VarMo2194W.mo2567G(iM8856o), qu7VarMo2194W.mo2567G(iM8856o2), qu7VarMo2194W.mo2567G(iM8856o4)));
                    }
                    qu7VarMo2194W.close();
                    return arrayList;
                } catch (Throwable th) {
                    qu7VarMo2194W.close();
                    throw th;
                }
            case 1:
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                qu7 qu7VarMo2194W2 = ku7Var2.mo2194W("SELECT * FROM activity_checkpoint WHERE ownerKey = ?");
                try {
                    qu7VarMo2194W2.mo2572x(1, str);
                    int iM8856o5 = qp4.m8856o(qu7VarMo2194W2, "ownerKey");
                    int iM8856o6 = qp4.m8856o(qu7VarMo2194W2, "payload");
                    if (qu7VarMo2194W2.mo2568U()) {
                        c0452m5 = new C0452m5(qu7VarMo2194W2.mo2567G(iM8856o5), qu7VarMo2194W2.mo2567G(iM8856o6));
                        break;
                    }
                    return c0452m5;
                } finally {
                    qu7VarMo2194W2.close();
                }
            case 2:
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                qu7 qu7VarMo2194W3 = ku7Var3.mo2194W("DELETE FROM activity_checkpoint WHERE ownerKey = ?");
                try {
                    qu7VarMo2194W3.mo2572x(1, str);
                    qu7VarMo2194W3.mo2568U();
                    return dc9Var;
                } finally {
                    qu7VarMo2194W3.close();
                }
            case 3:
                ku7 ku7Var4 = (ku7) obj;
                ku7Var4.getClass();
                qu7 qu7VarMo2194W4 = ku7Var4.mo2194W("SELECT eventId, sequence FROM activity_event WHERE ownerKey = ? ORDER BY sequence, eventId");
                try {
                    qu7VarMo2194W4.mo2572x(1, str);
                    ArrayList arrayList2 = new ArrayList();
                    while (qu7VarMo2194W4.mo2568U()) {
                        arrayList2.add(new C0601q6(qu7VarMo2194W4.getLong(1), qu7VarMo2194W4.mo2567G(0)));
                    }
                    qu7VarMo2194W4.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    qu7VarMo2194W4.close();
                    throw th2;
                }
            case 4:
                C0532ob c0532ob = (C0532ob) obj;
                c0532ob.getClass();
                return Boolean.valueOf(z14.m12812k(c0532ob.f25126a, str));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, str);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                List<iy6> list = ((qy6) obj).f29574a;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((iy6) it.next()).f15372a);
                }
                if (xb1.m12040T0(xb1.m12044X0(arrayList3)).size() == list.size()) {
                    if (list.isEmpty()) {
                        z = true;
                    } else {
                        for (iy6 iy6Var : list) {
                            if (!C0185ex.m3199c(iy6Var, str) || !z14.m12812k(iy6Var.f15377f, "pending")) {
                            }
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, str);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, str);
                return dc9Var;
            case 9:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, str);
                return dc9Var;
            case 10:
                o38 o38Var5 = (o38) obj;
                m38.m7093k(o38Var5, 1);
                m38.m7094l(o38Var5, str);
                return dc9Var;
            case 11:
                m38.m7089g((o38) obj, str);
                return dc9Var;
            case 12:
                m38.m7094l((o38) obj, str);
                return dc9Var;
            case 13:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, str);
                return dc9Var;
            case 14:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, str);
                return dc9Var;
            case 15:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, str);
                return dc9Var;
            case 16:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7089g(o38Var9, str);
                return dc9Var;
            case 17:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7089g(o38Var10, str);
                return dc9Var;
            case 18:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7089g(o38Var11, str);
                return dc9Var;
            case 19:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7089g(o38Var12, str);
                return dc9Var;
            case 20:
                o38 o38Var13 = (o38) obj;
                o38Var13.getClass();
                m38.m7100r(o38Var13, str);
                return dc9Var;
            case 21:
                o38 o38Var14 = (o38) obj;
                o38Var14.getClass();
                m38.m7089g(o38Var14, str);
                return dc9Var;
            case 22:
                te5 te5Var = (te5) obj;
                te5Var.m10261e(lf3.f19677d, str);
                lf3.m6799d(te5Var, str);
                return null;
            case 23:
                o38 o38Var15 = (o38) obj;
                o38Var15.getClass();
                m38.m7089g(o38Var15, str);
                return dc9Var;
            case 24:
                o38 o38Var16 = (o38) obj;
                o38Var16.getClass();
                m38.m7089g(o38Var16, str);
                return dc9Var;
            case 25:
                o38 o38Var17 = (o38) obj;
                o38Var17.getClass();
                m38.m7089g(o38Var17, str);
                return dc9Var;
            case 26:
                o38 o38Var18 = (o38) obj;
                m38.m7089g(o38Var18, str);
                m38.m7097o(o38Var18, 5);
                return dc9Var;
            case 27:
                o38 o38Var19 = (o38) obj;
                m38.m7089g(o38Var19, str);
                m38.m7097o(o38Var19, 5);
                return dc9Var;
            case 28:
                o38 o38Var20 = (o38) obj;
                o38Var20.getClass();
                m38.m7084b(o38Var20);
                o38Var20.mo1515a(l38.f19054C, zl5.m13004D(new C0699st(str)));
                return dc9Var;
            default:
                o38 o38Var21 = (o38) obj;
                o38Var21.getClass();
                m38.m7089g(o38Var21, str);
                return dc9Var;
        }
    }

    public /* synthetic */ C0712t5(String str, byte b) {
        this.f33382i = b;
        this.f33383j = str;
    }
}
