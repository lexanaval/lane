package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class w94 {

    /* JADX INFO: renamed from: a */
    public final l54 f38388a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f38389b;

    public w94(l54 l54Var) {
        this.f38388a = l54Var;
        List list = ss2.f32799a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((x94) it.next()).getClass();
            arrayList.add(new ca4(l54Var));
        }
        this.f38389b = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r9 != r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r9 == r4) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007e -> B:24:0x0081). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m11399a(java.nio.charset.Charset r6, p000.n99 r7, p000.n31 r8, p000.pn1 r9) throws p000.n44 {
        /*
            r5 = this;
            boolean r0 = r9 instanceof p000.r94
            if (r0 == 0) goto L13
            r0 = r9
            r94 r0 = (p000.r94) r0
            int r1 = r0.f30176r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30176r = r1
            goto L18
        L13:
            r94 r0 = new r94
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f30174p
            int r1 = r0.f30176r
            r2 = 1
            r3 = 2
            ap1 r4 = p000.ap1.f1423i
            if (r1 == 0) goto L41
            if (r1 == r2) goto L39
            if (r1 != r3) goto L32
            java.util.Iterator r6 = r0.f30173o
            af8 r7 = r0.f30172n
            n99 r8 = r0.f30171m
            java.nio.charset.Charset r1 = r0.f30170l
            p000.yy4.m12769w(r9)
            goto L81
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            r5 = 0
            return r5
        L39:
            n99 r7 = r0.f30171m
            java.nio.charset.Charset r6 = r0.f30170l
            p000.yy4.m12769w(r9)
            goto L50
        L41:
            p000.yy4.m12769w(r9)
            r0.f30170l = r6
            r0.f30171m = r7
            r0.f30176r = r2
            java.lang.Object r9 = p000.ni0.m7545d0(r8, r0)
            if (r9 == r4) goto L80
        L50:
            af8 r9 = (p000.af8) r9
            java.util.ArrayList r8 = r5.f38389b
            java.util.Iterator r8 = r8.iterator()
            r1 = r6
            r6 = r8
            r8 = r7
            r7 = r9
        L5c:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L84
            java.lang.Object r9 = r6.next()
            ca4 r9 = (p000.ca4) r9
            r7.getClass()
            bf8 r2 = new bf8
            r2.<init>(r7)
            r0.f30170l = r1
            r0.f30171m = r8
            r0.f30172n = r7
            r0.f30173o = r6
            r0.f30176r = r3
            java.lang.Object r9 = r9.m1648a(r1, r8, r2, r0)
            if (r9 != r4) goto L81
        L80:
            return r4
        L81:
            if (r9 == 0) goto L5c
            return r9
        L84:
            l54 r5 = r5.f38388a
            de7 r6 = r5.f7102b
            a74 r6 = p000.bz4.m1406t(r6, r8)
            a74 r6 = (p000.a74) r6     // Catch: java.lang.Throwable -> L97
            java.lang.String r7 = p000.v15.m10872D(r7, r1, r3)     // Catch: java.lang.Throwable -> L97
            java.lang.Object r5 = r5.m2762b(r6, r7)     // Catch: java.lang.Throwable -> L97
            return r5
        L97:
            r5 = move-exception
            n44 r6 = new n44
            java.lang.String r7 = r5.getMessage()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Illegal input: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.w94.m11399a(java.nio.charset.Charset, n99, n31, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: b */
    public final Object m11400b(an1 an1Var, Charset charset, n99 n99Var, Object obj, pn1 pn1Var) {
        v94 v94Var;
        n99 n99Var2;
        Charset charset2;
        Object obj2;
        a74 a74VarM1395i;
        l54 l54Var = this.f38388a;
        de7 de7Var = l54Var.f7102b;
        if (pn1Var instanceof v94) {
            v94Var = (v94) pn1Var;
            int i = v94Var.f36797r;
            if ((i & Integer.MIN_VALUE) != 0) {
                v94Var.f36797r = i - Integer.MIN_VALUE;
            } else {
                v94Var = new v94(this, pn1Var);
            }
        } else {
            v94Var = new v94(this, pn1Var);
        }
        Object objM6770w = v94Var.f36795p;
        int i2 = v94Var.f36797r;
        nn1 nn1Var = null;
        if (i2 == 0) {
            yy4.m12769w(objM6770w);
            n99Var2 = n99Var;
            u94 u94Var = new u94(new iw1(this.f38389b, (byte) 4), an1Var, charset, n99Var2, obj);
            C0650rh c0650rh = new C0650rh(2, nn1Var, (byte) 14);
            v94Var.f36791l = an1Var;
            v94Var.f36792m = charset;
            v94Var.f36793n = n99Var2;
            v94Var.f36794o = obj;
            v94Var.f36797r = 1;
            objM6770w = ld0.m6770w(u94Var, c0650rh, v94Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6770w == ap1Var) {
                return ap1Var;
            }
            charset2 = charset;
            obj2 = obj;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = v94Var.f36794o;
            n99 n99Var3 = v94Var.f36793n;
            Charset charset3 = v94Var.f36792m;
            an1 an1Var2 = v94Var.f36791l;
            yy4.m12769w(objM6770w);
            n99Var2 = n99Var3;
            an1Var = an1Var2;
            charset2 = charset3;
        }
        gv5 gv5Var = (gv5) objM6770w;
        if (gv5Var != null) {
            return gv5Var;
        }
        try {
            a74VarM1395i = bz4.m1406t(de7Var, n99Var2);
        } catch (m48 unused) {
            a74VarM1395i = bz4.m1395i(obj2, de7Var);
        }
        return new rr8(l54Var.m2764d(a74VarM1395i, obj2), dn1.m2429b(an1Var, charset2));
    }
}
