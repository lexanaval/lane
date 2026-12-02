package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lq9 {

    /* JADX INFO: renamed from: b */
    public static final lq9 f20248b;

    /* JADX INFO: renamed from: a */
    public uu1 f20249a;

    static {
        lq9 lq9Var = new lq9();
        lq9Var.f20249a = null;
        f20248b = lq9Var;
    }

    /* JADX INFO: renamed from: a */
    public static uu1 m6968a(Context context) {
        uu1 uu1Var;
        lq9 lq9Var = f20248b;
        synchronized (lq9Var) {
            uu1Var = lq9Var.f20249a;
            if (uu1Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                uu1Var = new uu1(context);
                lq9Var.f20249a = uu1Var;
            }
        }
        return uu1Var;
    }
}
