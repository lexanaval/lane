package p000;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xw7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40993i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f40994j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f40995k;

    public /* synthetic */ xw7(ww8 ww8Var, C0662rt c0662rt, vo4 vo4Var) {
        this.f40993i = (byte) 11;
        this.f40994j = c0662rt;
        this.f40995k = vo4Var;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x033f  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        Object value2;
        xw8 xw8VarMo9909a;
        xw8 xw8VarMo9909a2;
        xw8 xw8VarMo9909a3;
        C0951zm c0951zmM9958k;
        sw8 sw8Var;
        boolean zBooleanValue;
        boolean z;
        int i;
        ff8VarM3499c = null;
        ff8 ff8VarM3499c = null;
        switch (this.f40993i) {
            case 0:
                ((mf5) this.f40994j).f22151a.setValue(new ur2((ac9) this.f40995k, (fm9) obj));
                return dc9.f5870a;
            case 1:
                xy7 xy7Var = (xy7) this.f40994j;
                zy7 zy7Var = (zy7) this.f40995k;
                zb2 zb2Var = (zb2) obj;
                float f = zb2Var.f43107b ? -1.0f : 1.0f;
                long j = zb2Var.f43106a;
                xy7Var.m12350a(1, nq5.m7696h(f, zy7Var.f44109d == bv5.f3295j ? nq5.m7689a(j, 1, 0.0f) : nq5.m7689a(j, 2, 0.0f)));
                return dc9.f5870a;
            case 2:
                jz7 jz7Var = (jz7) this.f40994j;
                y73 y73Var = (y73) this.f40995k;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                cq2 cq2Var = jz7.f17058m;
                mi4Var.m7191T(cq2Var.mo34a(), null, new pm4(cq2Var, (byte) 2), new bh1(802480018, true, new am0(cq2Var, jz7Var, y73Var, (byte) 8)));
                return dc9.f5870a;
            case 3:
                y73 y73Var2 = (y73) this.f40994j;
                j39 j39Var = (j39) this.f40995k;
                String str = (String) obj;
                str.getClass();
                y73Var2.mo37c(new wa4(1017, null, str, j39Var.f15652b, null, null));
                return dc9.f5870a;
            case 4:
                f08 f08Var = f08.f8671j;
                w73 w73Var = (w73) this.f40994j;
                j18 j18Var = (j18) this.f40995k;
                String str2 = (String) obj;
                str2.getClass();
                w73Var.mo240b();
                mg8 mg8Var = j18Var.f15537c;
                String string = nl8.m7639L0(str2).toString();
                if (string.length() != 0) {
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, e18.m2729a((e18) value, string, null, null, f08Var, d18.f5363j, null, wn2.f38991i, null, null, null, 1798)));
                    mg8 mg8Var2 = j18Var.f15538d;
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, new m08(string, f08Var, ((e18) mg8Var.getValue()).f7026c, ((m08) value2).f20649d + 1)));
                }
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                k36.m6001n((k36) obj, (l36) this.f40994j, 0, 0, ((sa8) this.f40995k).f32038J, 4);
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                bj6 bj6Var = (bj6) this.f40994j;
                wo6 wo6Var = (wo6) this.f40995k;
                eb2 eb2Var = (eb2) obj;
                eb2Var.getClass();
                jk4 jk4Var = eb2Var.f7411a;
                e65.m2776G(bj6Var.f2751o, null, null, new g01(bj6Var, null, jk4Var, hj6.f12915j, new lt0(bj6Var, new oh8(wo6Var, eb2Var, null, (byte) 0), jk4Var, null, (byte) 5), null, (byte) 2), 3);
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                bj6 bj6Var2 = (bj6) this.f40994j;
                C0866xb c0866xb = (C0866xb) this.f40995k;
                eb2 eb2Var2 = (eb2) obj;
                eb2Var2.getClass();
                za4 za4Var = eb2Var2.f7414d;
                if (za4Var != null) {
                    e65.m2776G(bj6Var2.f2751o, null, null, new g01(bj6Var2, za4Var, cr4.m2062A(za4Var), hj6.f12915j, new lt0(bj6Var2, new C0055be(c0866xb, za4Var, null, (byte) 1), za4Var, null, (byte) 6), null, (byte) 2), 3);
                }
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Long l = (Long) this.f40994j;
                ef5 ef5Var = (ef5) this.f40995k;
                ((sn4) obj).getClass();
                ef5Var.setValue(l != null ? s05.m9486A(Long.valueOf(l.longValue()), false, 0L, 6) : null);
                return new ja0((byte) 12);
            case 9:
                return new f90((ef5) this.f40994j, (ee5) this.f40995k, (byte) 21);
            case 10:
                w73 w73Var2 = (w73) this.f40994j;
                cv8 cv8Var = (cv8) this.f40995k;
                is8 is8Var = (is8) obj;
                w73Var2.mo240b();
                if (cv8Var != null ? ((Boolean) cv8Var.mo240b()).booleanValue() : true) {
                    is8Var.close();
                }
                return dc9.f5870a;
            case 11:
                C0662rt c0662rt = (C0662rt) this.f40994j;
                hy5 hy5Var = ((vo4) this.f40995k).f37360b;
                pr8 pr8Var = (pr8) obj;
                uo4 uo4Var = (uo4) c0662rt.f31100a;
                xw8 xw8VarMo9909a4 = uo4Var.mo9909a();
                ff8 ff8Var = xw8VarMo9909a4 != null ? xw8VarMo9909a4.f40996a : null;
                ff8 ff8VarM3499c2 = ((hy5Var.m4727h() & 1) == 0 || (xw8VarMo9909a3 = uo4Var.mo9909a()) == null) ? null : xw8VarMo9909a3.f40997b;
                if (ff8Var != null) {
                    ff8VarM3499c2 = ff8Var.m3499c(ff8VarM3499c2);
                }
                ff8 ff8VarM3499c3 = ((hy5Var.m4727h() & 2) == 0 || (xw8VarMo9909a2 = uo4Var.mo9909a()) == null) ? null : xw8VarMo9909a2.f40998c;
                if (ff8VarM3499c2 != null) {
                    ff8VarM3499c3 = ff8VarM3499c2.m3499c(ff8VarM3499c3);
                }
                if ((hy5Var.m4727h() & 4) != 0 && (xw8VarMo9909a = uo4Var.mo9909a()) != null) {
                    ff8VarM3499c = xw8VarMo9909a.f40999d;
                }
                if (ff8VarM3499c3 != null) {
                    ff8VarM3499c = ff8VarM3499c3.m3499c(ff8VarM3499c);
                }
                pr8Var.f27747b = pr8Var.f27746a.m9922c(new iv7(new xj7(), c0662rt, ff8VarM3499c, (byte) 3));
                return dc9.f5870a;
            case 12:
                ww8 ww8Var = (ww8) this.f40994j;
                C0662rt c0662rt2 = (C0662rt) this.f40995k;
                ar7 ar7Var = (ar7) obj;
                C0699st c0699st = ww8Var.f39370b;
                ky5 ky5Var = ww8Var.f39369a;
                sw8 sw8Var2 = (sw8) ky5Var.getValue();
                if (!c0699st.equals(sw8Var2 != null ? sw8Var2.f32982a.f31251a : null) || (sw8Var = (sw8) ky5Var.getValue()) == null) {
                    c0951zmM9958k = null;
                } else {
                    fd5 fd5Var = sw8Var.f32983b;
                    C0662rt c0662rtM11698c = ww8.m11698c(c0662rt2, sw8Var);
                    if (c0662rtM11698c != null) {
                        int i2 = c0662rtM11698c.f31102c;
                        int i3 = c0662rtM11698c.f31101b;
                        c0951zmM9958k = sw8Var.m9958k(i3, i2);
                        uj7 uj7VarM9949b = sw8Var.m9949b(i3);
                        int i4 = i2 - 1;
                        c0951zmM9958k.m13061m(((((long) Float.floatToRawIntBits(fd5Var.m3456d(i3) == fd5Var.m3456d(i4) ? Math.min(sw8Var.m9949b(i4).f35799a, uj7VarM9949b.f35799a) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(uj7VarM9949b.f35800b)) & 4294967295L)) ^ (-9223372034707292160L));
                    } else {
                        c0951zmM9958k = null;
                    }
                }
                ts1 ts1Var = c0951zmM9958k != null ? new ts1(c0951zmM9958k, (byte) 1) : null;
                if (ts1Var != null) {
                    ar7Var.m575u(ts1Var);
                    ar7Var.m565f(true);
                }
                return dc9.f5870a;
            case 13:
                ArrayList arrayList = (ArrayList) this.f40994j;
                ArrayList arrayList2 = (ArrayList) this.f40995k;
                k36 k36Var = (k36) obj;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        ox5 ox5Var = (ox5) arrayList.get(i5);
                        k36.m5997i(k36Var, (l36) ox5Var.f26456i, ((p04) ox5Var.f26457j).f26552a);
                    }
                }
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    for (int i6 = 0; i6 < size2; i6++) {
                        ox5 ox5Var2 = (ox5) arrayList2.get(i6);
                        l36 l36Var = (l36) ox5Var2.f26456i;
                        w73 w73Var3 = (w73) ox5Var2.f26457j;
                        k36.m5997i(k36Var, l36Var, w73Var3 != null ? ((p04) w73Var3.mo240b()).f26552a : 0L);
                    }
                }
                return dc9.f5870a;
            case 14:
                w73 w73Var4 = (w73) this.f40994j;
                dd3 dd3Var = (dd3) this.f40995k;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                w73Var4.mo240b();
                md2.m7141L0(ve4Var, dd3Var, new v05(ve4Var, (byte) 3));
                b04.m781s(ve4Var, dd3Var);
                return dc9.f5870a;
            case 15:
                w73 w73Var5 = (w73) this.f40994j;
                y73 y73Var3 = (y73) this.f40995k;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                w73Var5.mo240b();
                y73Var3.mo37c(bool);
                return dc9.f5870a;
            case 16:
                Boolean bool2 = (Boolean) this.f40994j;
                ck7 ck7Var = (ck7) this.f40995k;
                u39 u39Var = (u39) obj;
                u39Var.getClass();
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                    z = true;
                } else {
                    zBooleanValue = ((u39) ck7Var.f4584i).f35064a;
                    z = false;
                }
                return u39.m10602a(u39Var, zBooleanValue, false, false, z, null, 16);
            case 17:
                m83 m83Var = (m83) this.f40994j;
                j39 j39Var2 = (j39) this.f40995k;
                y73 y73Var4 = (y73) obj;
                y73Var4.getClass();
                m83Var.mo5o(j39Var2, y73Var4);
                return dc9.f5870a;
            case 18:
                e65.m2776G((zo1) this.f40994j, null, cp1.f4897l, new og8((b89) this.f40995k, null), 1);
                return new C0730tn((byte) 3);
            case 19:
                b89 b89Var = (b89) this.f40994j;
                b89 b89Var2 = (b89) this.f40995k;
                b89Var.f2284k.add(b89Var2);
                return new f90(b89Var, b89Var2, (byte) 24);
            case 20:
                return new f90((b89) this.f40994j, (u79) this.f40995k, (byte) 25);
            case 21:
                iv0 iv0Var = (iv0) this.f40994j;
                ((v18) iv0Var).m10924O1(new he8(new xw7(Thread.currentThread(), (zo1) this.f40995k, (byte) 23)));
                return new sm7(iv0Var, (byte) 1);
            case 22:
                b89 b89Var3 = (b89) this.f40994j;
                y79 y79Var = (y79) this.f40995k;
                b89Var3.f2283j.add(y79Var);
                return new f90(b89Var3, y79Var, (byte) 26);
            case 23:
                Thread thread = (Thread) this.f40994j;
                zo1 zo1Var = (zo1) this.f40995k;
                w73 w73Var6 = (w73) obj;
                if (thread == Thread.currentThread()) {
                    w73Var6.mo240b();
                } else {
                    e65.m2776G(zo1Var, null, null, new wr0(w73Var6, null, (byte) 3), 3);
                }
                return dc9.f5870a;
            case 24:
                dz3 dz3Var = (dz3) this.f40994j;
                aa9 aa9Var = (aa9) this.f40995k;
                da9 da9Var = (da9) obj;
                synchronized (((gm7) dz3Var.f6937j)) {
                    boolean zMo997b = da9Var.mo997b();
                    fv4 fv4Var = (fv4) dz3Var.f6938k;
                    if (zMo997b) {
                    }
                }
                return dc9.f5870a;
            case 25:
                C0765ul c0765ul = (C0765ul) this.f40994j;
                hy5 hy5Var2 = (hy5) this.f40995k;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long width = (((long) (c0765ul.f35826a.getWidth() / 4)) << 32) | (((long) (c0765ul.f35826a.getHeight() / 2)) & 4294967295L);
                int i7 = (int) (width >> 32);
                if (i7 > 0 && (i = (int) (width & 4294967295L)) > 0) {
                    int iM4727h = hy5Var2.m4727h();
                    md2.m7152n0(md2Var, c0765ul, (((long) ((iM4727h % 4) * i7)) << 32) | (((long) ((iM4727h / 4) * i)) & 4294967295L), width, 0L, (((long) j15.m5435C(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) j15.m5435C(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), 0.0f, null, 0, 488);
                }
                return dc9.f5870a;
            case 26:
                bd9 bd9Var = (bd9) this.f40994j;
                y73 y73Var5 = (y73) this.f40995k;
                ((Long) obj).getClass();
                float f2 = bd9Var.f2539e;
                bd9Var.f2539e = 0.0f;
                y73Var5.mo37c(Float.valueOf(f2));
                return dc9.f5870a;
            case 27:
                List list = (List) this.f40994j;
                ef5 ef5Var2 = (ef5) this.f40995k;
                mi4 mi4Var2 = (mi4) obj;
                mi4Var2.getClass();
                mi4.m7188S(mi4Var2, "all", new bh1(-358043441, true, new f40(ef5Var2, (byte) 2)), 2);
                mi4Var2.m7191T(list.size(), new m67(new z59((byte) 11), list, (byte) 16), new n67(list, (byte) 6), new bh1(802480018, true, new pp0(list, ef5Var2, (byte) 1)));
                return dc9.f5870a;
            case 28:
                nn9 nn9Var = (nn9) this.f40994j;
                View view = (View) this.f40995k;
                nn9Var.m7677a(view);
                return new f90(nn9Var, view, (byte) 27);
            default:
                xi5 xi5Var = (xi5) this.f40994j;
                bi5 bi5Var = (bi5) this.f40995k;
                String str3 = (String) obj;
                str3.getClass();
                if (z14.m12812k(xi5Var.f40371b.m5113f(), bi5Var)) {
                    fy4.m3780u0(xi5Var, str3);
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ xw7(Object obj, Object obj2, byte b) {
        this.f40993i = b;
        this.f40994j = obj;
        this.f40995k = obj2;
    }
}
