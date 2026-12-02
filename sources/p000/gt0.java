package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gt0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public Object f11768m;

    /* JADX INFO: renamed from: n */
    public Object f11769n;

    /* JADX INFO: renamed from: o */
    public zt0 f11770o;

    /* JADX INFO: renamed from: p */
    public String f11771p;

    /* JADX INFO: renamed from: q */
    public boolean f11772q;

    /* JADX INFO: renamed from: r */
    public long f11773r;

    /* JADX INFO: renamed from: s */
    public byte f11774s;

    /* JADX INFO: renamed from: t */
    public /* synthetic */ Object f11775t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ zt0 f11776u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String f11777v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String f11778w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt0(zt0 zt0Var, String str, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f11776u = zt0Var;
        this.f11777v = str;
        this.f11778w = str2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((gt0) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        gt0 gt0Var = new gt0(this.f11776u, this.f11777v, this.f11778w, nn1Var);
        gt0Var.f11775t = obj;
        return gt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:42:0x011f A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x012a A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0132 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0145 A[Catch: all -> 0x01a0, LOOP:0: B:48:0x013d->B:50:0x0145, LOOP_END, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015b A[Catch: all -> 0x01a0, LOOP:1: B:52:0x0153->B:54:0x015b, LOOP_END, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0172 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0185 A[Catch: all -> 0x01a0, LOOP:2: B:58:0x017f->B:60:0x0185, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:40:0x0110, B:42:0x011f, B:44:0x012a, B:46:0x0132, B:47:0x0137, B:48:0x013d, B:50:0x0145, B:51:0x0150, B:52:0x0153, B:54:0x015b, B:55:0x016c, B:57:0x0172, B:58:0x017f, B:60:0x0185), top: B:74:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a5 A[RETURN] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str;
        zt0 zt0Var;
        vf5 vf5Var;
        String str2;
        boolean z;
        zt0 zt0Var2;
        vf5 vf5Var2;
        long j;
        Object objM13125o;
        boolean z2;
        qq7 qq7Var;
        qq7 qq7Var2;
        long j2;
        LinkedHashMap linkedHashMap;
        String str3;
        Set linkedHashSet;
        zt0 zt0Var3 = this.f11776u;
        vf5 vf5Var3 = zt0Var3.f43880f;
        t07 t07Var = (t07) this.f11775t;
        byte b = this.f11774s;
        String str4 = this.f11778w;
        boolean zContains = true;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            this.f11775t = t07Var;
            this.f11768m = vf5Var3;
            str = this.f11777v;
            this.f11769n = str;
            this.f11770o = zt0Var3;
            this.f11771p = str4;
            this.f11774s = (byte) 1;
            if (vf5Var3.mo11012f(this) != ap1Var) {
                zt0Var = zt0Var3;
                vf5Var = vf5Var3;
                str2 = str4;
            }
            return ap1Var;
        }
        if (b == 1) {
            str2 = this.f11771p;
            zt0Var = this.f11770o;
            str = (String) this.f11769n;
            vf5Var = (vf5) this.f11768m;
            yy4.m12769w(obj);
        } else {
            if (b == 2) {
                boolean z3 = this.f11772q;
                zt0Var2 = (zt0) this.f11769n;
                vf5Var2 = (vf5) this.f11768m;
                yy4.m12769w(obj);
                z = z3;
                try {
                    long j3 = zt0Var2.f43885k;
                    vf5Var2.mo11013g(null);
                    j = j3;
                    ft0 ft0Var = new ft0(this.f11778w, zt0Var3, this.f11777v, t07Var, null, (byte) 0);
                    us0 us0Var = new us0((byte) 2, zt0Var3, null, str4);
                    this.f11775t = t07Var;
                    this.f11768m = null;
                    this.f11769n = null;
                    this.f11772q = z;
                    this.f11773r = j;
                    this.f11774s = (byte) 3;
                    objM13125o = zt0.m13125o(zt0Var3, t07Var, ft0Var, us0Var, this);
                    if (objM13125o != ap1Var) {
                        z2 = z;
                        qq7Var = (qq7) objM13125o;
                        if (!(qq7Var instanceof pq7)) {
                            return qq7Var;
                        }
                        this.f11775t = t07Var;
                        this.f11768m = qq7Var;
                        this.f11769n = vf5Var3;
                        this.f11770o = zt0Var3;
                        this.f11771p = str4;
                        this.f11772q = z2;
                        this.f11773r = j;
                        this.f11774s = (byte) 4;
                        if (vf5Var3.mo11012f(this) != ap1Var) {
                            qq7Var2 = qq7Var;
                            j2 = j;
                        }
                    }
                    return ap1Var;
                } catch (Throwable th) {
                    vf5Var2.mo11013g(null);
                    throw th;
                }
            }
            if (b == 3) {
                long j4 = this.f11773r;
                z2 = this.f11772q;
                yy4.m12769w(obj);
                j = j4;
                objM13125o = obj;
                qq7Var = (qq7) objM13125o;
                if (!(qq7Var instanceof pq7)) {
                    return qq7Var;
                }
                this.f11775t = t07Var;
                this.f11768m = qq7Var;
                this.f11769n = vf5Var3;
                this.f11770o = zt0Var3;
                this.f11771p = str4;
                this.f11772q = z2;
                this.f11773r = j;
                this.f11774s = (byte) 4;
                if (vf5Var3.mo11012f(this) != ap1Var) {
                    qq7Var2 = qq7Var;
                    j2 = j;
                }
                return ap1Var;
            }
            if (b != 4) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = this.f11773r;
            str4 = this.f11771p;
            zt0Var3 = this.f11770o;
            vf5Var3 = (vf5) this.f11769n;
            qq7Var2 = (qq7) this.f11768m;
            yy4.m12769w(obj);
        }
        try {
            xk7 xk7Var = zt0.f43874x;
            zt0Var3.m13138q();
            linkedHashMap = zt0Var3.f43887m;
            if (z14.m12812k(zt0Var3.f43894t, t07Var)) {
                str3 = ((yn0) ((pq7) qq7Var2).f27693a).f42089b;
                if (str3 != null) {
                    linkedHashSet = (Set) linkedHashMap.remove(str4);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                    }
                    linkedHashSet.remove(str3);
                    linkedHashSet.add(str3);
                    while (linkedHashSet.size() > 256) {
                        linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                    }
                    linkedHashMap.put(str4, linkedHashSet);
                    while (linkedHashMap.size() > 32) {
                        Set setKeySet = linkedHashMap.keySet();
                        setKeySet.getClass();
                        linkedHashMap.remove(xb1.m12057h0(setKeySet));
                    }
                }
                if (zt0Var3.f43885k == j2) {
                    for (yp0 yp0Var : ((yn0) ((pq7) qq7Var2).f27693a).f42088a) {
                        zt0Var3.m13136n(zt0Var3.f43883i, new qs0(str4, yp0Var.f42175a.f37393a), yp0Var, 128);
                    }
                }
            }
            return qq7Var2;
        } finally {
            vf5Var3.mo11013g(null);
        }
        if (str != null) {
            try {
                Set set = (Set) zt0Var.f43887m.remove(str2);
                if (set != null) {
                    zt0Var.f43887m.put(str2, set);
                    zContains = set.contains(str);
                } else {
                    zContains = false;
                }
            } catch (Throwable th2) {
                vf5Var.mo11013g(null);
                throw th2;
            }
        }
        vf5Var.mo11013g(null);
        if (!zContains) {
            return new nq7(new vo0(400, "INVALID_BADGE_CURSOR"));
        }
        this.f11775t = t07Var;
        this.f11768m = vf5Var3;
        this.f11769n = zt0Var3;
        this.f11770o = null;
        this.f11771p = null;
        this.f11772q = zContains;
        this.f11774s = (byte) 2;
        if (vf5Var3.mo11012f(this) != ap1Var) {
            z = zContains;
            zt0Var2 = zt0Var3;
            vf5Var2 = vf5Var3;
            long j5 = zt0Var2.f43885k;
            vf5Var2.mo11013g(null);
            j = j5;
            ft0 ft0Var2 = new ft0(this.f11778w, zt0Var3, this.f11777v, t07Var, null, (byte) 0);
            us0 us0Var2 = new us0((byte) 2, zt0Var3, null, str4);
            this.f11775t = t07Var;
            this.f11768m = null;
            this.f11769n = null;
            this.f11772q = z;
            this.f11773r = j;
            this.f11774s = (byte) 3;
            objM13125o = zt0.m13125o(zt0Var3, t07Var, ft0Var2, us0Var2, this);
            if (objM13125o != ap1Var) {
                z2 = z;
                qq7Var = (qq7) objM13125o;
                if (!(qq7Var instanceof pq7)) {
                    return qq7Var;
                }
                this.f11775t = t07Var;
                this.f11768m = qq7Var;
                this.f11769n = vf5Var3;
                this.f11770o = zt0Var3;
                this.f11771p = str4;
                this.f11772q = z2;
                this.f11773r = j;
                this.f11774s = (byte) 4;
                if (vf5Var3.mo11012f(this) != ap1Var) {
                    qq7Var2 = qq7Var;
                    j2 = j;
                    xk7 xk7Var2 = zt0.f43874x;
                    zt0Var3.m13138q();
                    linkedHashMap = zt0Var3.f43887m;
                    if (z14.m12812k(zt0Var3.f43894t, t07Var)) {
                        str3 = ((yn0) ((pq7) qq7Var2).f27693a).f42089b;
                        if (str3 != null) {
                            linkedHashSet = (Set) linkedHashMap.remove(str4);
                            if (linkedHashSet == null) {
                                linkedHashSet = new LinkedHashSet();
                            }
                            linkedHashSet.remove(str3);
                            linkedHashSet.add(str3);
                            while (linkedHashSet.size() > 256) {
                                linkedHashSet.remove(xb1.m12057h0(linkedHashSet));
                            }
                            linkedHashMap.put(str4, linkedHashSet);
                            while (linkedHashMap.size() > 32) {
                                Set setKeySet2 = linkedHashMap.keySet();
                                setKeySet2.getClass();
                                linkedHashMap.remove(xb1.m12057h0(setKeySet2));
                            }
                        }
                        if (zt0Var3.f43885k == j2) {
                            while (r1.hasNext()) {
                                zt0Var3.m13136n(zt0Var3.f43883i, new qs0(str4, yp0Var.f42175a.f37393a), yp0Var, 128);
                            }
                        }
                    }
                    return qq7Var2;
                }
            }
        }
        return ap1Var;
    }
}
