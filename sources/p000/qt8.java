package p000;

import android.content.ClipData;
import android.view.DragEvent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qt8 implements sb2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ gt8 f29330i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ht8 f29331j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ gt8 f29332k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ gt8 f29333l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ gt8 f29334m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ gt8 f29335n;

    public qt8(gt8 gt8Var, ht8 ht8Var, gt8 gt8Var2, gt8 gt8Var3, gt8 gt8Var4, gt8 gt8Var5) {
        this.f29330i = gt8Var;
        this.f29331j = ht8Var;
        this.f29332k = gt8Var2;
        this.f29333l = gt8Var3;
        this.f29334m = gt8Var4;
        this.f29335n = gt8Var5;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: D0 */
    public final void mo8938D0(lb2 lb2Var) {
        DragEvent dragEvent = lb2Var.f19492a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
        ot8 ot8Var = this.f29333l.f11799j;
        be4 be4VarM10813b = ot8Var.f26241z.m10813b();
        if (be4VarM10813b != null && be4VarM10813b.mo639g()) {
            jFloatToRawIntBits = be4VarM10813b.mo644u(jFloatToRawIntBits);
        }
        int iM10815d = ot8Var.f26241z.m10815d(jFloatToRawIntBits, true);
        if (iM10815d >= 0) {
            ot8Var.f26240y.m8331j(qr4.m8900c(iM10815d, iM10815d));
        }
        ot8Var.f26219A.m8536A(ce3.f4126i, jFloatToRawIntBits);
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: L */
    public final void mo8939L(lb2 lb2Var) {
        this.f29335n.mo37c(lb2Var);
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: W0 */
    public final boolean mo8940W0(lb2 lb2Var) {
        String string;
        this.f29330i.mo37c(lb2Var);
        DragEvent dragEvent = lb2Var.f19492a;
        ClipData clipData = dragEvent.getClipData();
        dragEvent.getClipDescription();
        ot8 ot8Var = this.f29331j.f13314j;
        ot8Var.m8140s1();
        ot8Var.f26219A.m8539b();
        int itemCount = clipData.getItemCount();
        boolean z = false;
        for (int i = 0; i < itemCount; i++) {
            z = z || clipData.getItemAt(i).getText() != null;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            int itemCount2 = clipData.getItemCount();
            boolean z2 = false;
            for (int i2 = 0; i2 < itemCount2; i2++) {
                CharSequence text = clipData.getItemAt(i2).getText();
                if (text != null) {
                    if (z2) {
                        sb.append("\n");
                    }
                    sb.append(text);
                    z2 = true;
                }
            }
            string = sb.toString();
        } else {
            string = null;
        }
        a25.m62p(ot8Var);
        if (string != null) {
            p79.m8322h(ot8Var.f26240y, string, false, false, 30);
        }
        return true;
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: t0 */
    public final void mo8941t0(lb2 lb2Var) {
        this.f29334m.mo37c(lb2Var);
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: y */
    public final void mo8942y(lb2 lb2Var) {
        this.f29332k.mo37c(lb2Var);
    }

    @Override // p000.sb2
    /* JADX INFO: renamed from: C0 */
    public final void mo8937C0(lb2 lb2Var) {
    }
}
