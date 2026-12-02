package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q46 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28341i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ qx7 f28342j;

    public /* synthetic */ q46(qx7 qx7Var, byte b) {
        this.f28341i = b;
        this.f28342j = qx7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f28341i;
        qx7 qx7Var = this.f28342j;
        wh5 wh5Var = (wh5) obj;
        wh5Var.getClass();
        switch (b) {
            case 0:
                return new C0543om((Context) qx7Var.m9028e(fk7.m3566a(Context.class), null, null), wh5Var, (C0433ln) qx7Var.m9028e(fk7.m3566a(C0433ln.class), null, null), 8);
            default:
                return new C0543om((Context) qx7Var.m9028e(fk7.m3566a(Context.class), null, null), wh5Var, null, 4);
        }
    }
}
