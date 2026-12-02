package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fl1 {

    /* JADX INFO: renamed from: a */
    public static final ce5 f9552a;

    static {
        ir7 ir7Var = sc1.f32081e;
        int i = ir7Var.f28594c;
        cl1 cl1Var = new cl1(ir7Var, ir7Var, 1);
        int i2 = ir7Var.f28594c;
        lr5 lr5Var = sc1.f32100x;
        int i3 = (lr5Var.f28594c << 6) | i2;
        el1 el1Var = new el1(ir7Var, lr5Var, 0);
        int i4 = lr5Var.f28594c | (i2 << 6);
        el1 el1Var2 = new el1(lr5Var, ir7Var, 0);
        ce5 ce5Var = o04.f24623a;
        ce5 ce5Var2 = new ce5();
        ce5Var2.m1685i(i | (i << 6), cl1Var);
        ce5Var2.m1685i(i3, el1Var);
        ce5Var2.m1685i(i4, el1Var2);
        f9552a = ce5Var2;
    }
}
