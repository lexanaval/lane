package p000;

import com.skiy.lane.internal.C0103N;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: yd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0905yd extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41695m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f41696n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f41697o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0905yd(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41695m = b;
        this.f41697o = obj;
        this.f41696n = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f41695m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((C0905yd) mo6u((nn1) obj2, (t90) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0905yd) mo6u((nn1) obj2, obj)).mo7w(dc9Var);
            case 9:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 10:
                ((C0905yd) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 11:
                ((C0905yd) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 12:
                return ((C0905yd) mo6u((nn1) obj2, (ig8) obj)).mo7w(dc9Var);
            case 13:
                ((C0905yd) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 14:
                ((C0905yd) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 15:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 16:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 17:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 18:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 19:
                ((C0905yd) mo6u((nn1) obj2, (wt3) obj)).mo7w(dc9Var);
                return dc9Var;
            case 20:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 22:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 23:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 24:
                return ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0905yd) mo6u((nn1) obj2, (cb6) obj)).mo7w(dc9Var);
            case 26:
                ((C0905yd) mo6u((nn1) obj2, (dd6) obj)).mo7w(dc9Var);
                return dc9Var;
            case 27:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 28:
                ((C0905yd) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                return ((C0905yd) mo6u((nn1) obj2, (fo5) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f41695m;
        Object obj2 = this.f41696n;
        switch (b) {
            case 0:
                return new C0905yd((C0131df) this.f41697o, (String) obj2, nn1Var, (byte) 0);
            case 1:
                return new C0905yd((dz3) this.f41697o, (String) obj2, nn1Var, (byte) 1);
            case 2:
                return new C0905yd((fb4) this.f41697o, (y60) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0905yd((m83) this.f41697o, (ef5) obj2, nn1Var, (byte) 3);
            case 4:
                C0905yd c0905yd = new C0905yd((cb0) obj2, nn1Var, (byte) 4);
                c0905yd.f41697o = obj;
                return c0905yd;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0905yd((un0) this.f41697o, (String) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0905yd((cf7) this.f41697o, (String) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0905yd((it5) this.f41697o, (os5) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0905yd c0905yd2 = new C0905yd((n31) obj2, nn1Var, (byte) 8);
                c0905yd2.f41697o = obj;
                return c0905yd2;
            case 9:
                C0905yd c0905yd3 = new C0905yd((hu1) obj2, nn1Var, (byte) 9);
                c0905yd3.f41697o = obj;
                return c0905yd3;
            case 10:
                C0905yd c0905yd4 = new C0905yd((Long) obj2, nn1Var, (byte) 10);
                c0905yd4.f41697o = obj;
                return c0905yd4;
            case 11:
                C0905yd c0905yd5 = new C0905yd((aw1) obj2, nn1Var, (byte) 11);
                c0905yd5.f41697o = obj;
                return c0905yd5;
            case 12:
                C0905yd c0905yd6 = new C0905yd((wu1) obj2, nn1Var, (byte) 12);
                c0905yd6.f41697o = obj;
                return c0905yd6;
            case 13:
                C0905yd c0905yd7 = new C0905yd((sm4) obj2, nn1Var, (byte) 13);
                c0905yd7.f41697o = obj;
                return c0905yd7;
            case 14:
                C0905yd c0905yd8 = new C0905yd((v56) obj2, nn1Var, (byte) 14);
                c0905yd8.f41697o = obj;
                return c0905yd8;
            case 15:
                C0905yd c0905yd9 = new C0905yd((c82) obj2, nn1Var, (byte) 15);
                c0905yd9.f41697o = obj;
                return c0905yd9;
            case 16:
                return new C0905yd((hm2) this.f41697o, (jk4) obj2, nn1Var, (byte) 16);
            case 17:
                return new C0905yd((tc6) this.f41697o, (kc6) obj2, nn1Var, (byte) 17);
            case 18:
                return new C0905yd((C0765ul) this.f41697o, (pq3) obj2, nn1Var, (byte) 18);
            case 19:
                C0905yd c0905yd10 = new C0905yd((hu3) obj2, nn1Var, (byte) 19);
                c0905yd10.f41697o = obj;
                return c0905yd10;
            case 20:
                C0905yd c0905yd11 = new C0905yd((w73) obj2, nn1Var, (byte) 20);
                c0905yd11.f41697o = obj;
                return c0905yd11;
            case 21:
                return new C0905yd((ae6) this.f41697o, (ef5) obj2, nn1Var, (byte) 21);
            case 22:
                return new C0905yd((ua5) this.f41697o, (ef5) obj2, nn1Var, (byte) 22);
            case 23:
                return new C0905yd((zg5) this.f41697o, (bk7) obj2, nn1Var, (byte) 23);
            case 24:
                return new C0905yd((wh5) this.f41697o, (Long) obj2, nn1Var, (byte) 24);
            case 25:
                C0905yd c0905yd12 = new C0905yd((cb6) obj2, nn1Var, (byte) 25);
                c0905yd12.f41697o = obj;
                return c0905yd12;
            case 26:
                C0905yd c0905yd13 = new C0905yd((md6) obj2, nn1Var, (byte) 26);
                c0905yd13.f41697o = obj;
                return c0905yd13;
            case 27:
                return new C0905yd((bj6) this.f41697o, (hj6) obj2, nn1Var, (byte) 27);
            case 28:
                return new C0905yd((bj6) this.f41697o, (s39) obj2, nn1Var, (byte) 28);
            default:
                C0905yd c0905yd14 = new C0905yd((nk6) obj2, nn1Var, (byte) 29);
                c0905yd14.f41697o = obj;
                return c0905yd14;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        cb4 cb4Var;
        t07 t07Var;
        String string;
        long jM13117w;
        Unsafe unsafe;
        long j;
        int intVolatile;
        nk6 nk6Var;
        byte b = this.f41695m;
        boolean z = false;
        ib4 ib4Var = null;
        str = null;
        String str = null;
        rv7 rv7Var = null;
        ib4Var = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41696n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                C0131df c0131df = (C0131df) this.f41697o;
                String str2 = (String) obj2;
                str2.getClass();
                c0131df.f6027b.m11004b(str2, false);
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                File file = new File((File) ((dz3) this.f41697o).f6937j, (String) obj2);
                if (!file.isFile()) {
                    return null;
                }
                long length = file.length();
                if (1 > length || length >= 33554433) {
                    return null;
                }
                return tu2.m10403V(file);
            case 2:
                yy4.m12769w(obj);
                fb4 fb4Var = (fb4) this.f41697o;
                if (fb4Var != null && (cb4Var = fb4Var.f9164o) != null) {
                    ib4Var = cb4Var.f4032c;
                }
                if (ib4Var != null) {
                    ((y60) obj2).m12452x();
                }
                return dc9Var;
            case 3:
                yy4.m12769w(obj);
                m83 m83Var = (m83) this.f41697o;
                float f = t40.f33328c;
                m83Var.mo5o((String) ((ef5) obj2).getValue(), Boolean.FALSE);
                return dc9Var;
            case 4:
                t90 t90Var = (t90) this.f41697o;
                yy4.m12769w(obj);
                cb0 cb0Var = (cb0) obj2;
                if (z14.m12812k(cb0Var.f4012p, t90Var)) {
                    cb0Var.f4012p = null;
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                String str3 = (String) obj2;
                qn0 qn0Var = ((un0) this.f41697o).f35913d;
                mg8 mg8Var = qn0Var.f29045l;
                String str4 = (str3 == null || (string = nl8.m7639L0(str3).toString()) == null || string.length() <= 0) ? null : string;
                if (!qn0Var.f29048o || !z14.m12812k(((rn0) mg8Var.getValue()).f30777a, str4)) {
                    xf8 xf8Var = qn0Var.f29025F;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    qn0Var.m8784a();
                    qn0Var.m8785b();
                    in0 in0Var = in0.f14877i;
                    qn0Var.f29055v = in0Var;
                    qn0Var.f29056w = in0Var;
                    qn0Var.f29053t = null;
                    qn0Var.f29054u = null;
                    qn0Var.f29057x = null;
                    qn0Var.f29058y = null;
                    qn0Var.f29048o = true;
                    rn0 rn0Var = new rn0(qn0Var.f29050q, 65532, str4);
                    mg8Var.getClass();
                    mg8Var.m7181m(null, rn0Var);
                    if (str4 != null && (t07Var = (t07) qn0Var.f29035b.f32186i.getValue()) != null) {
                        qn0Var.f29025F = e65.m2776G(qn0Var.f29034a, null, null, new C0594q(qn0Var, str4, t07Var, null, (byte) 17), 3);
                    }
                    if (qn0Var.f29049p) {
                        qn0Var.m8797n();
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                try {
                    return Boolean.valueOf(((cf7) this.f41697o).m1722c((String) obj2));
                } catch (IOException | IllegalStateException unused) {
                    return dc9Var;
                }
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(obj);
                it5 it5Var = (it5) this.f41697o;
                os5 os5Var = (os5) obj2;
                String str5 = os5Var.f26175a;
                String str6 = os5Var.f26176b;
                String str7 = os5Var.f26177c;
                id0 id0Var = it5Var.f15166c;
                tc5.m10180w(str5, str6, str7);
                if (!it5Var.f15171h) {
                    it5Var.f15171h = true;
                    if (id0Var.m5003l() == null && !nl8.m7654p0("")) {
                        id0Var.f14332z = "";
                    }
                    it5Var.f15172i.m7181m(null, str5);
                    String strM7661w0 = nl8.m7661w0(str6, "@");
                    it5Var.f15174k.m7181m(null, strM7661w0);
                    it5Var.f15184u = strM7661w0;
                    it5Var.f15179p.m7181m(null, str7);
                    it5Var.m5274t(null);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Object obj3 = this.f41697o;
                yy4.m12769w(obj);
                return Boolean.valueOf(obj3 != null || ((n31) obj2).mo1160h());
            case 9:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f41697o;
                hu1 hu1Var = (hu1) obj2;
                AtomicReference atomicReference = hu1Var.f13323b;
                xf8 xf8VarM2776G = e65.m2776G(zo1Var, null, null, new C0092cf((p34) atomicReference.getAndSet(null), hu1Var, null, (byte) 6), 3);
                while (!atomicReference.compareAndSet(null, xf8VarM2776G)) {
                    if (atomicReference.get() != null) {
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case 10:
                te5 te5Var = (te5) this.f41697o;
                yy4.m12769w(obj);
                fv6 fv6Var = uv1.f36174c;
                Long l = (Long) obj2;
                te5Var.m10261e(uv1.f36174c, new Long(l != null ? l.longValue() : 0L));
                return dc9Var;
            case 11:
                te5 te5Var2 = (te5) this.f41697o;
                yy4.m12769w(obj);
                String str8 = (String) te5Var2.m10259c(aw1.f1737c);
                if (str8 != null) {
                    try {
                        rv7Var = (rv7) ((aw1) obj2).f1739b.m2762b(rv7.Companion.serializer(), str8);
                    } catch (m48 unused2) {
                    }
                    if (rv7Var == null || rv7Var.f31218a != 2) {
                        te5Var2.m10260d(aw1.f1737c);
                    }
                }
                return dc9Var;
            case 12:
                yy4.m12769w(obj);
                ig8 ig8Var = (ig8) this.f41697o;
                if ((ig8Var instanceof wu1) && ((wu1) ig8Var).f14550a <= ((wu1) obj2).f14550a) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                te5 te5Var3 = (te5) this.f41697o;
                yy4.m12769w(obj);
                te5Var3.m10261e(bx1.f3382c, ((sm4) obj2).f32553i);
                return dc9Var;
            case 14:
                te5 te5Var4 = (te5) this.f41697o;
                yy4.m12769w(obj);
                fv6 fv6Var2 = fx1.f10181c;
                v56 v56Var = (v56) obj2;
                te5Var4.m10261e(fx1.f10181c, Boolean.valueOf(v56Var.f36623a));
                te5Var4.m10261e(fx1.f10182d, new Long(nv4.m7754m(v56Var.f36624b, 0L, 12000L)));
                te5Var4.m10261e(fx1.f10183e, Boolean.valueOf(v56Var.f36625c));
                te5Var4.m10261e(fx1.f10184f, Boolean.valueOf(v56Var.f36626d));
                return dc9Var;
            case 15:
                zo1 zo1Var2 = (zo1) this.f41697o;
                yy4.m12769w(obj);
                c82 c82Var = (c82) obj2;
                e65.m2776G(zo1Var2, null, null, new C0177ep(c82Var, null, (byte) 7), 3);
                e65.m2776G(zo1Var2, null, null, new C0177ep(c82Var, null, (byte) 8), 3);
                return dc9Var;
            case 16:
                yy4.m12769w(obj);
                hm2 hm2Var = (hm2) this.f41697o;
                jk4 jk4Var = (jk4) obj2;
                jk4Var.getClass();
                cq1 cq1Var = hm2Var.f13003b;
                cq1Var.getClass();
                cq1Var.m2050f();
                cq1Var.f4938g.m7181m(null, new fm2(jk4Var, jk4Var.f16353c, jk4Var.f16354d, 504));
                return dc9Var;
            case 17:
                yy4.m12769w(obj);
                tc6 tc6Var = (tc6) this.f41697o;
                kc6 kc6Var = (kc6) obj2;
                tc6Var.getClass();
                qc6 qc6VarM10189f = tc6Var.m10189f();
                if (qc6VarM10189f != null) {
                    jc6 jc6Var = qc6VarM10189f.f28617e;
                    jc6 jc6Var2 = qc6VarM10189f.f28616d;
                    if (qc6VarM10189f.f28614b == kc6Var.f17609c) {
                        jc6 jc6Var3 = kc6Var.f17607a;
                        jc6 jc6Var4 = (jc6Var3 != null && jc6Var3.f16013d && jc6Var2 != null && z14.m12812k(jc6Var2.f16010a, jc6Var3.f16010a) && jc6Var2.f16012c == jc6Var3.f16012c) ? jc6Var3 : jc6Var2;
                        jc6 jc6Var5 = kc6Var.f17608b;
                        jc6 jc6Var6 = (jc6Var5 != null && jc6Var5.f16013d && jc6Var != null && z14.m12812k(jc6Var.f16010a, jc6Var5.f16010a) && jc6Var.f16012c == jc6Var5.f16012c) ? jc6Var5 : jc6Var;
                        if (!z14.m12812k(jc6Var4, jc6Var2) || !z14.m12812k(jc6Var6, jc6Var)) {
                            tc6Var.m10192i(qc6.m8696a(qc6VarM10189f, null, jc6Var4, jc6Var6, null, 0.0f, null, null, null, 999));
                            jc6 jc6VarM10188e = tc6Var.m10188e();
                            if (jc6VarM10188e != null) {
                                if (tc6Var.f33718j.m4727h() > 0) {
                                    jc6Var4 = jc6Var6;
                                }
                                if (jc6Var4 != null && z14.m12812k(jc6Var4.f16010a, jc6VarM10188e.f16010a) && jc6Var4.f16012c == jc6VarM10188e.f16012c) {
                                    tc6Var.m10193j(jc6Var4);
                                }
                            }
                        }
                    }
                }
                return dc9Var;
            case 18:
                yy4.m12769w(obj);
                s58 s58VarM9600H = new s58((C0765ul) this.f41697o).m9600H();
                HashMap map = (HashMap) s58VarM9600H.f31636k;
                rx5 rx5Var = (rx5) s58VarM9600H.f31638m;
                if (rx5Var == null) {
                    qq8 qq8Var = qq8.f29234h;
                    qq8Var.getClass();
                    rx5Var = (rx5) map.get(qq8Var);
                    if (rx5Var == null) {
                        qq8 qq8Var2 = qq8.f29231e;
                        qq8Var2.getClass();
                        rx5Var = (rx5) map.get(qq8Var2);
                        if (rx5Var == null) {
                            return null;
                        }
                    }
                }
                float[] fArr = rx5Var.f31283c;
                int iOrdinal = ((pq3) obj2).ordinal();
                if (iOrdinal == 0) {
                    int i = bc1.f2456j;
                    float f2 = fArr[0];
                    float f3 = fArr[1] * 0.45f;
                    if (f3 > 0.24f) {
                        f3 = 0.24f;
                    }
                    jM13117w = C0958zt.m13117w(f2, f3, nv4.m7751j(fArr[2] * 0.48f, 0.16f, 0.32f));
                } else {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    int i2 = bc1.f2456j;
                    float f4 = fArr[0];
                    float f5 = fArr[1] * 0.95f;
                    if (f5 > 0.7f) {
                        f5 = 0.7f;
                    }
                    jM13117w = C0958zt.m13117w(f4, f5, nv4.m7751j(fArr[2] * 0.8f, 0.14f, 0.5f));
                }
                return new bc1(jM13117w);
            case 19:
                wt3 wt3Var = (wt3) this.f41697o;
                yy4.m12769w(obj);
                hu3 hu3Var = (hu3) obj2;
                if (z14.m12812k(hu3Var.f13344o, wt3Var)) {
                    hu3Var.f13344o = null;
                }
                return dc9Var;
            case 20:
                zo1 zo1Var3 = (zo1) this.f41697o;
                yy4.m12769w(obj);
                qo1 qo1VarMo672f = zo1Var3.mo672f();
                w73 w73Var = (w73) obj2;
                try {
                    ey8 ey8Var = new ey8();
                    ey8Var.f8599n = b04.m741E(b04.m737A(qo1VarMo672f), true, ey8Var);
                    try {
                        do {
                            unsafe = t00.f33165a;
                            j = ey8.f8597o;
                            intVolatile = unsafe.getIntVolatile(ey8Var, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    ey8.m3206p(intVolatile);
                                    throw null;
                                }
                            }
                            return w73Var.mo240b();
                        } while (!unsafe.compareAndSwapInt(ey8Var, j, intVolatile, 0));
                        return w73Var.mo240b();
                    } finally {
                        ey8Var.m3207o();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 21:
                yy4.m12769w(obj);
                if (((cz4) ((ef5) obj2).getValue()).f5292c == null) {
                    ((ae6) this.f41697o).m265a();
                }
                return dc9Var;
            case 22:
                yy4.m12769w(obj);
                ua5 ua5Var = (ua5) this.f41697o;
                if (ua5Var != null) {
                    ((ef5) obj2).setValue(ua5Var);
                }
                return dc9Var;
            case 23:
                yy4.m12769w(obj);
                dg5 dg5Var = ((zg5) this.f41697o).f43350a;
                C0103N.f4874a.b09(((bk7) obj2).f2804i);
                return dc9Var;
            case 24:
                yy4.m12769w(obj);
                dg5 dg5Var2 = ((wh5) this.f41697o).f38742a;
                Long l2 = (Long) obj2;
                long jLongValue = l2 != null ? l2.longValue() : Long.MAX_VALUE;
                if (C0103N.f4874a.b25(((C0432lm) dg5Var2).m6890g(), jLongValue >= 0 ? jLongValue : 0L) == 0) {
                    return ((C0432lm) dg5Var2).m6889f();
                }
                throw new m90(jd4.m5641b(mc4.f21890t3, new Object[0]));
            case 25:
                cb6 cb6Var = (cb6) this.f41697o;
                yy4.m12769w(obj);
                return Boolean.valueOf(cb6Var != ((cb6) obj2));
            case 26:
                dd6 dd6Var = (dd6) this.f41697o;
                yy4.m12769w(obj);
                md6 md6Var = (md6) obj2;
                if (z14.m12812k(md6Var.f22087n, dd6Var)) {
                    md6Var.f22087n = null;
                }
                return dc9Var;
            case 27:
                hj6 hj6Var = (hj6) obj2;
                yy4.m12769w(obj);
                bj6 bj6Var = (bj6) this.f41697o;
                bj6Var.m1208s();
                mg8 mg8Var2 = bj6Var.f2752p;
                uj6 uj6Var = (uj6) mg8Var2.getValue();
                if (bj6Var.m1192a(bj6Var.f2760x) && !uj6Var.f35785f && !uj6Var.f35786g && uj6Var.f35795p != hj6Var) {
                    bj6Var.f2736H = false;
                    uj6 uj6VarM10725a = uj6.m10725a(uj6Var, false, null, null, bj6.m1189g(uj6Var, hj6Var), null, false, 0, 0, null, 0L, 0L, 0L, null, false, hj6Var, null, 73335);
                    mg8Var2.getClass();
                    mg8Var2.m7181m(null, uj6VarM10725a);
                }
                return dc9Var;
            case 28:
                s39 s39Var = (s39) obj2;
                yy4.m12769w(obj);
                bj6 bj6Var2 = (bj6) this.f41697o;
                bj6Var2.m1208s();
                mg8 mg8Var3 = bj6Var2.f2752p;
                uj6 uj6Var2 = (uj6) mg8Var3.getValue();
                LinkedHashSet linkedHashSetM1189g = bj6.m1189g(uj6Var2, uj6Var2.f35795p);
                if (bj6Var2.m1192a(bj6Var2.f2760x) && !uj6Var2.f35785f && !uj6Var2.f35786g && linkedHashSetM1189g.contains(s39Var)) {
                    LinkedHashSet linkedHashSetM12063n0 = xb1.m12063n0(uj6Var2.f35783d, linkedHashSetM1189g);
                    uj6 uj6VarM10725a2 = uj6.m10725a(uj6Var2, false, null, null, linkedHashSetM12063n0.contains(s39Var) ? i15.m4845o(linkedHashSetM12063n0, s39Var) : i15.m4849s(linkedHashSetM12063n0, s39Var), null, false, 0, 0, null, 0L, 0L, 0L, null, false, null, null, 106103);
                    mg8Var3.getClass();
                    mg8Var3.m7181m(null, uj6VarM10725a2);
                }
                return dc9Var;
            default:
                fo5 fo5Var = (fo5) this.f41697o;
                yy4.m12769w(obj);
                ok6 ok6Var = fo5Var.f9718j;
                if (ok6Var != null && (nk6Var = ok6Var.f25714a) != null) {
                    str = nk6Var.f23997a;
                }
                return Boolean.valueOf(!z14.m12812k(str, ((nk6) obj2).f23997a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0905yd(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41695m = b;
        this.f41696n = obj;
    }
}
