package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class il6 {

    /* JADX INFO: renamed from: a */
    public final cs7 f14742a;

    /* JADX INFO: renamed from: b */
    public final C0823w5 f14743b;

    /* JADX INFO: renamed from: c */
    public final ep3 f14744c;

    /* JADX INFO: renamed from: d */
    public final ep3 f14745d;

    /* JADX INFO: renamed from: e */
    public final ep3 f14746e;

    public il6(cs7 cs7Var) {
        this.f14742a = cs7Var;
        byte b = 9;
        this.f14743b = new C0823w5(b);
        byte b2 = 10;
        byte b3 = 11;
        this.f14744c = new ep3(new C0823w5(b2), new C0860x5((byte) 8), b3);
        this.f14745d = new ep3(new C0823w5(b3), new C0860x5(b), b3);
        this.f14746e = new ep3(new C0823w5((byte) 12), new C0860x5(b2), b3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: a */
    public static Object m5141a(il6 il6Var, String str, String str2, int i, int i2, pn1 pn1Var) {
        dl6 dl6Var;
        String str3;
        String str4;
        int i3;
        il6 il6Var2;
        int i4;
        as6 as6Var;
        List list;
        if (pn1Var instanceof dl6) {
            dl6Var = (dl6) pn1Var;
            int i5 = dl6Var.f6349t;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dl6Var.f6349t = i5 - Integer.MIN_VALUE;
            } else {
                dl6Var = new dl6(il6Var, pn1Var);
            }
        } else {
            dl6Var = new dl6(il6Var, pn1Var);
        }
        Object objM2475Q = dl6Var.f6347r;
        int i6 = dl6Var.f6349t;
        ap1 ap1Var = ap1.f1423i;
        if (i6 != 0) {
            if (i6 == 1) {
                i4 = dl6Var.f6346q;
                i3 = dl6Var.f6345p;
                str4 = dl6Var.f6343n;
                str3 = dl6Var.f6342m;
                il6Var2 = dl6Var.f6341l;
                yy4.m12769w(objM2475Q);
            } else {
                if (i6 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                as6Var = dl6Var.f6344o;
                yy4.m12769w(objM2475Q);
            }
            list = (List) objM2475Q;
            if (list.size() == as6Var.f1602i) {
                return new ni8(as6Var, list);
            }
            return null;
        }
        yy4.m12769w(objM2475Q);
        dl6Var.f6341l = il6Var;
        dl6Var.f6342m = str;
        dl6Var.f6343n = str2;
        dl6Var.f6345p = i;
        dl6Var.f6346q = i2;
        dl6Var.f6349t = 1;
        objM2475Q = ds7.m2475Q(dl6Var, new fl6(str, str2, i, i2, (byte) 2), il6Var.f14742a, true, false);
        if (objM2475Q != ap1Var) {
            str3 = str;
            str4 = str2;
            i3 = i;
            il6Var2 = il6Var;
            i4 = i2;
        }
        return ap1Var;
        as6 as6Var2 = (as6) objM2475Q;
        if (as6Var2 != null) {
            dl6Var.f6341l = null;
            dl6Var.f6342m = null;
            dl6Var.f6343n = null;
            dl6Var.f6344o = as6Var2;
            dl6Var.f6345p = i3;
            dl6Var.f6346q = i4;
            dl6Var.f6349t = 2;
            int i7 = i3;
            String str5 = str4;
            String str6 = str3;
            Object objM2475Q2 = ds7.m2475Q(dl6Var, new fl6(str6, str5, i7, i4, (byte) 0), il6Var2.f14742a, true, false);
            if (objM2475Q2 != ap1Var) {
                objM2475Q = objM2475Q2;
                as6Var = as6Var2;
                list = (List) objM2475Q;
                if (list.size() == as6Var.f1602i) {
                    return new ni8(as6Var, list);
                }
            }
            return ap1Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: b */
    public static Object m5142b(final il6 il6Var, as6 as6Var, final ArrayList arrayList, ArrayList arrayList2, pn1 pn1Var) {
        el6 el6Var;
        as6 as6Var2;
        il6 il6Var2;
        final ArrayList arrayList3;
        final il6 il6Var3;
        Object objM2475Q;
        Object objM2475Q2;
        if (pn1Var instanceof el6) {
            el6Var = (el6) pn1Var;
            int i = el6Var.f7950q;
            if ((i & Integer.MIN_VALUE) != 0) {
                el6Var.f7950q = i - Integer.MIN_VALUE;
            } else {
                el6Var = new el6(il6Var, pn1Var);
            }
        } else {
            el6Var = new el6(il6Var, pn1Var);
        }
        Object obj = el6Var.f7948o;
        int i2 = el6Var.f7950q;
        Object obj2 = dc9.f5870a;
        final byte b = 0;
        final byte b2 = 1;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            el6Var.f7945l = il6Var;
            as6Var2 = as6Var;
            el6Var.f7946m = as6Var2;
            el6Var.f7947n = arrayList2;
            el6Var.f7950q = 1;
            Object objM2475Q3 = ds7.m2475Q(el6Var, new y73(il6Var) { // from class: gl6

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ il6 f11453j;

                {
                    this.f11453j = il6Var;
                }

                @Override // p000.y73
                /* JADX INFO: renamed from: c */
                public final Object mo37c(Object obj3) {
                    byte b3 = b2;
                    dc9 dc9Var = dc9.f5870a;
                    ArrayList arrayList4 = arrayList;
                    il6 il6Var4 = this.f11453j;
                    ku7 ku7Var = (ku7) obj3;
                    switch (b3) {
                        case 0:
                            ku7Var.getClass();
                            il6Var4.f14743b.m11391x(ku7Var, arrayList4);
                            break;
                        default:
                            ku7Var.getClass();
                            il6Var4.f14745d.m3116d0(ku7Var, arrayList4);
                            break;
                    }
                    return dc9Var;
                }
            }, il6Var.f14742a, false, true);
            if (objM2475Q3 != ap1Var) {
                objM2475Q3 = obj2;
            }
            if (objM2475Q3 != ap1Var) {
                il6Var2 = il6Var;
                arrayList3 = arrayList2;
            }
            return ap1Var;
        }
        if (i2 == 1) {
            arrayList3 = el6Var.f7947n;
            as6 as6Var3 = el6Var.f7946m;
            il6Var2 = el6Var.f7945l;
            yy4.m12769w(obj);
            as6Var2 = as6Var3;
        } else {
            if (i2 == 2) {
                arrayList3 = el6Var.f7947n;
                as6 as6Var4 = el6Var.f7946m;
                il6 il6Var4 = el6Var.f7945l;
                yy4.m12769w(obj);
                as6Var2 = as6Var4;
                il6Var3 = il6Var4;
                String str = as6Var2.f1594a;
                String str2 = as6Var2.f1595b;
                int i3 = as6Var2.f1596c;
                int i4 = as6Var2.f1597d;
                el6Var.f7945l = il6Var3;
                el6Var.f7946m = null;
                el6Var.f7947n = arrayList3;
                el6Var.f7950q = 3;
                objM2475Q = ds7.m2475Q(el6Var, new fl6(str, str2, i3, i4, (byte) 1), il6Var3.f14742a, false, true);
                if (objM2475Q != ap1Var) {
                    objM2475Q = obj2;
                }
                if (objM2475Q != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = el6Var.f7947n;
            il6Var3 = el6Var.f7945l;
            yy4.m12769w(obj);
        }
        el6Var.f7945l = null;
        el6Var.f7946m = null;
        el6Var.f7947n = null;
        el6Var.f7950q = 4;
        objM2475Q2 = ds7.m2475Q(el6Var, new y73(il6Var3) { // from class: gl6

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ il6 f11453j;

            {
                this.f11453j = il6Var3;
            }

            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj3) {
                byte b3 = b;
                dc9 dc9Var = dc9.f5870a;
                ArrayList arrayList4 = arrayList3;
                il6 il6Var5 = this.f11453j;
                ku7 ku7Var = (ku7) obj3;
                switch (b3) {
                    case 0:
                        ku7Var.getClass();
                        il6Var5.f14743b.m11391x(ku7Var, arrayList4);
                        break;
                    default:
                        ku7Var.getClass();
                        il6Var5.f14745d.m3116d0(ku7Var, arrayList4);
                        break;
                }
                return dc9Var;
            }
        }, il6Var3.f14742a, false, true);
        if (objM2475Q2 == ap1Var) {
            obj2 = objM2475Q2;
        }
        if (obj2 != ap1Var) {
            return ap1Var;
        }
        return obj2;
        el6Var.f7945l = il6Var2;
        el6Var.f7946m = as6Var2;
        el6Var.f7947n = arrayList3;
        el6Var.f7950q = 2;
        Object objM2475Q4 = ds7.m2475Q(el6Var, new eg6((Object) il6Var2, (Object) as6Var2, (byte) 9), il6Var2.f14742a, false, true);
        if (objM2475Q4 != ap1Var) {
            objM2475Q4 = obj2;
        }
        if (objM2475Q4 != ap1Var) {
            il6Var3 = il6Var2;
            String str3 = as6Var2.f1594a;
            String str4 = as6Var2.f1595b;
            int i5 = as6Var2.f1596c;
            int i6 = as6Var2.f1597d;
            el6Var.f7945l = il6Var3;
            el6Var.f7946m = null;
            el6Var.f7947n = arrayList3;
            el6Var.f7950q = 3;
            objM2475Q = ds7.m2475Q(el6Var, new fl6(str3, str4, i5, i6, (byte) 1), il6Var3.f14742a, false, true);
            if (objM2475Q != ap1Var) {
                objM2475Q = obj2;
            }
            if (objM2475Q != ap1Var) {
                el6Var.f7945l = null;
                el6Var.f7946m = null;
                el6Var.f7947n = null;
                el6Var.f7950q = 4;
                objM2475Q2 = ds7.m2475Q(el6Var, new y73(il6Var3) { // from class: gl6

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ il6 f11453j;

                    {
                        this.f11453j = il6Var3;
                    }

                    @Override // p000.y73
                    /* JADX INFO: renamed from: c */
                    public final Object mo37c(Object obj3) {
                        byte b3 = b;
                        dc9 dc9Var = dc9.f5870a;
                        ArrayList arrayList4 = arrayList3;
                        il6 il6Var5 = this.f11453j;
                        ku7 ku7Var = (ku7) obj3;
                        switch (b3) {
                            case 0:
                                ku7Var.getClass();
                                il6Var5.f14743b.m11391x(ku7Var, arrayList4);
                                break;
                            default:
                                ku7Var.getClass();
                                il6Var5.f14745d.m3116d0(ku7Var, arrayList4);
                                break;
                        }
                        return dc9Var;
                    }
                }, il6Var3.f14742a, false, true);
                if (objM2475Q2 == ap1Var) {
                    obj2 = objM2475Q2;
                }
                if (obj2 != ap1Var) {
                    return obj2;
                }
            }
        }
        return ap1Var;
    }
}
