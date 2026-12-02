package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lp4 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20176i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pp4 f20177j;

    public /* synthetic */ lp4(pp4 pp4Var, byte b) {
        this.f20176i = b;
        this.f20177j = pp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f20176i;
        pp4 pp4Var = this.f20177j;
        switch (b) {
            case 0:
                l95 l95Var = pp4Var.f27639k;
                if (l95Var != null) {
                    l95Var.setListSelectionHidden(true);
                    l95Var.requestLayout();
                }
                break;
            default:
                l95 l95Var2 = pp4Var.f27639k;
                if (l95Var2 != null && l95Var2.isAttachedToWindow() && pp4Var.f27639k.getCount() > pp4Var.f27639k.getChildCount() && pp4Var.f27639k.getChildCount() <= Integer.MAX_VALUE) {
                    pp4Var.f27636D.setInputMethodMode(2);
                    pp4Var.mo3955e();
                    break;
                }
                break;
        }
    }
}
