package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w52 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f38229p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w52(Object obj) {
        super(1, obj, x53.class, "seek", "seek(J)V", 0);
        this.f38229p = (byte) 10;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        Object value2;
        Object value3;
        ng3 ng3VarM7495a;
        byte b = this.f38229p;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41330j;
        switch (b) {
            case 0:
                td0 td0Var = (td0) obj2;
                td0Var.getClass();
                return td0Var.m10196a(new rd0(td0Var, null, (byte) 0), new C0594q(td0Var, null, (byte) 15), (nn1) obj);
            case 1:
                td0 td0Var2 = (td0) obj2;
                td0Var2.getClass();
                return td0Var2.m10196a(new rd0(td0Var2, null, (byte) 1), new C0006a5(2, null, (byte) 13), (nn1) obj);
            case 2:
                w73 w73Var = (w73) obj;
                w73Var.getClass();
                l86 l86Var = (l86) obj2;
                l86Var.getClass();
                l86Var.m6613F();
                wh5 wh5Var = (wh5) l86Var.f19353b;
                wh5Var.getClass();
                if (wh5Var.f38764w.mo3253d(new nt3(wh5Var, w73Var, (byte) 29)) instanceof f81) {
                    e65.m2776G(wh5Var.f38743b, null, null, new th5(wh5Var, w73Var, null, (byte) 0), 3);
                }
                return dc9Var;
            case 3:
                v86 v86Var = (v86) obj;
                v86Var.getClass();
                return ((ai2) obj2).m317i(v86Var);
            case 4:
                String str = (String) obj;
                str.getClass();
                hm2 hm2Var = (hm2) obj2;
                hm2Var.getClass();
                cq1 cq1Var = hm2Var.f13003b;
                cq1Var.getClass();
                if (cq1Var.m2046b()) {
                    mg8 mg8Var = cq1Var.f4938g;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, fm2.m3578a((fm2) value, nl8.m7637J0(40, str), null, null, false, null, null, false, null, 477)));
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str2 = (String) obj;
                str2.getClass();
                hm2 hm2Var2 = (hm2) obj2;
                hm2Var2.getClass();
                cq1 cq1Var2 = hm2Var2.f13003b;
                cq1Var2.getClass();
                if (cq1Var2.m2046b()) {
                    mg8 mg8Var2 = cq1Var2.f4938g;
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, fm2.m3578a((fm2) value2, null, nl8.m7637J0(180, str2), null, false, null, null, false, null, 475)));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str3 = (String) obj;
                str3.getClass();
                r39 r39Var = (r39) obj2;
                r39Var.getClass();
                e65.m2776G(r39Var.f29934l, null, null, new yk6(r39Var, str3, null, (byte) 16), 3);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((u73) obj2).f35235g.m11904d((nn1) obj);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                nh7 nh7Var = (nh7) obj;
                nh7Var.getClass();
                u73 u73Var = (u73) obj2;
                u73Var.getClass();
                ah7 ah7Var = u73Var.f35236h;
                ah7Var.getClass();
                ah7Var.m303g(new ug7(nh7Var));
                return dc9Var;
            case 9:
                ((x53) obj2).f39754c.m6652p0(((Number) obj).longValue());
                return dc9Var;
            case 10:
                ((x53) obj2).f39754c.m6652p0(((Number) obj).longValue());
                return dc9Var;
            case 11:
                return ((fh3) obj2).m3512g(true, true, (nn1) obj);
            case 12:
                gh3 gh3Var = (gh3) obj;
                gh3Var.getClass();
                fh3 fh3Var = (fh3) obj2;
                fh3Var.getClass();
                fh3Var.m3518n();
                mg8 mg8Var3 = fh3Var.f9435l;
                do {
                    value3 = mg8Var3.getValue();
                    ng3 ng3Var = (ng3) value3;
                    if (ng3Var != null) {
                        int i = gh3Var.f11103a;
                        if (i < 0) {
                            i = 0;
                        }
                        int i2 = gh3Var.f11104b;
                        if (i2 < 0) {
                            i2 = 0;
                        }
                        ng3VarM7495a = ng3.m7495a(ng3Var, null, null, null, new gh3(i, i2), false, false, 0L, 0L, null, null, 2031);
                    } else {
                        ng3VarM7495a = null;
                    }
                } while (!mg8Var3.m7179k(value3, ng3VarM7495a));
                return dc9Var;
            case 13:
                xh7 xh7Var = (xh7) obj2;
                xh7Var.getClass();
                return xh7Var.m12160a(new th7(xh7Var, null, (byte) 1), new C0768uo(2, (nn1) null, (byte) 8), (nn1) obj);
            case 14:
                ((Set) obj).getClass();
                p24 p24Var = (p24) obj2;
                ReentrantLock reentrantLock = p24Var.f26681d;
                reentrantLock.lock();
                try {
                    List listM12040T0 = xb1.m12040T0(p24Var.f26680c.values());
                    reentrantLock.unlock();
                    Iterator it = listM12040T0.iterator();
                    if (!it.hasNext()) {
                        return dc9Var;
                    }
                    ((kp5) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 15:
                ((s34) obj2).mo996n((Throwable) obj);
                return dc9Var;
            case 16:
                return vv6.m11140z((ig9) obj2, (nn1) obj);
            case 17:
                long jLongValue = ((Number) obj).longValue();
                dw6 dw6Var = (dw6) obj2;
                mg8 mg8Var4 = dw6Var.f6792g;
                t07 t07Var = (t07) dw6Var.f6787b.f32186i.getValue();
                if (t07Var != null && jLongValue > ((Number) dw6Var.f6791f.mo240b()).longValue()) {
                    LinkedHashMap linkedHashMap = dw6Var.f6805t;
                    String str4 = t07Var.f33186c;
                    Long l = (Long) linkedHashMap.get(str4);
                    linkedHashMap.put(str4, Long.valueOf(Math.max(l != null ? l.longValue() : 0L, jLongValue)));
                    uw6 uw6Var = ((wv6) mg8Var4.getValue()).f39344a;
                    if ((uw6Var != null ? uw6Var.f36225b : Long.MAX_VALUE) <= jLongValue) {
                        mg8Var4.m7181m(null, wv6.m11681a((wv6) mg8Var4.getValue(), null, null, false, null, 30));
                    }
                    dw6Var.f6802q = e65.m2776G(dw6Var.f6786a, null, null, new zv6(dw6Var, t07Var, jLongValue, null), 3);
                    xf8 xf8Var = dw6Var.f6800o;
                    if (xf8Var == null || !xf8Var.mo892g()) {
                        dw6Var.m2586e();
                    } else {
                        dw6Var.f6798m = true;
                        dw6Var.f6801p.mo3253d(dc9Var);
                    }
                }
                return dc9Var;
            case 18:
                p12 p12Var = (p12) obj2;
                p12Var.getClass();
                return p12Var.m8253c(new uc0(p12Var, null, (byte) 2), (nn1) obj);
            case 19:
                p12 p12Var2 = (p12) obj2;
                p12Var2.getClass();
                return p12Var2.m8253c(new uc0(p12Var2, null, (byte) 2), (nn1) obj);
            case 20:
                return ((ql5) obj2).m8749a((nn1) obj);
            case 21:
                String str5 = (String) obj;
                str5.getClass();
                return ld0.m6760m((id0) obj2, str5);
            case 22:
                String str6 = (String) obj;
                str6.getClass();
                return ld0.m6760m((id0) obj2, str6);
            case 23:
                return ((ul5) obj2).m10747b((nn1) obj);
            case 24:
                return ((id0) obj2).m5007r((nn1) obj);
            case 25:
                return ((ig9) obj2).m5082f((nn1) obj);
            case 26:
                return ((ig9) obj2).m5073A((nn1) obj);
            case 27:
                return vv6.m11140z((ig9) obj2, (nn1) obj);
            case 28:
                return ((ya2) obj2).m12555a((nn1) obj);
            default:
                return ((ya2) obj2).m12555a((nn1) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w52(u73 u73Var) {
        super(1, u73Var, u73.class, "getExclusion", "getExclusion(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.f38229p = (byte) 7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w52(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f38229p = b;
    }
}
