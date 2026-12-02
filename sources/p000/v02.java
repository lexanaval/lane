package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v02 implements qn3, zo1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36346i = 0;

    /* JADX INFO: renamed from: j */
    public final fp3 f36347j;

    /* JADX INFO: renamed from: k */
    public final ao3 f36348k;

    /* JADX INFO: renamed from: l */
    public final d93 f36349l;

    /* JADX INFO: renamed from: m */
    public final d93 f36350m;

    /* JADX INFO: renamed from: n */
    public final qo1 f36351n;

    /* JADX INFO: renamed from: o */
    public final nm3 f36352o;

    /* JADX INFO: renamed from: p */
    public final Object f36353p;

    /* JADX INFO: renamed from: q */
    public final bf3 f36354q;

    public v02(zv7 zv7Var, byte[] bArr, v02 v02Var) {
        ao3 ao3Var;
        this.f36352o = zv7Var;
        this.f36353p = bArr;
        this.f36347j = v02Var.m10861e();
        switch (v02Var.f36346i) {
            case 0:
                ao3Var = v02Var.f36348k;
                break;
            default:
                ao3Var = v02Var.f36348k;
                break;
        }
        this.f36348k = ao3Var;
        this.f36349l = v02Var.m10859c();
        this.f36350m = v02Var.m10860d();
        this.f36354q = v02Var.mo671a();
        this.f36351n = v02Var.mo672f();
    }

    /* JADX INFO: renamed from: H */
    public final nm3 m10857H() {
        byte b = this.f36346i;
        nm3 nm3Var = this.f36352o;
        switch (b) {
            case 0:
                return nm3Var;
            default:
                return (zv7) nm3Var;
        }
    }

    @Override // p000.qn3
    /* JADX INFO: renamed from: a */
    public final bf3 mo671a() {
        byte b = this.f36346i;
        bf3 bf3Var = this.f36354q;
        switch (b) {
            case 0:
                return (kr5) bf3Var;
            default:
                return bf3Var;
        }
    }

    /* JADX INFO: renamed from: b */
    public final n31 m10858b() {
        byte b = this.f36346i;
        Object obj = this.f36353p;
        switch (b) {
            case 0:
                return (n31) obj;
            default:
                return mr9.m7293a((byte[]) obj);
        }
    }

    /* JADX INFO: renamed from: c */
    public final d93 m10859c() {
        switch (this.f36346i) {
            case 0:
                break;
        }
        return this.f36349l;
    }

    /* JADX INFO: renamed from: d */
    public final d93 m10860d() {
        byte b = this.f36346i;
        return this.f36350m;
    }

    /* JADX INFO: renamed from: e */
    public final fp3 m10861e() {
        byte b = this.f36346i;
        return this.f36347j;
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        switch (this.f36346i) {
            case 0:
                break;
        }
        return this.f36351n;
    }

    public final String toString() {
        return "HttpResponse[" + m10857H().m7668d().getUrl() + ", " + m10861e() + ']';
    }

    public v02(nm3 nm3Var, po3 po3Var) {
        this.f36352o = nm3Var;
        this.f36351n = po3Var.f27581f;
        this.f36347j = po3Var.f27576a;
        this.f36348k = po3Var.f27579d;
        this.f36349l = po3Var.f27577b;
        this.f36350m = po3Var.f27582g;
        this.f36353p = po3Var.f27580e;
        this.f36354q = po3Var.f27578c;
    }
}
