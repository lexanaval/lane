package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class my6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23003i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f23004j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f23005k;

    public /* synthetic */ my6(w73 w73Var, j18 j18Var) {
        this.f23003i = (byte) 17;
        this.f23004j = w73Var;
        this.f23005k = j18Var;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0381 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0383 A[LOOP:4: B:140:0x0350->B:150:0x0383, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x0386 A[SYNTHETIC] */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        jk4 jk4Var;
        gk4 gk4Var;
        Object value;
        xm7 xm7Var;
        ArrayList arrayList;
        Object value2;
        Object value3;
        int i;
        String str;
        f08 f08Var;
        g08 g08Var;
        long j;
        tw8 tw8VarM9871d;
        sj4 sj4Var;
        C0699st c0699st;
        byte b = this.f23003i;
        int i2 = 2;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f23004j;
        Object obj2 = this.f23005k;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj;
                if (!((lz6) obj2).f20606c) {
                    w73Var.mo240b();
                }
                return dc9Var;
            case 1:
                ((zz6) obj2).m13194w();
                ((w73) obj).mo240b();
                return dc9Var;
            case 2:
                ((y73) obj2).mo37c((z37) obj);
                return dc9Var;
            case 3:
                ((ef5) obj).setValue(((a47) obj2).f152a);
                return dc9Var;
            case 4:
                ef5 ef5Var = (ef5) obj;
                if (!((y57) obj2).m12436a()) {
                    ((w73) ef5Var.getValue()).mo240b();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((n57) obj2).m7418e((ch0) obj);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((y73) obj2).mo37c((ch0) obj);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                m77 m77Var = (m77) obj;
                ((y73) obj2).mo37c(new jz6(m77Var.f20972a, m77Var.f20973b, m77Var.f20975d));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                y73 y73Var = (y73) obj2;
                p67 p67Var = (p67) obj;
                StringBuilder sb = new StringBuilder();
                yp0 yp0Var = p67Var.f26877a;
                sb.append(ho0.m4634g(yp0Var.f42176b.f25974b));
                vp0 vp0Var = yp0Var.f42175a;
                sb.append("\n" + vp0Var.f37395c + " / " + vp0Var.f37396d);
                String str2 = p67Var.f26878b;
                if (!nl8.m7654p0(str2)) {
                    sb.append(jd4.m5641b(mc4.f21927v9, nl8.m7661w0(str2, "@")));
                }
                y73Var.mo37c(sb.toString());
                return dc9Var;
            case 9:
                xf7 xf7Var = (xf7) obj;
                xf7Var.getClass();
                mi7 mi7Var = ((oi7) obj2).f25506b;
                mi7Var.getClass();
                mi7Var.m7195d(new j17(xf7Var, (byte) 8));
                return dc9Var;
            case 10:
                ye5 ye5Var = (ye5) obj2;
                hj1 hj1Var = (hj1) obj;
                Object[] objArr = ye5Var.f41744b;
                long[] jArr = ye5Var.f41743a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    hj1Var.m4566z(objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 == 8) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        } else if (i3 != length) {
                            i3++;
                        }
                    }
                }
                return dc9Var;
            case 11:
                zm7 zm7Var = (zm7) obj2;
                y73 y73Var2 = (y73) obj;
                se7 se7Var = zm7Var.f43601e;
                if (!((xm7) se7Var.f32186i.getValue()).f40617h) {
                    xm7 xm7Var2 = (xm7) se7Var.f32186i.getValue();
                    if (!xm7Var2.f40619j && !xm7Var2.f40620k && !xm7Var2.f40618i) {
                        z = false;
                    }
                    zm7Var.f43600d.m11088d();
                    y73Var2.mo37c(Boolean.valueOf(z));
                }
                return dc9Var;
            case 12:
                String str3 = (String) obj;
                vm7 vm7Var = ((zm7) obj2).f43600d;
                vm7Var.getClass();
                mg8 mg8Var = vm7Var.f37306e;
                xm7 xm7Var3 = (xm7) mg8Var.getValue();
                if (xm7Var3.m12241b() && (jk4Var = xm7Var3.f40610a) != null && (gk4Var = jk4Var.f16366p) != null && gk4Var.f11324b && xm7Var3.f40612c.contains(str3)) {
                    vm7Var.f37310i = xb1.m12074y0(vm7Var.f37310i, new qr6(str3));
                    do {
                        value = mg8Var.getValue();
                        xm7Var = (xm7) value;
                        List list = xm7Var.f40612c;
                        arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (!z14.m12812k((String) obj3, str3)) {
                                arrayList.add(obj3);
                            }
                        }
                    } while (!mg8Var.m7179k(value, xm7.m12240a(xm7Var, null, null, arrayList, null, false, false, false, false, false, false, null, null, 6139)));
                }
                return dc9Var;
            case 13:
                return Boolean.valueOf(b04.m742F((qo1) obj2) && ((Boolean) ((w73) obj).mo240b()).booleanValue());
            case 14:
                return sd5.m9749v((String) obj2, xt6.f40878e, new g48[0], new ez7((fz7) obj, (byte) 0));
            case 15:
                ((y73) obj2).mo37c(((e18) obj).f7024a);
                return dc9Var;
            case 16:
                return Float.valueOf(nv4.m7751j(((Number) ((jg8) obj2).getValue()).floatValue(), 0.0f, 1.0f) * ((hy5) obj).m4727h());
            case 17:
                j18 j18Var = (j18) obj2;
                ((w73) obj).mo240b();
                mg8 mg8Var2 = j18Var.f15537c;
                if (!nl8.m7654p0(((e18) mg8Var2.getValue()).f7024a)) {
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, e18.m2729a((e18) value2, null, null, null, null, d18.f5363j, null, null, null, null, null, 2031)));
                    mg8 mg8Var3 = j18Var.f15538d;
                    do {
                        value3 = mg8Var3.getValue();
                        m08 m08Var = (m08) value3;
                        i = m08Var.f20649d + 1;
                        str = m08Var.f20646a;
                        f08Var = m08Var.f20647b;
                        g08Var = m08Var.f20648c;
                        str.getClass();
                        f08Var.getClass();
                        g08Var.getClass();
                    } while (!mg8Var3.m7179k(value3, new m08(str, f08Var, g08Var, i)));
                }
                return dc9Var;
            case 18:
                SharedPreferences sharedPreferences = ((Context) obj2).getSharedPreferences((String) obj, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 19:
                c98 c98Var = (c98) obj2;
                zo1 zo1Var = (zo1) obj;
                if (((Boolean) c98Var.f3935c.mo37c(d98.f5744k)).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 10), 3);
                }
                return Boolean.TRUE;
            case 20:
                ((y73) obj2).mo37c((ih8) obj);
                return dc9Var;
            case 21:
                ((ef5) obj).setValue((qz6) obj2);
                return dc9Var;
            case 22:
                Context context = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                qu4.m8969y(PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592));
                return dc9Var;
            case 23:
                at8 at8Var = (at8) obj2;
                ak7 ak7Var = (ak7) obj;
                at8Var.f1647B.m8327d();
                if (at8Var.f23514v && ((jj4) ((dm9) z14.m12822v(at8Var, oj1.f25538u))).m5719b()) {
                    i2 = 1;
                }
                int i6 = ak7Var.f987i;
                int i7 = i2 * i6;
                ak7Var.f987i = i6 * (-1);
                return Integer.valueOf(i7);
            case 24:
                ot8 ot8Var = (ot8) obj;
                if (!((pv8) obj2).f27972h) {
                    f03 f03Var = ot8Var.f26228J;
                    if (f03Var.f23514v) {
                        zz2.m13178w1(f03Var.f8658D);
                    }
                }
                return dc9Var;
            case 25:
                yu8 yu8Var = (yu8) obj2;
                long j3 = ((x04) ((ef5) obj).getValue()).f39501a;
                nq5 nq5VarM12727g = yu8Var.m12727g();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (nq5VarM12727g != null) {
                    long j4 = nq5VarM12727g.f24231a;
                    C0699st c0699stM12731k = yu8Var.m12731k();
                    if (c0699stM12731k != null && c0699stM12731k.f32825j.length() != 0) {
                        ce3 ce3Var = (ce3) yu8Var.f42397q.getValue();
                        int i8 = ce3Var == null ? -1 : av8.f1727a[ce3Var.ordinal()];
                        if (i8 != -1) {
                            if (i8 == 1 || i8 == 2) {
                                long j5 = yu8Var.m12732l().f3362b;
                                int i9 = dx8.f6869c;
                                j = j5 >> 32;
                            } else {
                                if (i8 != 3) {
                                    fr2.m3615n();
                                    return null;
                                }
                                long j6 = yu8Var.m12732l().f3362b;
                                int i10 = dx8.f6869c;
                                j = j6 & 4294967295L;
                            }
                            int i11 = (int) j;
                            sj4 sj4Var2 = yu8Var.f42384d;
                            if (sj4Var2 != null && (tw8VarM9871d = sj4Var2.m9871d()) != null && (sj4Var = yu8Var.f42384d) != null && (c0699st = sj4Var.f32447a.f26185a) != null) {
                                int iM7752k = nv4.m7752k(yu8Var.f42382b.mo10783l(i11), 0, c0699st.f32825j.length());
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (tw8VarM9871d.m10426d(j4) >> 32));
                                sw8 sw8Var = tw8VarM9871d.f34799a;
                                fd5 fd5Var = sw8Var.f32983b;
                                int iM3456d = fd5Var.m3456d(iM7752k);
                                float fM9954g = sw8Var.m9954g(iM3456d);
                                float fM9955h = sw8Var.m9955h(iM3456d);
                                float fM7751j = nv4.m7751j(fIntBitsToFloat, Math.min(fM9954g, fM9955h), Math.max(fM9954g, fM9955h));
                                if (x04.m11749a(j3, 0L) || Math.abs(fIntBitsToFloat - fM7751j) <= ((int) (j3 >> 32)) / 2) {
                                    float fM3458f = fd5Var.m3458f(iM3456d);
                                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM7751j)) << 32) | (((long) Float.floatToRawIntBits(((fd5Var.m3454b(iM3456d) - fM3458f) / 2.0f) + fM3458f)) & 4294967295L);
                                }
                            }
                        }
                    }
                }
                return new nq5(jFloatToRawIntBits);
            case 26:
                sd9 sd9Var = (sd9) obj;
                uo4 uo4Var = (uo4) ((C0662rt) obj2).f31100a;
                if (uo4Var instanceof to4) {
                    try {
                        sd9Var.mo8697a(((to4) uo4Var).f34441a);
                        break;
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return dc9Var;
            case 27:
                q19 q19Var = (q19) obj;
                if (!((n19) obj2).f23128d) {
                    q19Var.mo1512m();
                }
                return dc9Var;
            case 28:
                pd4 pd4Var = (pd4) obj2;
                ef5 ef5Var2 = (ef5) obj;
                pd4 pd4Var2 = (pd4) ef5Var2.getValue();
                if (z14.m12812k(pd4Var2 != null ? pd4Var2.f27138a : null, pd4Var.f27138a)) {
                    ef5Var2.setValue(null);
                }
                return dc9Var;
            default:
                ((y73) obj2).mo37c(((pd4) obj).f27141d);
                return dc9Var;
        }
    }

    public /* synthetic */ my6(ww8 ww8Var, C0662rt c0662rt, sd9 sd9Var) {
        this.f23003i = (byte) 26;
        this.f23005k = c0662rt;
        this.f23004j = sd9Var;
    }

    public /* synthetic */ my6(Object obj, Object obj2, byte b) {
        this.f23003i = b;
        this.f23005k = obj;
        this.f23004j = obj2;
    }
}
