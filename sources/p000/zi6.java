package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zi6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public xf5 f43433m;

    /* JADX INFO: renamed from: n */
    public bj6 f43434n;

    /* JADX INFO: renamed from: o */
    public ni6 f43435o;

    /* JADX INFO: renamed from: p */
    public Object f43436p;

    /* JADX INFO: renamed from: q */
    public List f43437q;

    /* JADX INFO: renamed from: r */
    public fj6 f43438r;

    /* JADX INFO: renamed from: s */
    public byte f43439s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ bj6 f43440t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ni6 f43441u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ za4 f43442v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ List f43443w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi6(bj6 bj6Var, ni6 ni6Var, za4 za4Var, List list, nn1 nn1Var) {
        super(2, nn1Var);
        this.f43440t = bj6Var;
        this.f43441u = ni6Var;
        this.f43442v = za4Var;
        this.f43443w = list;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zi6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new zi6(this.f43440t, this.f43441u, this.f43442v, this.f43443w, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ba A[Catch: all -> 0x0140, LOOP:0: B:37:0x00b4->B:39:0x00ba, LOOP_END, TryCatch #0 {all -> 0x0140, blocks: (B:30:0x0087, B:32:0x0099, B:34:0x009d, B:36:0x00a5, B:37:0x00b4, B:39:0x00ba, B:40:0x00c8, B:42:0x00ce, B:51:0x00f1, B:53:0x00fe, B:44:0x00d4, B:45:0x00d8, B:47:0x00de), top: B:77:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:30:0x0087, B:32:0x0099, B:34:0x009d, B:36:0x00a5, B:37:0x00b4, B:39:0x00ba, B:40:0x00c8, B:42:0x00ce, B:51:0x00f1, B:53:0x00fe, B:44:0x00d4, B:45:0x00d8, B:47:0x00de), top: B:77:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00de A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:30:0x0087, B:32:0x0099, B:34:0x009d, B:36:0x00a5, B:37:0x00b4, B:39:0x00ba, B:40:0x00c8, B:42:0x00ce, B:51:0x00f1, B:53:0x00fe, B:44:0x00d4, B:45:0x00d8, B:47:0x00de), top: B:77:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe A[Catch: all -> 0x0140, TRY_LEAVE, TryCatch #0 {all -> 0x0140, blocks: (B:30:0x0087, B:32:0x0099, B:34:0x009d, B:36:0x00a5, B:37:0x00b4, B:39:0x00ba, B:40:0x00c8, B:42:0x00ce, B:51:0x00f1, B:53:0x00fe, B:44:0x00d4, B:45:0x00d8, B:47:0x00de), top: B:77:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130 A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #4 {all -> 0x013b, blocks: (B:57:0x0122, B:59:0x0130), top: B:81:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:1: B:45:0x00d8->B:89:?, LOOP_END, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        Object objM1198h;
        za4 za4Var;
        xf5 xf5Var;
        List list;
        Object obj2;
        xf5 xf5Var2;
        String strM2084u;
        fj6 fj6Var;
        za4 za4Var2;
        HashSet hashSet;
        Iterator it;
        Iterator it2;
        boolean z;
        fj6 fj6Var2;
        ts7 ts7Var;
        String str;
        ni6 ni6Var;
        bj6 bj6Var;
        String str2;
        fj6 fj6Var3;
        byte b = this.f43439s;
        dc9 dc9Var = dc9.f5870a;
        ni6 ni6Var2 = this.f43441u;
        bj6 bj6Var2 = this.f43440t;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                if (bj6Var2.m1192a(ni6Var2)) {
                    this.f43439s = (byte) 1;
                    objM1198h = bj6Var2.m1198h(ni6Var2, this);
                    if (objM1198h != ap1Var) {
                    }
                    return ap1Var;
                }
                return dc9Var;
            }
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fj6Var3 = this.f43438r;
                    str2 = (String) this.f43436p;
                    ni6Var = this.f43435o;
                    bj6Var = this.f43434n;
                    xf5Var2 = this.f43433m;
                    try {
                        yy4.m12769w(obj);
                        try {
                            qo1 qo1Var = this.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (bj6Var.m1192a(ni6Var)) {
                                bj6Var.f2757u.put(str2, fj6Var3);
                                bj6Var.m1203m();
                            }
                            xf5Var = xf5Var2;
                            xf5Var.mo11013g(null);
                            return dc9Var;
                        } catch (Throwable th) {
                            th = th;
                            obj2 = null;
                            xf5Var2.mo11013g(obj2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = null;
                        xf5Var2.mo11013g(obj2);
                        throw th;
                    }
                }
                list = this.f43437q;
                za4Var = (za4) this.f43436p;
                ni6Var2 = this.f43435o;
                bj6Var2 = this.f43434n;
                xf5Var = this.f43433m;
                yy4.m12769w(obj);
                try {
                    if (bj6Var2.m1192a(ni6Var2)) {
                        try {
                            strM2084u = cr4.m2084u(cr4.m2062A(za4Var), za4Var);
                            fj6Var = (fj6) bj6Var2.f2757u.get(strM2084u);
                            if (fj6Var != null && (za4Var2 = fj6Var.f9517c) != null && za4Var.f43082k >= za4Var2.f43082k) {
                                List listM2079p = cr4.m2079p(fj6Var.f9516b, za4Var, list);
                                hashSet = new HashSet();
                                it = listM2079p.iterator();
                                while (it.hasNext()) {
                                    hashSet.add(lq4.m6950j((j39) it.next()));
                                }
                                za4 za4VarM8912o = qr4.m8912o(za4Var);
                                if (list == null || !list.isEmpty()) {
                                    it2 = list.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        if (!hashSet.contains(lq4.m6950j((j39) it2.next()))) {
                                            z = false;
                                            break;
                                        }
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                                fj6Var2 = new fj6(fj6Var.f9515a, listM2079p, za4VarM8912o, z);
                                if (!fj6Var.equals(fj6Var2)) {
                                    ts7Var = bj6Var2.f2740d;
                                    t07 t07Var = ni6Var2.f23882a;
                                    t07Var.getClass();
                                    str = t07Var.f33186c;
                                    this.f43433m = xf5Var;
                                    this.f43434n = bj6Var2;
                                    this.f43435o = ni6Var2;
                                    this.f43436p = strM2084u;
                                    this.f43437q = null;
                                    this.f43438r = fj6Var2;
                                    this.f43439s = (byte) 3;
                                    if (ts7Var.m10361a(str, fj6Var2, this) != ap1Var) {
                                        ni6Var = ni6Var2;
                                        bj6Var = bj6Var2;
                                        xf5Var2 = xf5Var;
                                        str2 = strM2084u;
                                        fj6Var3 = fj6Var2;
                                        qo1 qo1Var2 = this.f27540j;
                                        qo1Var2.getClass();
                                        b04.m782t(qo1Var2);
                                        if (bj6Var.m1192a(ni6Var)) {
                                            bj6Var.f2757u.put(str2, fj6Var3);
                                            bj6Var.m1203m();
                                        }
                                        xf5Var = xf5Var2;
                                    }
                                    return ap1Var;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            xf5Var2 = xf5Var;
                            obj2 = null;
                            xf5Var2.mo11013g(obj2);
                            throw th;
                        }
                    }
                    xf5Var.mo11013g(null);
                    return dc9Var;
                } catch (Throwable th4) {
                    th = th4;
                    obj2 = null;
                    xf5Var2 = xf5Var;
                    xf5Var2.mo11013g(obj2);
                    throw th;
                }
            }
            yy4.m12769w(obj);
            objM1198h = obj;
            if (((Boolean) objM1198h).booleanValue()) {
                xf5 xf5Var3 = bj6Var2.f2756t;
                za4 za4Var3 = this.f43442v;
                List list2 = this.f43443w;
                this.f43433m = xf5Var3;
                this.f43434n = bj6Var2;
                this.f43435o = ni6Var2;
                this.f43436p = za4Var3;
                this.f43437q = list2;
                this.f43439s = (byte) 2;
                if (xf5Var3.mo11012f(this) != ap1Var) {
                    za4Var = za4Var3;
                    xf5Var = xf5Var3;
                    list = list2;
                    if (bj6Var2.m1192a(ni6Var2)) {
                        strM2084u = cr4.m2084u(cr4.m2062A(za4Var), za4Var);
                        fj6Var = (fj6) bj6Var2.f2757u.get(strM2084u);
                        if (fj6Var != null) {
                            List listM2079p2 = cr4.m2079p(fj6Var.f9516b, za4Var, list);
                            hashSet = new HashSet();
                            it = listM2079p2.iterator();
                            while (it.hasNext()) {
                                hashSet.add(lq4.m6950j((j39) it.next()));
                            }
                            za4 za4VarM8912o2 = qr4.m8912o(za4Var);
                            if (list == null) {
                                it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    if (!hashSet.contains(lq4.m6950j((j39) it2.next()))) {
                                        z = false;
                                        break;
                                    }
                                }
                            } else {
                                it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    if (!hashSet.contains(lq4.m6950j((j39) it2.next()))) {
                                        z = false;
                                        break;
                                    }
                                }
                            }
                            fj6Var2 = new fj6(fj6Var.f9515a, listM2079p2, za4VarM8912o2, z);
                            if (!fj6Var.equals(fj6Var2)) {
                                ts7Var = bj6Var2.f2740d;
                                t07 t07Var2 = ni6Var2.f23882a;
                                t07Var2.getClass();
                                str = t07Var2.f33186c;
                                this.f43433m = xf5Var;
                                this.f43434n = bj6Var2;
                                this.f43435o = ni6Var2;
                                this.f43436p = strM2084u;
                                this.f43437q = null;
                                this.f43438r = fj6Var2;
                                this.f43439s = (byte) 3;
                                if (ts7Var.m10361a(str, fj6Var2, this) != ap1Var) {
                                    ni6Var = ni6Var2;
                                    bj6Var = bj6Var2;
                                    xf5Var2 = xf5Var;
                                    str2 = strM2084u;
                                    fj6Var3 = fj6Var2;
                                    qo1 qo1Var3 = this.f27540j;
                                    qo1Var3.getClass();
                                    b04.m782t(qo1Var3);
                                    if (bj6Var.m1192a(ni6Var)) {
                                        bj6Var.f2757u.put(str2, fj6Var3);
                                        bj6Var.m1203m();
                                    }
                                    xf5Var = xf5Var2;
                                }
                            }
                        }
                    }
                    xf5Var.mo11013g(null);
                    return dc9Var;
                }
                return ap1Var;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return dc9Var;
    }
}
