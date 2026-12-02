package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Pair;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class dc1 implements hb7, vx5, mg1 {

    /* JADX INFO: renamed from: i */
    public Object f5823i;

    /* JADX INFO: renamed from: j */
    public Object f5824j;

    /* JADX INFO: renamed from: k */
    public Object f5825k;

    /* JADX INFO: renamed from: l */
    public Object f5826l;

    /* JADX INFO: renamed from: m */
    public Object f5827m;

    public dc1(C0699st c0699st, lx8 lx8Var, List list, e42 e42Var, j03 j03Var, boolean z) {
        int i;
        C0699st c0699st2 = c0699st;
        lx8 lx8Var2 = lx8Var;
        this.f5823i = c0699st2;
        this.f5824j = list;
        final byte b = 0;
        w73 w73Var = new w73(this) { // from class: gd5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dc1 f10935j;

            {
                this.f10935j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                float fM11588b = 0.0f;
                Object obj = null;
                int i2 = 1;
                dc1 dc1Var = this.f10935j;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = (ArrayList) dc1Var.f5827m;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fM11588b2 = ((ux5) obj2).f36254a.m11588b();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i2);
                                    float fM11588b3 = ((ux5) obj3).f36254a.m11588b();
                                    if (Float.compare(fM11588b2, fM11588b3) < 0) {
                                        obj2 = obj3;
                                        fM11588b2 = fM11588b3;
                                    }
                                    if (i2 != size) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        ux5 ux5Var = (ux5) obj;
                        if (ux5Var != null) {
                            fM11588b = ux5Var.f36254a.m11588b();
                        }
                        break;
                    default:
                        ArrayList arrayList2 = (ArrayList) dc1Var.f5827m;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fM4483c = ((ux5) obj4).f36254a.f38951q.m4483c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i2);
                                    float fM4483c2 = ((ux5) obj5).f36254a.f38951q.m4483c();
                                    if (Float.compare(fM4483c, fM4483c2) < 0) {
                                        obj4 = obj5;
                                        fM4483c = fM4483c2;
                                    }
                                    if (i2 != size2) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        ux5 ux5Var2 = (ux5) obj;
                        if (ux5Var2 != null) {
                            fM11588b = ux5Var2.f36254a.f38951q.m4483c();
                        }
                        break;
                }
                return Float.valueOf(fM11588b);
            }
        };
        hj4 hj4Var = hj4.f12911k;
        this.f5825k = o99.m7840K(hj4Var, w73Var);
        final byte b2 = 1;
        this.f5826l = o99.m7840K(hj4Var, new w73(this) { // from class: gd5

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dc1 f10935j;

            {
                this.f10935j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                float fM11588b = 0.0f;
                Object obj = null;
                int i2 = 1;
                dc1 dc1Var = this.f10935j;
                switch (b3) {
                    case 0:
                        ArrayList arrayList = (ArrayList) dc1Var.f5827m;
                        if (!arrayList.isEmpty()) {
                            Object obj2 = arrayList.get(0);
                            float fM11588b2 = ((ux5) obj2).f36254a.m11588b();
                            int size = arrayList.size() - 1;
                            if (1 <= size) {
                                while (true) {
                                    Object obj3 = arrayList.get(i2);
                                    float fM11588b3 = ((ux5) obj3).f36254a.m11588b();
                                    if (Float.compare(fM11588b2, fM11588b3) < 0) {
                                        obj2 = obj3;
                                        fM11588b2 = fM11588b3;
                                    }
                                    if (i2 != size) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj2;
                        }
                        ux5 ux5Var = (ux5) obj;
                        if (ux5Var != null) {
                            fM11588b = ux5Var.f36254a.m11588b();
                        }
                        break;
                    default:
                        ArrayList arrayList2 = (ArrayList) dc1Var.f5827m;
                        if (!arrayList2.isEmpty()) {
                            Object obj4 = arrayList2.get(0);
                            float fM4483c = ((ux5) obj4).f36254a.f38951q.m4483c();
                            int size2 = arrayList2.size() - 1;
                            if (1 <= size2) {
                                while (true) {
                                    Object obj5 = arrayList2.get(i2);
                                    float fM4483c2 = ((ux5) obj5).f36254a.f38951q.m4483c();
                                    if (Float.compare(fM4483c, fM4483c2) < 0) {
                                        obj4 = obj5;
                                        fM4483c = fM4483c2;
                                    }
                                    if (i2 != size2) {
                                        i2++;
                                    }
                                }
                            }
                            obj = obj4;
                        }
                        ux5 ux5Var2 = (ux5) obj;
                        if (ux5Var2 != null) {
                            fM11588b = ux5Var2.f36254a.f38951q.m4483c();
                        }
                        break;
                }
                return Float.valueOf(fM11588b);
            }
        });
        xx5 xx5Var = lx8Var2.f20534b;
        C0699st c0699st3 = AbstractC0736tt.f34630a;
        ArrayList arrayList = c0699st2.f32827l;
        String str = c0699st2.f32825j;
        wn2 wn2Var = wn2.f38991i;
        List listM12032L0 = arrayList != null ? xb1.m12032L0(arrayList, new c03((byte) 8)) : wn2Var;
        ArrayList arrayList2 = new ArrayList();
        g00 g00Var = new g00();
        int size = listM12032L0.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            C0662rt c0662rt = (C0662rt) listM12032L0.get(i2);
            C0662rt c0662rtM9417a = C0662rt.m9417a(c0662rt, xx5Var.m12340a((xx5) c0662rt.f31100a), b, b, 14);
            Object obj = c0662rtM9417a.f31100a;
            int i4 = c0662rtM9417a.f31102c;
            int i5 = c0662rtM9417a.f31101b;
            while (i3 < i5) {
                if (g00Var.isEmpty()) {
                    arrayList2.add(new C0662rt(i3, i5, xx5Var));
                    i3 = i5;
                    break;
                }
                C0662rt c0662rt2 = (C0662rt) g00Var.last();
                listM12032L0 = listM12032L0;
                int i6 = c0662rt2.f31102c;
                wn2Var = wn2Var;
                Object obj2 = c0662rt2.f31100a;
                if (i5 < i6) {
                    arrayList2.add(new C0662rt(i3, i5, obj2));
                    i3 = i5;
                } else {
                    int i7 = size;
                    arrayList2.add(new C0662rt(i3, i6, obj2));
                    i3 = c0662rt2.f31102c;
                    while (!g00Var.isEmpty() && i3 == ((C0662rt) g00Var.last()).f31102c) {
                        g00Var.removeLast();
                    }
                    size = i7;
                }
            }
            C0662rt c0662rt3 = (C0662rt) g00Var.m3880j();
            if (c0662rt3 != null) {
                int i8 = c0662rt3.f31102c;
                Object obj3 = c0662rt3.f31100a;
                int i9 = c0662rt3.f31101b;
                if (i9 == i5 && i8 == i4) {
                    g00Var.removeLast();
                    g00Var.addLast(new C0662rt(i5, i4, ((xx5) obj3).m12340a((xx5) obj)));
                } else if (i9 == i8) {
                    arrayList2.add(new C0662rt(i9, i8, obj3));
                    g00Var.removeLast();
                    g00Var.addLast(new C0662rt(i5, i4, obj));
                } else {
                    if (i8 < i4) {
                        px7.m8572i();
                        throw null;
                    }
                    g00Var.addLast(new C0662rt(i5, i4, ((xx5) obj3).m12340a((xx5) obj)));
                }
            } else {
                g00Var.addLast(new C0662rt(i5, i4, obj));
            }
            i2++;
            listM12032L0 = listM12032L0;
            wn2Var = wn2Var;
            size = size;
            b = 0;
        }
        wn2 wn2Var2 = wn2Var;
        while (i3 <= str.length() && !g00Var.isEmpty()) {
            C0662rt c0662rt4 = (C0662rt) g00Var.last();
            Object obj4 = c0662rt4.f31100a;
            int i10 = c0662rt4.f31102c;
            arrayList2.add(new C0662rt(i3, i10, obj4));
            while (!g00Var.isEmpty() && i10 == ((C0662rt) g00Var.last()).f31102c) {
                g00Var.removeLast();
            }
            i3 = i10;
        }
        if (i3 < str.length()) {
            arrayList2.add(new C0662rt(i3, str.length(), xx5Var));
        }
        if (arrayList2.isEmpty()) {
            i = 0;
            arrayList2.add(new C0662rt(0, 0, xx5Var));
        } else {
            i = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int i11 = i;
        for (int size2 = arrayList2.size(); i11 < size2; size2 = size2) {
            C0662rt c0662rt5 = (C0662rt) arrayList2.get(i11);
            int i12 = c0662rt5.f31101b;
            int i13 = c0662rt5.f31102c;
            String strSubstring = i12 != i13 ? str.substring(i12, i13) : "";
            List listM10364a = AbstractC0736tt.m10364a(c0699st2, i12, i13, new C0099cm((byte) 10));
            C0699st c0699st4 = new C0699st(strSubstring, listM10364a == null ? wn2Var2 : listM10364a);
            xx5 xx5Var2 = (xx5) c0662rt5.f31100a;
            if (xx5Var2.f41017b == 0) {
                xx5Var2 = new xx5(xx5Var2.f41016a, xx5Var.f41017b, xx5Var2.f41018c, xx5Var2.f41019d, xx5Var2.f41020e, xx5Var2.f41021f, xx5Var2.f41022g, xx5Var2.f41023h, xx5Var2.f41024i);
            }
            lx8 lx8Var3 = new lx8(lx8Var2.f20533a, xx5Var.m12340a(xx5Var2));
            List list2 = c0699st4.f32824i;
            List list3 = list2 == null ? wn2Var2 : list2;
            List list4 = (List) this.f5824j;
            ArrayList arrayList4 = new ArrayList(list4.size());
            int size3 = list4.size();
            int i14 = 0;
            while (i14 < size3) {
                C0662rt c0662rt6 = (C0662rt) list4.get(i14);
                int i15 = c0662rt6.f31101b;
                xx5 xx5Var3 = xx5Var;
                int i16 = c0662rt6.f31102c;
                if (AbstractC0736tt.m10365b(i12, i13, i15, i16)) {
                    if (i12 > i15 || i16 > i13) {
                        ty3.m10581a("placeholder can not overlap with paragraph.");
                    }
                    arrayList4.add(new C0662rt(i15 - i12, i16 - i12, c0662rt6.f31100a));
                }
                i14++;
                list4 = list4;
                xx5Var = xx5Var3;
            }
            arrayList3.add(new ux5(new C0840wm(strSubstring, lx8Var3, list3, arrayList4, j03Var, e42Var, z), i12, i13));
            i11++;
            c0699st2 = c0699st;
            lx8Var2 = lx8Var;
            str = str;
        }
        this.f5827m = arrayList3;
    }

    /* JADX INFO: renamed from: t */
    public static Exception m2297t(z3a z3aVar) {
        return z3aVar.m12878f() != null ? z3aVar.m12878f() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    /* JADX INFO: renamed from: A */
    public final void m2298A(String str, rn7 rn7Var) {
        str.getClass();
        if (str.length() <= 0) {
            fr2.m3618q("method.isEmpty() == true");
            return;
        }
        if (rn7Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("QUERY") || str.equals("REPORT")) {
                fr2.m3611j(ml1.m7224l("method ", str, " must have a request body."));
                return;
            }
        } else if (!e72.m2830x(str)) {
            fr2.m3611j(ml1.m7224l("method ", str, " must not have a request body."));
            return;
        }
        this.f5824j = str;
        this.f5826l = rn7Var;
    }

    /* JADX INFO: renamed from: B */
    public final z3a m2299B() {
        boolean zM2326x = m2326x();
        final byte b = 1;
        if (!zM2326x || ((fa5) this.f5827m).m3369c() < 261200000) {
            C0953zo c0953zo = (C0953zo) this.f5826l;
            return c0953zo.m13089o(fa5.m3367b((iv2) c0953zo.f43661b), new Bundle(), zM2326x).m12876d(new ExecutorC0779uz((byte) 1), new bf2(c0953zo, (byte) 18));
        }
        final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new cg5("Firebase-Messaging-Network-Io"));
        final byte b2 = 0;
        return ((tv2) ((uv2) this.f5825k)).m10415d().m12877e(executorServiceNewSingleThreadExecutor, new on1(this) { // from class: ac3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dc1 f497j;

            {
                this.f497j = this;
            }

            @Override // p000.on1
            /* JADX INFO: renamed from: j */
            public final Object mo127j(z3a z3aVar) {
                byte b3 = b;
                ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                dc1 dc1Var = this.f497j;
                switch (b3) {
                    case 0:
                        if (!z3aVar.m12881i()) {
                            return du4.m2561u(dc1.m2297t(z3aVar));
                        }
                        String str = (String) ((Pair) z3aVar.m12879g()).first;
                        String str2 = (String) ((Pair) z3aVar.m12879g()).second;
                        iv2 iv2Var = (iv2) dc1Var.f5824j;
                        iv2Var.m5318a();
                        bw2 bw2Var = iv2Var.f15255c;
                        String str3 = bw2Var.f3330a;
                        iv2Var.m5318a();
                        cl7 cl7Var = new cl7(fa5.m3367b(iv2Var), bw2Var.f3331b, str3, str, str2);
                        n14 n14Var = (n14) dc1Var.f5823i;
                        uq8 uq8VarM10788b = uq8.m10788b();
                        uq8VarM10788b.f36030a = new kt2[]{o99.f25063y};
                        uq8VarM10788b.f36033d = new gl9(n14Var, cl7Var);
                        uq8VarM10788b.f36032c = (char) 39001;
                        return n14Var.m2330b(0, uq8VarM10788b.m10789a()).m12876d(executorService, new bc3(str));
                    default:
                        if (!z3aVar.m12881i()) {
                            return du4.m2561u(dc1.m2297t(z3aVar));
                        }
                        return ((tv2) ((uv2) dc1Var.f5825k)).m10414c().m12877e(executorService, new bc3(dc1Var, ((qf0) z3aVar.m12879g()).f28696a));
                }
            }
        }).m12877e(executorServiceNewSingleThreadExecutor, new on1(this) { // from class: ac3

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ dc1 f497j;

            {
                this.f497j = this;
            }

            @Override // p000.on1
            /* JADX INFO: renamed from: j */
            public final Object mo127j(z3a z3aVar) {
                byte b3 = b2;
                ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                dc1 dc1Var = this.f497j;
                switch (b3) {
                    case 0:
                        if (!z3aVar.m12881i()) {
                            return du4.m2561u(dc1.m2297t(z3aVar));
                        }
                        String str = (String) ((Pair) z3aVar.m12879g()).first;
                        String str2 = (String) ((Pair) z3aVar.m12879g()).second;
                        iv2 iv2Var = (iv2) dc1Var.f5824j;
                        iv2Var.m5318a();
                        bw2 bw2Var = iv2Var.f15255c;
                        String str3 = bw2Var.f3330a;
                        iv2Var.m5318a();
                        cl7 cl7Var = new cl7(fa5.m3367b(iv2Var), bw2Var.f3331b, str3, str, str2);
                        n14 n14Var = (n14) dc1Var.f5823i;
                        uq8 uq8VarM10788b = uq8.m10788b();
                        uq8VarM10788b.f36030a = new kt2[]{o99.f25063y};
                        uq8VarM10788b.f36033d = new gl9(n14Var, cl7Var);
                        uq8VarM10788b.f36032c = (char) 39001;
                        return n14Var.m2330b(0, uq8VarM10788b.m10789a()).m12876d(executorService, new bc3(str));
                    default:
                        if (!z3aVar.m12881i()) {
                            return du4.m2561u(dc1.m2297t(z3aVar));
                        }
                        return ((tv2) ((uv2) dc1Var.f5825k)).m10414c().m12877e(executorService, new bc3(dc1Var, ((qf0) z3aVar.m12879g()).f28696a));
                }
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public final void m2300C(double d) {
        zi0 zi0Var = (zi0) this.f5827m;
        double d2 = 0.0d;
        if (zi0Var.f43404c && Math.abs(d) <= Double.MAX_VALUE && d > 0.0d) {
            double d3 = zi0Var.f43403b + d;
            if (Math.abs(d3) <= Double.MAX_VALUE && d3 != zi0Var.f43403b) {
                zi0Var.f43403b = d3;
            }
        }
        yi0 yi0Var = (yi0) this.f5826l;
        if (yi0Var != null) {
            C0928z c0928z = (C0928z) this.f5823i;
            Integer numValueOf = Integer.valueOf(yi0Var.f41897a);
            double d4 = yi0Var.f41898b;
            if (Math.abs(d4) <= Double.MAX_VALUE && d4 > 0.0d) {
                d2 = zi0Var.f43403b % d4;
            }
            c0928z.mo5o(numValueOf, Float.valueOf((float) d2));
        }
        ((C0673s3) this.f5824j).mo240b();
        ((C0287ho) this.f5825k).mo240b();
    }

    /* JADX INFO: renamed from: D */
    public final void m2301D(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.f5823i).put(str, obj);
        mg8 mg8Var = (mg8) ((LinkedHashMap) this.f5825k).get(str);
        if (mg8Var != null) {
            mg8Var.m7180l(obj);
        }
        mg8 mg8Var2 = (mg8) ((LinkedHashMap) this.f5826l).get(str);
        if (mg8Var2 != null) {
            mg8Var2.m7180l(obj);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m2302E(boolean z) {
        zi0 zi0Var = (zi0) this.f5827m;
        zi0Var.f43404c = z && zi0Var.f43402a;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m2303F(float[] fArr) {
        qx5[] qx5VarArr = (qx5[]) this.f5825k;
        if (qx5VarArr != null && qx5VarArr.length != 0) {
            for (qx5 qx5Var : qx5VarArr) {
                qx5Var.getClass();
                float f = fArr[2];
                if (f < 0.95f && f > 0.05f) {
                    float f2 = fArr[0];
                    if (10.0f > f2 || f2 > 37.0f || fArr[1] > 0.82f) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: a */
    public final Object mo2304a(Class cls) {
        if (!((Set) this.f5823i).contains(qd7.m8700a(cls))) {
            b85.m946p(cls, ".", "Attempting to request an undeclared dependency ");
            return null;
        }
        Object objMo2304a = ((mg1) this.f5827m).mo2304a(cls);
        if (!cls.equals(rb7.class)) {
            return objMo2304a;
        }
        return new kq7();
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: b */
    public final Set mo2305b(qd7 qd7Var) {
        if (((Set) this.f5825k).contains(qd7Var)) {
            return ((mg1) this.f5827m).mo2305b(qd7Var);
        }
        b85.m946p(qd7Var, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: c */
    public final gb7 mo2306c(Class cls) {
        return mo2308e(qd7.m8700a(cls));
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: d */
    public final gb7 mo2307d(qd7 qd7Var) {
        if (((Set) this.f5826l).contains(qd7Var)) {
            return ((mg1) this.f5827m).mo2307d(qd7Var);
        }
        b85.m946p(qd7Var, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: e */
    public final gb7 mo2308e(qd7 qd7Var) {
        if (((Set) this.f5824j).contains(qd7Var)) {
            return ((mg1) this.f5827m).mo2308e(qd7Var);
        }
        b85.m946p(qd7Var, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: f */
    public final Object mo2309f(qd7 qd7Var) {
        if (((Set) this.f5823i).contains(qd7Var)) {
            return ((mg1) this.f5827m).mo2309f(qd7Var);
        }
        b85.m946p(qd7Var, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m2310g(C0807vq c0807vq, p91 p91Var) {
        ((ArrayList) this.f5823i).add(new ox5(c0807vq, p91Var));
    }

    @Override // p000.hb7
    public final Object get() {
        return new g22((Executor) ((hb7) this.f5823i).get(), (ha5) ((hb7) this.f5824j).get(), (oa1) ((j05) this.f5825k).get(), (pu7) ((hb7) this.f5826l).get(), (pu7) ((hb7) this.f5827m).get());
    }

    /* JADX INFO: renamed from: h */
    public final void m2311h(nt2 nt2Var, p91 p91Var) {
        ((ArrayList) this.f5825k).add(new ee1(nt2Var, p91Var, (byte) 1));
    }

    /* JADX INFO: renamed from: i */
    public final u61 m2312i(nh0 nh0Var, w73 w73Var) {
        int i;
        int i2;
        int i3;
        ak7 ak7Var = new ak7();
        ak7Var.f987i = -1;
        synchronized (this.f5823i) {
            Throwable th = (Throwable) this.f5824j;
            if (th != null) {
                nh0Var.mo7391b(th);
                return hf3.f12687m;
            }
            h90 h90Var = (h90) this.f5825k;
            do {
                i = h90Var.get();
                i2 = i + 1;
            } while (!h90Var.compareAndSet(i, i2));
            boolean z = (134217727 & i2) == 1;
            ak7Var.f987i = (i2 >>> 27) & 15;
            ((pe5) this.f5826l).m8393a(nh0Var);
            if (z) {
                try {
                    w73Var.mo240b();
                } catch (Throwable th2) {
                    synchronized (this.f5823i) {
                        if (((Throwable) this.f5824j) == null) {
                            this.f5824j = th2;
                            pe5 pe5Var = (pe5) this.f5826l;
                            Object[] objArr = pe5Var.f27193a;
                            int i4 = pe5Var.f27194b;
                            for (int i5 = 0; i5 < i4; i5++) {
                                ((nh0) objArr[i5]).mo7391b(th2);
                            }
                            ((pe5) this.f5826l).m8396d();
                            h90 h90Var2 = (h90) this.f5825k;
                            do {
                                i3 = h90Var2.get();
                            } while (!h90Var2.compareAndSet(i3, ((((i3 >>> 27) & 15) + 1) & 15) << 27));
                        }
                    }
                }
            }
            return new ep3(new C0053bc(nh0Var, this, ak7Var, (byte) 12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX INFO: renamed from: j */
    public final Bidi m2313j(int i) {
        Bidi bidi;
        Layout layout = (Layout) this.f5823i;
        ArrayList arrayList = (ArrayList) this.f5827m;
        ArrayList arrayList2 = (ArrayList) this.f5824j;
        boolean[] zArr = (boolean[]) this.f5825k;
        if (zArr[i]) {
            return (Bidi) arrayList2.get(i);
        }
        int iIntValue = i == 0 ? 0 : ((Number) arrayList.get(i - 1)).intValue();
        int iIntValue2 = ((Number) arrayList.get(i)).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = (char[]) this.f5826l;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, layout.getParagraphDirection(layout.getLineForOffset(m2324v(i))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList2.set(i, bidi);
        zArr[i] = true;
        if (bidi != null) {
            char[] cArr3 = (char[]) this.f5826l;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f5826l = cArr2;
        return bidi;
    }

    /* JADX INFO: renamed from: k */
    public final ff7 m2314k() {
        ug1 ug1Var;
        Context context = (Context) this.f5823i;
        zq3 zq3Var = (zq3) this.f5824j;
        zq3 zq3Var2 = new zq3(zq3Var.f43755a, zq3Var.f43756b, zq3Var.f43757c, zq3Var.f43758d, new ws2(fy5.m3807Q(((vs2) this.f5827m).f37511a)));
        rp8 rp8Var = new rp8(new zh3((byte) 7));
        rp8 rp8Var2 = new rp8(new xh2(this, (byte) 10));
        rp8 rp8Var3 = (rp8) this.f5825k;
        if (rp8Var3 == null) {
            rp8Var3 = new rp8(new zh3((byte) 8));
        }
        ug1 ug1Var2 = (ug1) this.f5826l;
        if (ug1Var2 == null) {
            wn2 wn2Var = wn2.f38991i;
            ug1Var = new ug1(wn2Var, wn2Var, wn2Var, wn2Var, wn2Var);
        } else {
            ug1Var = ug1Var2;
        }
        return new ff7(new df7(context, zq3Var2, rp8Var, rp8Var2, rp8Var3, ug1Var));
    }

    /* JADX INFO: renamed from: l */
    public final void m2315l() {
        iv0 iv0Var = (iv0) this.f5823i;
        iv0Var.getClass();
        yj4 yj4Var = yj4.f41963i;
        iv0Var.m5302n1(yj4Var, "Create eager instances ...");
        long jM10982b = vb5.m10982b();
        oa1 oa1Var = (oa1) this.f5826l;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oa1Var.f25078l;
        int i = 0;
        ta8[] ta8VarArr = (ta8[]) concurrentHashMap.values().toArray(new ta8[0]);
        ArrayList arrayListM13031j = zl5.m13031j(Arrays.copyOf(ta8VarArr, ta8VarArr.length));
        concurrentHashMap.clear();
        dc1 dc1Var = (dc1) oa1Var.f25076j;
        dc1 dc1Var2 = new dc1((iv0) dc1Var.f5823i, (qx7) ((s58) dc1Var.f5825k).f31638m, fk7.m3566a(zl5.class), null, null);
        int size = arrayListM13031j.size();
        while (i < size) {
            Object obj = arrayListM13031j.get(i);
            i++;
            ((ta8) obj).mo10132b(dc1Var2);
        }
        long jM12773a = yy8.m12773a(jM10982b);
        iv0 iv0Var2 = (iv0) this.f5823i;
        StringBuilder sb = new StringBuilder("Created eager instances in ");
        C0769up c0769up = re2.f30351j;
        sb.append(re2.m9264j(jM12773a, ve2.MICROSECONDS) / 1000.0d);
        sb.append(" ms");
        String string = sb.toString();
        iv0Var2.getClass();
        iv0Var2.m5302n1(yj4Var, string);
    }

    /* JADX INFO: renamed from: m */
    public final void m2316m(y73 y73Var) {
        int i;
        synchronized (this.f5823i) {
            pe5 pe5Var = (pe5) this.f5826l;
            this.f5826l = (pe5) this.f5827m;
            this.f5827m = pe5Var;
            h90 h90Var = (h90) this.f5825k;
            do {
                i = h90Var.get();
            } while (!h90Var.compareAndSet(i, ((((i >>> 27) & 15) + 1) & 15) << 27));
            int i2 = pe5Var.f27194b;
            for (int i3 = 0; i3 < i2; i3++) {
                y73Var.mo37c(pe5Var.m8399g(i3));
            }
            pe5Var.m8396d();
        }
    }

    /* JADX INFO: renamed from: n */
    public i75 mo2317n() {
        c25 c25Var = ((p75) this.f5825k).f26912n;
        if (c25Var != null) {
            return c25Var.f3567d;
        }
        fr2.m3619r("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final float m2318o(int i, boolean z) {
        Layout layout = (Layout) this.f5823i;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i));
        if (i > lineEnd) {
            i = lineEnd;
        }
        return z ? layout.getPrimaryHorizontal(i) : layout.getSecondaryHorizontal(i);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2319p() {
        ArrayList arrayList = (ArrayList) this.f5827m;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ux5) arrayList.get(i)).f36254a.m11587a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final float m2320q(int i, boolean z, boolean z2) {
        int i2;
        int i3;
        Layout layout = (Layout) this.f5823i;
        if (!z2) {
            return m2318o(i, z);
        }
        int iM738B = b04.m738B(layout, i, z2);
        int lineStart = layout.getLineStart(iM738B);
        int lineEnd = layout.getLineEnd(iM738B);
        if (i != lineStart && i != lineEnd) {
            return m2318o(i, z);
        }
        if (i == 0 || i == layout.getText().length()) {
            return m2318o(i, z);
        }
        int iM2323u = m2323u(i, z2);
        boolean z3 = layout.getParagraphDirection(layout.getLineForOffset(m2324v(iM2323u))) == -1;
        int iM2327y = m2327y(lineEnd, lineStart);
        int iM2324v = m2324v(iM2323u);
        int i4 = lineStart - iM2324v;
        int i5 = iM2327y - iM2324v;
        Bidi bidiM2313j = m2313j(iM2323u);
        Bidi bidiCreateLineBidi = bidiM2313j != null ? bidiM2313j.createLineBidi(i4, i5) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z || z3 == zIsRtlCharAt) {
                z3 = !z3;
            }
            return i == lineStart ? z3 : !z3 ? layout.getLineLeft(iM738B) : layout.getLineRight(iM738B);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        ee4[] ee4VarArr = new ee4[runCount];
        for (int i6 = 0; i6 < runCount; i6++) {
            ee4VarArr[i6] = new ee4(bidiCreateLineBidi.getRunStart(i6) + lineStart, bidiCreateLineBidi.getRunLimit(i6) + lineStart, bidiCreateLineBidi.getRunLevel(i6) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i7 = 0; i7 < runCount2; i7++) {
            bArr[i7] = (byte) bidiCreateLineBidi.getRunLevel(i7);
        }
        Bidi.reorderVisually(bArr, 0, ee4VarArr, 0, runCount);
        if (i == lineStart) {
            int i8 = 0;
            while (true) {
                if (i8 >= runCount) {
                    i3 = -1;
                    break;
                }
                if (ee4VarArr[i8].f7588a == i) {
                    i3 = i8;
                    break;
                }
                i8++;
            }
            boolean z4 = (z || z3 == ee4VarArr[i3].f7590c) ? !z3 : z3;
            if (i3 == 0 && z4) {
                return layout.getLineLeft(iM738B);
            }
            if (i3 != runCount - 1 || z4) {
                return z4 ? layout.getPrimaryHorizontal(ee4VarArr[i3 - 1].f7588a) : layout.getPrimaryHorizontal(ee4VarArr[i3 + 1].f7588a);
            }
            return layout.getLineRight(iM738B);
        }
        int iM2327y2 = i > iM2327y ? m2327y(i, lineStart) : i;
        int i9 = 0;
        while (true) {
            if (i9 >= runCount) {
                i2 = -1;
                break;
            }
            if (ee4VarArr[i9].f7589b == iM2327y2) {
                i2 = i9;
                break;
            }
            i9++;
        }
        boolean z5 = (z || z3 == ee4VarArr[i2].f7590c) ? z3 : !z3;
        if (i2 == 0 && z5) {
            return layout.getLineLeft(iM738B);
        }
        if (i2 != runCount - 1 || z5) {
            return z5 ? layout.getPrimaryHorizontal(ee4VarArr[i2 - 1].f7589b) : layout.getPrimaryHorizontal(ee4VarArr[i2 + 1].f7589b);
        }
        return layout.getLineRight(iM738B);
    }

    /* JADX INFO: renamed from: r */
    public final float m2321r() {
        return ((Number) ((kf4) this.f5826l).getValue()).floatValue();
    }

    /* JADX INFO: renamed from: s */
    public final float m2322s() {
        return ((Number) ((kf4) this.f5825k).getValue()).floatValue();
    }

    /* JADX INFO: renamed from: u */
    public final int m2323u(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.f5827m;
        int iM13033l = zl5.m13033l(arrayList, Integer.valueOf(i));
        int i2 = iM13033l < 0 ? -(iM13033l + 1) : iM13033l + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == ((Number) arrayList.get(i3)).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: v */
    public final int m2324v(int i) {
        if (i == 0) {
            return 0;
        }
        return ((Number) ((ArrayList) this.f5827m).get(i - 1)).intValue();
    }

    /* JADX INFO: renamed from: w */
    public final void m2325w(String str, String str2) {
        str2.getClass();
        C0333iz c0333iz = (C0333iz) this.f5825k;
        c0333iz.getClass();
        qp4.m8861t(str);
        qp4.m8862u(str2, str);
        c0333iz.m5332b(str);
        qp4.m8850i(c0333iz, str, str2);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m2326x() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        iv2 iv2Var = (iv2) this.f5824j;
        iv2Var.m5318a();
        Context context = iv2Var.f15253a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    public final int m2327y(int i, int i2) {
        while (i > i2) {
            char cCharAt = ((Layout) this.f5823i).getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((z14.m12820t(cCharAt, 8192) < 0 || z14.m12820t(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i;
            }
            i--;
        }
        return i;
    }

    /* JADX INFO: renamed from: z */
    public final void m2328z(List list) {
        Object next;
        LinkedHashSet<ub5> linkedHashSet = new LinkedHashSet();
        g00 g00Var = new g00(new z05(list));
        while (!g00Var.isEmpty()) {
            ub5 ub5Var = (ub5) g00Var.removeLast();
            if (linkedHashSet.add(ub5Var)) {
                Iterator it = new dr7(ub5Var.f35386e).iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((cr7) it).f5006j;
                    if (listIterator.hasPrevious()) {
                        ub5 ub5Var2 = (ub5) listIterator.previous();
                        if (!linkedHashSet.contains(ub5Var2)) {
                            g00Var.addLast(ub5Var2);
                        }
                    }
                }
            }
        }
        oa1 oa1Var = (oa1) this.f5826l;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oa1Var.f25078l;
        for (ub5 ub5Var3 : linkedHashSet) {
            for (Map.Entry entry : ub5Var3.f35384c.entrySet()) {
                String str = (String) entry.getKey();
                zz3 zz3Var = (zz3) entry.getValue();
                ax0 ax0Var = zz3Var.f44132a;
                dc1 dc1Var = (dc1) oa1Var.f25076j;
                str.getClass();
                ax0 ax0Var2 = zz3Var.f44132a;
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) oa1Var.f25077k;
                if (((zz3) concurrentHashMap2.get(str)) != null) {
                    iv0 iv0Var = (iv0) dc1Var.f5823i;
                    iv0Var.getClass();
                    iv0Var.m5302n1(yj4.f41965k, "(+) override index '" + str + "' -> '" + ax0Var2 + '\'');
                    Iterator it2 = concurrentHashMap.values().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((ta8) next).f44132a.equals(ax0Var2));
                    if (((ta8) next) != null) {
                        concurrentHashMap.remove(Integer.valueOf(ax0Var2.hashCode()));
                    }
                }
                iv0 iv0Var2 = (iv0) dc1Var.f5823i;
                iv0Var2.getClass();
                iv0Var2.m5302n1(yj4.f41963i, "(+) index '" + str + "' -> '" + ax0Var2 + '\'');
                concurrentHashMap2.put(str, zz3Var);
            }
            for (ta8 ta8Var : ub5Var3.f35383b) {
                concurrentHashMap.put(Integer.valueOf(ta8Var.f44132a.hashCode()), ta8Var);
            }
        }
        s58 s58Var = (s58) this.f5825k;
        s58Var.getClass();
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            ((Set) s58Var.f31636k).addAll(((ub5) it3.next()).f35385d);
        }
    }

    public dc1(Map map) {
        this.f5823i = new LinkedHashMap(map);
        this.f5824j = new LinkedHashMap();
        this.f5825k = new LinkedHashMap();
        this.f5826l = new LinkedHashMap();
        this.f5827m = new dg1(this, (byte) 4);
    }

    public dc1(iv0 iv0Var, qx7 qx7Var, p91 p91Var, cl8 cl8Var, by5 by5Var) {
        iv0Var.getClass();
        this.f5823i = iv0Var;
        this.f5824j = qx7Var;
        this.f5825k = p91Var;
        this.f5826l = cl8Var;
        this.f5827m = by5Var;
        q64.m8660a(p91Var);
    }

    public dc1(byte b) {
        switch (b) {
            case 10:
                C0285hm c0285hm = new C0285hm((byte) 1);
                c0285hm.f15247i = yj4.f41967m;
                this.f5823i = c0285hm;
                this.f5824j = new d65(this);
                this.f5825k = new s58(this);
                this.f5826l = new oa1(this);
                this.f5827m = new jl9((byte) 17);
                break;
            case 14:
                this.f5827m = ko3.f18362r;
                this.f5824j = "GET";
                this.f5825k = new C0333iz((byte) 1);
                break;
            default:
                this.f5823i = new Object();
                this.f5825k = new h90(0);
                this.f5826l = new pe5();
                this.f5827m = new pe5();
                break;
        }
    }

    public dc1(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f5823i = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f5825k = str;
        this.f5826l = str2;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f5824j = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            px7.m8567c();
            throw null;
        }
    }

    public dc1(Context context) {
        this.f5823i = context.getApplicationContext();
        this.f5824j = zq3.f43754f;
        this.f5825k = null;
        this.f5826l = null;
        this.f5827m = new vs2();
    }

    public dc1(p75 p75Var) {
        this.f5826l = p75Var;
        this.f5825k = p75Var;
        this.f5827m = new ArrayList();
    }
}
