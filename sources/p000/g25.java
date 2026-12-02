package p000;

import android.os.Bundle;
import android.os.Messenger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g25 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10384i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ct7 f10385j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f10386k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ uq7 f10387l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ b0a f10388m;

    public g25(b0a b0aVar, ct7 ct7Var, String str, uq7 uq7Var) {
        this.f10388m = b0aVar;
        this.f10385j = ct7Var;
        this.f10386k = str;
        this.f10387l = uq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f10384i;
        uq7 uq7Var = this.f10387l;
        b0a b0aVar = this.f10388m;
        ct7 ct7Var = this.f10385j;
        String str = this.f10386k;
        switch (b) {
            case 0:
                c25 c25Var = (c25) ((p75) b0aVar.f1944i).f26911m.get(((Messenger) ct7Var.f5083j).getBinder());
                if (c25Var != null) {
                    p75 p75Var = (p75) b0aVar.f1944i;
                    p75Var.f26912n = c25Var;
                    uq7Var.m10787b(-1, null);
                    p75Var.f26912n = null;
                } else {
                    C0863x8.m11952a0("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + str);
                }
                break;
            default:
                c25 c25Var2 = (c25) ((p75) b0aVar.f1944i).f26911m.get(((Messenger) ct7Var.f5083j).getBinder());
                if (c25Var2 != null) {
                    p75 p75Var2 = (p75) b0aVar.f1944i;
                    p75Var2.f26912n = c25Var2;
                    uq7Var.m10787b(-1, null);
                    p75Var2.f26912n = null;
                } else {
                    C0863x8.m11952a0("MBServiceCompat", "search for callback that isn't registered query=" + str);
                }
                break;
        }
    }

    public g25(b0a b0aVar, ct7 ct7Var, String str, Bundle bundle, uq7 uq7Var) {
        this.f10388m = b0aVar;
        this.f10385j = ct7Var;
        this.f10386k = str;
        this.f10387l = uq7Var;
    }
}
