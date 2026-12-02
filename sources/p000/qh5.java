package p000;

import android.content.Context;
import com.skiy.lane.internal.C0103N;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28819i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f28820j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f28821k;

    public /* synthetic */ qh5(gi5 gi5Var, bi5 bi5Var, boolean z) {
        this.f28819i = (byte) 2;
        this.f28820j = gi5Var;
        this.f28821k = bi5Var;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0227  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        xf8 xf8Var;
        ao5 ao5Var;
        Object value;
        int i;
        boolean z = true;
        int i2 = 0;
        switch (this.f28819i) {
            case 0:
                dc9 dc9Var = dc9.f5870a;
                wh5 wh5Var = (wh5) this.f28820j;
                List list = (List) this.f28821k;
                if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                    boolean z2 = wh5Var.f38746e;
                    dg5 dg5Var = wh5Var.f38742a;
                    if (z2) {
                        ((C0432lm) dg5Var).m6892j(wh5Var.f38747f, xb1.m12033M0(list, 2));
                    } else {
                        List listM12033M0 = xb1.m12033M0(list, 3);
                        ArrayList arrayList = new ArrayList(yb1.m12566V(listM12033M0, 10));
                        Iterator it = listM12033M0.iterator();
                        while (it.hasNext()) {
                            arrayList.add(wh5Var.m11517b((v86) it.next()));
                        }
                        C0432lm c0432lm = (C0432lm) dg5Var;
                        synchronized (c0432lm.f20038m) {
                            ch5 ch5Var = c0432lm.f20039n;
                            ch5Var.getClass();
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj = arrayList.get(i2);
                                i2++;
                                if (hashSet.add(ch5.m1735e((v86) obj))) {
                                    arrayList2.add(obj);
                                }
                            }
                            ch5Var.f4315f = xb1.m12033M0(arrayList2, 3);
                            ch5Var.m1739c();
                        }
                    }
                }
                return dc9Var;
            case 1:
                wh5 wh5Var2 = (wh5) this.f28820j;
                v56 v56Var = (v56) this.f28821k;
                long jM11518c = wh5Var2.m11518c();
                v56Var.getClass();
                C0103N.f4874a.b19(jM11518c, v56Var.f36625c, v56Var.f36626d, xb1.m12038R0(v56Var.f36627e.f31794a), v56Var.f36623a && v56Var.f36624b > 0);
                return dc9.f5870a;
            case 2:
                gi5 gi5Var = (gi5) this.f28820j;
                bi5 bi5Var = (bi5) this.f28821k;
                synchronized (gi5Var.f11173a) {
                    mg8 mg8Var = gi5Var.f11174b;
                    Iterable iterable = (Iterable) mg8Var.getValue();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (z14.m12812k((bi5) obj2, bi5Var)) {
                            mg8Var.m7181m(null, arrayList3);
                        } else {
                            arrayList3.add(obj2);
                        }
                    }
                    mg8Var.m7181m(null, arrayList3);
                }
                return dc9.f5870a;
            case 3:
                j05 j05Var = (j05) this.f28820j;
                ij7 ij7Var = (ij7) this.f28821k;
                if (((h90) j05Var.f15462j).get() == 0) {
                    ij7Var.mo240b();
                }
                return dc9.f5870a;
            case 4:
                jo5 jo5Var = (jo5) this.f28820j;
                if (((Boolean) ((ef5) this.f28821k).getValue()).booleanValue()) {
                    eo5 eo5Var = jo5Var.f16518f;
                    if (!eo5Var.f8098o && eo5Var.f8097n && eo5Var.m3045c() && (((xf8Var = eo5Var.f8079C) == null || !xf8Var.mo892g()) && (ao5Var = eo5Var.f8096m) != null)) {
                        long j = eo5Var.f8099p;
                        List list2 = eo5Var.f8105v;
                        ArrayList arrayList4 = new ArrayList(yb1.m12566V(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add(((AbstractC0704sy) it2.next()).mo4145a());
                        }
                        Set setM12046Y0 = xb1.m12046Y0(arrayList4);
                        mg8 mg8Var2 = eo5Var.f8094k;
                        do {
                            value = mg8Var2.getValue();
                        } while (!mg8Var2.m7179k(value, fo5.m3597a((fo5) value, null, null, false, false, false, null, null, true, null, null, 639)));
                        xf8 xf8VarM2776G = e65.m2776G(eo5Var.f8084a, null, cp1.f4895j, new C0572pe(eo5Var, ao5Var, j, setM12046Y0, (nn1) null, (byte) 8), 1);
                        eo5Var.f8079C = xf8VarM2776G;
                        xf8VarM2776G.start();
                    }
                }
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((y73) this.f28820j).mo37c((kn5) this.f28821k);
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return "Only found " + ((ak7) this.f28820j).f987i + " digits in a row, but need to parse " + ((wo5) this.f28821k).m11611b();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return sd5.m9749v((String) this.f28820j, wl8.f38942g, new g48[0], new oy4((dq2) this.f28821k, (byte) 8));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return (g31) fy5.m3811U(ub3.f35381i, (qo1) this.f28820j, new tw3((gv5) this.f28821k, null, (byte) 25), 2).f11458i;
            case 9:
                it5 it5Var = (it5) this.f28820j;
                int iIntValue = ((Number) ((ef5) this.f28821k).getValue()).intValue();
                if (iIntValue == 1) {
                    pg9 pg9Var = (pg9) it5Var.f15176m.getValue();
                    if ((pg9Var instanceof og9) || (pg9Var instanceof lg9) || (pg9Var instanceof mg9)) {
                        it5Var.f15167d.m7181m(null, new ct5(jd4.m5641b(mc4.f21468R9, new Object[0])));
                    } else {
                        e65.m2776G(r00.m9066R(it5Var), null, null, new w05(it5Var, null, (byte) 6), 3);
                    }
                } else if (iIntValue != 2) {
                    if (iIntValue == 3) {
                        it5Var.getClass();
                        e65.m2776G(r00.m9066R(it5Var), null, null, new C0092cf(it5Var, null, (byte) 15), 3);
                    }
                } else if (((Set) it5Var.f15188y.getValue()).size() < 3) {
                    it5Var.f15167d.m7181m(null, new ct5(jd4.m5641b(mc4.f21429P0, new Object[0])));
                } else {
                    it5Var.f15169f.m7181m(null, 3);
                }
                return dc9.f5870a;
            case 10:
                return ka5.m6120I(((bc1) ((jg8) this.f28820j).getValue()).f2457a, (pq3) this.f28821k);
            case 11:
                kg8 kg8Var = (kg8) this.f28820j;
                se7 se7Var = (se7) this.f28821k;
                if (((Boolean) kg8Var.getValue()).booleanValue() || z14.m12812k(((C0702sw) se7Var.f32186i.getValue()).f32949a, Boolean.FALSE)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                ((y73) this.f28820j).mo37c(Integer.valueOf(j15.m5435C(((gy5) this.f28821k).m4324h())));
                return dc9.f5870a;
            case 13:
                ((y73) this.f28820j).mo37c((e19) this.f28821k);
                return dc9.f5870a;
            case 14:
                ue6 ue6Var = (ue6) this.f28820j;
                y73 y73Var = (y73) this.f28821k;
                Long l = ue6Var.f35563b;
                l.longValue();
                y73Var.mo37c(l);
                return Boolean.TRUE;
            case 15:
                me3 me3Var = (me3) this.f28820j;
                ef5 ef5Var = (ef5) this.f28821k;
                ((t36) me3Var).m10055a(0);
                ((w73) ef5Var.getValue()).mo240b();
                return dc9.f5870a;
            case 16:
                ef5 ef5Var2 = (ef5) this.f28820j;
                List list3 = (List) this.f28821k;
                Long l2 = (Long) ef5Var2.getValue();
                if (l2 == null) {
                    return null;
                }
                long jLongValue = l2.longValue();
                int size2 = list3.size();
                zl5.m13015O(list3.size(), size2);
                int i3 = size2 - 1;
                while (true) {
                    if (i2 <= i3) {
                        i = (i2 + i3) >>> 1;
                        int iCompareTo = Long.valueOf(((qe6) list3.get(i)).f28693b).compareTo(l2);
                        if (iCompareTo < 0) {
                            i2 = i + 1;
                        } else if (iCompareTo > 0) {
                            i3 = i - 1;
                        }
                    } else {
                        i = -(i2 + 1);
                    }
                }
                if (i < 0) {
                    i = (-i) - 2;
                }
                qe6 qe6Var = (qe6) xb1.m12061l0(i, list3);
                if (qe6Var == null || jLongValue >= qe6Var.f28694c) {
                    return null;
                }
                return qe6Var;
            case 17:
                pe6 pe6Var = (pe6) this.f28820j;
                ef5 ef5Var3 = (ef5) this.f28821k;
                if (!pe6Var.f27197b || ef5Var3.getValue() == null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 18:
                ((y73) this.f28820j).mo37c((s96) this.f28821k);
                return dc9.f5870a;
            case 19:
                ko5 ko5Var = (ko5) this.f28820j;
                ef5 ef5Var4 = (ef5) this.f28821k;
                if (ko5Var != null) {
                    ef5Var4.setValue(ko5Var);
                }
                return dc9.f5870a;
            case 20:
                return Integer.valueOf(((e42) this.f28820j).mo849H0(((gb2) ((w73) this.f28821k).mo240b()).f10801i));
            case 21:
                ((ef5) this.f28821k).setValue((mq5) ((jg8) this.f28820j).getValue());
                return dc9.f5870a;
            case 22:
                fm6 fm6Var = (fm6) this.f28820j;
                ef5 ef5Var5 = (ef5) this.f28821k;
                String str = fm6Var.f9603c;
                if (str != null) {
                    ef5Var5.setValue(str);
                }
                return dc9.f5870a;
            case 23:
                sq6 sq6Var = (sq6) this.f28820j;
                ef5 ef5Var6 = (ef5) this.f28821k;
                mg8 mg8Var3 = sq6Var.f32737c;
                if (!((rq6) mg8Var3.getValue()).f31012e) {
                    xf8 xf8Var2 = sq6Var.f32739e;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    sq6Var.f32739e = null;
                    sq6Var.f32740f = null;
                    mg8Var3.m7181m(null, new rq6(null, 63));
                }
                if (!((rq6) sq6Var.f32738d.f32186i.getValue()).f31008a) {
                    ((y73) ef5Var6.getValue()).mo37c(Boolean.FALSE);
                }
                return dc9.f5870a;
            case 24:
                ms6 ms6Var = (ms6) this.f28820j;
                ((ef5) this.f28821k).setValue(Boolean.FALSE);
                ms6Var.m7327v();
                return dc9.f5870a;
            case 25:
                ((y73) this.f28820j).mo37c((es6) this.f28821k);
                return dc9.f5870a;
            case 26:
                ((sr0) this.f28820j).mo37c((j39) this.f28821k);
                return dc9.f5870a;
            case 27:
                ((ei1) this.f28820j).f7727m = (m83) this.f28821k;
                return dc9.f5870a;
            case 28:
                return new File(((Context) this.f28820j).getApplicationContext().getFilesDir(), "datastore/".concat(((bj4) this.f28821k).f2716a.concat(".preferences_pb")));
            default:
                l12 l12Var = (l12) this.f28820j;
                ef5 ef5Var7 = (ef5) this.f28821k;
                float fM7751j = nv4.m7751j(Math.abs(l12Var.m2600l() + (l12Var.m2599k() - 4)), 0.0f, 1.0f);
                return Float.valueOf(((Boolean) ef5Var7.getValue()).booleanValue() ? 0.0f : 1.0f - (fM7751j * fM7751j));
        }
    }

    public /* synthetic */ qh5(Object obj, Object obj2, byte b) {
        this.f28819i = b;
        this.f28820j = obj;
        this.f28821k = obj2;
    }
}
