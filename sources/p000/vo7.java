package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vo7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ Context f37366A;

    /* JADX INFO: renamed from: m */
    public boolean f37367m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f37368n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ mp7 f37369o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ id0 f37370p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ qn4 f37371q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ it7 f37372r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0133dh f37373s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ C0552ov f37374t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ r42 f37375u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ C0249gn f37376v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ ck7 f37377w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ so1 f37378x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ff7 f37379y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ op7 f37380z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo7(C0133dh c0133dh, C0249gn c0249gn, C0552ov c0552ov, id0 id0Var, nn1 nn1Var, so1 so1Var, r42 r42Var, qn4 qn4Var, ff7 ff7Var, ck7 ck7Var, mp7 mp7Var, op7 op7Var, it7 it7Var, Context context) {
        super(2, nn1Var);
        this.f37369o = mp7Var;
        this.f37370p = id0Var;
        this.f37371q = qn4Var;
        this.f37372r = it7Var;
        this.f37373s = c0133dh;
        this.f37374t = c0552ov;
        this.f37375u = r42Var;
        this.f37376v = c0249gn;
        this.f37377w = ck7Var;
        this.f37378x = so1Var;
        this.f37379y = ff7Var;
        this.f37380z = op7Var;
        this.f37366A = context;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((vo7) mo6u((nn1) obj2, (np7) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        vo7 vo7Var = new vo7(this.f37373s, this.f37376v, this.f37374t, this.f37370p, nn1Var, this.f37378x, this.f37375u, this.f37371q, this.f37379y, this.f37377w, this.f37369o, this.f37380z, this.f37372r, this.f37366A);
        vo7Var.f37368n = obj;
        return vo7Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        np7 np7Var = (np7) this.f37368n;
        boolean z = this.f37367m;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (np7Var != null) {
            to7 to7Var = new to7(this.f37370p, this.f37371q, this.f37372r, np7Var, this.f37373s, this.f37374t, this.f37375u, this.f37376v, (byte) 0);
            uo7 uo7Var = new uo7(this.f37377w, this.f37378x, np7Var, to7Var, this.f37379y, this.f37380z, this.f37366A, null);
            this.f37368n = null;
            this.f37367m = true;
            Object objM7277a = this.f37369o.m7277a(np7Var, to7Var, uo7Var, this);
            ap1 ap1Var = ap1.f1423i;
            if (objM7277a == ap1Var) {
                return ap1Var;
            }
        }
        return dc9Var;
    }
}
