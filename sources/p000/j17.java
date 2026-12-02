package p000;

import android.graphics.drawable.Drawable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j17 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15534i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15535j;

    public /* synthetic */ j17(Object obj, byte b) {
        this.f15534i = b;
        this.f15535j = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        ic4 ic4VarM4966a;
        u54 u54Var;
        byte b = this.f15534i;
        boolean zMo206c = true;
        fc1 fc1Var = null;
        strMo7799a = null;
        String strMo7799a = null;
        Object obj2 = this.f15535j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return Boolean.valueOf(((LinkedHashSet) obj2).contains(str));
            case 1:
                y57 y57Var = (y57) obj2;
                ((sn4) obj).getClass();
                mg8 mg8Var = y57Var.f41359h;
                t07 t07Var = y57Var.f41361j;
                mg8 mg8Var2 = y57Var.f41353b.f32186i;
                if (!z14.m12812k(t07Var, mg8Var2.getValue())) {
                    y57Var.m12443h((t07) mg8Var2.getValue());
                }
                if (y57Var.f41361j == null) {
                    z57 z57Var = new z57(1015806, jd4.m5641b(mc4.f21770lb, new Object[0]));
                    mg8Var.getClass();
                    mg8Var.m7181m(null, z57Var);
                } else {
                    xf8 xf8Var = y57Var.f41367p;
                    if ((xf8Var == null || !xf8Var.mo892g()) && nl8.m7654p0(((z57) mg8Var.getValue()).f42933c)) {
                        y57Var.m12441f(false);
                    }
                }
                return new ja0((byte) 9);
            case 2:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21913ua, Integer.valueOf(((wg0) obj2).f38650a)));
                return dc9.f5870a;
            case 3:
                yp0 yp0Var = (yp0) obj;
                yp0Var.getClass();
                vp0 vp0Var = yp0Var.f42175a;
                List<yp0> list = ((v67) ((u67) obj2).f35198g.getValue()).f36663a;
                if (list == null || !list.isEmpty()) {
                    for (yp0 yp0Var2 : list) {
                        if (z14.m12812k(yp0Var2.f42175a.f37393a, vp0Var.f37393a) && z14.m12812k(yp0Var2.f42175a.f37402j, vp0Var.f37402j)) {
                            break;
                        }
                    }
                    zMo206c = false;
                } else {
                    zMo206c = false;
                }
                break;
            case 4:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m571n(((fh0) obj2).f9418c);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((x92) obj).getClass();
                return new C0198f9((f17) obj2, (byte) 26);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yw2 yw2Var = (yw2) obj2;
                o38 o38Var2 = (o38) obj;
                if (yw2Var.mo10983b() > 0.0f) {
                    m38.m7096n(o38Var2, new da7(yw2Var.mo10983b(), new fb1(0.0f, 1.0f), 0));
                }
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                me7 me7Var = (me7) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    CancellationException cancellationExceptionM2807a = th instanceof CancellationException ? (CancellationException) th : null;
                    if (cancellationExceptionM2807a == null) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = "Channel was cancelled";
                        }
                        cancellationExceptionM2807a = e72.m2807a(message, th);
                    }
                    if (me7Var.f22121c == null) {
                        me7Var.f22121c = new bb1(cancellationExceptionM2807a);
                        me7Var.f22120b.close();
                    }
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ci7 ci7Var = (ci7) obj;
                ci7Var.getClass();
                return ci7.m1746b(ci7Var, false, null, null, null, (xf7) obj2, 15);
            case 9:
                ((hj1) obj2).m4565y(obj);
                return dc9.f5870a;
            case 10:
                oj7 oj7Var = (oj7) obj2;
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationExceptionM2807a2 = e72.m2807a("Recomposer effect job completed", th2);
                synchronized (oj7Var.f25572c) {
                    p34 p34Var = oj7Var.f25573d;
                    if (p34Var != null) {
                        mg8 mg8Var3 = oj7Var.f25590u;
                        lj7 lj7Var = lj7.f19950j;
                        mg8Var3.getClass();
                        mg8Var3.m7181m(null, lj7Var);
                        p34Var.mo895i(cancellationExceptionM2807a2);
                        oj7Var.f25587r = null;
                        p34Var.mo878S(new eg6(oj7Var, th2, (byte) 27));
                    } else {
                        oj7Var.f25574e = cancellationExceptionM2807a2;
                        mg8 mg8Var4 = oj7Var.f25590u;
                        lj7 lj7Var2 = lj7.f19949i;
                        mg8Var4.getClass();
                        mg8Var4.m7181m(null, lj7Var2);
                    }
                }
                return dc9.f5870a;
            case 11:
                ((rj7) obj2).m9298a((ql2) obj);
                return dc9.f5870a;
            case 12:
                m33 m33Var = (m33) obj;
                m33Var.getClass();
                ((au2) obj2).f1686i = m33Var;
                return dc9.f5870a;
            case 13:
                vw3 vw3Var = (vw3) obj2;
                ui5 ui5Var = (ui5) obj;
                ui5Var.getClass();
                vw3Var.getClass();
                y95.m12544v(ui5Var, fk7.m3566a(tv4.class), new bh1(838141957, true, new C0803vm(vw3Var, (byte) 6)));
                return dc9.f5870a;
            case 14:
                jc4 jc4Var = (jc4) obj2;
                a88 a88Var = (a88) obj;
                a88Var.getClass();
                oa1 oa1Var = kc4.f17596c;
                oa1Var.getClass();
                jc4Var.getClass();
                mg8 mg8Var5 = (mg8) oa1Var.f25077k;
                do {
                    value = mg8Var5.getValue();
                    ic4VarM4966a = (ic4) value;
                    if (ic4VarM4966a.f14282a == jc4Var) {
                        ic4VarM4966a = ic4.m4966a(ic4VarM4966a, new jc4(jc4Var.f16007a, a88Var), null, 0L, 14);
                    }
                } while (!mg8Var5.m7179k(value, ic4VarM4966a));
                return dc9.f5870a;
            case 15:
                lv7 lv7Var = ((jv7) obj2).f16830k;
                if (lv7Var != null) {
                    zMo206c = lv7Var.mo206c(obj);
                }
                break;
            case 16:
                zy7 zy7Var = (zy7) obj2;
                return new nq5(zy7Var.m13169d(zy7Var.f44116k, ((nq5) obj).f24231a, zy7Var.f44115j));
            case 17:
                nt6 nt6Var = (nt6) obj;
                if (((rc5) obj2).mo3698a(nt6Var.f24345c)) {
                    nt6Var.m7707a();
                }
                return dc9.f5870a;
            case 18:
                m38.m7097o((o38) obj, ((tr7) obj2).f34579a);
                return dc9.f5870a;
            case 19:
                ((List) obj).add((Float) ((gi4) obj2).mo240b());
                return true;
            case 20:
                obj.getClass();
                return ((C0450m3) obj2).mo240b();
            case 21:
                String str2 = (String) obj;
                str2.getClass();
                int i = ((y56) obj2).f41348a;
                l54 l54Var = a76.f312a;
                w66 w66Var = w66.f38295a;
                String string = nl8.m7639L0(str2).toString();
                if (string.length() > 0 && !nl8.m7630C0(string, '{')) {
                    return w66Var;
                }
                try {
                    b54 b54VarM2765e = a76.f312a.m2765e(string);
                    u54Var = b54VarM2765e instanceof u54 ? (u54) b54VarM2765e : null;
                    break;
                } catch (m48 unused) {
                }
                if (u54Var == null) {
                    return new y66(null);
                }
                Object obj3 = u54Var.get("sequence");
                y54 y54Var = obj3 instanceof y54 ? (y54) obj3 : null;
                Integer numM1590f = y54Var != null ? c54.m1590f(y54Var) : null;
                Object obj4 = u54Var.get("challenge");
                y54 y54Var2 = obj4 instanceof y54 ? (y54) obj4 : null;
                if (y54Var2 != null) {
                    if (!y54Var2.mo7800c()) {
                        y54Var2 = null;
                    }
                    if (y54Var2 != null) {
                        strMo7799a = y54Var2.mo7799a();
                    }
                }
                if (numM1590f == null || numM1590f.intValue() != i || strMo7799a == null || nl8.m7654p0(strMo7799a)) {
                    return x66.f39830a;
                }
                try {
                    l54 l54Var2 = a76.f312a;
                    l54Var2.getClass();
                    k66 k66Var = (k66) l54Var2.m2761a(k66.Companion.serializer(), u54Var);
                    return (k66Var.f17368d <= 0 || k66Var.f17369e < 0 || k66Var.f17367c < 0) ? w66Var : new v66(k66Var);
                } catch (m48 unused2) {
                    return w66Var;
                }
            case 22:
                h78 h78Var = (h78) obj2;
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.m574s(ar7Var2.f1547B.mo184b() * h78Var.f12339i);
                ar7Var2.m575u(h78Var.f12340j);
                ar7Var2.m565f(h78Var.f12341k);
                ar7Var2.m563d(h78Var.f12342l);
                ar7Var2.m576y(h78Var.f12343m);
                return dc9.f5870a;
            case 23:
                sa8 sa8Var = (sa8) obj2;
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.m572q(sa8Var.f32039w);
                ar7Var3.m573r(sa8Var.f32040x);
                ar7Var3.m562c(sa8Var.f32041y);
                ar7Var3.m559B(0.0f);
                ar7Var3.m560D(0.0f);
                ar7Var3.m574s(sa8Var.f32042z);
                ar7Var3.m569k(0.0f);
                ar7Var3.m570l(0.0f);
                ar7Var3.m571n(sa8Var.f32029A);
                ar7Var3.m564e(sa8Var.f32030B);
                ar7Var3.m577z(sa8Var.f32031C);
                ar7Var3.m575u(sa8Var.f32032D);
                ar7Var3.m565f(sa8Var.f32033E);
                ar7Var3.m568j(null);
                ar7Var3.m563d(sa8Var.f32034F);
                ar7Var3.m576y(sa8Var.f32035G);
                ar7Var3.m567i(0);
                byte b2 = sa8Var.f32036H;
                if (ar7Var3.f1551F != b2) {
                    ar7Var3.f1553i |= 524288;
                    ar7Var3.f1551F = b2;
                }
                ar7Var3.m566g(null);
                td4 td4Var = sa8Var.f32037I;
                if (!z14.m12812k(ar7Var3.f1546A, td4Var)) {
                    ar7Var3.f1553i |= 1048576;
                    ar7Var3.f1546A = td4Var;
                }
                return dc9.f5870a;
            case 24:
                xa8 xa8Var = (xa8) obj2;
                u71 u71Var = xa8Var.f40030n;
                u71Var.getClass();
                if (!z14.m12812k(xa8Var.f40030n, u71Var)) {
                    yu6.m12720b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                ye5 ye5Var = xa8Var.f40029m;
                Object obj5 = xa8Var.f40027k;
                if (ye5Var != null) {
                    if (obj5 != null) {
                        yu6.m12720b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    ye5Var.m12610a(obj);
                } else if (obj5 == null) {
                    xa8Var.f40027k = obj;
                } else {
                    ye5 ye5Var2 = hx7.f13446a;
                    ye5 ye5Var3 = new ye5();
                    ye5Var3.m12610a(obj5);
                    ye5Var3.m12610a(obj);
                    xa8Var.f40029m = ye5Var3;
                    xa8Var.f40027k = null;
                }
                return dc9.f5870a;
            case 25:
                he8 he8Var = (he8) obj2;
                synchronized (he8Var.f12637g) {
                    ge8 ge8Var = he8Var.f12639i;
                    ge8Var.getClass();
                    Object obj6 = ge8Var.f10974b;
                    obj6.getClass();
                    int i2 = ge8Var.f10976d;
                    le5 le5Var = ge8Var.f10975c;
                    if (le5Var == null) {
                        le5Var = new le5();
                        ge8Var.f10975c = le5Var;
                        ge8Var.f10978f.m12122m(obj6, le5Var);
                    }
                    ge8Var.m4056b(obj, i2, obj6, le5Var);
                }
                return dc9.f5870a;
            case 26:
                ((sn4) obj).getClass();
                ((bj6) obj2).m1201k();
                return new ja0((byte) 11);
            case 27:
                ar7 ar7Var4 = (ar7) obj;
                im8 im8VarM4621s1 = hm8.m4621s1((hm8) obj2, 4);
                ar7Var4.m562c(im8VarM4621s1.m5213t((byte) 21) ? im8VarM4621s1.f14827G : 1.0f);
                ar7Var4.m572q(im8VarM4621s1.m5213t((byte) 22) ? im8VarM4621s1.f14828H : 1.0f);
                ar7Var4.m573r(im8VarM4621s1.m5213t((byte) 23) ? im8VarM4621s1.f14829I : 1.0f);
                ar7Var4.m559B(im8VarM4621s1.m5213t((byte) 24) ? im8VarM4621s1.f14830J : 0.0f);
                ar7Var4.m560D(im8VarM4621s1.m5213t((byte) 25) ? im8VarM4621s1.f14831K : 0.0f);
                ar7Var4.m569k(im8VarM4621s1.m5213t((byte) 26) ? im8VarM4621s1.f14832L : 0.0f);
                ar7Var4.m570l(im8VarM4621s1.m5213t((byte) 27) ? im8VarM4621s1.f14833M : 0.0f);
                ar7Var4.m571n(im8VarM4621s1.m5213t((byte) 28) ? im8VarM4621s1.f14834N : 0.0f);
                if (im8VarM4621s1.m5214u(54)) {
                    fc1Var = im8VarM4621s1.f14838R;
                    fc1Var.getClass();
                }
                ar7Var4.m566g(fc1Var);
                long jM12756i = j79.f15875b;
                if (im8VarM4621s1.m5213t((byte) 29) || im8VarM4621s1.m5213t((byte) 30)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM12756i >> 32));
                    if (im8VarM4621s1.m5213t((byte) 29)) {
                        fIntBitsToFloat = im8VarM4621s1.f14835O;
                    }
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM12756i & 4294967295L));
                    if (im8VarM4621s1.m5213t((byte) 30)) {
                        fIntBitsToFloat2 = im8VarM4621s1.f14836P;
                    }
                    jM12756i = yy4.m12756i(fIntBitsToFloat, fIntBitsToFloat2);
                }
                ar7Var4.m577z(jM12756i);
                ar7Var4.m565f(false);
                k78 k78Var = e65.f7205r;
                if (im8VarM4621s1.m5214u(53)) {
                    k78Var = im8VarM4621s1.f14824D;
                }
                ar7Var4.m575u(k78Var);
                return dc9.f5870a;
            case 28:
                Drawable drawable = (Drawable) obj2;
                md2 md2Var = (md2) obj;
                x61 x61VarM7923v = md2Var.mo194y0().m7923v();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)), (int) Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                drawable.draw(AbstractC0762ui.m10714b(x61VarM7923v));
                return dc9.f5870a;
            default:
                ((y73) obj).mo37c((sr8) obj2);
                return dc9.f5870a;
        }
        return Boolean.valueOf(zMo206c);
    }
}
