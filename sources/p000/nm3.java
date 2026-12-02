package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class nm3 implements zo1 {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f24054l;

    /* JADX INFO: renamed from: m */
    public static final i90 f24055m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ long f24056n;

    /* JADX INFO: renamed from: i */
    public final km3 f24057i;

    /* JADX INFO: renamed from: j */
    public go3 f24058j;

    /* JADX INFO: renamed from: k */
    public v02 f24059k;
    private volatile /* synthetic */ int received = 0;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(Object.class);
        try {
            r99VarM3568c = fk7.m3568c(Object.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f24055m = new i90("CustomResponse", new n99(p91VarM3566a, r99VarM3568c));
        f24054l = AtomicIntegerFieldUpdater.newUpdater(nm3.class, "received");
        f24056n = t00.f33165a.objectFieldOffset(nm3.class.getDeclaredField("received"));
    }

    public nm3(km3 km3Var) {
        this.f24057i = km3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m7665a(n99 n99Var, nn1 nn1Var) {
        lm3 lm3Var;
        if (nn1Var instanceof lm3) {
            lm3Var = (lm3) nn1Var;
            int i = lm3Var.f20051n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lm3Var.f20051n = i - Integer.MIN_VALUE;
            } else {
                lm3Var = new lm3(this, nn1Var);
            }
        } else {
            lm3Var = new lm3(this, nn1Var);
        }
        Object objM7666b = lm3Var.f20049l;
        int i2 = lm3Var.f20051n;
        if (i2 == 0) {
            yy4.m12769w(objM7666b);
            lm3Var.f20051n = 1;
            objM7666b = m7666b(n99Var, lm3Var);
            Object obj = ap1.f1423i;
            if (objM7666b == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM7666b);
        }
        objM7666b.getClass();
        return objM7666b;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[Catch: all -> 0x00fd, TRY_LEAVE, TryCatch #4 {all -> 0x00fd, blocks: (B:50:0x00ca, B:54:0x00d9, B:57:0x00e5, B:58:0x00f8, B:47:0x00b6, B:38:0x0092, B:39:0x0097, B:42:0x009c, B:44:0x00a8), top: B:74:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        if (r14 == r5) goto L49;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m7666b(p000.n99 r13, p000.nn1 r14) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.nm3.m7666b(n99, nn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public boolean mo7667c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final go3 m7668d() {
        go3 go3Var = this.f24058j;
        if (go3Var != null) {
            return go3Var;
        }
        z14.m12800N("request");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final v02 m7669e() {
        v02 v02Var = this.f24059k;
        if (v02Var != null) {
            return v02Var;
        }
        z14.m12800N("response");
        throw null;
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return m7669e().mo672f();
    }

    public final xj1 getAttributes() {
        return m7668d().getAttributes();
    }

    public final String toString() {
        return "HttpClientCall[" + m7668d().getUrl() + ", " + m7669e().m10861e() + ']';
    }
}
