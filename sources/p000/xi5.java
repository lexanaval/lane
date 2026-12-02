package p000;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xi5 {

    /* JADX INFO: renamed from: a */
    public final Context f40370a;

    /* JADX INFO: renamed from: b */
    public final ii5 f40371b;

    /* JADX INFO: renamed from: c */
    public final uu1 f40372c;

    /* JADX INFO: renamed from: d */
    public final Activity f40373d;

    /* JADX INFO: renamed from: e */
    public boolean f40374e;

    /* JADX INFO: renamed from: f */
    public final wh0 f40375f;

    /* JADX INFO: renamed from: g */
    public final boolean f40376g;

    public xi5(Context context) {
        context.getClass();
        this.f40370a = context;
        this.f40371b = new ii5(this, new cx4(this, (byte) 12));
        this.f40372c = new uu1(context);
        for (Object obj : d48.m2224E0(new yx4((byte) 16), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f40373d = (Activity) obj;
                this.f40375f = new wh0(this, (byte) 2);
                this.f40376g = true;
                uj5 uj5Var = this.f40371b.f14655t;
                uj5Var.m10723a(new wi5(uj5Var));
                this.f40371b.f14655t.m10723a(new C0787v6(this.f40370a));
                new rp8(new cx4(this, (byte) 13));
            }
        }
        obj = null;
        this.f40373d = (Activity) obj;
        this.f40375f = new wh0(this, (byte) 2);
        this.f40376g = true;
        uj5 uj5Var2 = this.f40371b.f14655t;
        uj5Var2.m10723a(new wi5(uj5Var2));
        this.f40371b.f14655t.m10723a(new C0787v6(this.f40370a));
        new rp8(new cx4(this, (byte) 13));
    }

    /* JADX INFO: renamed from: c */
    public static void m12192c(xi5 xi5Var, Object obj) {
        xi5Var.getClass();
        xi5Var.f40371b.m5120m(obj, null);
    }

    /* JADX INFO: renamed from: a */
    public final bi5 m12193a(p91 p91Var) {
        Object objPrevious;
        ii5 ii5Var = this.f40371b;
        ii5Var.getClass();
        int iM6143q = ka5.m6143q(vz4.m11164A(p91Var));
        if (ii5.m5107d(iM6143q, ii5Var.m5115h(), null, true) == null) {
            b85.m948r("Destination with route ", p91Var.m8338d(), " cannot be found in navigation graph ", ii5Var.m5115h());
            return null;
        }
        List list = (List) ii5Var.f14643h.f32186i.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((bi5) objPrevious).f2691j.f28868j.f29492a != iM6143q);
        bi5 bi5Var = (bi5) objPrevious;
        if (bi5Var != null) {
            return bi5Var;
        }
        b85.m948r("No destination with route ", p91Var.m8338d(), " is on the NavController's back stack. The current destination is ", ii5Var.m5114g());
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m12194b(y73 y73Var, Object obj) {
        obj.getClass();
        ii5 ii5Var = this.f40371b;
        ii5Var.getClass();
        ii5Var.m5120m(obj, gp4.m4252u(y73Var));
    }

    /* JADX INFO: renamed from: d */
    public final void m12195d() {
        ii5 ii5Var = this.f40371b;
        if (ii5Var.f14641f.isEmpty()) {
            return;
        }
        qi5 qi5VarM5114g = ii5Var.m5114g();
        qi5VarM5114g.getClass();
        ii5Var.m5121n(qi5VarM5114g.f28868j.f29492a, true);
    }

    /* JADX INFO: renamed from: e */
    public final void m12196e(p91 p91Var, boolean z) {
        ii5 ii5Var = this.f40371b;
        ii5Var.getClass();
        int iM6143q = ka5.m6143q(vz4.m11164A(p91Var));
        if (ii5.m5107d(iM6143q, ii5Var.m5115h(), null, true) != null) {
            ii5Var.m5121n(iM6143q, z);
        } else {
            b85.m948r("Destination with route ", p91Var.m8338d(), " cannot be found in navigation graph ", ii5Var.m5115h());
        }
    }
}
