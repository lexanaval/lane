package p000;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bu6 {

    /* JADX INFO: renamed from: a */
    public final byte f3252a;

    /* JADX INFO: renamed from: b */
    public final w73 f3253b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f3254c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public int f3255d;

    /* JADX INFO: renamed from: e */
    public boolean f3256e;

    /* JADX INFO: renamed from: f */
    public final yk1[] f3257f;

    /* JADX INFO: renamed from: g */
    public final t38 f3258g;

    /* JADX INFO: renamed from: h */
    public final g00 f3259h;

    /* JADX WARN: Multi-variable type inference failed */
    public bu6(int i, w73 w73Var) {
        this.f3252a = i;
        this.f3253b = w73Var;
        this.f3257f = new yk1[i];
        int i2 = u38.f35058a;
        this.f3258g = new t38(i);
        this.f3259h = new g00(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public final Object m1321a(pn1 pn1Var) {
        zt6 zt6Var;
        g00 g00Var = this.f3259h;
        if (pn1Var instanceof zt6) {
            zt6Var = (zt6) pn1Var;
            int i = zt6Var.f43925n;
            if ((i & Integer.MIN_VALUE) != 0) {
                zt6Var.f43925n = i - Integer.MIN_VALUE;
            } else {
                zt6Var = new zt6(this, pn1Var);
            }
        } else {
            zt6Var = new zt6(this, pn1Var);
        }
        Object obj = zt6Var.f43923l;
        int i2 = zt6Var.f43925n;
        t38 t38Var = this.f3258g;
        if (i2 == 0) {
            yy4.m12769w(obj);
            zt6Var.f43925n = 1;
            Object objM9574a = t38Var.m9574a(zt6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM9574a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f3254c;
            reentrantLock.lock();
            try {
                if (this.f3256e) {
                    rq4.m9407y(21, "Connection pool is closed");
                    throw null;
                }
                if (g00Var.isEmpty() && this.f3255d < this.f3252a) {
                    yk1 yk1Var = new yk1((ku7) this.f3253b.mo240b());
                    yk1[] yk1VarArr = this.f3257f;
                    int i3 = this.f3255d;
                    this.f3255d = i3 + 1;
                    yk1VarArr[i3] = yk1Var;
                    g00Var.addLast(yk1Var);
                }
                yk1 yk1Var2 = (yk1) g00Var.removeLast();
                reentrantLock.unlock();
                return yk1Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            t38Var.m9576c();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:30:0x006b, B:32:0x006f, B:34:0x0075, B:38:0x007c), top: B:48:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:30:0x006b, B:32:0x006f, B:34:0x0075, B:38:0x007c), top: B:48:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007c A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #2 {all -> 0x007d, blocks: (B:30:0x006b, B:32:0x006f, B:34:0x0075, B:38:0x007c), top: B:48:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0058 -> B:25:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:24:0x0058
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m1322b(long r8, p000.aw0 r10, p000.nn1 r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p000.au6
            if (r0 == 0) goto L13
            r0 = r11
            au6 r0 = (p000.au6) r0
            int r1 = r0.f1699q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1699q = r1
            goto L18
        L13:
            au6 r0 = new au6
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f1697o
            int r1 = r0.f1699q
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r8 = r0.f1694l
            ck7 r10 = r0.f1696n
            aw0 r1 = r0.f1695m
            p000.yy4.m12769w(r11)     // Catch: java.lang.Throwable -> L2c
            goto L5a
        L2c:
            r11 = move-exception
            goto L66
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.fr2.m3619r(r7)
            return r3
        L34:
            p000.yy4.m12769w(r11)
        L37:
            ck7 r11 = new ck7
            r11.<init>()
            x42 r1 = new x42     // Catch: java.lang.Throwable -> L64
            r4 = 29
            r1.<init>(r11, r7, r3, r4)     // Catch: java.lang.Throwable -> L64
            r0.f1695m = r10     // Catch: java.lang.Throwable -> L64
            r0.f1696n = r11     // Catch: java.lang.Throwable -> L64
            r0.f1694l = r8     // Catch: java.lang.Throwable -> L64
            r0.f1699q = r2     // Catch: java.lang.Throwable -> L64
            long r4 = p000.C0860x5.m11842K(r8)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = p000.s05.m9500O(r4, r1, r0)     // Catch: java.lang.Throwable -> L64
            ap1 r4 = p000.ap1.f1423i
            if (r1 != r4) goto L58
            return r4
        L58:
            r1 = r10
            r10 = r11
        L5a:
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r3
            goto L6b
        L5f:
            r6 = r1
            r1 = r10
            r10 = r11
            r11 = r6
            goto L66
        L64:
            r1 = move-exception
            goto L5f
        L66:
            r6 = r11
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r6
        L6b:
            boolean r4 = r0 instanceof p000.nz8     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L73
            r10.mo240b()     // Catch: java.lang.Throwable -> L7d
            goto L7a
        L73:
            if (r0 != 0) goto L7c
            java.lang.Object r11 = r11.f4584i     // Catch: java.lang.Throwable -> L7d
            if (r11 == 0) goto L7a
            return r11
        L7a:
            r0 = r1
            goto L37
        L7c:
            throw r0     // Catch: java.lang.Throwable -> L7d
        L7d:
            r8 = move-exception
            java.lang.Object r9 = r11.f4584i
            yk1 r9 = (p000.yk1) r9
            if (r9 == 0) goto L87
            r7.m1325e(r9)
        L87:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.bu6.m1322b(long, aw0, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m1323c() {
        ReentrantLock reentrantLock = this.f3254c;
        reentrantLock.lock();
        try {
            this.f3256e = true;
            for (yk1 yk1Var : this.f3257f) {
                if (yk1Var != null) {
                    yk1Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1324d(StringBuilder sb) {
        g00 g00Var = this.f3259h;
        ReentrantLock reentrantLock = this.f3254c;
        reentrantLock.lock();
        try {
            bp4 bp4VarM13037p = zl5.m13037p();
            int i = g00Var.f10289k;
            for (int i2 = 0; i2 < i; i2++) {
                bp4VarM13037p.add(g00Var.get(i2));
            }
            bp4 bp4VarM13034m = zl5.m13034m(bp4VarM13037p);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + ((int) this.f3252a) + ", ");
            sb.append("permits=" + Math.max(t00.f33165a.getIntVolatile(this.f3258g, s38.f31521n), 0) + ", ");
            sb.append("queue=(size=" + bp4VarM13034m.mo526a() + ")[" + xb1.m12066q0(bp4VarM13034m, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            yk1[] yk1VarArr = this.f3257f;
            int length = yk1VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                yk1 yk1Var = yk1VarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(yk1Var != null ? yk1Var.f41979i.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (yk1Var != null) {
                    yk1Var.m12658i(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1325e(yk1 yk1Var) {
        ReentrantLock reentrantLock = this.f3254c;
        reentrantLock.lock();
        try {
            this.f3259h.addLast(yk1Var);
            reentrantLock.unlock();
            this.f3258g.m9576c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
