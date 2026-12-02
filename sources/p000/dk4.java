package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dk4 {

    /* JADX INFO: renamed from: a */
    public final C0866xb f6290a;

    /* JADX INFO: renamed from: b */
    public final l86 f6291b;

    public dk4(C0866xb c0866xb, l86 l86Var) {
        c0866xb.getClass();
        l86Var.getClass();
        this.f6290a = c0866xb;
        this.f6291b = l86Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0094 -> B:30:0x0096). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m2414a(p000.um4 r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.dk4.m2414a(um4, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final Object m2415b(um4 um4Var, pn1 pn1Var) {
        if (um4Var.f35875a != uk4.f35816k || nl8.m7654p0(um4Var.f35876b)) {
            return new nq7(new pk5(400, "Library item is not an album", null, null, 12));
        }
        return C0866xb.m12011c(this.f6290a, um4Var.f35876b, 0, 0, false, pn1Var, 14);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m2416c(um4 um4Var, pn1 pn1Var) {
        bk4 bk4Var;
        Object next;
        Object next2;
        String str;
        if (pn1Var instanceof bk4) {
            bk4Var = (bk4) pn1Var;
            int i = bk4Var.f2791n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bk4Var.f2791n = i - Integer.MIN_VALUE;
            } else {
                bk4Var = new bk4(this, pn1Var);
            }
        } else {
            bk4Var = new bk4(this, pn1Var);
        }
        Object objM2415b = bk4Var.f2789l;
        int i2 = bk4Var.f2791n;
        if (i2 == 0) {
            yy4.m12769w(objM2415b);
            bk4Var.f2791n = 1;
            objM2415b = m2415b(um4Var, bk4Var);
            Object obj = ap1.f1423i;
            if (objM2415b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2415b);
        }
        qq7 qq7Var = (qq7) objM2415b;
        if (!(qq7Var instanceof nq7)) {
            if (!(qq7Var instanceof pq7)) {
                fr2.m3615n();
                return null;
            }
            za4 za4Var = (za4) ((pq7) qq7Var).f27693a;
            Iterator it = za4Var.f43078g.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (nl8.m7654p0((String) next));
            String str2 = (String) next;
            Iterator it2 = za4Var.f43085n.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!z14.m12812k(((C0568pa) next2).f26978a, str2));
            C0568pa c0568pa = (C0568pa) next2;
            if (c0568pa == null) {
                c0568pa = (C0568pa) xb1.m12060k0(za4Var.f43085n);
            }
            if (c0568pa != null && (str = c0568pa.f26980c) != null && !nl8.m7654p0(str)) {
                return str;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2417d(um4 um4Var, pn1 pn1Var) {
        ck4 ck4Var;
        Object next;
        Object next2;
        if (pn1Var instanceof ck4) {
            ck4Var = (ck4) pn1Var;
            int i = ck4Var.f4573n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ck4Var.f4573n = i - Integer.MIN_VALUE;
            } else {
                ck4Var = new ck4(this, pn1Var);
            }
        } else {
            ck4Var = new ck4(this, pn1Var);
        }
        Object objM2415b = ck4Var.f4571l;
        int i2 = ck4Var.f4573n;
        String str = null;
        if (i2 == 0) {
            yy4.m12769w(objM2415b);
            ck4Var.f4573n = 1;
            objM2415b = m2415b(um4Var, ck4Var);
            Object obj = ap1.f1423i;
            if (objM2415b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM2415b);
        }
        qq7 qq7Var = (qq7) objM2415b;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        if (!(qq7Var instanceof pq7)) {
            fr2.m3615n();
            return null;
        }
        za4 za4Var = (za4) ((pq7) qq7Var).f27693a;
        Iterator it = za4Var.f43078g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (nl8.m7654p0((String) next));
        String str2 = (String) next;
        if (str2 == null) {
            Iterator it2 = za4Var.f43085n.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (nl8.m7654p0(((C0568pa) next2).f26978a));
            C0568pa c0568pa = (C0568pa) next2;
            if (c0568pa != null) {
                str = c0568pa.f26978a;
            }
        } else {
            str = str2;
        }
        return new pq7(str);
    }
}
