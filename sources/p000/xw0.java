package p000;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xw0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40974i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f40975j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f40976k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f40977l;

    public /* synthetic */ xw0(Object obj, Object obj2, Object obj3, byte b) {
        this.f40974i = b;
        this.f40975j = obj;
        this.f40976k = obj2;
        this.f40977l = obj3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f40974i;
        Object obj2 = this.f40975j;
        Object obj3 = this.f40977l;
        Object obj4 = this.f40976k;
        switch (b) {
            case 0:
                KeyEvent keyEvent = ((k74) obj).f17392a;
                ef5 ef5Var = (ef5) obj4;
                o09 o09Var = (o09) obj2;
                if (!o09Var.m7790b()) {
                    ef5Var.setValue(Boolean.FALSE);
                } else if (ds7.m2468J(keyEvent) == 2 && i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13989u)) {
                    ((ef5) obj3).setValue(Boolean.FALSE);
                    o09Var.m7789a();
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            default:
                m89 m89Var = (m89) obj;
                rb2 rb2Var = (rb2) m89Var;
                if (!((ViewOnDragListenerC0912yk) C0823w5.m11356S((rb2) obj4).getDragAndDropManager()).f41975b.contains(rb2Var) || !ld0.m6763p(rb2Var, ni0.m7520G((lb2) obj3))) {
                    return l89.f19405i;
                }
                ((ck7) obj2).f4584i = m89Var;
                return l89.f19407k;
        }
    }
}
