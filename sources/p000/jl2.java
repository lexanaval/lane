package p000;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.skiy.lane.MainActivity;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jl2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ ll2 f16383i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ sp8 f16384j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ sp8 f16385k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ MainActivity f16386l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ View f16387m;

    public /* synthetic */ jl2(ll2 ll2Var, sp8 sp8Var, sp8 sp8Var2, MainActivity mainActivity, View view) {
        this.f16383i = ll2Var;
        this.f16384j = sp8Var;
        this.f16385k = sp8Var2;
        this.f16386l = mainActivity;
        this.f16387m = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.f16386l.getWindow();
        window.getClass();
        sp8 sp8Var = this.f16384j;
        y73 y73Var = sp8Var.f32723c;
        View view = this.f16387m;
        Resources resources = view.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) y73Var.mo37c(resources)).booleanValue();
        sp8 sp8Var2 = this.f16385k;
        y73 y73Var2 = sp8Var2.f32723c;
        Resources resources2 = view.getResources();
        resources2.getClass();
        this.f16383i.mo6884b(sp8Var, sp8Var2, window, view, zBooleanValue, ((Boolean) y73Var2.mo37c(resources2)).booleanValue());
    }
}
