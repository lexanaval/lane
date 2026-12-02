package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uq8 {

    /* JADX INFO: renamed from: a */
    public kt2[] f36030a;

    /* JADX INFO: renamed from: b */
    public boolean f36031b;

    /* JADX INFO: renamed from: c */
    public char f36032c;

    /* JADX INFO: renamed from: d */
    public Object f36033d;

    /* JADX INFO: renamed from: b */
    public static uq8 m10788b() {
        uq8 uq8Var = new uq8();
        uq8Var.f36031b = true;
        uq8Var.f36032c = (char) 0;
        return uq8Var;
    }

    /* JADX INFO: renamed from: a */
    public final uq8 m10789a() {
        tt4.m10382h("execute parameter required", ((fm7) this.f36033d) != null);
        kt2[] kt2VarArr = this.f36030a;
        boolean z = this.f36031b;
        char c = this.f36032c;
        uq8 uq8Var = new uq8();
        uq8Var.f36033d = this;
        uq8Var.f36030a = kt2VarArr;
        boolean z2 = false;
        if (kt2VarArr != null && z) {
            z2 = true;
        }
        uq8Var.f36031b = z2;
        uq8Var.f36032c = c;
        return uq8Var;
    }
}
