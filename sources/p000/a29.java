package p000;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a29 implements t29 {

    /* JADX INFO: renamed from: a */
    public final tx9 f86a;

    /* JADX INFO: renamed from: b */
    public final id0 f87b;

    /* JADX INFO: renamed from: c */
    public final ig9 f88c;

    /* JADX INFO: renamed from: d */
    public final w73 f89d;

    /* JADX INFO: renamed from: e */
    public final xf5 f90e;

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f91f;

    /* JADX INFO: renamed from: g */
    public t19 f92g;

    public a29(tx9 tx9Var, id0 id0Var, ig9 ig9Var) {
        sk8 sk8Var = new sk8((byte) 25);
        this.f86a = tx9Var;
        this.f87b = id0Var;
        this.f88c = ig9Var;
        this.f89d = sk8Var;
        this.f90e = new xf5();
        this.f91f = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m75a() {
        t19 t19VarM77c = m77c();
        if (z14.m12812k(this.f92g, t19VarM77c)) {
            return;
        }
        this.f91f.clear();
        this.f92g = t19VarM77c;
    }

    /* JADX INFO: renamed from: b */
    public final Object m76b(String str, int i, String str2, zo8 zo8Var) {
        xk7 xk7Var = b29.f1992a;
        if (nl8.m7654p0(str) || i <= 0 || (((long) i) - 1) * 20 > 2147483647L) {
            return b29.m839a();
        }
        String str3 = (str2 == null || nl8.m7654p0(str2)) ? null : str2;
        return m79e(new u19(i, str, str3, false), new ot0(this, str, i, str3, (nn1) null), zo8Var);
    }

    /* JADX INFO: renamed from: c */
    public final t19 m77c() {
        id0 id0Var = this.f87b;
        String strM5004m = id0Var.m5004m();
        if (strM5004m != null) {
            return new t19(id0Var.m5005n(), strM5004m);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #0 {all -> 0x009c, blocks: (B:29:0x0080, B:31:0x0089, B:34:0x0092), top: B:44:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[Catch: all -> 0x009c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x009c, blocks: (B:29:0x0080, B:31:0x0089, B:34:0x0092), top: B:44:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m78d(m83 m83Var, m83 m83Var2, pn1 pn1Var) {
        v19 v19Var;
        t19 t19Var;
        Object obj;
        t19 t19Var2;
        xf5 xf5Var;
        if (pn1Var instanceof v19) {
            v19Var = (v19) pn1Var;
            int i = v19Var.f36432q;
            if ((i & Integer.MIN_VALUE) != 0) {
                v19Var.f36432q = i - Integer.MIN_VALUE;
            } else {
                v19Var = new v19(this, pn1Var);
            }
        } else {
            v19Var = new v19(this, pn1Var);
        }
        Object obj2 = v19Var.f36430o;
        int i2 = v19Var.f36432q;
        sk5 sk5Var = sk5.f32500i;
        Object obj3 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj2);
            qo1 qo1Var = v19Var.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            t19 t19VarM77c = m77c();
            if (t19VarM77c == null) {
                return new nq7(sk5Var);
            }
            v19Var.f36427l = t19VarM77c;
            v19Var.f36432q = 1;
            Object objM80f = m80f(t19VarM77c, m83Var, m83Var2, v19Var);
            if (objM80f != obj3) {
                obj2 = objM80f;
                t19Var = t19VarM77c;
            }
            return obj3;
        }
        if (i2 == 1) {
            t19Var = v19Var.f36427l;
            yy4.m12769w(obj2);
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = v19Var.f36429n;
            obj = v19Var.f36428m;
            t19Var2 = v19Var.f36427l;
            yy4.m12769w(obj2);
        }
        try {
            m75a();
            if (!m81g(t19Var2)) {
                nq7 nq7Var = new nq7(sk5Var);
                xf5Var.mo11013g(null);
                return nq7Var;
            }
            this.f91f.clear();
            xf5Var.mo11013g(null);
            t19Var = t19Var2;
            if (m81g(t19Var)) {
                return obj;
            }
            return new nq7(sk5Var);
        } catch (Throwable th) {
            xf5Var.mo11013g(null);
            throw th;
        }
        obj = (qq7) obj2;
        if (obj instanceof pq7) {
            v19Var.f36427l = t19Var;
            v19Var.f36428m = (pq7) obj;
            xf5 xf5Var2 = this.f90e;
            v19Var.f36429n = xf5Var2;
            v19Var.f36432q = 2;
            if (xf5Var2.mo11012f(v19Var) != obj3) {
                t19Var2 = t19Var;
                xf5Var = xf5Var2;
                m75a();
                if (!m81g(t19Var2)) {
                    nq7 nq7Var2 = new nq7(sk5Var);
                    xf5Var.mo11013g(null);
                    return nq7Var2;
                }
                this.f91f.clear();
                xf5Var.mo11013g(null);
                t19Var = t19Var2;
            }
            return obj3;
        }
        if (m81g(t19Var)) {
            return obj;
        }
        return new nq7(sk5Var);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f5 A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0124 A[Catch: all -> 0x015d, LOOP:0: B:53:0x011c->B:55:0x0124, LOOP_END, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0135 A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0139 A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0142 A[Catch: all -> 0x015d, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0157 A[Catch: all -> 0x015d, TRY_ENTER, TryCatch #1 {all -> 0x015d, blocks: (B:46:0x00ea, B:48:0x00f5, B:50:0x00fc, B:52:0x0100, B:53:0x011c, B:55:0x0124, B:56:0x0135, B:58:0x0139, B:60:0x0142, B:63:0x0148, B:65:0x014e, B:69:0x0157, B:70:0x015c, B:26:0x0087, B:32:0x009c, B:34:0x00a4, B:40:0x00c1, B:42:0x00d0), top: B:76:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [m83] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r16v0, types: [a29] */
    /* JADX WARN: Type inference failed for: r18v0, types: [m83] */
    /* JADX WARN: Type inference failed for: r3v1, types: [vf5] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX INFO: renamed from: e */
    public final Object m79e(u19 u19Var, m83 m83Var, pn1 pn1Var) throws Throwable {
        w19 w19Var;
        Object obj;
        ?? r3;
        t19 t19Var;
        u19 u19Var2;
        xf5 xf5Var;
        ?? r11;
        u19 u19Var3;
        qq7 pq7Var;
        Object obj2;
        xf5 xf5Var2;
        xf5 xf5Var3;
        xf5 xf5Var4;
        qq7 qq7Var;
        InterfaceC0518ny interfaceC0518ny;
        pk5 pk5Var;
        if (pn1Var instanceof w19) {
            w19Var = (w19) pn1Var;
            int i = w19Var.f37977r;
            if ((i & Integer.MIN_VALUE) != 0) {
                w19Var.f37977r = i - Integer.MIN_VALUE;
            } else {
                w19Var = new w19(this, pn1Var);
            }
        } else {
            w19Var = new w19(this, pn1Var);
        }
        Object objM80f = w19Var.f37975p;
        int i2 = w19Var.f37977r;
        w73 w73Var = this.f89d;
        sk5 sk5Var = sk5.f32500i;
        int i3 = 2;
        LinkedHashMap linkedHashMap = this.f91f;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        xf5 xf5Var5 = w19Var.f37974o;
                        t19Var = w19Var.f37973n;
                        m83 m83Var2 = (m83) w19Var.f37972m;
                        u19Var2 = w19Var.f37971l;
                        yy4.m12769w(objM80f);
                        xf5Var = xf5Var5;
                        r11 = m83Var2;
                    } else {
                        if (i2 != 2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xf5 xf5Var6 = w19Var.f37974o;
                        t19Var = w19Var.f37973n;
                        u19Var3 = w19Var.f37971l;
                        yy4.m12769w(objM80f);
                        xf5Var4 = xf5Var6;
                    }
                    qq7Var = (qq7) objM80f;
                    m75a();
                    if (m81g(t19Var)) {
                        if (qq7Var instanceof pq7) {
                            linkedHashMap.remove(u19Var3);
                            linkedHashMap.put(u19Var3, new s19((kx5) ((pq7) qq7Var).f27693a, ((Number) w73Var.mo240b()).longValue()));
                            while (linkedHashMap.size() > 32) {
                                Set setKeySet = linkedHashMap.keySet();
                                setKeySet.getClass();
                                linkedHashMap.remove(xb1.m12057h0(setKeySet));
                            }
                        } else {
                            if (qq7Var instanceof nq7) {
                                throw new sf1();
                            }
                            interfaceC0518ny = ((nq7) qq7Var).f24238a;
                            if (interfaceC0518ny instanceof pk5) {
                                pk5Var = (pk5) interfaceC0518ny;
                            } else {
                                pk5Var = null;
                            }
                            if (pk5Var != null && pk5Var.f27406i == 401) {
                                linkedHashMap.clear();
                            }
                        }
                        pq7Var = qq7Var;
                        xf5Var3 = xf5Var4;
                    } else {
                        pq7Var = new nq7(sk5Var);
                        xf5Var3 = xf5Var4;
                    }
                    obj2 = null;
                    xf5Var2 = xf5Var3;
                    xf5Var2.mo11013g(obj2);
                    return pq7Var;
                }
                yy4.m12769w(objM80f);
                qo1 qo1Var = w19Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                t19 t19VarM77c = m77c();
                if (t19VarM77c == null) {
                    return new nq7(sk5Var);
                }
                w19Var.f37971l = u19Var;
                w19Var.f37972m = (zo8) m83Var;
                w19Var.f37973n = t19VarM77c;
                xf5 xf5Var7 = this.f90e;
                w19Var.f37974o = xf5Var7;
                w19Var.f37977r = 1;
                if (xf5Var7.mo11012f(w19Var) == ap1Var) {
                    return ap1Var;
                }
                t19Var = t19VarM77c;
                u19Var2 = u19Var;
                xf5Var = xf5Var7;
                r11 = m83Var;
                m75a();
                if (m81g(t19Var)) {
                    s19 s19Var = (s19) linkedHashMap.get(u19Var2);
                    if (s19Var != null) {
                        long jLongValue = ((Number) w73Var.mo240b()).longValue() - s19Var.f31440b;
                        if (0 > jLongValue || jLongValue >= 20) {
                            s19Var = null;
                        }
                        if (s19Var != null) {
                            linkedHashMap.remove(u19Var2);
                            linkedHashMap.put(u19Var2, s19Var);
                            pq7Var = new pq7(s19Var.f31439a);
                            xf5Var3 = xf5Var;
                        }
                        obj2 = null;
                        xf5Var2 = xf5Var3;
                    }
                    C0768uo c0768uo = new C0768uo(i3, (nn1) null, (byte) 12);
                    w19Var.f37971l = u19Var2;
                    w19Var.f37972m = null;
                    w19Var.f37973n = t19Var;
                    w19Var.f37974o = xf5Var;
                    w19Var.f37977r = 2;
                    objM80f = m80f(t19Var, r11, c0768uo, w19Var);
                    if (objM80f == ap1Var) {
                        return ap1Var;
                    }
                    u19Var3 = u19Var2;
                    xf5Var4 = xf5Var;
                    qq7Var = (qq7) objM80f;
                    m75a();
                    if (m81g(t19Var)) {
                        pq7Var = new nq7(sk5Var);
                        xf5Var3 = xf5Var4;
                    } else {
                        if (qq7Var instanceof pq7) {
                            linkedHashMap.remove(u19Var3);
                            linkedHashMap.put(u19Var3, new s19((kx5) ((pq7) qq7Var).f27693a, ((Number) w73Var.mo240b()).longValue()));
                            while (linkedHashMap.size() > 32) {
                                Set setKeySet2 = linkedHashMap.keySet();
                                setKeySet2.getClass();
                                linkedHashMap.remove(xb1.m12057h0(setKeySet2));
                            }
                        } else {
                            if (qq7Var instanceof nq7) {
                                throw new sf1();
                            }
                            interfaceC0518ny = ((nq7) qq7Var).f24238a;
                            if (interfaceC0518ny instanceof pk5) {
                                pk5Var = (pk5) interfaceC0518ny;
                            } else {
                                pk5Var = null;
                            }
                            if (pk5Var != null) {
                                linkedHashMap.clear();
                            }
                        }
                        pq7Var = qq7Var;
                        xf5Var3 = xf5Var4;
                    }
                    obj2 = null;
                    xf5Var2 = xf5Var3;
                } else {
                    pq7Var = new nq7(sk5Var);
                    obj2 = null;
                    xf5Var2 = xf5Var;
                }
                xf5Var2.mo11013g(obj2);
                return pq7Var;
            } catch (Throwable th) {
                th = th;
                obj = null;
                r3 = xf5Var;
                r3.mo11013g(obj);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
            r3 = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: Exception -> 0x00ca, m48 -> 0x00cf, IOException -> 0x00d4, m58 -> 0x00d6, qa1 -> 0x00db, kd0 -> 0x00e0, CancellationException -> 0x018a, TryCatch #12 {CancellationException -> 0x018a, blocks: (B:20:0x0050, B:57:0x00f4, B:58:0x00f9, B:23:0x0059, B:39:0x00ad, B:41:0x00b5, B:42:0x00bf, B:26:0x0064, B:34:0x008f, B:36:0x009c, B:55:0x00e6, B:29:0x006b, B:31:0x0071, B:32:0x0078), top: B:94:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0170  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176  */
    /* JADX WARN: Code duplicated, block: B:85:0x017a  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0186  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f2, code lost:
    
        if (r15 != r9) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0136, code lost:
    
        if (r15 != r9) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014f, code lost:
    
        if (r15 == r9) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m80f(p000.t19 r12, p000.m83 r13, p000.m83 r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.a29.m80f(t19, m83, m83, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: g */
    public final boolean m81g(t19 t19Var) {
        return z14.m12812k(m77c(), t19Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m82h(pn1 pn1Var, String str, byte[] bArr) {
        z19 z19Var;
        t19 t19Var;
        if (pn1Var instanceof z19) {
            z19Var = (z19) pn1Var;
            int i = z19Var.f42721o;
            if ((i & Integer.MIN_VALUE) != 0) {
                z19Var.f42721o = i - Integer.MIN_VALUE;
            } else {
                z19Var = new z19(this, pn1Var);
            }
        } else {
            z19Var = new z19(this, pn1Var);
        }
        qo1 qo1Var = z19Var.f27540j;
        Object obj = z19Var.f42719m;
        int i2 = z19Var.f42721o;
        sk5 sk5Var = sk5.f32500i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            t19 t19VarM77c = m77c();
            if (t19VarM77c == null) {
                return new nq7(sk5Var);
            }
            z19Var.f42718l = t19VarM77c;
            z19Var.f42721o = 1;
            Object objM5075C = this.f88c.m5075C(z19Var, str, bArr);
            ap1 ap1Var = ap1.f1423i;
            if (objM5075C == ap1Var) {
                return ap1Var;
            }
            obj = objM5075C;
            t19Var = t19VarM77c;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t19Var = z19Var.f42718l;
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!m81g(t19Var)) {
            return new nq7(sk5Var);
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (qq7Var instanceof pq7) {
            return new pq7(((mr3) ((pq7) qq7Var).f27693a).f22666a);
        }
        fr2.m3615n();
        return null;
    }
}
