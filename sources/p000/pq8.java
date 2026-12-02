package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pq8 {

    /* JADX INFO: renamed from: a */
    public static final dd2 f27694a = new dd2(3, null, (byte) 2);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m8465a(p000.ep8 r5, boolean r6, p000.gt6 r7, p000.nn1 r8) {
        /*
            boolean r0 = r8 instanceof p000.fq8
            if (r0 == 0) goto L13
            r0 = r8
            fq8 r0 = (p000.fq8) r0
            int r1 = r0.f9826p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9826p = r1
            goto L18
        L13:
            fq8 r0 = new fq8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f9825o
            int r1 = r0.f9826p
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.f9824n
            gt6 r6 = r0.f9823m
            ep8 r7 = r0.f9822l
            p000.yy4.m12769w(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r5)
            r5 = 0
            return r5
        L36:
            p000.yy4.m12769w(r8)
        L39:
            r0.f9822l = r5
            r0.f9823m = r7
            r0.f9824n = r6
            r0.f9826p = r2
            java.lang.Object r8 = r5.m3135c(r7, r0)
            ap1 r1 = p000.ap1.f1423i
            if (r8 != r1) goto L4a
            return r1
        L4a:
            ft6 r8 = (p000.ft6) r8
            boolean r1 = m8469e(r8, r6)
            if (r1 == 0) goto L39
            java.util.List r5 = r8.f9983a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.pq8.m8465a(ep8, boolean, gt6, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m8466b(ep8 ep8Var, boolean z, nn1 nn1Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return m8465a(ep8Var, z, (i & 2) != 0 ? gt6.f11791j : gt6.f11790i, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c A[LOOP:0: B:19:0x004a->B:20:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[LOOP:1: B:22:0x005e->B:25:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m8467c(p000.ep8 r7, p000.pn1 r8) {
        /*
            boolean r0 = r8 instanceof p000.gq8
            if (r0 == 0) goto L13
            r0 = r8
            gq8 r0 = (p000.gq8) r0
            int r1 = r0.f11657n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11657n = r1
            goto L18
        L13:
            gq8 r0 = new gq8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11656m
            int r1 = r0.f11657n
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ep8 r7 = r0.f11655l
            p000.yy4.m12769w(r8)
            goto L40
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            r7 = 0
            return r7
        L2e:
            p000.yy4.m12769w(r8)
        L31:
            r0.f11655l = r7
            r0.f11657n = r2
            gt6 r8 = p000.gt6.f11791j
            java.lang.Object r8 = r7.m3135c(r8, r0)
            ap1 r1 = p000.ap1.f1423i
            if (r8 != r1) goto L40
            return r1
        L40:
            ft6 r8 = (p000.ft6) r8
            java.util.List r1 = r8.f9983a
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L4a:
            if (r5 >= r3) goto L58
            java.lang.Object r6 = r1.get(r5)
            nt6 r6 = (p000.nt6) r6
            r6.m7707a()
            int r5 = r5 + 1
            goto L4a
        L58:
            java.util.List r8 = r8.f9983a
            int r1 = r8.size()
        L5e:
            if (r4 >= r1) goto L6d
            java.lang.Object r3 = r8.get(r4)
            nt6 r3 = (p000.nt6) r3
            boolean r3 = r3.f24346d
            if (r3 != 0) goto L31
            int r4 = r4 + 1
            goto L5e
        L6d:
            dc9 r7 = p000.dc9.f5870a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.pq8.m8467c(ep8, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public static Object m8468d(rt6 rt6Var, y73 y73Var, n83 n83Var, y73 y73Var2, nn1 nn1Var, int i) {
        y73 y73Var3 = (i & 2) != 0 ? null : y73Var;
        if ((i & 4) != 0) {
            n83Var = f27694a;
        }
        Object objM5370t = iz1.m5370t(new lq8(rt6Var, y73Var3, n83Var, (i & 8) != 0 ? null : y73Var2, null), nn1Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8469e(ft6 ft6Var, boolean z) {
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            nt6 nt6Var = (nt6) list.get(i);
            if (!(z ? cp4.m2036s(nt6Var) : cp4.m2037t(nt6Var))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static xf8 m8470f(zo1 zo1Var, p34 p34Var, m83 m83Var) {
        return e65.m2776G(zo1Var, null, cp1.f4897l, new C0177ep(p34Var, m83Var, null, (byte) 23), 1);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:25:0x017d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0198  */
    /* JADX WARN: Code duplicated, block: B:28:0x019d  */
    /* JADX WARN: Code duplicated, block: B:30:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0221  */
    /* JADX WARN: Code duplicated, block: B:42:0x022d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0231  */
    /* JADX WARN: Code duplicated, block: B:45:0x0236  */
    /* JADX WARN: Code duplicated, block: B:47:0x023a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0242  */
    /* JADX WARN: Code duplicated, block: B:51:0x0252  */
    /* JADX WARN: Code duplicated, block: B:53:0x0266 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0268 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x026a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0275  */
    /* JADX WARN: Code duplicated, block: B:59:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x02af  */
    /* JADX WARN: Code duplicated, block: B:65:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x030a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0315  */
    /* JADX WARN: Code duplicated, block: B:76:0x0332  */
    /* JADX WARN: Code duplicated, block: B:79:0x0344  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x036b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0377  */
    /* JADX WARN: Code duplicated, block: B:87:0x037b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0386  */
    /* JADX WARN: Code duplicated, block: B:91:0x038a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0391  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:97:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:99:0x03be  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [nn1] */
    /* JADX WARN: Type inference failed for: r12v18, types: [nn1] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r13v14, types: [nt6] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX INFO: renamed from: g */
    public static final Object m8471g(ep8 ep8Var, zo1 zo1Var, b37 b37Var, y73 y73Var, n83 n83Var, y73 y73Var2, ev0 ev0Var) {
        mq8 mq8Var;
        zo1 zo1Var2;
        b37 b37Var2;
        y73 y73Var3;
        n83 n83Var2;
        byte b;
        ep8 ep8Var2;
        y73 y73Var4;
        Object obj;
        y73 y73Var5;
        nt6 nt6Var;
        xf8 xf8VarM2776G;
        b37 b37Var3;
        Object objM8472h;
        y73 y73Var6;
        p34 p34Var;
        ep8 ep8Var3;
        y73 y73Var7;
        zo1 zo1Var3;
        b37 b37Var4;
        Object objM8473i;
        y73 y73Var8;
        zo1 zo1Var4;
        y73 y73Var9;
        n83 n83Var3;
        y73 y73Var10;
        nt6 nt6Var2;
        n83 n83Var4;
        zo1 zo1Var5;
        b37 b37Var5;
        xf8 xf8VarM8470f;
        xf8 xf8Var;
        Object objM3139g;
        ep8 ep8Var4;
        y73 y73Var11;
        zo1 zo1Var6;
        y73 y73Var12;
        y73 y73Var13;
        nt6 nt6Var3;
        p34 p34Var2;
        lu4 lu4Var;
        nn1 nn1Var;
        b37 b37Var6;
        zo1 zo1Var7;
        nt6 nt6Var4;
        xf8 xf8VarM2776G2;
        y73 y73Var14;
        b37 b37Var7;
        Object objM8472h2;
        y73 y73Var15;
        ep8 ep8Var5;
        nt6 nt6Var5;
        b37 b37Var8;
        y73 y73Var16;
        p34 p34Var3;
        nt6 nt6Var6;
        p34 p34Var4;
        y73 y73Var17;
        y73 y73Var18;
        ?? r13;
        ?? r12;
        y73 y73Var19;
        lu4 lu4Var2;
        Object obj2;
        p34 p34Var5;
        zo1 zo1Var8;
        ?? r14;
        if (ev0Var instanceof mq8) {
            mq8Var = (mq8) ev0Var;
            int i = mq8Var.f22645v;
            if ((i & Integer.MIN_VALUE) != 0) {
                mq8Var.f22645v = i - Integer.MIN_VALUE;
            } else {
                mq8Var = new mq8(ev0Var);
            }
        } else {
            mq8Var = new mq8(ev0Var);
        }
        Object objM8473i2 = mq8Var.f22644u;
        int i2 = mq8Var.f22645v;
        cp1 cp1Var = cp1.f4897l;
        gt6 gt6Var = gt6.f11791j;
        ku4 ku4Var = ku4.f18599a;
        dd2 dd2Var = f27694a;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (i2) {
            case 0:
                yy4.m12769w(objM8473i2);
                mq8Var.f22635l = ep8Var;
                zo1Var2 = zo1Var;
                mq8Var.f22636m = zo1Var2;
                b37Var2 = b37Var;
                mq8Var.f22637n = b37Var2;
                mq8Var.f22638o = null;
                y73Var3 = y73Var;
                mq8Var.f22639p = y73Var3;
                n83Var2 = n83Var;
                mq8Var.f22640q = n83Var2;
                mq8Var.f22641r = y73Var2;
                b = 1;
                mq8Var.f22645v = 1;
                Object objM8466b = m8466b(ep8Var, false, mq8Var, 3);
                if (objM8466b != ap1Var) {
                    ep8Var2 = ep8Var;
                    y73Var4 = y73Var2;
                    obj = objM8466b;
                    y73Var5 = null;
                    nt6 nt6Var7 = (nt6) obj;
                    nt6Var7.m7707a();
                    nt6Var = nt6Var7;
                    xf8VarM2776G = e65.m2776G(zo1Var2, null, cp1Var, new jq8(b37Var2, null, b), b);
                    if (n83Var2 != dd2Var) {
                        b37 b37Var9 = b37Var2;
                        b37Var3 = b37Var9;
                        m8470f(zo1Var2, xf8VarM2776G, new hq8(n83Var2, b37Var9, nt6Var, null, (byte) 1));
                    } else {
                        b37Var3 = b37Var2;
                    }
                    if (y73Var3 == null) {
                        mq8Var.f22635l = ep8Var2;
                        mq8Var.f22636m = zo1Var2;
                        mq8Var.f22637n = b37Var3;
                        mq8Var.f22638o = y73Var5;
                        mq8Var.f22639p = y73Var3;
                        mq8Var.f22640q = n83Var2;
                        mq8Var.f22641r = y73Var4;
                        mq8Var.f22642s = xf8VarM2776G;
                        mq8Var.f22645v = 2;
                        objM8473i = m8473i(ep8Var2, gt6Var, mq8Var);
                        if (objM8473i != ap1Var) {
                            y73Var8 = y73Var4;
                            p34Var = xf8VarM2776G;
                            ep8Var3 = ep8Var2;
                            zo1Var4 = zo1Var2;
                            objM8473i2 = objM8473i;
                            n83 n83Var5 = n83Var2;
                            y73Var9 = y73Var3;
                            n83Var3 = n83Var5;
                            y73Var10 = y73Var5;
                            nt6Var2 = (nt6) objM8473i2;
                            b37 b37Var10 = b37Var3;
                            n83Var4 = n83Var3;
                            zo1Var5 = zo1Var4;
                            y73Var7 = y73Var9;
                            b37Var5 = b37Var10;
                            if (nt6Var2 == null) {
                                xf8VarM8470f = m8470f(zo1Var5, p34Var, new iq8(b37Var5, null, (byte) 3));
                            } else {
                                nt6Var2.m7707a();
                                xf8VarM8470f = m8470f(zo1Var5, p34Var, new iq8(b37Var5, null, (byte) 4));
                            }
                            if (nt6Var2 != null) {
                                if (y73Var10 == null) {
                                    mq8Var.f22635l = ep8Var3;
                                    mq8Var.f22636m = zo1Var5;
                                    mq8Var.f22637n = b37Var5;
                                    mq8Var.f22638o = y73Var10;
                                    mq8Var.f22639p = y73Var7;
                                    mq8Var.f22640q = n83Var4;
                                    mq8Var.f22641r = y73Var8;
                                    mq8Var.f22642s = nt6Var2;
                                    mq8Var.f22643t = xf8VarM8470f;
                                    mq8Var.f22645v = 5;
                                    xf8Var = xf8VarM8470f;
                                    objM3139g = ep8Var3.m3139g(ep8Var3.m3137e().mo7993a(), new s28(nt6Var2, null), mq8Var);
                                    if (objM3139g != ap1Var) {
                                        ep8Var4 = ep8Var3;
                                        y73Var11 = y73Var7;
                                        zo1Var6 = zo1Var5;
                                        y73Var12 = y73Var10;
                                        y73Var13 = y73Var8;
                                        nt6Var3 = nt6Var2;
                                        objM8473i2 = objM3139g;
                                        p34Var2 = xf8Var;
                                        nt6Var4 = (nt6) objM8473i2;
                                        if (nt6Var4 != null) {
                                            xf8VarM2776G2 = e65.m2776G(zo1Var6, null, cp1Var, new C0092cf(p34Var2, b37Var5, null, (byte) 22), 1);
                                            if (n83Var4 != dd2Var) {
                                                b37 b37Var11 = b37Var5;
                                                hq8 hq8Var = new hq8(n83Var4, b37Var11, nt6Var4, null, (byte) 2);
                                                b37Var7 = b37Var11;
                                                y73Var14 = null;
                                                m8470f(zo1Var6, xf8VarM2776G2, hq8Var);
                                            } else {
                                                y73Var14 = null;
                                                b37Var7 = b37Var5;
                                            }
                                            if (y73Var11 == null) {
                                                mq8Var.f22635l = zo1Var6;
                                                mq8Var.f22636m = b37Var7;
                                                mq8Var.f22637n = y73Var12;
                                                mq8Var.f22638o = y73Var13;
                                                mq8Var.f22639p = xf8VarM2776G2;
                                                mq8Var.f22640q = nt6Var3;
                                                mq8Var.f22641r = y73Var14;
                                                mq8Var.f22642s = y73Var14;
                                                mq8Var.f22643t = y73Var14;
                                                mq8Var.f22645v = 6;
                                                objM8473i2 = m8473i(ep8Var4, gt6Var, mq8Var);
                                                if (objM8473i2 != ap1Var) {
                                                    nt6 nt6Var8 = nt6Var3;
                                                    p34Var4 = xf8VarM2776G2;
                                                    nt6Var5 = nt6Var8;
                                                    y73Var16 = y73Var13;
                                                    zo1Var6 = zo1Var6;
                                                    y73Var17 = y73Var12;
                                                    y73Var18 = y73Var14;
                                                    r12 = y73Var18;
                                                    r13 = (nt6) objM8473i2;
                                                    if (r13 != 0) {
                                                        r13.m7707a();
                                                        m8470f(zo1Var6, p34Var4, new iq8(b37Var7, r12, (byte) 5));
                                                        y73Var17.mo37c(new nq5(r13.f24345c));
                                                        return dc9Var;
                                                    }
                                                    m8470f(zo1Var6, p34Var4, new iq8(b37Var7, r12, (byte) 6));
                                                    if (y73Var16 != null) {
                                                        y73Var16.mo37c(new nq5(nt6Var5.f24345c));
                                                        return dc9Var;
                                                    }
                                                }
                                            } else {
                                                mq8Var.f22635l = ep8Var4;
                                                mq8Var.f22636m = zo1Var6;
                                                mq8Var.f22637n = b37Var7;
                                                mq8Var.f22638o = y73Var12;
                                                mq8Var.f22639p = y73Var11;
                                                mq8Var.f22640q = y73Var13;
                                                mq8Var.f22641r = xf8VarM2776G2;
                                                mq8Var.f22642s = nt6Var3;
                                                mq8Var.f22643t = 
                                                /*  JADX ERROR: Method code generation error
                                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0327: IPUT (r26v2 ?? I:??[OBJECT, ARRAY]), (r2v2 'mq8Var' mq8) (LINE:808) mq8.t java.lang.Object in method: pq8.g(ep8, zo1, b37, y73, n83, y73, ev0):java.lang.Object, file: classes.dex
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v2 ??
                                                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                    */
                                                /*
                                                    Method dump skipped, instruction units count: 990
                                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: p000.pq8.m8471g(ep8, zo1, b37, y73, n83, y73, ev0):java.lang.Object");
                                            }

                                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                            /* JADX INFO: renamed from: h */
                                            public static final Object m8472h(ep8 ep8Var, gt6 gt6Var, pn1 pn1Var) {
                                                nq8 nq8Var;
                                                ck7 ck7Var;
                                                if (pn1Var instanceof nq8) {
                                                    nq8Var = (nq8) pn1Var;
                                                    int i = nq8Var.f24241n;
                                                    if ((i & Integer.MIN_VALUE) != 0) {
                                                        nq8Var.f24241n = i - Integer.MIN_VALUE;
                                                    } else {
                                                        nq8Var = new nq8(pn1Var);
                                                    }
                                                } else {
                                                    nq8Var = new nq8(pn1Var);
                                                }
                                                Object obj = nq8Var.f24240m;
                                                int i2 = nq8Var.f24241n;
                                                try {
                                                    if (i2 == 0) {
                                                        ck7 ck7VarM7217e = ml1.m7217e(obj);
                                                        ck7VarM7217e.f4584i = iu4.f15227a;
                                                        long jMo7994b = ep8Var.m3137e().mo7994b();
                                                        m83 wq0Var = new wq0(gt6Var, ck7VarM7217e, null, (byte) 4);
                                                        nq8Var.f24239l = ck7VarM7217e;
                                                        nq8Var.f24241n = 1;
                                                        Object objM3138f = ep8Var.m3138f(jMo7994b, wq0Var, nq8Var);
                                                        Object obj2 = ap1.f1423i;
                                                        if (objM3138f == obj2) {
                                                            return obj2;
                                                        }
                                                        ck7Var = ck7VarM7217e;
                                                    } else {
                                                        if (i2 != 1) {
                                                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                                            return null;
                                                        }
                                                        ck7Var = nq8Var.f24239l;
                                                        yy4.m12769w(obj);
                                                    }
                                                    return ck7Var.f4584i;
                                                } catch (ht6 unused) {
                                                    return ku4.f18599a;
                                                }
                                            }

                                            /* JADX WARN: Code duplicated, block: B:23:0x006f  */
                                            /* JADX WARN: Code duplicated, block: B:27:0x0082  */
                                            /* JADX WARN: Code duplicated, block: B:29:0x008e  */
                                            /* JADX WARN: Code duplicated, block: B:42:0x00cb A[LOOP:1: B:22:0x006d->B:42:0x00cb, LOOP_END] */
                                            /* JADX WARN: Code duplicated, block: B:48:0x007b A[SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
                                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ab -> B:13:0x0031). Please report as a decompilation issue!!! */
                                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                                */
                                            /* JADX INFO: renamed from: i */
                                            public static final java.lang.Object m8473i(p000.ep8 r17, p000.gt6 r18, p000.ev0 r19) {
                                                /*
                                                    Method dump skipped, instruction units count: 211
                                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: p000.pq8.m8473i(ep8, gt6, ev0):java.lang.Object");
                                            }
                                        }
