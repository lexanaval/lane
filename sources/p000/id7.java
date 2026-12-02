package p000;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id7 {

    /* JADX INFO: renamed from: h */
    public static final l54 f14395h = yb4.m12578h(new oa7(3));

    /* JADX INFO: renamed from: i */
    public static final Set f14396i = r00.m9108q0(new String[]{"android", "ios"});

    /* JADX INFO: renamed from: j */
    public static final xk7 f14397j = new xk7("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}");

    /* JADX INFO: renamed from: a */
    public final tx9 f14398a;

    /* JADX INFO: renamed from: b */
    public final k77 f14399b;

    /* JADX INFO: renamed from: c */
    public final k77 f14400c;

    /* JADX INFO: renamed from: d */
    public final tz6 f14401d;

    /* JADX INFO: renamed from: e */
    public final zh6 f14402e;

    /* JADX INFO: renamed from: f */
    public final xf5 f14403f;

    /* JADX INFO: renamed from: g */
    public ox5 f14404g;

    public id7(tx9 tx9Var, id0 id0Var) {
        k77 k77Var = new k77(id0Var, (byte) 3);
        k77 k77Var2 = new k77(id0Var, (byte) 4);
        tz6 tz6Var = new tz6(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 11);
        zh6 zh6Var = new zh6(2, id0Var, id0.class, "deviceIdForSession", "deviceIdForSession$Lane_shared(Lcom/skiy/lane/presence/PresenceAuthIdentity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 22);
        this.f14398a = tx9Var;
        this.f14399b = k77Var;
        this.f14400c = k77Var2;
        this.f14401d = tz6Var;
        this.f14402e = zh6Var;
        this.f14403f = new xf5();
    }

    /* JADX INFO: renamed from: b */
    public static nq7 m5033b() {
        return new nq7(new pk5(400, "Invalid push registration", null, "INVALID_PUSH_REGISTRATION", 4));
    }

    /* JADX INFO: renamed from: c */
    public static String m5034c(String str) {
        if (!f14397j.m12222d(str) || str.equals("00000000-0000-0000-0000-000000000000")) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5035a(t07 t07Var) {
        return z14.m12812k(this.f14399b.mo240b(), t07Var) && ((Number) this.f14400c.mo240b()).longValue() == t07Var.f33185b;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b8 A[Catch: all -> 0x01be, TryCatch #5 {all -> 0x01be, blocks: (B:99:0x0198, B:108:0x01b1, B:111:0x01b8, B:112:0x01bd), top: B:127:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:75:0x012f A[Catch: all -> 0x01c0, TRY_LEAVE, TryCatch #0 {all -> 0x01c0, blocks: (B:16:0x003b, B:73:0x0129, B:75:0x012f), top: B:127:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x013f A[Catch: all -> 0x01ce, TryCatch #4 {all -> 0x01ce, blocks: (B:77:0x0138, B:79:0x013f, B:81:0x0143, B:83:0x014d, B:85:0x0155, B:87:0x0159, B:89:0x015d, B:91:0x0161, B:38:0x0099, B:40:0x009f, B:41:0x00a7, B:43:0x00af, B:45:0x00b6, B:48:0x00c2, B:52:0x00cc, B:55:0x00d3, B:57:0x00d9, B:59:0x00e5, B:60:0x00e8, B:62:0x00ec, B:66:0x00f7, B:69:0x0100), top: B:132:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [id7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [t07] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v19, types: [t07] */
    /* JADX WARN: Type inference failed for: r1v2, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, t07] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: d */
    public final Object m5036d(t07 t07Var, nc7 nc7Var, nn1 nn1Var) throws Throwable {
        fd7 fd7Var;
        xf5 xf5Var;
        ?? r1;
        nc7 nc7Var2;
        String strM5034c;
        String str;
        Object obj;
        qq7 qq7VarM5033b;
        int length;
        ?? r4;
        nc7 nc7Var3;
        xf5 xf5Var2;
        mc7 mc7Var;
        ?? r8;
        xf5 xf5Var3;
        qq7 qq7Var;
        ?? r2 = t07Var;
        nc7 nc7Var4 = nc7Var;
        if (nn1Var instanceof fd7) {
            fd7Var = (fd7) nn1Var;
            int i = fd7Var.f9248s;
            if ((i & Integer.MIN_VALUE) != 0) {
                fd7Var.f9248s = i - Integer.MIN_VALUE;
            } else {
                fd7Var = new fd7(this, nn1Var);
            }
        } else {
            fd7Var = new fd7(this, nn1Var);
        }
        fd7 fd7Var2 = fd7Var;
        Object objM5037e = fd7Var2.f9246q;
        int i2 = fd7Var2.f9248s;
        byte b = 4;
        ?? r9 = 2;
        r9 = 2;
        nn1 nn1Var2 = null;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            yy4.m12769w(objM5037e);
                            if (nc7Var4.f23658c) {
                                fd7Var2.f9241l = r2;
                                fd7Var2.f9242m = nc7Var4;
                                xf5 xf5Var4 = this.f14403f;
                                fd7Var2.f9243n = xf5Var4;
                                fd7Var2.f9248s = 2;
                                if (xf5Var4.mo11012f(fd7Var2) != ap1Var) {
                                    xf5Var = xf5Var4;
                                    r1 = r2;
                                }
                            } else {
                                String str2 = nc7Var4.f23656a;
                                fd7Var2.f9241l = null;
                                fd7Var2.f9242m = null;
                                fd7Var2.f9248s = 1;
                                Object objM5038f = m5038f(r2, str2, fd7Var2);
                                if (objM5038f != ap1Var) {
                                    return objM5038f;
                                }
                            }
                            return ap1Var;
                        }
                        if (i2 == 1) {
                            yy4.m12769w(objM5037e);
                            return objM5037e;
                        }
                        if (i2 == 2) {
                            xf5 xf5Var5 = fd7Var2.f9243n;
                            nc7Var4 = fd7Var2.f9242m;
                            t07 t07Var2 = fd7Var2.f9241l;
                            yy4.m12769w(objM5037e);
                            xf5Var = xf5Var5;
                            r1 = t07Var2;
                        } else {
                            if (i2 == 3) {
                                String str3 = fd7Var2.f9245p;
                                str = fd7Var2.f9244o;
                                xf5 xf5Var6 = fd7Var2.f9243n;
                                nc7Var3 = fd7Var2.f9242m;
                                t07 t07Var3 = fd7Var2.f9241l;
                                try {
                                    yy4.m12769w(objM5037e);
                                    strM5034c = str3;
                                    xf5Var2 = xf5Var6;
                                    r4 = t07Var3;
                                    qq7Var = (qq7) objM5037e;
                                    if (qq7Var instanceof pq7) {
                                        mc7Var = (mc7) ((pq7) qq7Var).f27693a;
                                        xf5Var = xf5Var2;
                                        nc7Var2 = nc7Var3;
                                        r8 = r4;
                                        nc7Var2.getClass();
                                        if (mc7Var.f22004a != 2 && mc7Var.f22005b == 2 && mc7Var.f22006c.contains("fcm") && mc7Var.f22007d.contains("android") && mc7Var.f22008e && mc7Var.f22009f && mc7Var.f22010g) {
                                            this.f14404g = new ox5(r8, mc7Var);
                                            ld7 ld7Var = new ld7(str);
                                            fp3 fp3Var = fp3.f9749k;
                                            String str4 = strM5034c;
                                            try {
                                                jp3 jp3Var = new jp3(this, str4, ld7Var, nn1Var2, (byte) 1);
                                                obj = null;
                                                eg6 eg6Var = new eg6(str4, nc7Var2, (id7) this);
                                                fd7Var2.f9241l = null;
                                                fd7Var2.f9242m = null;
                                                fd7Var2.f9243n = xf5Var;
                                                fd7Var2.f9244o = null;
                                                fd7Var2.f9245p = null;
                                                fd7Var2.f9248s = 4;
                                                objM5037e = m5037e(r8, fp3Var, jp3Var, eg6Var, fd7Var2);
                                                if (objM5037e != ap1Var) {
                                                    xf5Var3 = xf5Var;
                                                }
                                                return ap1Var;
                                            } catch (Throwable th) {
                                                th = th;
                                                r9 = 0;
                                                r2 = xf5Var;
                                                r2.mo11013g(r9);
                                                throw th;
                                            }
                                        }
                                        obj = null;
                                        qq7VarM5033b = new nq7(new rk5("Unsupported push registration capabilities"));
                                    } else {
                                        obj = null;
                                        if (qq7Var instanceof nq7) {
                                            throw new sf1();
                                        }
                                        xf5Var = xf5Var2;
                                        qq7VarM5033b = qq7Var;
                                    }
                                    xf5Var.mo11013g(obj);
                                    return qq7VarM5033b;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r2 = xf5Var6;
                                    r9 = 0;
                                    r2.mo11013g(r9);
                                    throw th;
                                }
                            }
                            if (i2 != 4) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xf5Var3 = fd7Var2.f9243n;
                            yy4.m12769w(objM5037e);
                            obj = null;
                        }
                        qq7VarM5033b = (qq7) objM5037e;
                        xf5Var = xf5Var3;
                        xf5Var.mo11013g(obj);
                        return qq7VarM5033b;
                        if (m5035a(r1)) {
                            strM5034c = m5034c(nc7Var2.f23656a);
                            if (strM5034c == null) {
                                qq7VarM5033b = m5033b();
                            } else {
                                str = nc7Var2.f23657b;
                                if (f14396i.contains("android") && str != null && 1 <= (length = str.length()) && length < 4097 && !nl8.m7654p0(str)) {
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= str.length()) {
                                            ox5 ox5Var = this.f14404g;
                                            if (ox5Var != null) {
                                                if (!z14.m12812k(ox5Var.f26456i, r1)) {
                                                    ox5Var = null;
                                                }
                                                if (ox5Var != null && (mc7Var = (mc7) ox5Var.f26457j) != null) {
                                                    r8 = r1;
                                                    fd7Var2 = fd7Var2;
                                                    nc7Var2.getClass();
                                                    if (mc7Var.f22004a != 2) {
                                                    }
                                                    obj = null;
                                                    qq7VarM5033b = new nq7(new rk5("Unsupported push registration capabilities"));
                                                }
                                                return ap1Var;
                                            }
                                            fp3 fp3Var2 = fp3.f9749k;
                                            C0389kg c0389kg = new C0389kg(this, nn1Var2, (byte) 8);
                                            oa7 oa7Var = new oa7(b);
                                            fd7Var2.f9241l = r1;
                                            fd7Var2.f9242m = nc7Var2;
                                            fd7Var2.f9243n = xf5Var;
                                            fd7Var2.f9244o = str;
                                            fd7Var2.f9245p = strM5034c;
                                            fd7Var2.f9248s = 3;
                                            objM5037e = m5037e(r1, fp3Var2, c0389kg, oa7Var, fd7Var2);
                                            if (objM5037e != ap1Var) {
                                                r4 = r1;
                                                str = str;
                                                nc7Var3 = nc7Var2;
                                                xf5Var2 = xf5Var;
                                                qq7Var = (qq7) objM5037e;
                                                if (qq7Var instanceof pq7) {
                                                    mc7Var = (mc7) ((pq7) qq7Var).f27693a;
                                                    xf5Var = xf5Var2;
                                                    nc7Var2 = nc7Var3;
                                                    r8 = r4;
                                                    nc7Var2.getClass();
                                                    if (mc7Var.f22004a != 2) {
                                                    }
                                                    obj = null;
                                                    qq7VarM5033b = new nq7(new rk5("Unsupported push registration capabilities"));
                                                } else {
                                                    obj = null;
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    xf5Var = xf5Var2;
                                                    qq7VarM5033b = qq7Var;
                                                }
                                            }
                                            return ap1Var;
                                        }
                                        if (!Character.isISOControl(str.charAt(i3))) {
                                            i3++;
                                        }
                                    }
                                }
                                obj = null;
                                qq7VarM5033b = m5033b();
                            }
                            xf5Var.mo11013g(obj);
                            return qq7VarM5033b;
                        }
                        qq7VarM5033b = new nq7(sk5.f32500i);
                        obj = null;
                        xf5Var.mo11013g(obj);
                        return qq7VarM5033b;
                    } catch (Throwable th3) {
                        th = th3;
                        r9 = 0;
                        r2 = xf5Var;
                        r2.mo11013g(r9);
                        throw th;
                    }
                    nc7Var2 = nc7Var4;
                } catch (Throwable th4) {
                    th = th4;
                    r2.mo11013g(r9);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:127:0x0210  */
    /* JADX WARN: Code duplicated, block: B:129:0x0216  */
    /* JADX WARN: Code duplicated, block: B:131:0x021a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0222  */
    /* JADX WARN: Code duplicated, block: B:135:0x0227  */
    /* JADX WARN: Code duplicated, block: B:142:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[Catch: Exception -> 0x018b, m48 -> 0x019a, IOException -> 0x01af, m58 -> 0x01b7, qa1 -> 0x01d7, kd0 -> 0x01f8, CancellationException -> 0x022b, TryCatch #7 {CancellationException -> 0x022b, blocks: (B:15:0x0040, B:75:0x013c, B:77:0x0148, B:80:0x0160, B:78:0x0157, B:29:0x0061, B:71:0x011f, B:32:0x006c, B:61:0x00f4, B:66:0x0101, B:68:0x010b, B:73:0x0127, B:64:0x00fb, B:44:0x0094, B:52:0x00bd, B:54:0x00c5, B:55:0x00cc, B:57:0x00dc, B:59:0x00e3, B:50:0x00a7), top: B:140:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[Catch: Exception -> 0x018b, m48 -> 0x019a, IOException -> 0x01af, m58 -> 0x01b7, qa1 -> 0x01d7, kd0 -> 0x01f8, CancellationException -> 0x022b, TryCatch #7 {CancellationException -> 0x022b, blocks: (B:15:0x0040, B:75:0x013c, B:77:0x0148, B:80:0x0160, B:78:0x0157, B:29:0x0061, B:71:0x011f, B:32:0x006c, B:61:0x00f4, B:66:0x0101, B:68:0x010b, B:73:0x0127, B:64:0x00fb, B:44:0x0094, B:52:0x00bd, B:54:0x00c5, B:55:0x00cc, B:57:0x00dc, B:59:0x00e3, B:50:0x00a7), top: B:140:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00dc A[Catch: Exception -> 0x018b, m48 -> 0x019a, IOException -> 0x01af, m58 -> 0x01b7, qa1 -> 0x01d7, kd0 -> 0x01f8, CancellationException -> 0x022b, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x022b, blocks: (B:15:0x0040, B:75:0x013c, B:77:0x0148, B:80:0x0160, B:78:0x0157, B:29:0x0061, B:71:0x011f, B:32:0x006c, B:61:0x00f4, B:66:0x0101, B:68:0x010b, B:73:0x0127, B:64:0x00fb, B:44:0x0094, B:52:0x00bd, B:54:0x00c5, B:55:0x00cc, B:57:0x00dc, B:59:0x00e3, B:50:0x00a7), top: B:140:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f2, code lost:
    
        if (r12 != r4) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013a, code lost:
    
        if (r12 != r4) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m5037e(p000.t07 r8, p000.fp3 r9, p000.n83 r10, p000.y73 r11, p000.nn1 r12) {
        /*
            Method dump skipped, instruction units count: 576
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.id7.m5037e(t07, fp3, n83, y73, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: f */
    public final Object m5038f(t07 t07Var, String str, nn1 nn1Var) throws Throwable {
        hd7 hd7Var;
        t07 t07Var2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        qq7 qq7VarM5033b;
        if (nn1Var instanceof hd7) {
            hd7Var = (hd7) nn1Var;
            int i = hd7Var.f12586q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hd7Var.f12586q = i - Integer.MIN_VALUE;
            } else {
                hd7Var = new hd7(this, nn1Var);
            }
        } else {
            hd7Var = new hd7(this, nn1Var);
        }
        hd7 hd7Var2 = hd7Var;
        Object objM5037e = hd7Var2.f12584o;
        int i2 = hd7Var2.f12586q;
        nn1 nn1Var2 = null;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM5037e);
                hd7Var2.f12581l = t07Var;
                hd7Var2.f12582m = str;
                xf5 xf5Var3 = this.f14403f;
                hd7Var2.f12583n = xf5Var3;
                hd7Var2.f12586q = 1;
                if (xf5Var3.mo11012f(hd7Var2) != obj) {
                    t07Var2 = t07Var;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = hd7Var2.f12583n;
                try {
                    yy4.m12769w(objM5037e);
                    xf5Var = xf5Var2;
                    qq7VarM5033b = (qq7) objM5037e;
                    xf5Var.mo11013g(null);
                    return qq7VarM5033b;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = hd7Var2.f12583n;
            str = hd7Var2.f12582m;
            t07 t07Var3 = hd7Var2.f12581l;
            yy4.m12769w(objM5037e);
            t07Var2 = t07Var3;
            if (m5035a(t07Var2)) {
                String strM5034c = m5034c(str);
                if (strM5034c != null) {
                    fp3 fp3Var = fp3.f9751m;
                    n83 c0961zw = new C0961zw((Object) this, strM5034c, nn1Var2, (byte) 6);
                    y73 oa7Var = new oa7(this, (byte) 5);
                    hd7Var2.f12581l = null;
                    hd7Var2.f12582m = null;
                    hd7Var2.f12583n = xf5Var;
                    hd7Var2.f12586q = 2;
                    objM5037e = m5037e(t07Var2, fp3Var, c0961zw, oa7Var, hd7Var2);
                    if (objM5037e != obj) {
                        xf5Var2 = xf5Var;
                        xf5Var = xf5Var2;
                        qq7VarM5033b = (qq7) objM5037e;
                    }
                    return obj;
                }
                qq7VarM5033b = m5033b();
            } else {
                qq7VarM5033b = new nq7(sk5.f32500i);
            }
            xf5Var.mo11013g(null);
            return qq7VarM5033b;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }
}
