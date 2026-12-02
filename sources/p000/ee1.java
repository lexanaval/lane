package p000;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ee1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7581i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7582j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7583k;

    public /* synthetic */ ee1(Object obj, Object obj2, byte b) {
        this.f7581i = b;
        this.f7582j = obj;
        this.f7583k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x039c  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ba  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        List listM12073x0;
        fc8 fc8VarM4014f;
        long jM9638a;
        cp5 cp5Var = null;
        wl3VarArr = null;
        wl3[] wl3VarArr = null;
        switch (this.f7581i) {
            case 0:
                qe8 qe8Var = (qe8) this.f7582j;
                w73 w73Var = (w73) this.f7583k;
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                w73Var.mo240b();
                return dc9.f5870a;
            case 1:
                return zl5.m13004D(new ox5((nt2) this.f7582j, (p91) this.f7583k));
            case 2:
                fj1 fj1Var = (fj1) this.f7582j;
                Object obj = this.f7583k;
                k93 k93Var = fj1Var.f9500i;
                gc8 gc8Var = k93Var.f17474c;
                fc8 fc8VarM4014f2 = gc8Var.m4014f();
                int i = 0;
                while (true) {
                    try {
                        if (i < gc8Var.f10863j) {
                            if (fc8VarM4014f2.m3397l(i)) {
                                Object objM3399n = fc8VarM4014f2.m3399n(i);
                                if (objM3399n != obj) {
                                    o93 o93Var = objM3399n instanceof o93 ? (o93) objM3399n : null;
                                    if ((o93Var != null ? o93Var.f25019a : null) == obj) {
                                    }
                                }
                                cp5 cp5Var2 = new cp5(i, null);
                                fc8VarM4014f2.m3388c();
                                cp5Var = cp5Var2;
                                if (cp5Var != null) {
                                    int i2 = cp5Var.f4907a;
                                    Integer num = cp5Var.f4908b;
                                    fc8VarM4014f = gc8Var.m4014f();
                                    try {
                                        ArrayList arrayListM6278O = kg3.m6278O(fc8VarM4014f, i2, num);
                                        fc8VarM4014f.m3388c();
                                        listM12073x0 = xb1.m12073x0(arrayListM6278O, k93Var.m6044J());
                                    } catch (Throwable th) {
                                        fc8VarM4014f.m3388c();
                                        throw th;
                                    }
                                } else {
                                    listM12073x0 = wn2.f38991i;
                                }
                                return new li1(listM12073x0, k93Var.f17453C);
                            }
                            int[] iArr = fc8VarM4014f2.f9200b;
                            int i3 = i + 1;
                            int iM4972d = (i3 < fc8VarM4014f2.f9201c ? iArr[(i3 * 5) + 4] : fc8VarM4014f2.f9203e) - ic8.m4972d(iArr, i);
                            int i4 = 0;
                            while (true) {
                                if (i4 >= iM4972d) {
                                    i = i3;
                                } else {
                                    Object objM3393h = fc8VarM4014f2.m3393h(i, i4);
                                    if (objM3393h != obj) {
                                        o93 o93Var2 = objM3393h instanceof o93 ? (o93) objM3393h : null;
                                        if ((o93Var2 != null ? o93Var2.f25019a : null) != obj) {
                                            i4++;
                                        }
                                    }
                                    cp5Var = new cp5(i, Integer.valueOf(i4));
                                }
                            }
                        }
                        fc8VarM4014f2.m3388c();
                        if (cp5Var != null) {
                            int i5 = cp5Var.f4907a;
                            Integer num2 = cp5Var.f4908b;
                            fc8VarM4014f = gc8Var.m4014f();
                            ArrayList arrayListM6278O2 = kg3.m6278O(fc8VarM4014f, i5, num2);
                            fc8VarM4014f.m3388c();
                            listM12073x0 = xb1.m12073x0(arrayListM6278O2, k93Var.m6044J());
                        } else {
                            listM12073x0 = wn2.f38991i;
                        }
                        return new li1(listM12073x0, k93Var.f17453C);
                    } catch (Throwable th2) {
                        fc8VarM4014f2.m3388c();
                        throw th2;
                    }
                }
            case 3:
                ((y73) this.f7582j).mo37c(((ck7) this.f7583k).f4584i);
                return dc9.f5870a;
            case 4:
                return new p04(dz0.m2649d0(((vr8) this.f7582j).mo6990k((be4) ((w73) this.f7583k).mo240b())));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((cs8) this.f7582j).f5059d.mo37c((is8) this.f7583k);
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                b52 b52Var = (b52) this.f7582j;
                y73 y73Var = (y73) this.f7583k;
                if (b52Var.f2093c != null) {
                    y73Var.mo37c(null);
                }
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((d52) this.f7582j).m2231t((String) this.f7583k);
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((y73) this.f7582j).mo37c(((n52) this.f7583k).f23252a);
                return dc9.f5870a;
            case 9:
                ((n82) this.f7582j).mo7449e((bi5) this.f7583k, false);
                return dc9.f5870a;
            case 10:
                ((Context) this.f7582j).unregisterReceiver((C0427lh) this.f7583k);
                return dc9.f5870a;
            case 11:
                ef5 ef5Var = (ef5) this.f7582j;
                hm2 hm2Var = (hm2) this.f7583k;
                if (((Boolean) ef5Var.getValue()).booleanValue()) {
                    hm2Var.f13003b.m2052h();
                }
                return dc9.f5870a;
            case 12:
                dq2 dq2Var = (dq2) this.f7582j;
                String str = (String) this.f7583k;
                aq2 aq2Var = (aq2) dq2Var.f6510c;
                if (aq2Var == null) {
                    Enum[] enumArr = (Enum[]) dq2Var.f6509b;
                    aq2Var = new aq2(enumArr.length, str);
                    for (Enum r0 : enumArr) {
                        aq2Var.m8493l(r0.name(), false);
                    }
                }
                return aq2Var;
            case 13:
                ((ck7) this.f7582j).f4584i = z14.m12822v((wz2) this.f7583k, z26.f42764a);
                return dc9.f5870a;
            case 14:
                ((ck7) this.f7582j).f4584i = ((zz2) this.f7583k).m13181p1();
                return dc9.f5870a;
            case 15:
                ((ck7) this.f7582j).f4584i = z14.m12822v((f03) this.f7583k, z26.f42764a);
                return dc9.f5870a;
            case 16:
                u73 u73Var = (u73) this.f7582j;
                ((ef5) this.f7583k).setValue(null);
                u73Var.f35236h.m298b();
                return dc9.f5870a;
            case 17:
                l86 l86Var = (l86) this.f7582j;
                ef5 ef5Var2 = (ef5) this.f7583k;
                l86Var.m6647n();
                ef5Var2.setValue(Boolean.FALSE);
                return dc9.f5870a;
            case 18:
                ya3 ya3Var = (ya3) this.f7582j;
                w73 w73Var2 = (w73) this.f7583k;
                ya3Var.m12560b();
                w73Var2.mo240b();
                return dc9.f5870a;
            case 19:
                ((zf3) this.f7582j).m12931d((nb5) this.f7583k);
                return dc9.f5870a;
            case 20:
                return new oo4(zl5.m13005E(((jg8) this.f7582j).getValue(), ((jg8) this.f7583k).getValue()), null, 0L, 9187343239835811840L, 0);
            case 21:
                ((y73) this.f7582j).mo37c((qh3) this.f7583k);
                return dc9.f5870a;
            case 22:
                nj3 nj3Var = (nj3) this.f7582j;
                ef5 ef5Var3 = (ef5) this.f7583k;
                if (!((Boolean) ef5Var3.getValue()).booleanValue()) {
                    nj3Var.m7588u();
                    ef5Var3.setValue(Boolean.TRUE);
                }
                return dc9.f5870a;
            case 23:
                nj3 nj3Var2 = (nj3) this.f7582j;
                C0715t8 c0715t8 = (C0715t8) this.f7583k;
                lg3 lg3VarM3508c = nj3Var2.f23902b.m3508c();
                if (lg3VarM3508c == null) {
                    return null;
                }
                String strM10105h = c0715t8.m10105h();
                long j = lg3VarM3508c.f19715b;
                String str2 = lg3VarM3508c.f19716c;
                String str3 = lg3VarM3508c.f19717d;
                StringBuilder sb = new StringBuilder();
                sb.append(strM10105h);
                sb.append(":");
                sb.append(j);
                sb.append(":");
                return tc5.m10173p(sb, str2, ":", str3);
            case 24:
                ((y73) this.f7582j).mo37c((el9) this.f7583k);
                return dc9.f5870a;
            case 25:
                pl3 pl3Var = (pl3) this.f7582j;
                pl3Var.f27433i.mo7608a(pl3Var, (s68) ((ck7) this.f7583k).f4584i);
                return dc9.f5870a;
            case 26:
                pl3 pl3Var2 = (pl3) this.f7582j;
                wl3 wl3Var = (wl3) this.f7583k;
                try {
                    pl3Var2.f27433i.mo7236b(wl3Var);
                    break;
                } catch (IOException e) {
                    r36 r36Var = r36.f29918a;
                    r36.f29918a.mo3036i("Http2Connection.Listener failure for " + pl3Var2.f27435k, 4, e);
                    try {
                        wl3Var.m11579d(zq2.f43747l, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return dc9.f5870a;
            case 27:
                C0199fa c0199fa = (C0199fa) this.f7582j;
                s68 s68Var = (s68) this.f7583k;
                ck7 ck7Var = new ck7();
                pl3 pl3Var3 = (pl3) c0199fa.f9055k;
                synchronized (pl3Var3.f27430E) {
                    synchronized (pl3Var3) {
                        s68 s68Var2 = pl3Var3.f27450z;
                        s68 s68Var3 = new s68();
                        s68Var2.getClass();
                        for (int i6 = 0; i6 < 10; i6++) {
                            if ((s68Var2.f31699a & (1 << i6)) != 0) {
                                s68Var3.m9639b(i6, s68Var2.f31700b[i6]);
                            }
                        }
                        for (int i7 = 0; i7 < 10; i7++) {
                            if ((s68Var.f31699a & (1 << i7)) != 0) {
                                s68Var3.m9639b(i7, s68Var.f31700b[i7]);
                            }
                        }
                        ck7Var.f4584i = s68Var3;
                        jM9638a = ((long) s68Var3.m9638a()) - ((long) s68Var2.m9638a());
                        if (jM9638a != 0 && !pl3Var3.f27434j.isEmpty()) {
                            wl3VarArr = (wl3[]) pl3Var3.f27434j.values().toArray(new wl3[0]);
                        }
                        s68 s68Var4 = (s68) ck7Var.f4584i;
                        s68Var4.getClass();
                        pl3Var3.f27450z = s68Var4;
                        yq8.m12711c(pl3Var3.f27442r, pl3Var3.f27435k + " onSettings", 0L, new ee1(pl3Var3, ck7Var, (byte) 25), 6);
                    }
                    try {
                        pl3Var3.f27430E.m12224f((s68) ck7Var.f4584i);
                    } catch (IOException e2) {
                        zq2 zq2Var = zq2.f43747l;
                        pl3Var3.m8442f(zq2Var, zq2Var, e2);
                    }
                    break;
                }
                if (wl3VarArr != null) {
                    for (wl3 wl3Var2 : wl3VarArr) {
                        synchronized (wl3Var2) {
                            wl3Var2.f38924m += jM9638a;
                            if (jM9638a > 0) {
                                wl3Var2.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return dc9.f5870a;
            case 28:
                it3 it3Var = (it3) this.f7582j;
                y73 y73Var2 = (y73) this.f7583k;
                if (it3Var != null) {
                    y73Var2.mo37c(it3Var);
                }
                return dc9.f5870a;
            default:
                ((ef5) this.f7583k).setValue(((it3) this.f7582j).name());
                return dc9.f5870a;
        }
    }
}
