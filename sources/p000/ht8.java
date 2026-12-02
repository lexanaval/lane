package p000;

import android.content.ClipData;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13313i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ot8 f13314j;

    public /* synthetic */ ht8(ot8 ot8Var, byte b) {
        this.f13313i = b;
        this.f13314j = ot8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13313i;
        String string = null;
        ot8 ot8Var = this.f13314j;
        switch (b) {
            case 0:
                ot8Var.m8140s1();
                ot8Var.f26219A.m8539b();
                ClipData clipData = ((ta1) obj).f33608a;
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
                }
                a25.m62p(ot8Var);
                if (string != null) {
                    p79.m8322h(ot8Var.f26240y, string, false, false, 30);
                }
                return Boolean.TRUE;
            default:
                e65.m2776G(ot8Var.m7465b1(), null, cp1.f4897l, new kt8((j74) obj, ot8Var, ((Boolean) obj2).booleanValue(), null), 1);
                return dc9.f5870a;
        }
    }
}
