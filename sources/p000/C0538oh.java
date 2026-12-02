package p000;

import android.graphics.Rect;
import android.view.autofill.AutofillId;

/* JADX INFO: renamed from: oh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0538oh extends jg0 implements jz2 {

    /* JADX INFO: renamed from: i */
    public final d65 f25373i;

    /* JADX INFO: renamed from: j */
    public final k38 f25374j;

    /* JADX INFO: renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC0429lj f25375k;

    /* JADX INFO: renamed from: l */
    public final vj7 f25376l;

    /* JADX INFO: renamed from: m */
    public final String f25377m;

    /* JADX INFO: renamed from: n */
    public final Rect f25378n = new Rect();

    /* JADX INFO: renamed from: o */
    public final AutofillId f25379o;

    /* JADX INFO: renamed from: p */
    public final de5 f25380p;

    /* JADX INFO: renamed from: q */
    public boolean f25381q;

    public C0538oh(d65 d65Var, k38 k38Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, vj7 vj7Var, String str) {
        this.f25373i = d65Var;
        this.f25374j = k38Var;
        this.f25375k = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f25376l = vj7Var;
        this.f25377m = str;
        viewTreeObserverOnGlobalLayoutListenerC0429lj.setImportantForAutofill(1);
        AutofillId autofillId = viewTreeObserverOnGlobalLayoutListenerC0429lj.getAutofillId();
        if (autofillId == null) {
            throw ov6.m8177e("Required value was null.");
        }
        this.f25379o = autofillId;
        this.f25380p = new de5();
    }

    @Override // p000.jz2
    /* JADX INFO: renamed from: a */
    public final void mo5907a(zz2 zz2Var, zz2 zz2Var2) {
        te4 te4VarM11355R;
        c38 c38VarM10254w;
        te4 te4VarM11355R2;
        c38 c38VarM10254w2;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f25375k;
        d65 d65Var = this.f25373i;
        if (zz2Var != null && (te4VarM11355R2 = C0823w5.m11355R(zz2Var)) != null && (c38VarM10254w2 = te4VarM11355R2.m10254w()) != null && dz0.m2643X(c38VarM10254w2)) {
            d65Var.m2257m().notifyViewExited(viewTreeObserverOnGlobalLayoutListenerC0429lj, te4VarM11355R2.f33841j);
        }
        if (zz2Var2 == null || (te4VarM11355R = C0823w5.m11355R(zz2Var2)) == null || (c38VarM10254w = te4VarM11355R.m10254w()) == null || !dz0.m2643X(c38VarM10254w)) {
            return;
        }
        int i = te4VarM11355R.f33841j;
        vj7 vj7Var = this.f25376l;
        te4 te4Var = (te4) vj7Var.f37181a.m7396b(i);
        if (te4Var == null || te4Var.f33846o == -4) {
            return;
        }
        C0950zl c0950zl = vj7Var.f37183c;
        int iM11039d = vj7Var.m11039d(te4Var);
        long[] jArr = (long[]) c0950zl.f43517k;
        long j = jArr[iM11039d];
        long j2 = jArr[iM11039d + 1];
        d65Var.m2257m().notifyViewEntered(viewTreeObserverOnGlobalLayoutListenerC0429lj, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }
}
