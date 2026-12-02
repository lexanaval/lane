package p000;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: in */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0322in implements zo1 {

    /* JADX INFO: renamed from: i */
    public final View f14873i;

    /* JADX INFO: renamed from: j */
    public final iw8 f14874j;

    /* JADX INFO: renamed from: k */
    public final zo1 f14875k;

    /* JADX INFO: renamed from: l */
    public final AtomicReference f14876l = new AtomicReference(null);

    public C0322in(View view, iw8 iw8Var, zo1 zo1Var) {
        this.f14873i = view;
        this.f14874j = iw8Var;
        this.f14875k = zo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final void m5219a(d56 d56Var, pn1 pn1Var) {
        C0286hn c0286hn;
        if (pn1Var instanceof C0286hn) {
            c0286hn = (C0286hn) pn1Var;
            int i = c0286hn.f13046n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0286hn.f13046n = i - Integer.MIN_VALUE;
            } else {
                c0286hn = new C0286hn(this, pn1Var);
            }
        } else {
            c0286hn = new C0286hn(this, pn1Var);
        }
        Object obj = c0286hn.f13044l;
        int i2 = c0286hn.f13046n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            C0483n c0483n = new C0483n(d56Var, this, (byte) 4);
            nn1 nn1Var = null;
            C0520o c0520o = new C0520o(this, nn1Var, (byte) 6);
            c0286hn.f13046n = 1;
            if (iz1.m5370t(new zs0((Object) c0483n, (Object) this.f14876l, (Object) c0520o, nn1Var, (byte) 17), c0286hn) == ap1.f1423i) {
                return;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            yy4.m12769w(obj);
        }
        fr2.m3617p();
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: f */
    public final qo1 mo672f() {
        return this.f14875k.mo672f();
    }
}
