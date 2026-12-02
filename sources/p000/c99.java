package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c99 {

    /* JADX INFO: renamed from: k */
    public static final String[] f3940k = {"INSERT", "UPDATE", "DELETE"};

    /* JADX INFO: renamed from: a */
    public final boolean f3941a;

    /* JADX INFO: renamed from: b */
    public final Object f3942b;

    /* JADX INFO: renamed from: c */
    public final Object f3943c;

    /* JADX INFO: renamed from: d */
    public final Object f3944d;

    /* JADX INFO: renamed from: e */
    public final Serializable f3945e;

    /* JADX INFO: renamed from: f */
    public final Object f3946f;

    /* JADX INFO: renamed from: g */
    public final Object f3947g;

    /* JADX INFO: renamed from: h */
    public final Object f3948h;

    /* JADX INFO: renamed from: i */
    public final Object f3949i;

    /* JADX INFO: renamed from: j */
    public Object f3950j;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [float[], java.io.Serializable] */
    public c99(lf1 lf1Var, jf1 jf1Var, wo2 wo2Var, boolean z) {
        String str;
        String str2;
        String str3;
        lf1Var.getClass();
        this.f3942b = lf1Var;
        this.f3943c = jf1Var;
        this.f3944d = wo2Var;
        this.f3941a = z;
        this.f3945e = ((l70) wo2Var.f39037d).m6581a();
        int i = 1;
        this.f3946f = new float[]{nv4.m7751j(0.85f, 0.0f, 1.0f), 2.0f, 0.0f, 0.0f};
        this.f3947g = k70.f17379a;
        dn7 dn7VarM11604b = wo2Var.m11604b(lf1Var.f19664b);
        wn2 wn2Var = wn2.f38991i;
        this.f3948h = new b70(dn7VarM11604b.f6411b, dn7VarM11604b.f6412c, dn7VarM11604b.f6413d, wn2Var, 0.0d, 0.0d, new double[0]);
        Integer num = jf1Var.f16151a.f28702c;
        int iIntValue = num != null ? num.intValue() : 1;
        int[] iArr = iIntValue != 0 ? iIntValue != 2 ? new int[]{198414, 661285, 2111817, 1190197, 3155741, 264723} : new int[]{396051, 1190452, 2308161, 2564634, 3682339, 527896} : new int[]{198412, 463899, 1454140, 1517612, 2367514, 396048};
        float[] fArr = new float[24];
        float[] fArr2 = new float[24];
        float[] fArr3 = {0.48f, 0.58f, 0.2f, 0.25f, 0.83f, 0.16f, 0.1f, 0.72f, 0.65f, 0.63f, 0.9f, 0.9f};
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            int i4 = iArr[i2];
            double d = ((double) ((i4 >> 16) & 255)) / 255.0d;
            int i5 = i;
            double d2 = ((double) ((i4 >> 8) & 255)) / 255.0d;
            double d3 = ((double) (i4 & 255)) / 255.0d;
            double[] dArr = new double[3];
            i70.m4893b(i70.m4895d(d), i70.m4895d(d2), i70.m4895d(d3), dArr, 0);
            for (int i6 = 0; i6 < 3; i6++) {
                fArr[(i2 << 2) + i6] = (float) dArr[i6];
            }
            int i7 = i2 << 2;
            int i8 = i7 + 3;
            fArr[i8] = i2 == 0 ? 0.34f : 0.132f;
            int i9 = i2 << 1;
            fArr2[i7] = fArr3[i9];
            fArr2[i7 + 1] = fArr3[i9 + 1];
            fArr2[i7 + 2] = 0.5f;
            fArr2[i8] = 0.35f;
            i2++;
            i = i5;
        }
        int i10 = i;
        this.f3949i = new b70(fArr, fArr2, new float[]{0.12f, 0.0f, 0.0f, 0.12f}, wn2Var, 0.86d, 0.15d, new double[0]);
        b70[] b70VarArr = new b70[4];
        wj2 wj2Var = (wj2) xb1.m12060k0(((jf1) this.f3943c).f16151a.f28700a.f16307p);
        b70VarArr[0] = (wj2Var == null || (str3 = wj2Var.f38841f) == null) ? null : (b70) ((jf1) this.f3943c).f16152b.get(str3);
        b70VarArr[i10] = xb1.m12061l0(2, (ArrayList) ((wo2) this.f3944d).f39036c);
        wj2 wj2Var2 = (wj2) xb1.m12061l0(i10, ((jf1) this.f3943c).f16151a.f28700a.f16307p);
        b70VarArr[2] = (wj2Var2 == null || (str2 = wj2Var2.f38841f) == null) ? null : (b70) ((jf1) this.f3943c).f16152b.get(str2);
        if2 if2Var = (if2) xb1.m12060k0(((jf1) this.f3943c).f16151a.f28700a.f16298g);
        b70VarArr[3] = (if2Var == null || (str = if2Var.f14471a) == null) ? null : (b70) ((jf1) this.f3943c).f16152b.get(str);
        ArrayList arrayListM9055G = r00.m9055G(b70VarArr);
        List listM12053d0 = xb1.m12053d0(((jf1) this.f3943c).f16151a.f28700a.f16307p, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM12053d0.iterator();
        while (it.hasNext()) {
            String str4 = ((wj2) it.next()).f38841f;
            b70 b70Var = str4 != null ? (b70) ((jf1) this.f3943c).f16152b.get(str4) : null;
            if (b70Var != null) {
                arrayList.add(b70Var);
            }
        }
        this.f3950j = new bv2(xb1.m12073x0(arrayListM9055G, arrayList));
    }

    /* JADX INFO: renamed from: a */
    public static b70 m1640a(b70 b70Var, b70 b70Var2, float f) {
        if (f <= 0.0f) {
            return b70Var;
        }
        if (f >= 1.0f) {
            return b70Var2;
        }
        float[] fArr = new float[24];
        float[] fArr2 = new float[24];
        float[] fArr3 = new float[4];
        ld0.m6761n(b70Var.f2192a, b70Var2.f2192a, f, fArr);
        ld0.m6761n(b70Var.f2193b, b70Var2.f2193b, f, fArr2);
        ld0.m6761n(b70Var.f2194c, b70Var2.f2194c, f, fArr3);
        return new b70(fArr, fArr2, fArr3, wn2.f38991i, 0.0d, 0.0d, new double[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m1641b(cu6 cu6Var, pn1 pn1Var) {
        w89 w89Var;
        if (pn1Var instanceof w89) {
            w89Var = (w89) pn1Var;
            int i = w89Var.f38376o;
            if ((i & Integer.MIN_VALUE) != 0) {
                w89Var.f38376o = i - Integer.MIN_VALUE;
            } else {
                w89Var = new w89(this, pn1Var);
            }
        } else {
            w89Var = new w89(this, pn1Var);
        }
        Object objMo716c = w89Var.f38374m;
        int i2 = w89Var.f38376o;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(objMo716c);
            z59 z59Var = new z59((byte) 3);
            w89Var.f38373l = cu6Var;
            w89Var.f38376o = 1;
            objMo716c = cu6Var.mo716c("SELECT * FROM room_table_modification_log WHERE invalidated = 1", z59Var, w89Var);
            if (objMo716c != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Set set = (Set) w89Var.f38373l;
            yy4.m12769w(objMo716c);
            return set;
        }
        cu6Var = (cu6) w89Var.f38373l;
        yy4.m12769w(objMo716c);
        Set set2 = (Set) objMo716c;
        if (!set2.isEmpty()) {
            w89Var.f38373l = set2;
            w89Var.f38376o = 2;
            if (fy4.m3735W(cu6Var, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", w89Var) == ap1Var) {
                return ap1Var;
            }
        }
        return set2;
    }

    /* JADX INFO: renamed from: c */
    public final b70 m1642c(String str) {
        b70 b70Var = (b70) ((jf1) this.f3943c).f16152b.get(str);
        return b70Var == null ? (b70) this.f3947g : b70Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: d */
    public final Object m1643d(pn1 pn1Var) throws Throwable {
        x89 x89Var;
        oa1 oa1Var;
        Object value;
        int[] iArr;
        cs7 cs7Var = (cs7) this.f3942b;
        if (pn1Var instanceof x89) {
            x89Var = (x89) pn1Var;
            int i = x89Var.f39973o;
            if ((i & Integer.MIN_VALUE) != 0) {
                x89Var.f39973o = i - Integer.MIN_VALUE;
            } else {
                x89Var = new x89(this, pn1Var);
            }
        } else {
            x89Var = new x89(this, pn1Var);
        }
        Object obj = x89Var.f39971m;
        int i2 = x89Var.f39973o;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            oa1 oa1Var2 = cs7Var.f5053g;
            boolean zM7915k = oa1Var2.m7915k();
            co2 co2Var = co2.f4694i;
            if (!zM7915k) {
                return co2Var;
            }
            try {
                if (!((AtomicBoolean) this.f3949i).compareAndSet(true, false) || !((Boolean) ((w73) this.f3950j).mo240b()).booleanValue()) {
                    oa1Var2.m7908Z();
                    return co2Var;
                }
                C0092cf c0092cf = new C0092cf(this, nn1Var, (byte) 24);
                x89Var.f39970l = oa1Var2;
                x89Var.f39973o = 1;
                Object objM2108k = cs7Var.m2108k(false, c0092cf, x89Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM2108k == ap1Var) {
                    return ap1Var;
                }
                oa1Var = oa1Var2;
                obj = objM2108k;
            } catch (Throwable th) {
                th = th;
                oa1Var = oa1Var2;
                oa1Var.m7908Z();
                throw th;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1Var = x89Var.f39970l;
            try {
                yy4.m12769w(obj);
            } catch (Throwable th2) {
                th = th2;
                oa1Var.m7908Z();
                throw th;
            }
        }
        Set set = (Set) obj;
        if (!set.isEmpty()) {
            rg2 rg2Var = (rg2) this.f3948h;
            set.getClass();
            if (!set.isEmpty()) {
                mg8 mg8Var = (mg8) rg2Var.f30433j;
                do {
                    value = mg8Var.getValue();
                    int[] iArr2 = (int[]) value;
                    int length = iArr2.length;
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = set.contains(Integer.valueOf(i3)) ? iArr2[i3] + 1 : iArr2[i3];
                    }
                } while (!mg8Var.m7179k(value, iArr));
            }
            ((w52) this.f3945e).mo37c(set);
        }
        oa1Var.m7908Z();
        return set;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        if (p000.fy4.m3735W(r1, r3, r4) != r8) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d6, code lost:
    
        if (p000.fy4.m3735W(r11, r3, r4) == r8) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d8, code lost:
    
        return r8;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d6 -> B:27:0x00d9). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1644e(p000.cu6 r18, int r19, p000.pn1 r20) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c99.m1644e(cu6, int, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0080 -> B:19:0x0083). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: f */
    public final java.lang.Object m1645f(p000.cu6 r8, int r9, p000.pn1 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.z89
            if (r0 == 0) goto L13
            r0 = r10
            z89 r0 = (p000.z89) r0
            int r1 = r0.f43033s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43033s = r1
            goto L18
        L13:
            z89 r0 = new z89
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f43031q
            int r1 = r0.f43033s
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            byte r7 = r0.f43030p
            int r8 = r0.f43029o
            java.lang.String[] r9 = r0.f43028n
            java.lang.String r1 = r0.f43027m
            cu6 r3 = r0.f43026l
            p000.yy4.m12769w(r10)
            r10 = r9
            r9 = r3
            goto L83
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L38:
            p000.yy4.m12769w(r10)
            java.lang.Object r7 = r7.f3946f
            java.lang.String[] r7 = (java.lang.String[]) r7
            r7 = r7[r9]
            java.lang.String[] r9 = p000.c99.f3940k
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4c:
            if (r8 >= r7) goto L85
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = p000.tc5.m10166i(r5, r4, r3)
            r0.f43026l = r9
            r0.f43027m = r1
            r0.f43028n = r10
            r0.f43029o = r8
            r0.f43030p = r7
            r0.f43033s = r2
            java.lang.Object r3 = p000.fy4.m3735W(r9, r3, r0)
            ap1 r4 = p000.ap1.f1423i
            if (r3 != r4) goto L83
            return r4
        L83:
            int r8 = r8 + r2
            goto L4c
        L85:
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c99.m1645f(cu6, int, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: g */
    public final Object m1646g(pn1 pn1Var) throws Throwable {
        a99 a99Var;
        Throwable th;
        oa1 oa1Var;
        cs7 cs7Var = (cs7) this.f3942b;
        if (pn1Var instanceof a99) {
            a99Var = (a99) pn1Var;
            int i = a99Var.f397o;
            if ((i & Integer.MIN_VALUE) != 0) {
                a99Var.f397o = i - Integer.MIN_VALUE;
            } else {
                a99Var = new a99(this, pn1Var);
            }
        } else {
            a99Var = new a99(this, pn1Var);
        }
        Object obj = a99Var.f395m;
        int i2 = a99Var.f397o;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(obj);
            oa1 oa1Var2 = cs7Var.f5053g;
            if (oa1Var2.m7915k()) {
                try {
                    C0177ep c0177ep = new C0177ep(this, nn1Var, (byte) 25);
                    a99Var.f394l = oa1Var2;
                    a99Var.f397o = 1;
                    Object objM2108k = cs7Var.m2108k(false, c0177ep, a99Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2108k == ap1Var) {
                        return ap1Var;
                    }
                    oa1Var = oa1Var2;
                    oa1Var.m7908Z();
                } catch (Throwable th2) {
                    th = th2;
                    oa1Var = oa1Var2;
                    oa1Var.m7908Z();
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1Var = a99Var.f394l;
            try {
                yy4.m12769w(obj);
                oa1Var.m7908Z();
            } catch (Throwable th3) {
                th = th3;
                oa1Var.m7908Z();
                throw th;
            }
        }
        return dc9.f5870a;
    }

    public c99(cs7 cs7Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String[] strArr, boolean z, w52 w52Var) {
        String lowerCase;
        this.f3942b = cs7Var;
        this.f3943c = linkedHashMap;
        this.f3941a = z;
        this.f3945e = w52Var;
        this.f3949i = new AtomicBoolean(false);
        this.f3950j = new gp0((byte) 21);
        this.f3944d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.f3944d).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((LinkedHashMap) this.f3943c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f3946f = strArr2;
        for (Map.Entry entry : ((LinkedHashMap) this.f3943c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.f3944d).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) this.f3944d;
                linkedHashMap3.put(lowerCase4, s05.m9516o(lowerCase3, linkedHashMap3));
            }
        }
        this.f3947g = new gp5(((String[]) this.f3946f).length);
        this.f3948h = new rg2(((String[]) this.f3946f).length);
    }
}
