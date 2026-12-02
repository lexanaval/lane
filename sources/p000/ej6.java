package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ej6 {

    /* JADX INFO: renamed from: a */
    public final cs7 f7846a;

    /* JADX INFO: renamed from: b */
    public final ep3 f7847b;

    /* JADX INFO: renamed from: c */
    public final ep3 f7848c;

    public ej6(cs7 cs7Var) {
        this.f7846a = cs7Var;
        byte b = 7;
        byte b2 = 11;
        this.f7847b = new ep3(new C0823w5(b), new C0860x5((byte) 6), b2);
        this.f7848c = new ep3(new C0823w5((byte) 8), new C0860x5(b), b2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a3 -> B:25:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static java.lang.Object m2958a(p000.ej6 r13, java.lang.String r14, p000.pn1 r15) {
        /*
            boolean r0 = r15 instanceof p000.cj6
            if (r0 == 0) goto L13
            r0 = r15
            cj6 r0 = (p000.cj6) r0
            int r1 = r0.f4410t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4410t = r1
            goto L18
        L13:
            cj6 r0 = new cj6
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.f4408r
            int r1 = r0.f4410t
            r2 = 0
            r3 = 2
            r4 = 1
            ap1 r5 = p000.ap1.f1423i
            if (r1 == 0) goto L47
            if (r1 == r4) goto L3f
            if (r1 != r3) goto L38
            java.util.ArrayList r13 = r0.f4407q
            gj6 r14 = r0.f4406p
            java.util.Iterator r1 = r0.f4405o
            java.util.ArrayList r6 = r0.f4404n
            java.lang.String r7 = r0.f4403m
            ej6 r8 = r0.f4402l
            p000.yy4.m12769w(r15)
            goto La7
        L38:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r13)
            r13 = 0
            return r13
        L3f:
            java.lang.String r14 = r0.f4403m
            ej6 r13 = r0.f4402l
            p000.yy4.m12769w(r15)
            goto L5f
        L47:
            p000.yy4.m12769w(r15)
            r0.f4402l = r13
            r0.f4403m = r14
            r0.f4410t = r4
            cs7 r15 = r13.f7846a
            li4 r1 = new li4
            r6 = 14
            r1.<init>(r14, r6)
            java.lang.Object r15 = p000.ds7.m2475Q(r0, r1, r15, r4, r2)
            if (r15 == r5) goto La2
        L5f:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.ArrayList r1 = new java.util.ArrayList
            r6 = 10
            int r6 = p000.yb1.m12566V(r15, r6)
            r1.<init>(r6)
            java.util.Iterator r15 = r15.iterator()
            r7 = r14
            r14 = r13
            r13 = r1
            r1 = r15
        L74:
            boolean r15 = r1.hasNext()
            if (r15 == 0) goto Lb4
            java.lang.Object r15 = r1.next()
            gj6 r15 = (p000.gj6) r15
            java.lang.String r9 = r15.f11210b
            java.lang.String r10 = r15.f11211c
            java.lang.String r8 = r15.f11213e
            r0.f4402l = r14
            r0.f4403m = r7
            r0.f4404n = r13
            r0.f4405o = r1
            r0.f4406p = r15
            r0.f4407q = r13
            r0.f4410t = r3
            cs7 r12 = r14.f7846a
            j26 r6 = new j26
            r11 = 1
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.Object r6 = p000.ds7.m2475Q(r0, r6, r12, r4, r2)
            if (r6 != r5) goto La3
        La2:
            return r5
        La3:
            r8 = r14
            r14 = r15
            r15 = r6
            r6 = r13
        La7:
            java.util.List r15 = (java.util.List) r15
            ji8 r9 = new ji8
            r9.<init>(r14, r15)
            r13.add(r9)
            r13 = r6
            r14 = r8
            goto L74
        Lb4:
            java.util.List r13 = (java.util.List) r13
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ej6.m2958a(ej6, java.lang.String, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: b */
    public static Object m2959b(ej6 ej6Var, gj6 gj6Var, ArrayList arrayList, pn1 pn1Var) {
        dj6 dj6Var;
        ArrayList arrayList2;
        ej6 ej6Var2;
        ArrayList arrayList3;
        Object objM2475Q;
        ej6 ej6Var3 = ej6Var;
        gj6 gj6Var2 = gj6Var;
        if (pn1Var instanceof dj6) {
            dj6Var = (dj6) pn1Var;
            int i = dj6Var.f6254q;
            if ((i & Integer.MIN_VALUE) != 0) {
                dj6Var.f6254q = i - Integer.MIN_VALUE;
            } else {
                dj6Var = new dj6(ej6Var3, pn1Var);
            }
        } else {
            dj6Var = new dj6(ej6Var3, pn1Var);
        }
        Object obj = dj6Var.f6252o;
        int i2 = dj6Var.f6254q;
        Object obj2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            dj6Var.f6249l = ej6Var3;
            dj6Var.f6250m = gj6Var2;
            arrayList2 = arrayList;
            dj6Var.f6251n = arrayList2;
            dj6Var.f6254q = 1;
            Object objM2475Q2 = ds7.m2475Q(dj6Var, new eg6((Object) ej6Var3, (Object) gj6Var2, (byte) 4), ej6Var3.f7846a, false, true);
            if (objM2475Q2 != ap1Var) {
                objM2475Q2 = obj2;
            }
            if (objM2475Q2 != ap1Var) {
            }
            return ap1Var;
        }
        if (i2 == 1) {
            ArrayList arrayList4 = dj6Var.f6251n;
            gj6Var2 = dj6Var.f6250m;
            ej6 ej6Var4 = dj6Var.f6249l;
            yy4.m12769w(obj);
            arrayList2 = arrayList4;
            ej6Var3 = ej6Var4;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList3 = dj6Var.f6251n;
            ej6Var2 = dj6Var.f6249l;
            yy4.m12769w(obj);
        }
        dj6Var.f6249l = null;
        dj6Var.f6250m = null;
        dj6Var.f6251n = null;
        dj6Var.f6254q = 3;
        objM2475Q = ds7.m2475Q(dj6Var, new eg6((Object) ej6Var2, (Object) arrayList3, (byte) 5), ej6Var2.f7846a, false, true);
        if (objM2475Q == ap1Var) {
            obj2 = objM2475Q;
        }
        if (obj2 != ap1Var) {
            return ap1Var;
        }
        return obj2;
        String str = gj6Var2.f11209a;
        String str2 = gj6Var2.f11210b;
        String str3 = gj6Var2.f11211c;
        String str4 = gj6Var2.f11213e;
        dj6Var.f6249l = ej6Var3;
        dj6Var.f6250m = null;
        dj6Var.f6251n = arrayList2;
        dj6Var.f6254q = 2;
        Object objM2475Q3 = ds7.m2475Q(dj6Var, new j26(str, str4, str2, str3, (byte) 2), ej6Var3.f7846a, false, true);
        if (objM2475Q3 != ap1Var) {
            objM2475Q3 = obj2;
        }
        if (objM2475Q3 != ap1Var) {
            ej6Var2 = ej6Var3;
            arrayList3 = arrayList2;
            dj6Var.f6249l = null;
            dj6Var.f6250m = null;
            dj6Var.f6251n = null;
            dj6Var.f6254q = 3;
            objM2475Q = ds7.m2475Q(dj6Var, new eg6((Object) ej6Var2, (Object) arrayList3, (byte) 5), ej6Var2.f7846a, false, true);
            if (objM2475Q == ap1Var) {
                obj2 = objM2475Q;
            }
            if (obj2 != ap1Var) {
                return obj2;
            }
        }
        return ap1Var;
    }
}
