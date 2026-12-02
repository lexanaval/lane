package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cf3 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f4167j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cf3(byte b) {
        super((byte) 6);
        this.f4167j = b;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: E1 */
    public final void mo1695E1(String str) {
        switch (this.f4167j) {
            case 0:
                str.getClass();
                List list = ln3.f20092a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (z14.m12820t(cCharAt, 32) <= 0 || nl8.m7642d0("\"(),/:;<=>?@[\\]{}", cCharAt)) {
                        StringBuilder sbM8188p = ov6.m8188p("Header name '", str, "' contains illegal character '");
                        sbM8188p.append(str.charAt(i2));
                        sbM8188p.append("' (code ");
                        sbM8188p.append(str.charAt(i2) & 255);
                        sbM8188p.append(')');
                        throw new jy1(sbM8188p.toString());
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.mo1695E1(str);
                return;
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: F1 */
    public final void mo1696F1(String str) {
        switch (this.f4167j) {
            case 0:
                str.getClass();
                List list = ln3.f20092a;
                int i = 0;
                int i2 = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    int i3 = i2 + 1;
                    if (z14.m12820t(cCharAt, 32) < 0 && cCharAt != '\t') {
                        StringBuilder sbM8188p = ov6.m8188p("Header value '", str, "' contains illegal character '");
                        sbM8188p.append(str.charAt(i2));
                        sbM8188p.append("' (code ");
                        sbM8188p.append(str.charAt(i2) & 255);
                        sbM8188p.append(')');
                        throw new jy1(sbM8188p.toString());
                    }
                    i++;
                    i2 = i3;
                }
                return;
            default:
                super.mo1696F1(str);
                return;
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final ff3 m1697G1() {
        return new ff3((Map) this.f15247i, true);
    }
}
