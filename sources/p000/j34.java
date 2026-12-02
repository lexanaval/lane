package p000;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j34 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15641i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ l34 f15642j;

    public /* synthetic */ j34(l34 l34Var, byte b) {
        this.f15641i = b;
        this.f15642j = l34Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15641i;
        l34 l34Var = this.f15642j;
        switch (b) {
            case 0:
                fp1 fp1Var = (fp1) obj;
                fp1Var.getClass();
                Log.w(fk7.m3566a(l34.class).m8338d(), "CorruptionException in " + l34Var.f19038a + " DataStore running in process " + Process.myPid(), fp1Var);
                return new te5(true);
            default:
                Context context = (Context) obj;
                context.getClass();
                String str = l34Var.f19038a;
                LinkedHashSet linkedHashSet = j88.f15905a;
                linkedHashSet.getClass();
                nn1 nn1Var = null;
                yk6 yk6Var = new yk6(linkedHashSet, nn1Var, (byte) 10);
                byte b2 = 3;
                return zl5.m13004D(new i88(context, str, k88.f17427a, yk6Var, new C0036aw(b2, nn1Var, b2)));
        }
    }
}
