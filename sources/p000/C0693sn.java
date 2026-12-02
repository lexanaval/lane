package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: sn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0693sn implements s15 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f32573a;

    /* JADX INFO: renamed from: b */
    public final Object f32574b;

    /* JADX INFO: renamed from: c */
    public final Object f32575c;

    public /* synthetic */ C0693sn(Object obj, Object obj2, byte b) {
        this.f32573a = b;
        this.f32574b = obj;
        this.f32575c = obj2;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        final l36 l36VarMo30s;
        boolean z5;
        ArrayList arrayList;
        ox5 ox5Var;
        byte b = this.f32573a;
        xn2 xn2Var = xn2.f40641i;
        Object obj = this.f32574b;
        Object obj2 = this.f32575c;
        switch (b) {
            case 0:
                ((nu6) obj).setParentLayoutDirection((ce4) obj2);
                return u15Var.mo7507T(0, 0, xn2Var, new C0099cm((byte) 3));
            case 1:
                List list2 = (List) obj;
                list.getClass();
                final int iM7603h = nl1.m7603h(j);
                float f = iM7603h;
                final int iM8076f = ol1.m8076f(j15.m5435C(1.07f * f), j);
                int iM5435C = j15.m5435C(0.17f * f);
                boolean z6 = true;
                if (iM5435C >= 0) {
                    z = true;
                    z2 = true;
                } else {
                    z = false;
                    z2 = false;
                }
                if (!(z2 & z)) {
                    uy3.m10832a("width and height must be >= 0");
                }
                long jM8078h = ol1.m8078h(iM5435C, iM5435C, iM5435C, iM5435C);
                List listM12033M0 = xb1.m12033M0(list, list2.size());
                final ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM12033M0, 10));
                Iterator it = listM12033M0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((o15) it.next()).mo30s(jM8078h));
                }
                final int iM5435C2 = j15.m5435C(f * 0.195f);
                o15 o15Var = (o15) list.get(list2.size());
                if (iM5435C2 >= 0) {
                    z3 = true;
                    z4 = true;
                } else {
                    z3 = false;
                    z4 = false;
                }
                if (!(z4 & z3)) {
                    uy3.m10832a("width and height must be >= 0");
                }
                final l36 l36VarMo30s2 = o15Var.mo30s(ol1.m8078h(iM5435C2, iM5435C2, iM5435C2, iM5435C2));
                int iMo849H0 = u15Var.mo849H0(48.0f);
                o15 o15Var2 = (o15) xb1.m12061l0(list2.size() + 1, list);
                if (o15Var2 != null) {
                    if (iMo849H0 >= 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                        z6 = false;
                    }
                    if (!(z5 & z6)) {
                        uy3.m10832a("width and height must be >= 0");
                    }
                    l36VarMo30s = o15Var2.mo30s(ol1.m8078h(iMo849H0, iMo849H0, iMo849H0, iMo849H0));
                } else {
                    l36VarMo30s = null;
                }
                final jg8 jg8Var = (jg8) obj2;
                return u15Var.mo7507T(iM7603h, iM8076f, xn2Var, new y73() { // from class: uh3
                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj3) {
                        k36 k36Var = (k36) obj3;
                        k36Var.getClass();
                        ArrayList arrayList3 = arrayList2;
                        int size = arrayList3.size();
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            final int i3 = iM7603h;
                            final int i4 = iM8076f;
                            if (i2 >= size) {
                                l36 l36Var = l36VarMo30s2;
                                int i5 = (i3 - l36Var.f19043i) / 2;
                                int iM5435C3 = j15.m5435C((i4 * 0.502f) - (l36Var.f19044j / 2.0f));
                                k36.m5998j(k36Var, l36Var, i5, iM5435C3);
                                int iM5435C4 = j15.m5435C(iM5435C2 * 0.65f);
                                l36 l36Var2 = l36VarMo30s;
                                if (l36Var2 != null) {
                                    k36.m5998j(k36Var, l36Var2, i5 + iM5435C4, iM5435C3 + iM5435C4);
                                }
                                return dc9.f5870a;
                            }
                            Object obj4 = arrayList3.get(i2);
                            int i6 = i2 + 1;
                            int i7 = i + 1;
                            if (i < 0) {
                                zl5.m13018R();
                                throw null;
                            }
                            l36 l36Var3 = (l36) obj4;
                            dl9 dl9Var = (dl9) yh3.f41879a.get(i);
                            float f2 = dl9Var.f6350a;
                            float f3 = dl9Var.f6351b;
                            final float f4 = f2 - 0.5f;
                            final float f5 = f3 - 0.502f;
                            int iM5435C5 = j15.m5435C((i3 * f2) - (l36Var3.f19043i / 2.0f));
                            int iM5435C6 = j15.m5435C((i4 * f3) - (l36Var3.f19044j / 2.0f));
                            final jg8 jg8Var2 = jg8Var;
                            k36.m5999k(k36Var, l36Var3, iM5435C5, iM5435C6, new y73() { // from class: vh3
                                @Override // p000.y73
                                /* JADX INFO: renamed from: c */
                                public final Object mo37c(Object obj5) {
                                    ar7 ar7Var = (ar7) obj5;
                                    ar7Var.getClass();
                                    double dFloatValue = ((Number) jg8Var2.getValue()).floatValue();
                                    float fCos = (float) Math.cos(dFloatValue);
                                    float fSin = (float) Math.sin(dFloatValue);
                                    float f6 = i3;
                                    float f7 = f4;
                                    float f8 = f5;
                                    ar7Var.m559B((((f7 * fCos) - (((f8 * 0.417f) / 0.418f) * fSin)) - f7) * f6);
                                    ar7Var.m560D((((fCos * f8) + (((f7 * 0.418f) / 0.417f) * fSin)) - f8) * i4);
                                    return dc9.f5870a;
                                }
                            }, 4);
                            i2 = i6;
                            i = i7;
                        }
                    }
                });
            default:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (!(((o15) obj3).mo31y() instanceof ex8)) {
                        arrayList3.add(obj3);
                    }
                }
                List list3 = (List) ((w73) obj2).mo240b();
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList(list3.size());
                    int size2 = list3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        uj7 uj7Var = (uj7) list3.get(i2);
                        if (uj7Var != null) {
                            float f2 = uj7Var.f35800b;
                            float f3 = uj7Var.f35799a;
                            ox5Var = new ox5(((o15) arrayList3.get(i2)).mo30s(ol1.m8072b(0, (int) Math.floor(uj7Var.f35801c - f3), 0, (int) Math.floor(uj7Var.f35802d - f2), 5)), new p04((((long) Math.round(f3)) << 32) | (((long) Math.round(f2)) & 4294967295L)));
                        } else {
                            ox5Var = null;
                        }
                        ArrayList arrayList5 = arrayList4;
                        if (ox5Var != null) {
                            arrayList5.add(ox5Var);
                        }
                        i2++;
                        arrayList4 = arrayList5;
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList6 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj4 = list.get(i3);
                    if (((o15) obj4).mo31y() instanceof ex8) {
                        arrayList6.add(obj4);
                    }
                }
                return u15Var.mo7507T(nl1.m7603h(j), nl1.m7602g(j), xn2Var, new xw7(arrayList, AbstractC0021ak.m353v(arrayList6, (w73) obj), (byte) 13));
        }
    }
}
