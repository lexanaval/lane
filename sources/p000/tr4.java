package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class tr4 extends gk9 {

    /* JADX INFO: renamed from: d */
    public static final y23 f34571d = new y23((byte) 1);

    /* JADX INFO: renamed from: b */
    public final jf8 f34572b = new jf8(0);

    /* JADX INFO: renamed from: c */
    public boolean f34573c = false;

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        jf8 jf8Var = this.f34572b;
        int iM5694e = jf8Var.m5694e();
        for (int i = 0; i < iM5694e; i++) {
            sr4 sr4Var = (sr4) jf8Var.m5695f(i);
            sz9 sz9Var = sr4Var.f32763l;
            sz9Var.m9970c();
            sz9Var.f33146c = true;
            xa1 xa1Var = sr4Var.f32765n;
            if (xa1Var != null) {
                sr4Var.mo3477g(xa1Var);
            }
            sr4 sr4Var2 = sz9Var.f33144a;
            if (sr4Var2 == null) {
                fr2.m3619r("No listener register");
                return;
            }
            if (sr4Var2 != sr4Var) {
                fr2.m3618q("Attempting to unregister the wrong listener");
                return;
            }
            sz9Var.f33144a = null;
            sz9Var.f33147d = true;
            sz9Var.f33145b = false;
            sz9Var.f33146c = false;
            sz9Var.f33148e = false;
        }
        int i2 = jf8Var.f16170l;
        Object[] objArr = jf8Var.f16169k;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        jf8Var.f16170l = 0;
        jf8Var.f16167i = false;
    }
}
