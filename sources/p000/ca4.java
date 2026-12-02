package p000;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ca4 {

    /* JADX INFO: renamed from: a */
    public final l54 f3969a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f3970b = new LinkedHashMap();

    public ca4(l54 l54Var) {
        this.f3969a = l54Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1648a(Charset charset, n99 n99Var, bf8 bf8Var, pn1 pn1Var) throws n44 {
        y94 y94Var;
        if (pn1Var instanceof y94) {
            y94Var = (y94) pn1Var;
            int i = y94Var.f41548n;
            if ((i & Integer.MIN_VALUE) != 0) {
                y94Var.f41548n = i - Integer.MIN_VALUE;
            } else {
                y94Var = new y94(this, pn1Var);
            }
        } else {
            y94Var = new y94(this, pn1Var);
        }
        Object obj = y94Var.f41546l;
        int i2 = y94Var.f41548n;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            if (!z14.m12812k(charset, z81.f43002a) || !n99Var.f23463a.equals(fk7.m3566a(a48.class))) {
                return null;
            }
            l54 l54Var = this.f3969a;
            y94Var.f41548n = 1;
            f22 f22Var = p92.f26968a;
            Object objM2782O = e65.m2782O(b12.f1947k, new C0872xh(bf8Var, n99Var, l54Var, null, (byte) 18), y94Var);
            ap1 ap1Var = ap1.f1423i;
            return objM2782O == ap1Var ? ap1Var : objM2782O;
        } catch (Throwable th) {
            throw new n44("Illegal input: " + th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bc, code lost:
    
        if (p000.fy5.m3809S(r1, r0, r6) == r10) goto L30;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1649b(p000.ex2 r14, p000.a74 r15, java.nio.charset.Charset r16, p000.l41 r17, p000.pn1 r18) {
        /*
            r13 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r4 = r2 instanceof p000.ba4
            if (r4 == 0) goto L1a
            r4 = r2
            ba4 r4 = (p000.ba4) r4
            int r5 = r4.f2383s
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1a
            int r5 = r5 - r6
            r4.f2383s = r5
        L18:
            r6 = r4
            goto L20
        L1a:
            ba4 r4 = new ba4
            r4.<init>(r13, r2)
            goto L18
        L20:
            java.lang.Object r2 = r6.f2381q
            int r4 = r6.f2383s
            r7 = 3
            r8 = 2
            r5 = 1
            r9 = 0
            ap1 r10 = p000.ap1.f1423i
            if (r4 == 0) goto L61
            if (r4 == r5) goto L4d
            if (r4 == r8) goto L41
            if (r4 != r7) goto L3b
            a74 r0 = r6.f2377m
            a74 r0 = (p000.a74) r0
            p000.yy4.m12769w(r2)
            goto Lbf
        L3b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r0)
            return r9
        L41:
            j44 r0 = r6.f2380p
            l41 r1 = r6.f2379o
            a74 r3 = r6.f2377m
            a74 r3 = (p000.a74) r3
            p000.yy4.m12769w(r2)
            goto Laa
        L4d:
            j44 r0 = r6.f2380p
            l41 r1 = r6.f2379o
            java.nio.charset.Charset r4 = r6.f2378n
            a74 r5 = r6.f2377m
            a74 r5 = (p000.a74) r5
            ex2 r11 = r6.f2376l
            p000.yy4.m12769w(r2)
            r2 = r5
            r5 = r4
            r4 = r2
            r2 = r0
            goto L91
        L61:
            p000.yy4.m12769w(r2)
            java.util.LinkedHashMap r2 = r13.f3970b
            java.lang.Object r4 = r2.get(r0)
            if (r4 != 0) goto L74
            j44 r4 = new j44
            r4.<init>(r0)
            r2.put(r0, r4)
        L74:
            r2 = r4
            j44 r2 = (p000.j44) r2
            byte[] r4 = r2.f15687a
            r6.f2376l = r14
            r12 = r15
            a74 r12 = (p000.a74) r12
            r6.f2377m = r12
            r6.f2378n = r0
            r6.f2379o = r1
            r6.f2380p = r2
            r6.f2383s = r5
            java.lang.Object r4 = p000.fy5.m3809S(r1, r4, r6)
            if (r4 == r10) goto Lbe
            r11 = r14
            r4 = r15
            r5 = r0
        L91:
            aa4 r0 = new aa4
            r3 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f2376l = r9
            r6.f2377m = r9
            r6.f2378n = r9
            r6.f2379o = r1
            r6.f2380p = r2
            r6.f2383s = r8
            java.lang.Object r0 = r11.mo418a(r0, r6)
            if (r0 == r10) goto Lbe
            r0 = r2
        Laa:
            byte[] r0 = r0.f15688b
            r6.f2376l = r9
            r6.f2377m = r9
            r6.f2378n = r9
            r6.f2379o = r9
            r6.f2380p = r9
            r6.f2383s = r7
            java.lang.Object r0 = p000.fy5.m3809S(r1, r0, r6)
            if (r0 != r10) goto Lbf
        Lbe:
            return r10
        Lbf:
            dc9 r0 = p000.dc9.f5870a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ca4.m1649b(ex2, a74, java.nio.charset.Charset, l41, pn1):java.lang.Object");
    }
}
