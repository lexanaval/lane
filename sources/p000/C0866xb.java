package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: xb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0866xb {

    /* JADX INFO: renamed from: a */
    public final tx9 f40034a;

    /* JADX INFO: renamed from: b */
    public final id0 f40035b;

    /* JADX INFO: renamed from: c */
    public final ig9 f40036c;

    /* JADX INFO: renamed from: d */
    public final tw3 f40037d;

    /* JADX INFO: renamed from: e */
    public final f84 f40038e;

    /* JADX INFO: renamed from: f */
    public final i84 f40039f;

    /* JADX INFO: renamed from: i */
    public String f40042i;

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f40040g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public final xf5 f40041h = new xf5();

    /* JADX INFO: renamed from: j */
    public long f40043j = -1;

    public C0866xb(tx9 tx9Var, id0 id0Var, ig9 ig9Var, tw3 tw3Var, f84 f84Var, i84 i84Var) {
        this.f40034a = tx9Var;
        this.f40035b = id0Var;
        this.f40036c = ig9Var;
        this.f40037d = tw3Var;
        this.f40038e = f84Var;
        this.f40039f = i84Var;
    }

    /* JADX INFO: renamed from: c */
    public static Object m12011c(C0866xb c0866xb, String str, int i, int i2, boolean z, nn1 nn1Var, int i3) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = 50;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            z = false;
        }
        return c0866xb.m12015e(str, i4, i5, z, true, nn1Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12012a() {
        id0 id0Var = this.f40035b;
        String strM5004m = id0Var.m5004m();
        long jM5005n = id0Var.m5005n();
        if (!z14.m12812k(this.f40042i, strM5004m) || this.f40043j != jM5005n) {
            this.f40040g.clear();
            this.f40042i = strM5004m;
            this.f40043j = jM5005n;
        }
        return (strM5004m == null || id0Var.f14301A) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m12013b(za4 za4Var, nn1 nn1Var) {
        C0569pb c0569pb;
        if (nn1Var instanceof C0569pb) {
            c0569pb = (C0569pb) nn1Var;
            int i = c0569pb.f27054o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0569pb.f27054o = i - Integer.MIN_VALUE;
            } else {
                c0569pb = new C0569pb(this, nn1Var);
            }
        } else {
            c0569pb = new C0569pb(this, nn1Var);
        }
        Object objM7612c = c0569pb.f27052m;
        int i2 = c0569pb.f27054o;
        boolean z = false;
        if (i2 == 0) {
            yy4.m12769w(objM7612c);
            c0569pb.f27051l = za4Var;
            c0569pb.f27054o = 1;
            objM7612c = this.f40036c.f14560j.m7612c(false, c0569pb);
            ap1 ap1Var = ap1.f1423i;
            if (objM7612c == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            za4Var = c0569pb.f27051l;
            yy4.m12769w(objM7612c);
        }
        qq7 qq7Var = (qq7) objM7612c;
        if (!(qq7Var instanceof pq7)) {
            if (qq7Var instanceof nq7) {
                return qq7Var;
            }
            fr2.m3615n();
            return null;
        }
        zl4 zl4Var = (zl4) ((pq7) qq7Var).f27693a;
        zl4Var.getClass();
        za4Var.getClass();
        List list = zl4Var.f43537a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (vv6.m11136v((ul4) it.next(), za4Var)) {
                    z = true;
                    break;
                }
            }
        }
        return new pq7(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: d */
    public final Object m12014d(String str, zo8 zo8Var) {
        id0 id0Var = this.f40035b;
        String strM5004m = id0Var.m5004m();
        return strM5004m == null ? new nq7(sk5.f32500i) : zl5.m13008H(new C0458mb(this, strM5004m, id0Var.m5005n(), (byte) 0), new C0606qb(this, str, null), zo8Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0242 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0299 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e1 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f6 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:74:0x01cc, B:76:0x01d4, B:78:0x01e1, B:80:0x01ea, B:83:0x01f0, B:87:0x01fe, B:89:0x020b, B:85:0x01f6, B:98:0x023e, B:100:0x0242, B:102:0x024f, B:104:0x0253, B:106:0x0257, B:108:0x025f, B:110:0x0267, B:112:0x028c, B:113:0x0299, B:114:0x029e, B:36:0x00d9, B:38:0x00df, B:39:0x00e6, B:45:0x00f4, B:47:0x00f9, B:48:0x0100, B:51:0x0112, B:56:0x0131, B:60:0x013d, B:62:0x0151, B:65:0x016c, B:67:0x0175, B:69:0x017d, B:71:0x0189, B:116:0x02a2), top: B:125:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:97:0x023a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [vf5] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX INFO: renamed from: e */
    public final Object m12015e(String str, int i, int i2, boolean z, boolean z2, nn1 nn1Var) throws Throwable {
        C0644rb c0644rb;
        Object obj;
        ?? r2;
        String str2;
        boolean z3;
        boolean z4;
        int i3;
        xf5 xf5Var;
        int i4;
        int i5;
        qq7 nq7Var;
        qk5 qk5Var;
        String str3;
        sk5 sk5Var;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        C0866xb c0866xb;
        String str4;
        int i6;
        int i7;
        boolean z5;
        long j;
        long j2;
        Object obj2;
        C0532ob c0532ob;
        Object objM12017g;
        xf5 xf5Var2;
        qq7 qq7Var;
        xf5 xf5Var3;
        qq7 qq7Var2;
        int i8;
        C0906ye c0906ye;
        xf5 xf5Var4;
        InterfaceC0518ny interfaceC0518ny;
        pk5 pk5Var;
        xf5 xf5Var5;
        xf5 xf5Var6;
        if (nn1Var instanceof C0644rb) {
            c0644rb = (C0644rb) nn1Var;
            int i9 = c0644rb.f30246x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0644rb.f30246x = i9 - Integer.MIN_VALUE;
            } else {
                c0644rb = new C0644rb(this, nn1Var);
            }
        } else {
            c0644rb = new C0644rb(this, nn1Var);
        }
        C0644rb c0644rb2 = c0644rb;
        Object objM12017g2 = c0644rb2.f30244v;
        ?? r3 = c0644rb2.f30246x;
        qk5 qk5Var2 = qk5.f28926i;
        sk5 sk5Var2 = sk5.f32500i;
        LinkedHashMap linkedHashMap3 = this.f40040g;
        ap1 ap1Var = ap1.f1423i;
        try {
            try {
                if (r3 == 0) {
                    yy4.m12769w(objM12017g2);
                    str2 = str;
                    c0644rb2.f30234l = str2;
                    xf5 xf5Var7 = this.f40041h;
                    c0644rb2.f30235m = xf5Var7;
                    c0644rb2.f30238p = i;
                    c0644rb2.f30239q = i2;
                    z3 = z;
                    c0644rb2.f30240r = z3;
                    z4 = z2;
                    c0644rb2.f30241s = z4;
                    c0644rb2.f30246x = 1;
                    if (xf5Var7.mo11012f(c0644rb2) != ap1Var) {
                        i3 = i2;
                        xf5Var = xf5Var7;
                        i4 = i;
                    }
                    return ap1Var;
                }
                if (r3 != 1) {
                    if (r3 == 2) {
                        xf5 xf5Var8 = c0644rb2.f30235m;
                        yy4.m12769w(objM12017g2);
                        objM12017g = objM12017g2;
                        xf5Var2 = xf5Var8;
                        qq7Var = (qq7) objM12017g;
                        xf5Var6 = xf5Var2;
                        nq7Var = qq7Var;
                        xf5Var5 = xf5Var6;
                        xf5Var5.mo11013g(null);
                        return nq7Var;
                    }
                    if (r3 == 3) {
                        j2 = c0644rb2.f30243u;
                        long j3 = c0644rb2.f30242t;
                        z5 = c0644rb2.f30241s;
                        boolean z6 = c0644rb2.f30240r;
                        int i10 = c0644rb2.f30239q;
                        int i11 = c0644rb2.f30238p;
                        C0532ob c0532ob2 = c0644rb2.f30237o;
                        String str5 = c0644rb2.f30236n;
                        xf5 xf5Var9 = c0644rb2.f30235m;
                        String str6 = c0644rb2.f30234l;
                        try {
                            yy4.m12769w(objM12017g2);
                            qk5Var = qk5Var2;
                            sk5Var = sk5Var2;
                            str4 = str6;
                            i6 = i11;
                            str3 = str5;
                            obj2 = objM12017g2;
                            linkedHashMap2 = linkedHashMap3;
                            i7 = i10;
                            j = j3;
                            z3 = z6;
                            c0866xb = this;
                            c0532ob = c0532ob2;
                            xf5Var3 = xf5Var9;
                            qq7Var2 = (qq7) obj2;
                            String str7 = str4;
                            if (!(qq7Var2 instanceof nq7)) {
                                i8 = i6;
                                int i12 = i7;
                                if (qq7Var2 instanceof pq7) {
                                    throw new sf1();
                                }
                                c0906ye = ((za4) ((pq7) qq7Var2).f27693a).f43083l;
                                if (c0906ye.f41728c == i8 || c0906ye.f41729d != i12 || c0906ye.f41730e < 0 || c0906ye.f41727b < 0 || c0906ye.f41726a.size() > i12) {
                                    nq7Var = new nq7(new rk5("Unexpected album track page"));
                                    xf5Var5 = xf5Var3;
                                } else {
                                    linkedHashMap2.put(c0532ob, new C0495nb((za4) ((pq7) qq7Var2).f27693a, c04.f3512a.mo6876m().f13i));
                                    c0866xb.m12016f(str7, (za4) ((pq7) qq7Var2).f27693a);
                                }
                                xf5Var5.mo11013g(null);
                                return nq7Var;
                            }
                            if (z14.m12812k(((nq7) qq7Var2).f24238a, sk5Var)) {
                                linkedHashMap2.clear();
                                c0866xb.m12012a();
                            } else {
                                interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                                if (interfaceC0518ny instanceof pk5) {
                                    pk5Var = (pk5) interfaceC0518ny;
                                } else {
                                    pk5Var = null;
                                }
                                if (pk5Var != null && pk5Var.f27406i == 401) {
                                    linkedHashMap2.clear();
                                    c0866xb.m12012a();
                                }
                            }
                            if (!z5 && z14.m12812k(((nq7) qq7Var2).f24238a, qk5Var)) {
                                c0644rb2.f30234l = null;
                                c0644rb2.f30235m = xf5Var3;
                                c0644rb2.f30236n = null;
                                c0644rb2.f30237o = null;
                                c0644rb2.f30238p = i6;
                                c0644rb2.f30239q = i7;
                                c0644rb2.f30240r = z3;
                                c0644rb2.f30241s = z5;
                                c0644rb2.f30242t = j;
                                c0644rb2.f30243u = j2;
                                c0644rb2.f30246x = 4;
                                objM12017g2 = c0866xb.m12017g(str7, i6, i7, str3, j, c0644rb2);
                                if (objM12017g2 != ap1Var) {
                                    xf5Var4 = xf5Var3;
                                }
                                return ap1Var;
                            }
                            xf5Var5.mo11013g(null);
                            return nq7Var;
                            nq7Var = qq7Var2;
                            xf5Var5 = xf5Var3;
                            xf5Var5.mo11013g(null);
                            return nq7Var;
                        } catch (Throwable th) {
                            th = th;
                            r3 = xf5Var9;
                            obj = null;
                            r2 = r3;
                            r2.mo11013g(obj);
                            throw th;
                        }
                    }
                    if (r3 != 4) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xf5 xf5Var10 = c0644rb2.f30235m;
                    try {
                        yy4.m12769w(objM12017g2);
                        xf5Var4 = xf5Var10;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = null;
                        r2 = xf5Var10;
                        r2.mo11013g(obj);
                        throw th;
                    }
                    qq7Var = (qq7) objM12017g2;
                    xf5Var6 = xf5Var4;
                    nq7Var = qq7Var;
                    xf5Var5 = xf5Var6;
                    xf5Var5.mo11013g(null);
                    return nq7Var;
                }
                boolean z7 = c0644rb2.f30241s;
                boolean z8 = c0644rb2.f30240r;
                int i13 = c0644rb2.f30239q;
                int i14 = c0644rb2.f30238p;
                xf5 xf5Var11 = c0644rb2.f30235m;
                String str8 = c0644rb2.f30234l;
                yy4.m12769w(objM12017g2);
                z4 = z7;
                str2 = str8;
                z3 = z8;
                i4 = i14;
                xf5Var = xf5Var11;
                i3 = i13;
                if (!m12012a()) {
                    nq7Var = new nq7(sk5Var2);
                    xf5Var5 = xf5Var;
                } else if (nl8.m7654p0(str2) || i4 < 1 || 1 > i5 || i5 >= 101) {
                    nq7Var = new nq7(new pk5(400, "Invalid album pagination", null, null, 12));
                    xf5Var5 = xf5Var;
                } else {
                    qk5Var = qk5Var2;
                    str3 = this.f40042i;
                    if (str3 == null) {
                        nq7Var = new nq7(sk5Var2);
                        xf5Var5 = xf5Var;
                    } else {
                        long j4 = this.f40043j;
                        if (!((Boolean) this.f40038e.mo240b()).booleanValue()) {
                            if (z3 && i4 == 1) {
                                xb1.m12075z0(linkedHashMap3.keySet(), new C0712t5(str2, (byte) 4));
                            }
                            C0532ob c0532ob3 = new C0532ob(i4, str2, i5);
                            String str9 = str2;
                            int i15 = i4;
                            long j5 = c04.f3512a.mo6876m().f13i;
                            C0495nb c0495nb = (C0495nb) linkedHashMap3.get(c0532ob3);
                            if (z3 || c0495nb == null) {
                                sk5Var = sk5Var2;
                                linkedHashMap = linkedHashMap3;
                            } else {
                                sk5Var = sk5Var2;
                                linkedHashMap = linkedHashMap3;
                                long j6 = c0495nb.f23491b;
                                if (j5 >= j6 && j5 - j6 < 120) {
                                    nq7Var = new pq7(c0495nb.f23490a);
                                    xf5Var5 = xf5Var;
                                }
                            }
                            C0681sb c0681sb = new C0681sb(this, str9, i15, i5, null);
                            linkedHashMap2 = linkedHashMap;
                            c0866xb = this;
                            str4 = str9;
                            i6 = i15;
                            i7 = i5;
                            c0644rb2.f30234l = str4;
                            c0644rb2.f30235m = xf5Var;
                            c0644rb2.f30236n = str3;
                            c0644rb2.f30237o = c0532ob3;
                            c0644rb2.f30238p = i6;
                            c0644rb2.f30239q = i7;
                            c0644rb2.f30240r = z3;
                            c0644rb2.f30241s = z4;
                            c0644rb2.f30242t = j4;
                            c0644rb2.f30243u = j5;
                            c0644rb2.f30246x = 3;
                            Object objM12020j = c0866xb.m12020j(c0681sb, c0644rb2);
                            if (objM12020j != ap1Var) {
                                z5 = z4;
                                j = j4;
                                j2 = j5;
                                obj2 = objM12020j;
                                c0532ob = c0532ob3;
                                xf5Var3 = xf5Var;
                                qq7Var2 = (qq7) obj2;
                                String str10 = str4;
                                if (!(qq7Var2 instanceof nq7)) {
                                    if (z14.m12812k(((nq7) qq7Var2).f24238a, sk5Var)) {
                                        interfaceC0518ny = ((nq7) qq7Var2).f24238a;
                                        if (interfaceC0518ny instanceof pk5) {
                                            pk5Var = (pk5) interfaceC0518ny;
                                        } else {
                                            pk5Var = null;
                                        }
                                        if (pk5Var != null) {
                                            linkedHashMap2.clear();
                                            c0866xb.m12012a();
                                        }
                                    } else {
                                        linkedHashMap2.clear();
                                        c0866xb.m12012a();
                                    }
                                    if (!z5) {
                                    }
                                } else {
                                    i8 = i6;
                                    int i16 = i7;
                                    if (qq7Var2 instanceof pq7) {
                                        throw new sf1();
                                    }
                                    c0906ye = ((za4) ((pq7) qq7Var2).f27693a).f43083l;
                                    if (c0906ye.f41728c == i8) {
                                    }
                                    nq7Var = new nq7(new rk5("Unexpected album track page"));
                                    xf5Var5 = xf5Var3;
                                }
                                nq7Var = qq7Var2;
                                xf5Var5 = xf5Var3;
                            }
                            return ap1Var;
                        }
                        if (z4) {
                            c0644rb2.f30234l = null;
                            c0644rb2.f30235m = xf5Var;
                            c0644rb2.f30236n = null;
                            c0644rb2.f30238p = i4;
                            c0644rb2.f30239q = i5;
                            c0644rb2.f30240r = z3;
                            c0644rb2.f30241s = z4;
                            c0644rb2.f30242t = j4;
                            c0644rb2.f30246x = 2;
                            objM12017g = m12017g(str2, i4, i5, str3, j4, c0644rb2);
                            if (objM12017g != ap1Var) {
                                xf5Var2 = xf5Var;
                                qq7Var = (qq7) objM12017g;
                                xf5Var6 = xf5Var2;
                                nq7Var = qq7Var;
                                xf5Var5 = xf5Var6;
                            }
                            return ap1Var;
                        }
                        nq7Var = new nq7(qk5Var);
                        xf5Var5 = xf5Var;
                    }
                }
                xf5Var5.mo11013g(null);
                return nq7Var;
            } catch (Throwable th3) {
                th = th3;
                r3 = xf5Var;
                obj = null;
                r2 = r3;
                r2.mo11013g(obj);
                throw th;
            }
            i5 = i3;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12016f(String str, za4 za4Var) {
        za4 za4Var2;
        C0906ye c0906ye = za4Var.f43083l;
        if (z14.m12812k(za4Var.f43073b, str)) {
            int i = c0906ye.f41730e;
            long j = c0906ye.f41727b;
            if (i >= 1) {
                LinkedHashMap linkedHashMap = this.f40040g;
                if (i <= linkedHashMap.size()) {
                    s04 s04Var = new s04(1, i, 1);
                    ArrayList arrayList = new ArrayList(yb1.m12566V(s04Var, 10));
                    Iterator it = s04Var.iterator();
                    while (((r04) it).f29677k) {
                        C0495nb c0495nb = (C0495nb) linkedHashMap.get(new C0532ob(((l04) it).nextInt(), str, c0906ye.f41729d));
                        if (c0495nb == null || (za4Var2 = c0495nb.f23490a) == null) {
                            return;
                        } else {
                            arrayList.add(za4Var2);
                        }
                    }
                    int i2 = 0;
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            za4 za4Var3 = (za4) obj;
                            if (!z14.m12812k(za4Var3.f43073b, str) || !ul8.m10755S(za4Var3.f43074c, za4Var.f43074c, true) || za4Var3.f43082k != za4Var.f43082k) {
                                return;
                            }
                            C0906ye c0906ye2 = za4Var3.f43083l;
                            if (c0906ye2.f41727b != j || c0906ye2.f41730e != i) {
                                return;
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        xb1.m12045Y(arrayList2, ((za4) obj2).f43083l.f41726a);
                    }
                    if (arrayList2.size() == j) {
                        if (!arrayList2.isEmpty()) {
                            int size3 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj3 = arrayList2.get(i5);
                                i5++;
                                if (nl8.m7654p0(((j39) obj3).f15651a)) {
                                    return;
                                }
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        int size4 = arrayList2.size();
                        while (i2 < size4) {
                            Object obj4 = arrayList2.get(i2);
                            i2++;
                            if (hashSet.add(lq4.m6950j((j39) obj4))) {
                                arrayList3.add(obj4);
                            }
                        }
                        if (arrayList3.size() == arrayList2.size()) {
                            this.f40039f.mo5o(xb1.m12058i0(arrayList), arrayList2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:109:0x020e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0214  */
    /* JADX WARN: Code duplicated, block: B:112:0x0216  */
    /* JADX WARN: Code duplicated, block: B:116:0x0222  */
    /* JADX WARN: Code duplicated, block: B:118:0x0226  */
    /* JADX WARN: Code duplicated, block: B:120:0x022e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0230  */
    /* JADX WARN: Code duplicated, block: B:123:0x0234  */
    /* JADX WARN: Code duplicated, block: B:125:0x023a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0249  */
    /* JADX WARN: Code duplicated, block: B:130:0x0251  */
    /* JADX WARN: Code duplicated, block: B:134:0x0262  */
    /* JADX WARN: Code duplicated, block: B:136:0x0286  */
    /* JADX WARN: Code duplicated, block: B:151:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x030c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0310 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x0311  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a6  */
    /* JADX WARN: Failed to calculate best type for var: r0v55 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v55 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v55 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v55 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v7 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v7 ??, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v55 java.util.ArrayList, new type: java.util.ArrayList
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX INFO: renamed from: g */
    public final Object m12017g(String str, int i, int i2, String str2, long j, nn1 nn1Var) {
        C0718tb c0718tb;
        int i3;
        int i4;
        long j2;
        int i5;
        int i6;
        String str3;
        nq7 nq7Var;
        String str4;
        String str5;
        long j3;
        String message;
        long j4;
        Object nq7Var2;
        nq7 nq7Var3;
        eb2 eb2Var;
        za4 za4Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        long size;
        long j5;
        long j6;
        int size2;
        long j7;
        int i7;
        int size3;
        long j8;
        String str6 = str;
        String str7 = str2;
        long j9 = j;
        if (nn1Var instanceof C0718tb) {
            c0718tb = (C0718tb) nn1Var;
            int i8 = c0718tb.f33633s;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0718tb.f33633s = i8 - Integer.MIN_VALUE;
            } else {
                c0718tb = new C0718tb(this, nn1Var);
            }
        } else {
            c0718tb = new C0718tb(this, nn1Var);
        }
        Object objMo5o = c0718tb.f33631q;
        int i9 = c0718tb.f33633s;
        sk5 sk5Var = sk5.f32500i;
        qk5 qk5Var = qk5.f28926i;
        int i10 = 2;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i9 == 0) {
                yy4.m12769w(objMo5o);
                if (!m12018h(j9, str7)) {
                    return new nq7(sk5Var);
                }
                try {
                    tw3 tw3Var = this.f40037d;
                    c0718tb.f33626l = str6;
                    c0718tb.f33627m = str7;
                    i3 = i;
                    try {
                        c0718tb.f33628n = i3;
                        i4 = i2;
                        try {
                            c0718tb.f33629o = i4;
                            c0718tb.f33630p = j9;
                            c0718tb.f33633s = 1;
                            objMo5o = tw3Var.mo5o(str6, c0718tb);
                            if (objMo5o != ap1Var) {
                                j2 = j9;
                                i5 = i3;
                                i6 = i4;
                                str3 = str6;
                                nq7Var2 = new pq7((eb2) objMo5o);
                                j4 = j2;
                            }
                        } catch (kd0 e) {
                            e = e;
                            nq7Var = new nq7(e.f17620i);
                            j4 = j9;
                            i5 = i3;
                            i6 = i4;
                            str3 = str6;
                            nq7Var2 = nq7Var;
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var = c0718tb.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = r13;
                                    } else {
                                        arrayList2 = arrayList;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j10 = i6;
                                    j5 = (((long) i5) - 1) * j10;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i11 = (int) j5;
                                    j6 = ((long) i11) + j10;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i12 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z0 = nl8.m7664z0(nl8.m7639L0(((j39) obj).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z0.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11, i12)), size, i5, i6, (int) (((size + j10) - 1) / j10)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        } catch (IOException unused) {
                            j4 = j9;
                            i5 = i3;
                            i6 = i4;
                            str3 = str6;
                            nq7Var2 = new nq7(qk5Var);
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var2 = c0718tb.f27540j;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = arrayList;
                                    } else {
                                        arrayList2 = r13;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j11 = i6;
                                    j5 = (((long) i5) - 1) * j11;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i13 = (int) j5;
                                    j6 = ((long) i13) + j11;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i14 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z1 = nl8.m7664z0(nl8.m7639L0(((j39) obj2).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z1.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i13, i14)), size, i5, i6, (int) (((size + j11) - 1) / j11)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        } catch (m48 e2) {
                            e = e2;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Unknown serialization error";
                            }
                            nq7Var = new nq7(new rk5(message));
                            j4 = j9;
                            i5 = i3;
                            i6 = i4;
                            str3 = str6;
                            nq7Var2 = nq7Var;
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var3 = c0718tb.f27540j;
                            qo1Var3.getClass();
                            b04.m782t(qo1Var3);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = arrayList;
                                    } else {
                                        arrayList2 = r13;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j12 = i6;
                                    j5 = (((long) i5) - 1) * j12;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i15 = (int) j5;
                                    j6 = ((long) i15) + j12;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i16 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj3 = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z2 = nl8.m7664z0(nl8.m7639L0(((j39) obj3).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z2.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i15, i16)), size, i5, i6, (int) (((size + j12) - 1) / j12)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        } catch (m58 e3) {
                            e = e3;
                            c0718tb.f33626l = str6;
                            c0718tb.f33627m = str7;
                            c0718tb.f33628n = i3;
                            c0718tb.f33629o = i4;
                            c0718tb.f33630p = j9;
                            c0718tb.f33633s = 3;
                            objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                            if (objMo5o != ap1Var) {
                                str4 = str6;
                                int i17 = i3;
                                str5 = str7;
                                j3 = j9;
                                i5 = i17;
                                i6 = i4;
                                nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                                str3 = str4;
                                long j13 = j3;
                                str7 = str5;
                                nq7Var2 = nq7Var3;
                                j4 = j13;
                                if (!(nq7Var2 instanceof pq7)) {
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    fr2.m3615n();
                                    return r13;
                                }
                                eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                                qo1 qo1Var4 = c0718tb.f27540j;
                                qo1Var4.getClass();
                                b04.m782t(qo1Var4);
                                if (!m12018h(j4, str7)) {
                                    return new nq7(sk5Var);
                                }
                                if (eb2Var != null) {
                                    if (!z14.m12812k(za4Var.f43073b, str3)) {
                                        za4Var = null;
                                    }
                                    if (za4Var != null) {
                                        arrayList = eb2Var.f7413c;
                                        if (arrayList.isEmpty()) {
                                            arrayList2 = arrayList;
                                        } else {
                                            arrayList2 = r13;
                                        }
                                        if (arrayList2 == 0) {
                                            return new nq7(qk5Var);
                                        }
                                        size = arrayList2.size();
                                        long j14 = i6;
                                        j5 = (((long) i5) - 1) * j14;
                                        if (j5 > size) {
                                            j5 = size;
                                        }
                                        int i18 = (int) j5;
                                        j6 = ((long) i18) + j14;
                                        if (j6 > size) {
                                            j6 = size;
                                        }
                                        int i19 = (int) j6;
                                        size2 = arrayList2.size();
                                        j7 = 0;
                                        i7 = 0;
                                        while (i7 < size2) {
                                            Object obj4 = arrayList2.get(i7);
                                            i7++;
                                            List listM7664z3 = nl8.m7664z0(nl8.m7639L0(((j39) obj4).f15656f).toString(), new char[]{':'});
                                            size3 = listM7664z3.size();
                                            if (i10 > size3) {
                                                j8 = 0;
                                                break;
                                                break;
                                            }
                                            j8 = 0;
                                            break;
                                            break;
                                            j7 += j8;
                                            i10 = 2;
                                        }
                                        return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i18, i19)), size, i5, i6, (int) (((size + j14) - 1) / j14)), 13567));
                                    }
                                }
                                return new nq7(qk5Var);
                            }
                            return ap1Var;
                        } catch (qa1 e4) {
                            e = e4;
                            c0718tb.f33626l = str6;
                            c0718tb.f33627m = str7;
                            c0718tb.f33628n = i3;
                            c0718tb.f33629o = i4;
                            c0718tb.f33630p = j9;
                            c0718tb.f33633s = 2;
                            objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                            if (objMo5o != ap1Var) {
                                str4 = str6;
                                int i20 = i3;
                                str5 = str7;
                                j3 = j9;
                                i5 = i20;
                                i6 = i4;
                                nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                                str3 = str4;
                                long j15 = j3;
                                str7 = str5;
                                nq7Var2 = nq7Var3;
                                j4 = j15;
                                if (!(nq7Var2 instanceof pq7)) {
                                    if (nq7Var2 instanceof nq7) {
                                        return nq7Var2;
                                    }
                                    fr2.m3615n();
                                    return r13;
                                }
                                eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                                qo1 qo1Var5 = c0718tb.f27540j;
                                qo1Var5.getClass();
                                b04.m782t(qo1Var5);
                                if (!m12018h(j4, str7)) {
                                    return new nq7(sk5Var);
                                }
                                if (eb2Var != null) {
                                    if (!z14.m12812k(za4Var.f43073b, str3)) {
                                        za4Var = null;
                                    }
                                    if (za4Var != null) {
                                        arrayList = eb2Var.f7413c;
                                        if (arrayList.isEmpty()) {
                                            arrayList2 = arrayList;
                                        } else {
                                            arrayList2 = r13;
                                        }
                                        if (arrayList2 == 0) {
                                            return new nq7(qk5Var);
                                        }
                                        size = arrayList2.size();
                                        long j16 = i6;
                                        j5 = (((long) i5) - 1) * j16;
                                        if (j5 > size) {
                                            j5 = size;
                                        }
                                        int i110 = (int) j5;
                                        j6 = ((long) i110) + j16;
                                        if (j6 > size) {
                                            j6 = size;
                                        }
                                        int i111 = (int) j6;
                                        size2 = arrayList2.size();
                                        j7 = 0;
                                        i7 = 0;
                                        while (i7 < size2) {
                                            Object obj5 = arrayList2.get(i7);
                                            i7++;
                                            List listM7664z4 = nl8.m7664z0(nl8.m7639L0(((j39) obj5).f15656f).toString(), new char[]{':'});
                                            size3 = listM7664z4.size();
                                            if (i10 > size3) {
                                                j8 = 0;
                                                break;
                                                break;
                                            }
                                            j8 = 0;
                                            break;
                                            break;
                                            j7 += j8;
                                            i10 = 2;
                                        }
                                        return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i110, i111)), size, i5, i6, (int) (((size + j16) - 1) / j16)), 13567));
                                    }
                                }
                                return new nq7(qk5Var);
                            }
                            return ap1Var;
                        } catch (Exception e5) {
                            e = e5;
                            nq7Var = new nq7(new tk5(e));
                            j4 = j9;
                            i5 = i3;
                            i6 = i4;
                            str3 = str6;
                            nq7Var2 = nq7Var;
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var6 = c0718tb.f27540j;
                            qo1Var6.getClass();
                            b04.m782t(qo1Var6);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = arrayList;
                                    } else {
                                        arrayList2 = r13;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j17 = i6;
                                    j5 = (((long) i5) - 1) * j17;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i112 = (int) j5;
                                    j6 = ((long) i112) + j17;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i113 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj6 = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z5 = nl8.m7664z0(nl8.m7639L0(((j39) obj6).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z5.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i112, i113)), size, i5, i6, (int) (((size + j17) - 1) / j17)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        }
                    } catch (kd0 e6) {
                        e = e6;
                        i4 = i2;
                        nq7Var = new nq7(e.f17620i);
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var7 = c0718tb.f27540j;
                        qo1Var7.getClass();
                        b04.m782t(qo1Var7);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j18 = i6;
                                j5 = (((long) i5) - 1) * j18;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i114 = (int) j5;
                                j6 = ((long) i114) + j18;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i115 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj7 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z6 = nl8.m7664z0(nl8.m7639L0(((j39) obj7).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z6.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i114, i115)), size, i5, i6, (int) (((size + j18) - 1) / j18)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    } catch (IOException unused2) {
                        i4 = i2;
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = new nq7(qk5Var);
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var8 = c0718tb.f27540j;
                        qo1Var8.getClass();
                        b04.m782t(qo1Var8);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j19 = i6;
                                j5 = (((long) i5) - 1) * j19;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i116 = (int) j5;
                                j6 = ((long) i116) + j19;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i117 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj8 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z7 = nl8.m7664z0(nl8.m7639L0(((j39) obj8).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z7.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i116, i117)), size, i5, i6, (int) (((size + j19) - 1) / j19)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    } catch (m48 e7) {
                        e = e7;
                        i4 = i2;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var9 = c0718tb.f27540j;
                        qo1Var9.getClass();
                        b04.m782t(qo1Var9);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j110 = i6;
                                j5 = (((long) i5) - 1) * j110;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i118 = (int) j5;
                                j6 = ((long) i118) + j110;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i119 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj9 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z8 = nl8.m7664z0(nl8.m7639L0(((j39) obj9).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z8.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i118, i119)), size, i5, i6, (int) (((size + j110) - 1) / j110)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    } catch (m58 e8) {
                        e = e8;
                        i4 = i2;
                        c0718tb.f33626l = str6;
                        c0718tb.f33627m = str7;
                        c0718tb.f33628n = i3;
                        c0718tb.f33629o = i4;
                        c0718tb.f33630p = j9;
                        c0718tb.f33633s = 3;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                        if (objMo5o != ap1Var) {
                            str4 = str6;
                            int i120 = i3;
                            str5 = str7;
                            j3 = j9;
                            i5 = i120;
                            i6 = i4;
                            nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                            str3 = str4;
                            long j111 = j3;
                            str7 = str5;
                            nq7Var2 = nq7Var3;
                            j4 = j111;
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var10 = c0718tb.f27540j;
                            qo1Var10.getClass();
                            b04.m782t(qo1Var10);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = arrayList;
                                    } else {
                                        arrayList2 = r13;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j112 = i6;
                                    j5 = (((long) i5) - 1) * j112;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i1110 = (int) j5;
                                    j6 = ((long) i1110) + j112;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i1111 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj10 = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z9 = nl8.m7664z0(nl8.m7639L0(((j39) obj10).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z9.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i1110, i1111)), size, i5, i6, (int) (((size + j112) - 1) / j112)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        }
                        return ap1Var;
                    } catch (qa1 e9) {
                        e = e9;
                        i4 = i2;
                        c0718tb.f33626l = str6;
                        c0718tb.f33627m = str7;
                        c0718tb.f33628n = i3;
                        c0718tb.f33629o = i4;
                        c0718tb.f33630p = j9;
                        c0718tb.f33633s = 2;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                        if (objMo5o != ap1Var) {
                            str4 = str6;
                            int i21 = i3;
                            str5 = str7;
                            j3 = j9;
                            i5 = i21;
                            i6 = i4;
                            nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                            str3 = str4;
                            long j113 = j3;
                            str7 = str5;
                            nq7Var2 = nq7Var3;
                            j4 = j113;
                            if (!(nq7Var2 instanceof pq7)) {
                                if (nq7Var2 instanceof nq7) {
                                    return nq7Var2;
                                }
                                fr2.m3615n();
                                return r13;
                            }
                            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                            qo1 qo1Var11 = c0718tb.f27540j;
                            qo1Var11.getClass();
                            b04.m782t(qo1Var11);
                            if (!m12018h(j4, str7)) {
                                return new nq7(sk5Var);
                            }
                            if (eb2Var != null) {
                                if (!z14.m12812k(za4Var.f43073b, str3)) {
                                    za4Var = null;
                                }
                                if (za4Var != null) {
                                    arrayList = eb2Var.f7413c;
                                    if (arrayList.isEmpty()) {
                                        arrayList2 = arrayList;
                                    } else {
                                        arrayList2 = r13;
                                    }
                                    if (arrayList2 == 0) {
                                        return new nq7(qk5Var);
                                    }
                                    size = arrayList2.size();
                                    long j114 = i6;
                                    j5 = (((long) i5) - 1) * j114;
                                    if (j5 > size) {
                                        j5 = size;
                                    }
                                    int i1112 = (int) j5;
                                    j6 = ((long) i1112) + j114;
                                    if (j6 > size) {
                                        j6 = size;
                                    }
                                    int i1113 = (int) j6;
                                    size2 = arrayList2.size();
                                    j7 = 0;
                                    i7 = 0;
                                    while (i7 < size2) {
                                        Object obj11 = arrayList2.get(i7);
                                        i7++;
                                        List listM7664z10 = nl8.m7664z0(nl8.m7639L0(((j39) obj11).f15656f).toString(), new char[]{':'});
                                        size3 = listM7664z10.size();
                                        if (i10 > size3) {
                                            j8 = 0;
                                            break;
                                            break;
                                        }
                                        j8 = 0;
                                        break;
                                        break;
                                        j7 += j8;
                                        i10 = 2;
                                    }
                                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i1112, i1113)), size, i5, i6, (int) (((size + j114) - 1) / j114)), 13567));
                                }
                            }
                            return new nq7(qk5Var);
                        }
                        return ap1Var;
                    } catch (Exception e10) {
                        e = e10;
                        i4 = i2;
                        nq7Var = new nq7(new tk5(e));
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var12 = c0718tb.f27540j;
                        qo1Var12.getClass();
                        b04.m782t(qo1Var12);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j115 = i6;
                                j5 = (((long) i5) - 1) * j115;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i1114 = (int) j5;
                                j6 = ((long) i1114) + j115;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i1115 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj12 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z11 = nl8.m7664z0(nl8.m7639L0(((j39) obj12).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z11.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i1114, i1115)), size, i5, i6, (int) (((size + j115) - 1) / j115)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    }
                } catch (kd0 e11) {
                    e = e11;
                    i3 = i;
                } catch (IOException unused3) {
                    i3 = i;
                } catch (m48 e12) {
                    e = e12;
                    i3 = i;
                } catch (m58 e13) {
                    e = e13;
                    i3 = i;
                } catch (qa1 e14) {
                    e = e14;
                    i3 = i;
                } catch (Exception e15) {
                    e = e15;
                    i3 = i;
                }
                return ap1Var;
            }
            if (i9 == 1) {
                long j20 = c0718tb.f33630p;
                i6 = c0718tb.f33629o;
                i5 = c0718tb.f33628n;
                String str8 = c0718tb.f33627m;
                str3 = c0718tb.f33626l;
                try {
                    yy4.m12769w(objMo5o);
                    j2 = j20;
                    str7 = str8;
                    try {
                        nq7Var2 = new pq7((eb2) objMo5o);
                        j4 = j2;
                    } catch (kd0 e16) {
                        e = e16;
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        nq7Var = new nq7(e.f17620i);
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                    } catch (IOException unused4) {
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = new nq7(qk5Var);
                    } catch (m48 e17) {
                        e = e17;
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                    } catch (m58 e18) {
                        e = e18;
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        c0718tb.f33626l = str6;
                        c0718tb.f33627m = str7;
                        c0718tb.f33628n = i3;
                        c0718tb.f33629o = i4;
                        c0718tb.f33630p = j9;
                        c0718tb.f33633s = 3;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                        if (objMo5o != ap1Var) {
                            str4 = str6;
                            int i121 = i3;
                            str5 = str7;
                            j3 = j9;
                            i5 = i121;
                            i6 = i4;
                            nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                            str3 = str4;
                            long j116 = j3;
                            str7 = str5;
                            nq7Var2 = nq7Var3;
                            j4 = j116;
                        }
                        return ap1Var;
                    } catch (qa1 e19) {
                        e = e19;
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        c0718tb.f33626l = str6;
                        c0718tb.f33627m = str7;
                        c0718tb.f33628n = i3;
                        c0718tb.f33629o = i4;
                        c0718tb.f33630p = j9;
                        c0718tb.f33633s = 2;
                        objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                        if (objMo5o != ap1Var) {
                            str4 = str6;
                            int i22 = i3;
                            str5 = str7;
                            j3 = j9;
                            i5 = i22;
                            i6 = i4;
                            nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                            str3 = str4;
                            long j117 = j3;
                            str7 = str5;
                            nq7Var2 = nq7Var3;
                            j4 = j117;
                        }
                        return ap1Var;
                    } catch (Exception e20) {
                        e = e20;
                        i3 = i5;
                        str6 = str3;
                        i4 = i6;
                        j9 = j2;
                        nq7Var = new nq7(new tk5(e));
                        j4 = j9;
                        i5 = i3;
                        i6 = i4;
                        str3 = str6;
                        nq7Var2 = nq7Var;
                    }
                } catch (kd0 e21) {
                    e = e21;
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    nq7Var = new nq7(e.f17620i);
                    j4 = j9;
                    i5 = i3;
                    i6 = i4;
                    str3 = str6;
                    nq7Var2 = nq7Var;
                    if (!(nq7Var2 instanceof pq7)) {
                        if (nq7Var2 instanceof nq7) {
                            return nq7Var2;
                        }
                        fr2.m3615n();
                        return r13;
                    }
                    eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                    qo1 qo1Var13 = c0718tb.f27540j;
                    qo1Var13.getClass();
                    b04.m782t(qo1Var13);
                    if (!m12018h(j4, str7)) {
                        return new nq7(sk5Var);
                    }
                    if (eb2Var != null) {
                        if (!z14.m12812k(za4Var.f43073b, str3)) {
                            za4Var = null;
                        }
                        if (za4Var != null) {
                            arrayList = eb2Var.f7413c;
                            if (arrayList.isEmpty()) {
                                arrayList2 = arrayList;
                            } else {
                                arrayList2 = r13;
                            }
                            if (arrayList2 == 0) {
                                return new nq7(qk5Var);
                            }
                            size = arrayList2.size();
                            long j118 = i6;
                            j5 = (((long) i5) - 1) * j118;
                            if (j5 > size) {
                                j5 = size;
                            }
                            int i1116 = (int) j5;
                            j6 = ((long) i1116) + j118;
                            if (j6 > size) {
                                j6 = size;
                            }
                            int i1117 = (int) j6;
                            size2 = arrayList2.size();
                            j7 = 0;
                            i7 = 0;
                            while (i7 < size2) {
                                Object obj13 = arrayList2.get(i7);
                                i7++;
                                List listM7664z12 = nl8.m7664z0(nl8.m7639L0(((j39) obj13).f15656f).toString(), new char[]{':'});
                                size3 = listM7664z12.size();
                                if (i10 > size3) {
                                    j8 = 0;
                                    break;
                                    break;
                                }
                                j8 = 0;
                                break;
                                j7 += j8;
                                i10 = 2;
                            }
                            return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i1116, i1117)), size, i5, i6, (int) (((size + j118) - 1) / j118)), 13567));
                        }
                    }
                    return new nq7(qk5Var);
                } catch (IOException unused5) {
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    j4 = j9;
                    i5 = i3;
                    i6 = i4;
                    str3 = str6;
                    nq7Var2 = new nq7(qk5Var);
                    if (!(nq7Var2 instanceof pq7)) {
                        if (nq7Var2 instanceof nq7) {
                            return nq7Var2;
                        }
                        fr2.m3615n();
                        return r13;
                    }
                    eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                    qo1 qo1Var14 = c0718tb.f27540j;
                    qo1Var14.getClass();
                    b04.m782t(qo1Var14);
                    if (!m12018h(j4, str7)) {
                        return new nq7(sk5Var);
                    }
                    if (eb2Var != null) {
                        if (!z14.m12812k(za4Var.f43073b, str3)) {
                            za4Var = null;
                        }
                        if (za4Var != null) {
                            arrayList = eb2Var.f7413c;
                            if (arrayList.isEmpty()) {
                                arrayList2 = arrayList;
                            } else {
                                arrayList2 = r13;
                            }
                            if (arrayList2 == 0) {
                                return new nq7(qk5Var);
                            }
                            size = arrayList2.size();
                            long j119 = i6;
                            j5 = (((long) i5) - 1) * j119;
                            if (j5 > size) {
                                j5 = size;
                            }
                            int i1118 = (int) j5;
                            j6 = ((long) i1118) + j119;
                            if (j6 > size) {
                                j6 = size;
                            }
                            int i1119 = (int) j6;
                            size2 = arrayList2.size();
                            j7 = 0;
                            i7 = 0;
                            while (i7 < size2) {
                                Object obj14 = arrayList2.get(i7);
                                i7++;
                                List listM7664z13 = nl8.m7664z0(nl8.m7639L0(((j39) obj14).f15656f).toString(), new char[]{':'});
                                size3 = listM7664z13.size();
                                if (i10 > size3) {
                                    j8 = 0;
                                    break;
                                    break;
                                }
                                j8 = 0;
                                break;
                                break;
                                j7 += j8;
                                i10 = 2;
                            }
                            return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i1118, i1119)), size, i5, i6, (int) (((size + j119) - 1) / j119)), 13567));
                        }
                    }
                    return new nq7(qk5Var);
                } catch (m48 e22) {
                    e = e22;
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                    j4 = j9;
                    i5 = i3;
                    i6 = i4;
                    str3 = str6;
                    nq7Var2 = nq7Var;
                    if (!(nq7Var2 instanceof pq7)) {
                        if (nq7Var2 instanceof nq7) {
                            return nq7Var2;
                        }
                        fr2.m3615n();
                        return r13;
                    }
                    eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                    qo1 qo1Var15 = c0718tb.f27540j;
                    qo1Var15.getClass();
                    b04.m782t(qo1Var15);
                    if (!m12018h(j4, str7)) {
                        return new nq7(sk5Var);
                    }
                    if (eb2Var != null) {
                        if (!z14.m12812k(za4Var.f43073b, str3)) {
                            za4Var = null;
                        }
                        if (za4Var != null) {
                            arrayList = eb2Var.f7413c;
                            if (arrayList.isEmpty()) {
                                arrayList2 = arrayList;
                            } else {
                                arrayList2 = r13;
                            }
                            if (arrayList2 == 0) {
                                return new nq7(qk5Var);
                            }
                            size = arrayList2.size();
                            long j1110 = i6;
                            j5 = (((long) i5) - 1) * j1110;
                            if (j5 > size) {
                                j5 = size;
                            }
                            int i11110 = (int) j5;
                            j6 = ((long) i11110) + j1110;
                            if (j6 > size) {
                                j6 = size;
                            }
                            int i11111 = (int) j6;
                            size2 = arrayList2.size();
                            j7 = 0;
                            i7 = 0;
                            while (i7 < size2) {
                                Object obj15 = arrayList2.get(i7);
                                i7++;
                                List listM7664z14 = nl8.m7664z0(nl8.m7639L0(((j39) obj15).f15656f).toString(), new char[]{':'});
                                size3 = listM7664z14.size();
                                if (i10 > size3) {
                                    j8 = 0;
                                    break;
                                    break;
                                }
                                j8 = 0;
                                break;
                                break;
                                j7 += j8;
                                i10 = 2;
                            }
                            return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11110, i11111)), size, i5, i6, (int) (((size + j1110) - 1) / j1110)), 13567));
                        }
                    }
                    return new nq7(qk5Var);
                } catch (m58 e23) {
                    e = e23;
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    c0718tb.f33626l = str6;
                    c0718tb.f33627m = str7;
                    c0718tb.f33628n = i3;
                    c0718tb.f33629o = i4;
                    c0718tb.f33630p = j9;
                    c0718tb.f33633s = 3;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                    if (objMo5o != ap1Var) {
                        str4 = str6;
                        int i122 = i3;
                        str5 = str7;
                        j3 = j9;
                        i5 = i122;
                        i6 = i4;
                        nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                        str3 = str4;
                        long j1111 = j3;
                        str7 = str5;
                        nq7Var2 = nq7Var3;
                        j4 = j1111;
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var16 = c0718tb.f27540j;
                        qo1Var16.getClass();
                        b04.m782t(qo1Var16);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j1112 = i6;
                                j5 = (((long) i5) - 1) * j1112;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i11112 = (int) j5;
                                j6 = ((long) i11112) + j1112;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i11113 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj16 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z15 = nl8.m7664z0(nl8.m7639L0(((j39) obj16).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z15.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11112, i11113)), size, i5, i6, (int) (((size + j1112) - 1) / j1112)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    }
                    return ap1Var;
                } catch (qa1 e24) {
                    e = e24;
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    c0718tb.f33626l = str6;
                    c0718tb.f33627m = str7;
                    c0718tb.f33628n = i3;
                    c0718tb.f33629o = i4;
                    c0718tb.f33630p = j9;
                    c0718tb.f33633s = 2;
                    objMo5o = AbstractC0405kw.m6409a(e.f13224i, null, c0718tb);
                    if (objMo5o != ap1Var) {
                        str4 = str6;
                        int i23 = i3;
                        str5 = str7;
                        j3 = j9;
                        i5 = i23;
                        i6 = i4;
                        nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                        str3 = str4;
                        long j1113 = j3;
                        str7 = str5;
                        nq7Var2 = nq7Var3;
                        j4 = j1113;
                        if (!(nq7Var2 instanceof pq7)) {
                            if (nq7Var2 instanceof nq7) {
                                return nq7Var2;
                            }
                            fr2.m3615n();
                            return r13;
                        }
                        eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                        qo1 qo1Var17 = c0718tb.f27540j;
                        qo1Var17.getClass();
                        b04.m782t(qo1Var17);
                        if (!m12018h(j4, str7)) {
                            return new nq7(sk5Var);
                        }
                        if (eb2Var != null) {
                            if (!z14.m12812k(za4Var.f43073b, str3)) {
                                za4Var = null;
                            }
                            if (za4Var != null) {
                                arrayList = eb2Var.f7413c;
                                if (arrayList.isEmpty()) {
                                    arrayList2 = arrayList;
                                } else {
                                    arrayList2 = r13;
                                }
                                if (arrayList2 == 0) {
                                    return new nq7(qk5Var);
                                }
                                size = arrayList2.size();
                                long j1114 = i6;
                                j5 = (((long) i5) - 1) * j1114;
                                if (j5 > size) {
                                    j5 = size;
                                }
                                int i11114 = (int) j5;
                                j6 = ((long) i11114) + j1114;
                                if (j6 > size) {
                                    j6 = size;
                                }
                                int i11115 = (int) j6;
                                size2 = arrayList2.size();
                                j7 = 0;
                                i7 = 0;
                                while (i7 < size2) {
                                    Object obj17 = arrayList2.get(i7);
                                    i7++;
                                    List listM7664z16 = nl8.m7664z0(nl8.m7639L0(((j39) obj17).f15656f).toString(), new char[]{':'});
                                    size3 = listM7664z16.size();
                                    if (i10 > size3) {
                                        j8 = 0;
                                        break;
                                        break;
                                    }
                                    j8 = 0;
                                    break;
                                    break;
                                    j7 += j8;
                                    i10 = 2;
                                }
                                return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11114, i11115)), size, i5, i6, (int) (((size + j1114) - 1) / j1114)), 13567));
                            }
                        }
                        return new nq7(qk5Var);
                    }
                    return ap1Var;
                } catch (Exception e25) {
                    e = e25;
                    i4 = i6;
                    i3 = i5;
                    j9 = j20;
                    str7 = str8;
                    str6 = str3;
                    nq7Var = new nq7(new tk5(e));
                    j4 = j9;
                    i5 = i3;
                    i6 = i4;
                    str3 = str6;
                    nq7Var2 = nq7Var;
                    if (!(nq7Var2 instanceof pq7)) {
                        if (nq7Var2 instanceof nq7) {
                            return nq7Var2;
                        }
                        fr2.m3615n();
                        return r13;
                    }
                    eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
                    qo1 qo1Var18 = c0718tb.f27540j;
                    qo1Var18.getClass();
                    b04.m782t(qo1Var18);
                    if (!m12018h(j4, str7)) {
                        return new nq7(sk5Var);
                    }
                    if (eb2Var != null) {
                        if (!z14.m12812k(za4Var.f43073b, str3)) {
                            za4Var = null;
                        }
                        if (za4Var != null) {
                            arrayList = eb2Var.f7413c;
                            if (arrayList.isEmpty()) {
                                arrayList2 = arrayList;
                            } else {
                                arrayList2 = r13;
                            }
                            if (arrayList2 == 0) {
                                return new nq7(qk5Var);
                            }
                            size = arrayList2.size();
                            long j1115 = i6;
                            j5 = (((long) i5) - 1) * j1115;
                            if (j5 > size) {
                                j5 = size;
                            }
                            int i11116 = (int) j5;
                            j6 = ((long) i11116) + j1115;
                            if (j6 > size) {
                                j6 = size;
                            }
                            int i11117 = (int) j6;
                            size2 = arrayList2.size();
                            j7 = 0;
                            i7 = 0;
                            while (i7 < size2) {
                                Object obj18 = arrayList2.get(i7);
                                i7++;
                                List listM7664z17 = nl8.m7664z0(nl8.m7639L0(((j39) obj18).f15656f).toString(), new char[]{':'});
                                size3 = listM7664z17.size();
                                if (i10 > size3) {
                                    j8 = 0;
                                    break;
                                    break;
                                }
                                j8 = 0;
                                break;
                                break;
                                j7 += j8;
                                i10 = 2;
                            }
                            return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11116, i11117)), size, i5, i6, (int) (((size + j1115) - 1) / j1115)), 13567));
                        }
                    }
                    return new nq7(qk5Var);
                }
            } else if (i9 == 2) {
                j3 = c0718tb.f33630p;
                i6 = c0718tb.f33629o;
                i5 = c0718tb.f33628n;
                str5 = c0718tb.f33627m;
                str4 = c0718tb.f33626l;
                yy4.m12769w(objMo5o);
                nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                str3 = str4;
                long j1116 = j3;
                str7 = str5;
                nq7Var2 = nq7Var3;
                j4 = j1116;
            } else {
                if (i9 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = c0718tb.f33630p;
                i6 = c0718tb.f33629o;
                i5 = c0718tb.f33628n;
                str5 = c0718tb.f33627m;
                str4 = c0718tb.f33626l;
                yy4.m12769w(objMo5o);
                nq7Var3 = new nq7((InterfaceC0518ny) objMo5o);
                str3 = str4;
                long j1117 = j3;
                str7 = str5;
                nq7Var2 = nq7Var3;
                j4 = j1117;
            }
            if (!(nq7Var2 instanceof pq7)) {
                if (nq7Var2 instanceof nq7) {
                    return nq7Var2;
                }
                fr2.m3615n();
                return r13;
            }
            eb2Var = (eb2) ((pq7) nq7Var2).f27693a;
            qo1 qo1Var19 = c0718tb.f27540j;
            qo1Var19.getClass();
            b04.m782t(qo1Var19);
            if (!m12018h(j4, str7)) {
                return new nq7(sk5Var);
            }
            if (eb2Var != null && (za4Var = eb2Var.f7414d) != null) {
                if (!z14.m12812k(za4Var.f43073b, str3)) {
                    za4Var = null;
                }
                if (za4Var != null) {
                    arrayList = eb2Var.f7413c;
                    if (arrayList.isEmpty()) {
                        arrayList2 = arrayList;
                    } else {
                        arrayList2 = r13;
                    }
                    if (arrayList2 == 0) {
                        return new nq7(qk5Var);
                    }
                    size = arrayList2.size();
                    long j1118 = i6;
                    j5 = (((long) i5) - 1) * j1118;
                    if (j5 > size) {
                        j5 = size;
                    }
                    int i11118 = (int) j5;
                    j6 = ((long) i11118) + j1118;
                    if (j6 > size) {
                        j6 = size;
                    }
                    int i11119 = (int) j6;
                    size2 = arrayList2.size();
                    j7 = 0;
                    i7 = 0;
                    while (i7 < size2) {
                        Object obj19 = arrayList2.get(i7);
                        i7++;
                        List listM7664z18 = nl8.m7664z0(nl8.m7639L0(((j39) obj19).f15656f).toString(), new char[]{':'});
                        size3 = listM7664z18.size();
                        if (i10 > size3 && size3 < 4) {
                            Iterator it = listM7664z18.iterator();
                            int i24 = 0;
                            j8 = 0;
                            while (it.hasNext()) {
                                int i25 = i24 + 1;
                                Long lM10764b0 = ul8.m10764b0((String) it.next());
                                if (lM10764b0 != null) {
                                    long jLongValue = lM10764b0.longValue();
                                    if (jLongValue >= 0 && ((i24 <= 0 || jLongValue < 60) && j8 <= (Long.MAX_VALUE - jLongValue) / 60)) {
                                        j8 = (j8 * 60) + jLongValue;
                                        i24 = i25;
                                    }
                                }
                                j8 = 0;
                                break;
                            }
                        }
                        j8 = 0;
                        break;
                        break;
                        j7 += j8;
                        i10 = 2;
                    }
                    return new pq7(za4.m12906a(za4Var, j7, j7 / 60, new C0906ye(xb1.m12040T0(arrayList2.subList(i11118, i11119)), size, i5, i6, (int) (((size + j1118) - 1) / j1118)), 13567));
                }
            }
            return new nq7(qk5Var);
        } catch (CancellationException e26) {
            throw e26;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12018h(long j, String str) {
        id0 id0Var = this.f40035b;
        return z14.m12812k(id0Var.m5004m(), str) && id0Var.m5005n() == j && !id0Var.f14301A;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011d A[Catch: Exception -> 0x019f, m48 -> 0x01ac, IOException -> 0x01c0, m58 -> 0x01c8, qa1 -> 0x01f4, kd0 -> 0x0218, CancellationException -> 0x0296, TryCatch #7 {CancellationException -> 0x0296, blocks: (B:17:0x0067, B:59:0x0168, B:62:0x0172, B:64:0x018e, B:63:0x0187, B:66:0x0197, B:67:0x019e, B:20:0x007a, B:48:0x0111, B:49:0x0113, B:51:0x011d, B:52:0x013c, B:56:0x014e, B:23:0x008d, B:45:0x00fb, B:41:0x00e0, B:43:0x00e8, B:46:0x00fe), top: B:121:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[Catch: Exception -> 0x019f, m48 -> 0x01ac, IOException -> 0x01c0, m58 -> 0x01c8, qa1 -> 0x01f4, kd0 -> 0x0218, CancellationException -> 0x0296, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x0296, blocks: (B:17:0x0067, B:59:0x0168, B:62:0x0172, B:64:0x018e, B:63:0x0187, B:66:0x0197, B:67:0x019e, B:20:0x007a, B:48:0x0111, B:49:0x0113, B:51:0x011d, B:52:0x013c, B:56:0x014e, B:23:0x008d, B:45:0x00fb, B:41:0x00e0, B:43:0x00e8, B:46:0x00fe), top: B:121:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0233  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f9, code lost:
    
        if (r0 != r13) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010f, code lost:
    
        if (r0 != r13) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0164, code lost:
    
        if (r0 != r13) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [za4] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [za4] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [za4] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [za4] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [long] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [long] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [long] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [long] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [long] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [long] */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m12019i(p000.za4 r23, boolean r24, p000.nn1 r25) {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0866xb.m12019i(za4, boolean, nn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m12020j(C0681sb c0681sb, nn1 nn1Var) {
        C0829wb c0829wb;
        long jM5005n;
        String str;
        Object nq7Var;
        long j;
        String message;
        nq7 nq7Var2;
        if (nn1Var instanceof C0829wb) {
            c0829wb = (C0829wb) nn1Var;
            int i = c0829wb.f38461p;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0829wb.f38461p = i - Integer.MIN_VALUE;
            } else {
                c0829wb = new C0829wb(this, nn1Var);
            }
        } else {
            c0829wb = new C0829wb(this, nn1Var);
        }
        Object objMo37c = c0829wb.f38459n;
        int i2 = c0829wb.f38461p;
        sk5 sk5Var = sk5.f32500i;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                id0 id0Var = this.f40035b;
                String strM5004m = id0Var.m5004m();
                if (strM5004m == null) {
                    return new nq7(sk5Var);
                }
                jM5005n = id0Var.m5005n();
                try {
                    c0829wb.f38457l = strM5004m;
                    c0829wb.f38458m = jM5005n;
                    c0829wb.f38461p = 1;
                    objMo37c = c0681sb.mo37c(c0829wb);
                    if (objMo37c != obj) {
                        str = strM5004m;
                    }
                } catch (kd0 e) {
                    e = e;
                    str = strM5004m;
                    nq7Var = new nq7(e.f17620i);
                } catch (IOException unused) {
                    str = strM5004m;
                    nq7Var = new nq7(qk5.f28926i);
                } catch (m48 e2) {
                    e = e2;
                    str = strM5004m;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Unknown serialization error";
                    }
                    nq7Var = new nq7(new rk5(message));
                } catch (m58 e3) {
                    e = e3;
                    str = strM5004m;
                    c0829wb.f38457l = str;
                    c0829wb.f38458m = jM5005n;
                    c0829wb.f38461p = 3;
                    objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, c0829wb);
                    if (objMo37c != obj) {
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                        jM5005n = j;
                        nq7Var = nq7Var2;
                        qo1 qo1Var = c0829wb.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m12018h(jM5005n, str)) {
                            return nq7Var;
                        }
                        return new nq7(sk5Var);
                    }
                } catch (qa1 e4) {
                    e = e4;
                    str = strM5004m;
                    c0829wb.f38457l = str;
                    c0829wb.f38458m = jM5005n;
                    c0829wb.f38461p = 2;
                    objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, c0829wb);
                    if (objMo37c != obj) {
                        j = jM5005n;
                        nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                        jM5005n = j;
                        nq7Var = nq7Var2;
                        qo1 qo1Var2 = c0829wb.f27540j;
                        qo1Var2.getClass();
                        b04.m782t(qo1Var2);
                        if (m12018h(jM5005n, str)) {
                            return new nq7(sk5Var);
                        }
                        return nq7Var;
                    }
                } catch (Exception e5) {
                    e = e5;
                    str = strM5004m;
                    nq7Var = new nq7(new tk5(e));
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = c0829wb.f38458m;
                    str = c0829wb.f38457l;
                    yy4.m12769w(objMo37c);
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                    qo1 qo1Var3 = c0829wb.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    if (m12018h(jM5005n, str)) {
                        return new nq7(sk5Var);
                    }
                    return nq7Var;
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = c0829wb.f38458m;
                str = c0829wb.f38457l;
                yy4.m12769w(objMo37c);
                nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                jM5005n = j;
                nq7Var = nq7Var2;
                qo1 qo1Var4 = c0829wb.f27540j;
                qo1Var4.getClass();
                b04.m782t(qo1Var4);
                if (m12018h(jM5005n, str)) {
                    return new nq7(sk5Var);
                }
                return nq7Var;
            }
            jM5005n = c0829wb.f38458m;
            str = c0829wb.f38457l;
            try {
                yy4.m12769w(objMo37c);
            } catch (kd0 e6) {
                e = e6;
                nq7Var = new nq7(e.f17620i);
            } catch (IOException unused2) {
                nq7Var = new nq7(qk5.f28926i);
            } catch (m48 e7) {
                e = e7;
                message = e.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
            } catch (m58 e8) {
                e = e8;
                c0829wb.f38457l = str;
                c0829wb.f38458m = jM5005n;
                c0829wb.f38461p = 3;
                objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, c0829wb);
                if (objMo37c != obj) {
                    j = jM5005n;
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                }
                return obj;
            } catch (qa1 e9) {
                e = e9;
                c0829wb.f38457l = str;
                c0829wb.f38458m = jM5005n;
                c0829wb.f38461p = 2;
                objMo37c = AbstractC0405kw.m6409a(e.f13224i, null, c0829wb);
                if (objMo37c != obj) {
                    j = jM5005n;
                    nq7Var2 = new nq7((InterfaceC0518ny) objMo37c);
                    jM5005n = j;
                    nq7Var = nq7Var2;
                }
                return obj;
            } catch (Exception e10) {
                e = e10;
                nq7Var = new nq7(new tk5(e));
            }
            nq7Var = new pq7(objMo37c);
            qo1 qo1Var5 = c0829wb.f27540j;
            qo1Var5.getClass();
            b04.m782t(qo1Var5);
            if (m12018h(jM5005n, str)) {
                return new nq7(sk5Var);
            }
            return nq7Var;
        } catch (CancellationException e11) {
            throw e11;
        }
    }
}
