package p000;

import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s75 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31733i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ q85 f31734j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ IBinder f31735k;

    public /* synthetic */ s75(q85 q85Var, IBinder iBinder, byte b) {
        this.f31733i = b;
        this.f31734j = q85Var;
        this.f31735k = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f31733i;
        IBinder iBinder = this.f31735k;
        q85 q85Var = this.f31734j;
        switch (b) {
            case 0:
                oa1 oa1Var = q85Var.f28501e;
                oa1Var.m7909a0();
                o55 o55VarM7925x = oa1Var.m7925x(iBinder);
                if (o55VarM7925x != null) {
                    oa1Var.m7899Q(o55VarM7925x);
                }
                break;
            default:
                oa1 oa1Var2 = q85Var.f28501e;
                o55 o55VarM7925x2 = oa1Var2.m7925x(iBinder);
                if (o55VarM7925x2 != null) {
                    oa1Var2.m7922u(o55VarM7925x2);
                }
                break;
        }
    }
}
