package p000;

/* JADX INFO: renamed from: is */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0327is extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f15096j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0364js f15097k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f15098l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0327is(C0364js c0364js, long j, byte b) {
        super(1);
        this.f15096j = b;
        this.f15097k = c0364js;
        this.f15098l = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        ev2 ev2Var;
        byte b = this.f15096j;
        long j = 0;
        long j2 = this.f15098l;
        C0364js c0364js = this.f15097k;
        switch (b) {
            case 0:
                w79 w79Var = (w79) obj;
                if (!z14.m12812k(w79Var.mo6382b(), c0364js.f16726y.mo6382b())) {
                    jg8 jg8Var = (jg8) c0364js.f16726y.f18525d.m12116g(w79Var.mo6382b());
                    j2 = jg8Var != null ? ((x04) jg8Var.getValue()).f39501a : 0L;
                } else if (!x04.m11749a(c0364js.f16723F, -9223372034707292160L)) {
                    j2 = c0364js.f16723F;
                }
                jg8 jg8Var2 = (jg8) c0364js.f16726y.f18525d.m12116g(w79Var.mo6383d());
                j = jg8Var2 != null ? ((x04) jg8Var2.getValue()).f39501a : 0L;
                rb8 rb8Var = (rb8) c0364js.f16725x.getValue();
                return (rb8Var == null || (ev2Var = (ev2) rb8Var.f30272b.mo5o(new x04(j2), new x04(j))) == null) ? x11.m11775L(0.0f, 400.0f, null, 5) : ev2Var;
            default:
                if (z14.m12812k(obj, c0364js.f16726y.mo6382b())) {
                    j = x04.m11749a(c0364js.f16723F, -9223372034707292160L) ? j2 : c0364js.f16723F;
                } else {
                    jg8 jg8Var3 = (jg8) c0364js.f16726y.f18525d.m12116g(obj);
                    if (jg8Var3 != null) {
                        j = ((x04) jg8Var3.getValue()).f39501a;
                    }
                }
                return new x04(j);
        }
    }
}
