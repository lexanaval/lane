package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kl2 extends View {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ jl2 f18235i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kl2(jl2 jl2Var, Context context) {
        super(context);
        this.f18235i = jl2Var;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.f18235i.run();
    }
}
