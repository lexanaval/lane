package p000;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a55 implements on1, p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f171i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f172j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f173k;

    public /* synthetic */ a55(Object obj, Object obj2, boolean z) {
        this.f172j = obj;
        this.f173k = obj2;
        this.f171i = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m126a(c61 c61Var) {
        fl7 fl7Var;
        g55 g55Var = (g55) this.f172j;
        q55 q55Var = (q55) this.f173k;
        o75 o75Var = g55Var.f10522a;
        if (o75Var.m7818h(q55Var) && g55Var.m3937e(q55Var)) {
            int i = g55Var.f10531j + 1;
            g55Var.f10531j = i;
            l25 l25VarM3935c = g55Var.m3935c(q55Var);
            l25VarM3935c.getClass();
            r35 r35Var = l25VarM3935c.f18996k;
            l25VarM3935c.m6504S0();
            if (r35Var.m9178p()) {
                fl7Var = r35Var.f29911t;
            } else {
                js3 js3Var = ms3.f22705j;
                fl7Var = fl7.f9570m;
            }
            fh9.m3531f(q55Var.f28379a.f23349l, new nw0(g55Var, q55Var, fl7Var, new t25(g55Var, i, q55Var, (byte) 2), this.f171i, c61Var));
            return "notificationUpdated";
        }
        String str = fh9.f9454a;
        o75Var.stopForeground(1);
        if (g55Var.f10532k != null) {
            g55Var.f10524c.cancel(1001);
            g55Var.f10531j++;
            g55Var.f10532k = null;
        }
        c61Var.f3755d = true;
        e61 e61Var = c61Var.f3753b;
        if (e61Var == null || !e61Var.f7185j.m10000j(null)) {
            return "notificationRemoved";
        }
        c61Var.f3752a = null;
        c61Var.f3753b = null;
        c61Var.f3754c = null;
        return "notificationRemoved";
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        dq3Var.mo1271f(((r35) this.f172j).f29894c, i, ((k90) this.f173k).m6033b(), this.f171i);
    }

    @Override // p000.on1
    /* JADX INFO: renamed from: j */
    public final Object mo127j(z3a z3aVar) {
        return ((Integer) z3aVar.m12879g()).intValue() != 402 ? z3aVar : ep3.m3084q((Context) this.f172j, (Intent) this.f173k, this.f171i).m12876d(new ExecutorC0779uz((byte) 1), new bf2((byte) 6));
    }
}
