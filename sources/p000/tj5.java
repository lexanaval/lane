package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tj5 {

    /* JADX INFO: renamed from: a */
    public gi5 f34062a;

    /* JADX INFO: renamed from: b */
    public boolean f34063b;

    /* JADX INFO: renamed from: a */
    public qi5 mo7447a() {
        return new C0750u6(this);
    }

    /* JADX INFO: renamed from: b */
    public final gi5 m10322b() {
        gi5 gi5Var = this.f34062a;
        if (gi5Var != null) {
            return gi5Var;
        }
        fr2.m3619r("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void mo7448d(List list, ej5 ej5Var) {
        yu2 yu2Var = new yu2(new zu2(new r79(new q00(list, (byte) 1), new oy4(this, ej5Var, (byte) 5)), false, new sw7((byte) 19)));
        while (yu2Var.hasNext()) {
            m10322b().m4110f((bi5) yu2Var.next());
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo7449e(bi5 bi5Var, boolean z) {
        List list = (List) m10322b().f11177e.f32186i.getValue();
        if (!list.contains(bi5Var)) {
            b85.m939h("popBackStack was called with ", bi5Var, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        bi5 bi5Var2 = null;
        while (mo10324f()) {
            bi5Var2 = (bi5) listIterator.previous();
            if (z14.m12812k(bi5Var2, bi5Var)) {
                break;
            }
        }
        if (bi5Var2 != null) {
            m10322b().m4108d(bi5Var2, z);
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean mo10324f() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public qi5 mo10323c(qi5 qi5Var) {
        return qi5Var;
    }
}
