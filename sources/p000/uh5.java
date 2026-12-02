package p000;

import android.content.Context;
import android.content.Intent;
import com.skiy.lane.internal.C0103N;
import com.skiy.lane.player.NativeLaneMediaSessionService;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uh5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35671m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ wh5 f35672n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uh5(wh5 wh5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35671m = b;
        this.f35672n = wh5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws m90 {
        byte b = this.f35671m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((uh5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 1:
                return ((uh5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            case 2:
                return ((uh5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((uh5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35671m;
        wh5 wh5Var = this.f35672n;
        switch (b) {
            case 0:
                return new uh5(wh5Var, nn1Var, (byte) 0);
            case 1:
                return new uh5(wh5Var, nn1Var, (byte) 1);
            case 2:
                return new uh5(wh5Var, nn1Var, (byte) 2);
            default:
                return new uh5(wh5Var, nn1Var, (byte) 3);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws m90 {
        switch (this.f35671m) {
            case 0:
                yy4.m12769w(obj);
                dg5 dg5Var = this.f35672n.f38742a;
                if (C0103N.f4874a.b24(((C0432lm) dg5Var).m6890g()) == 0) {
                    return ((C0432lm) dg5Var).m6889f();
                }
                throw new m90(jd4.m5641b(mc4.f21949x1, new Object[0]));
            case 1:
                yy4.m12769w(obj);
                wh5 wh5Var = this.f35672n;
                boolean z = wh5Var.f38746e;
                dg5 dg5Var2 = wh5Var.f38742a;
                if (z) {
                    return ((C0432lm) dg5Var2).m6893l(wh5Var.m11518c());
                }
                long jM11518c = wh5Var.m11518c();
                C0432lm c0432lm = (C0432lm) dg5Var2;
                eh5 eh5VarM6893l = c0432lm.m6893l(jM11518c);
                C0358jn c0358jn = c0432lm.f20034i;
                boolean z2 = eh5VarM6893l.f7689b && c0358jn.f16459i;
                Long l = (Long) c0358jn.f16461k;
                if (z2 != (l != null && l.longValue() == jM11518c)) {
                    ((C0308i8) c0358jn.f16460j).mo5o(Long.valueOf(jM11518c), Boolean.valueOf(z2));
                    c0358jn.f16461k = z2 ? Long.valueOf(jM11518c) : null;
                }
                return eh5VarM6893l;
            case 2:
                yy4.m12769w(obj);
                return ((C0432lm) this.f35672n.f38742a).m6889f();
            default:
                yy4.m12769w(obj);
                C0543om c0543om = this.f35672n.f38766y;
                if (!c0543om.f25867k) {
                    c0543om.f25867k = true;
                    C0433ln c0433ln = c0543om.f25858b;
                    if (c0433ln != null) {
                        c0433ln.f20072d.m7180l(null);
                    }
                    if (!c0543om.f25859c) {
                        c0543om.f25869m = false;
                        Context context = c0543om.f25860d;
                        context.stopService(new Intent(context, (Class<?>) NativeLaneMediaSessionService.class));
                    }
                }
                return dc9.f5870a;
        }
    }
}
