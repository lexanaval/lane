package p000;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: lq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0436lq extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f20207m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f20208n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bf5 f20209o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ p79 f20210p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ uw8 f20211q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ dz3 f20212r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0322in f20213s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ zr3 f20214t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ vx7 f20215u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ft8 f20216v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ zj9 f20217w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ gt8 f20218x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0436lq(bf5 bf5Var, p79 p79Var, uw8 uw8Var, dz3 dz3Var, C0322in c0322in, zr3 zr3Var, vx7 vx7Var, ft8 ft8Var, zj9 zj9Var, gt8 gt8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20209o = bf5Var;
        this.f20210p = p79Var;
        this.f20211q = uw8Var;
        this.f20212r = dz3Var;
        this.f20213s = c0322in;
        this.f20214t = zr3Var;
        this.f20215u = vx7Var;
        this.f20216v = ft8Var;
        this.f20217w = zj9Var;
        this.f20218x = gt8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        ((C0436lq) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
        return ap1.f1423i;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        C0436lq c0436lq = new C0436lq(this.f20209o, this.f20210p, this.f20211q, this.f20212r, this.f20213s, this.f20214t, this.f20215u, this.f20216v, this.f20217w, this.f20218x, nn1Var);
        c0436lq.f20208n = obj;
        return c0436lq;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f20207m;
        nn1 nn1Var = null;
        if (z) {
            if (z) {
                throw ov6.m8176d(obj);
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        zo1 zo1Var = (zo1) this.f20208n;
        p79 p79Var = this.f20210p;
        final dz3 dz3Var = this.f20212r;
        e65.m2776G(zo1Var, null, cp1.f4897l, new C0520o(p79Var, dz3Var, nn1Var, (byte) 10), 1);
        bf5 bf5Var = this.f20209o;
        if (bf5Var != null) {
            e65.m2776G(zo1Var, null, null, new C0092cf(bf5Var, dz3Var, nn1Var, (byte) 4), 3);
        }
        final fu1 fu1Var = new fu1(p79Var, this.f20211q, dz3Var, zo1Var);
        final p79 p79Var2 = this.f20210p;
        final zr3 zr3Var = this.f20214t;
        final vx7 vx7Var = this.f20215u;
        final uw8 uw8Var = this.f20211q;
        final ft8 ft8Var = this.f20216v;
        final zj9 zj9Var = this.f20217w;
        final gt8 gt8Var = this.f20218x;
        d56 d56Var = new d56() { // from class: jq
            @Override // p000.d56
            /* JADX INFO: renamed from: a */
            public final InputConnection mo2234a(EditorInfo editorInfo) {
                p79 p79Var3 = p79Var2;
                C0288hp c0288hp = new C0288hp(new y3a(p79Var3), p79Var3, dz3Var, vx7Var, fu1Var, uw8Var, ft8Var, zj9Var, gt8Var);
                ds7.m2480V(editorInfo, p79Var3.m8327d(), p79Var3.m8327d().f37528l, zr3Var);
                return new vg8(c0288hp, editorInfo);
            }
        };
        this.f20207m = true;
        this.f20213s.m5219a(d56Var, this);
        return ap1.f1423i;
    }
}
