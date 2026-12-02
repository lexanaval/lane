package p000;

import android.view.ActionMode;
import android.view.View;

/* JADX INFO: renamed from: eq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0178eq implements fs8 {

    /* JADX INFO: renamed from: a */
    public final View f8181a;

    /* JADX INFO: renamed from: b */
    public final y73 f8182b;

    /* JADX INFO: renamed from: c */
    public final w73 f8183c;

    /* JADX INFO: renamed from: d */
    public final tf5 f8184d = new tf5();

    /* JADX INFO: renamed from: e */
    public final he8 f8185e = new he8(new C0954zp(this, (byte) 0));

    /* JADX INFO: renamed from: f */
    public final C0954zp f8186f = new C0954zp(this, (byte) 1);

    /* JADX INFO: renamed from: g */
    public final C0954zp f8187g = new C0954zp(this, (byte) 2);

    /* JADX INFO: renamed from: h */
    public ActionMode f8188h;

    /* JADX INFO: renamed from: i */
    public RunnableC0065bo f8189i;

    /* JADX INFO: renamed from: j */
    public Runnable f8190j;

    public C0178eq(View view, y73 y73Var, w73 w73Var) {
        this.f8181a = view;
        this.f8182b = y73Var;
        this.f8183c = w73Var;
    }

    @Override // p000.fs8
    /* JADX INFO: renamed from: a */
    public final Object mo3140a(vr8 vr8Var, zo8 zo8Var) {
        C0007a6 c0007a6 = new C0007a6(this, vr8Var, null, (byte) 2);
        tf5 tf5Var = this.f8184d;
        tf5Var.getClass();
        Object objM5370t = iz1.m5370t(new cd0(nf5.f23753i, tf5Var, c0007a6, null), zo8Var);
        return objM5370t == ap1.f1423i ? objM5370t : dc9.f5870a;
    }
}
