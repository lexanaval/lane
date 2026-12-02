package p000;

import android.content.Context;
import android.view.View;
import com.skiy.lane.R;

/* JADX INFO: renamed from: m4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0451m4 extends i95 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f20794l = 1;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0562p4 f20795m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451m4(C0562p4 c0562p4, Context context, qm8 qm8Var, View view) {
        super(context, qm8Var, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.f20795m = c0562p4;
        if ((qm8Var.f29009w.f5735x & 32) != 32) {
            View view2 = c0562p4.f26773n;
            this.f14105e = view2 == null ? c0562p4.f26772m : view2;
        }
        vk1 vk1Var = c0562p4.f26767B;
        this.f14108h = vk1Var;
        g95 g95Var = this.f14109i;
        if (g95Var != null) {
            g95Var.mo3956g(vk1Var);
        }
    }

    @Override // p000.i95
    /* JADX INFO: renamed from: c */
    public final void mo4919c() {
        byte b = this.f20794l;
        C0562p4 c0562p4 = this.f20795m;
        switch (b) {
            case 0:
                c0562p4.f26784y = null;
                super.mo4919c();
                break;
            default:
                b95 b95Var = c0562p4.f26770k;
                if (b95Var != null) {
                    b95Var.m977c(true);
                }
                c0562p4.f26783x = null;
                super.mo4919c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451m4(C0562p4 c0562p4, Context context, b95 b95Var, View view) {
        super(context, b95Var, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.f20795m = c0562p4;
        this.f14106f = 8388613;
        vk1 vk1Var = c0562p4.f26767B;
        this.f14108h = vk1Var;
        g95 g95Var = this.f14109i;
        if (g95Var != null) {
            g95Var.mo3956g(vk1Var);
        }
    }
}
